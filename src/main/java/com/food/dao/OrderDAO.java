package com.food.dao;

import com.food.model.Order;
import com.food.model.OrderItem;
import com.food.util.DBConnection;
import java.sql.*;
import java.util.*;

public class OrderDAO {

    // Place a new order — inserts into orders + order_items in one transaction
    public int placeOrder(Order order) {
        String orderSql = "INSERT INTO orders(user_id,total_amount,delivery_address," +
                          "payment_method,status) VALUES(?,?,?,?,'Placed')";
        String itemSql  = "INSERT INTO order_items(order_id,item_id,quantity,unit_price) VALUES(?,?,?,?)";

        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false); // start transaction

            try (PreparedStatement ps = c.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, order.getUserId());
                ps.setDouble(2, order.getTotalAmount());
                ps.setString(3, order.getDeliveryAddress());
                ps.setString(4, order.getPaymentMethod());
                ps.executeUpdate();

                ResultSet keys = ps.getGeneratedKeys();
                if (!keys.next()) { c.rollback(); return -1; }
                int orderId = keys.getInt(1);

                // Insert each order item
                try (PreparedStatement ps2 = c.prepareStatement(itemSql)) {
                    for (OrderItem item : order.getItems()) {
                        ps2.setInt(1, orderId);
                        ps2.setInt(2, item.getItemId());
                        ps2.setInt(3, item.getQuantity());
                        ps2.setDouble(4, item.getUnitPrice());
                        ps2.addBatch();
                    }
                    ps2.executeBatch();
                }

                c.commit();
                return orderId;

            } catch (SQLException e) {
                c.rollback(); e.printStackTrace(); return -1;
            }
        } catch (SQLException e) { e.printStackTrace(); return -1; }
    }

    // Get one order with all its items
    public Order getOrderById(int orderId) {
        String sql = "SELECT o.*, u.name AS customer_name FROM orders o " +
                     "JOIN users u ON o.user_id = u.user_id WHERE o.order_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Order o = mapOrder(rs);
                o.setItems(getOrderItems(orderId));
                return o;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // Get all orders for one user
    public List<Order> getOrdersByUser(int userId) {
        String sql = "SELECT o.*, u.name AS customer_name FROM orders o " +
                     "JOIN users u ON o.user_id = u.user_id " +
                     "WHERE o.user_id=? ORDER BY o.order_date DESC";
        List<Order> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Order o = mapOrder(rs);
                o.setItems(getOrderItems(o.getOrderId()));
                list.add(o);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // Get all orders (for admin)
    public List<Order> getAllOrders() {
        String sql = "SELECT o.*, u.name AS customer_name FROM orders o " +
                     "JOIN users u ON o.user_id = u.user_id ORDER BY o.order_date DESC";
        List<Order> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Order o = mapOrder(rs);
                o.setItems(getOrderItems(o.getOrderId()));
                list.add(o);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // Update order status (admin)
    public boolean updateStatus(int orderId, String status) {
        String sql = "UPDATE orders SET status=? WHERE order_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Cancel an order (only if status is Placed)
    public boolean cancelOrder(int orderId, int userId) {
        String sql = "UPDATE orders SET status='Cancelled' " +
                     "WHERE order_id=? AND user_id=? AND status='Placed'";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Dashboard stats for admin
    public Map<String,Object> getDashboardStats() {
        Map<String,Object> stats = new LinkedHashMap<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement()) {
            ResultSet rs;

            rs = st.executeQuery("SELECT COUNT(*) FROM orders");
            if (rs.next()) stats.put("totalOrders", rs.getInt(1));

            rs = st.executeQuery("SELECT COUNT(*) FROM orders WHERE status='Placed' OR status='Confirmed' OR status='Preparing'");
            if (rs.next()) stats.put("pendingOrders", rs.getInt(1));

            rs = st.executeQuery("SELECT COALESCE(SUM(total_amount),0) FROM orders WHERE DATE(order_date)=CURDATE()");
            if (rs.next()) stats.put("todayRevenue", rs.getDouble(1));

            rs = st.executeQuery("SELECT COUNT(*) FROM food_items WHERE is_available=1");
            if (rs.next()) stats.put("menuItems", rs.getInt(1));

        } catch (SQLException e) { e.printStackTrace(); }
        return stats;
    }

    private List<OrderItem> getOrderItems(int orderId) {
        List<OrderItem> items = new ArrayList<>();
        String sql = "SELECT oi.*, f.name AS item_name, f.image_url " +
                     "FROM order_items oi JOIN food_items f ON oi.item_id=f.item_id " +
                     "WHERE oi.order_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                OrderItem oi = new OrderItem();
                oi.setOrderItemId(rs.getInt("order_item_id"));
                oi.setOrderId(orderId);
                oi.setItemId(rs.getInt("item_id"));
                oi.setItemName(rs.getString("item_name"));
                oi.setImageUrl(rs.getString("image_url"));
                oi.setQuantity(rs.getInt("quantity"));
                oi.setUnitPrice(rs.getDouble("unit_price"));
                items.add(oi);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return items;
    }

    private Order mapOrder(ResultSet rs) throws SQLException {
        Order o = new Order();
        o.setOrderId(rs.getInt("order_id"));
        o.setUserId(rs.getInt("user_id"));
        o.setCustomerName(rs.getString("customer_name"));
        o.setTotalAmount(rs.getDouble("total_amount"));
        o.setDeliveryAddress(rs.getString("delivery_address"));
        o.setPaymentMethod(rs.getString("payment_method"));
        o.setStatus(rs.getString("status"));
        o.setOrderDate(rs.getTimestamp("order_date"));
        return o;
    }
}

