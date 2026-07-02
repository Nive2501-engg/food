package com.food.dao;


import com.food.model.FoodItem;
import com.food.util.DBConnection;
import java.sql.*;
import java.util.*;

public class MenuDAO {

    public List<FoodItem> getAllItems() {
        return getItems("SELECT f.*, c.name AS category_name FROM food_items f " +
                        "JOIN categories c ON f.category_id = c.category_id " +
                        "WHERE f.is_available = 1 ORDER BY f.category_id");
    }

    public List<FoodItem> getItemsByCategory(int categoryId) {
        String sql = "SELECT f.*, c.name AS category_name FROM food_items f " +
                     "JOIN categories c ON f.category_id = c.category_id " +
                     "WHERE f.category_id=? AND f.is_available=1";
        List<FoodItem> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapItem(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public FoodItem getItemById(int itemId) {
        String sql = "SELECT f.*, c.name AS category_name FROM food_items f " +
                     "JOIN categories c ON f.category_id = c.category_id WHERE f.item_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapItem(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public boolean addItem(FoodItem item) {
        String sql = "INSERT INTO food_items(category_id,name,description,price,image_url,is_available) " +
                     "VALUES(?,?,?,?,?,1)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, item.getCategoryId());
            ps.setString(2, item.getName());
            ps.setString(3, item.getDescription());
            ps.setDouble(4, item.getPrice());
            ps.setString(5, item.getImageUrl());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean updateItem(FoodItem item) {
        String sql = "UPDATE food_items SET name=?,description=?,price=?,image_url=?,is_available=? WHERE item_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, item.getName());
            ps.setString(2, item.getDescription());
            ps.setDouble(3, item.getPrice());
            ps.setString(4, item.getImageUrl());
            ps.setBoolean(5, item.isAvailable());
            ps.setInt(6, item.getItemId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean deleteItem(int itemId) {
        String sql = "DELETE FROM food_items WHERE item_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Map<String,Object>> getCategories() {
        List<Map<String,Object>> list = new ArrayList<>();
        String sql = "SELECT * FROM categories WHERE is_active=1";
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Map<String,Object> m = new LinkedHashMap<>();
                m.put("id",   rs.getInt("category_id"));
                m.put("name", rs.getString("name"));
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    private List<FoodItem> getItems(String sql) {
        List<FoodItem> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapItem(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    private FoodItem mapItem(ResultSet rs) throws SQLException {
        FoodItem f = new FoodItem();
        f.setItemId(rs.getInt("item_id"));
        f.setCategoryId(rs.getInt("category_id"));
        f.setCategoryName(rs.getString("category_name"));
        f.setName(rs.getString("name"));
        f.setDescription(rs.getString("description"));
        f.setPrice(rs.getDouble("price"));
        f.setImageUrl(rs.getString("image_url"));
        f.setAvailable(rs.getBoolean("is_available"));
        return f;
    }
}

