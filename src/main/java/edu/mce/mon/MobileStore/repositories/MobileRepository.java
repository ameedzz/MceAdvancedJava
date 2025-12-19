package edu.mce.mon.MobileStore.repositories;

import edu.mce.mon.MobileStore.interfaces.MobileCRUD;
import edu.mce.mon.MobileStore.models.Mobile;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MobileRepository implements MobileCRUD {

    private static final String URL = "jdbc:mysql://localhost:3306/mobile_db";
    private static final String USER = "root";
    private static final String PASS = "cse123";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL Driver not found");
        }
    }

    @Override
    public int createMobile(Mobile mobile) {
        String sql = "INSERT INTO mobile (brand, model, year_launched, price) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYearLaunched());
            ps.setDouble(4, mobile.getPrice());

            return ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return 0;
        }
    }

    @Override
    public List<Mobile> readMobiles() {
        List<Mobile> list = new ArrayList<>();
        String sql = "SELECT * FROM mobile";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Mobile(
                        rs.getLong("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("year_launched"),
                        rs.getDouble("price")
                ));
            }

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    @Override
    public int updateMobiles(Mobile mobile) {
        String sql = "UPDATE mobile SET brand=?, model=?, year_launched=?, price=? WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYearLaunched());
            ps.setDouble(4, mobile.getPrice());
            ps.setLong(5, mobile.getId());

            return ps.executeUpdate();

        } catch (SQLException e) {
            return 0;
        }
    }

    @Override
    public int deleteMobiles(Long id) {
        String sql = "DELETE FROM mobile WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            return ps.executeUpdate();

        } catch (SQLException e) {
            return 0;
        }
    }

    @Override
    public Mobile readMobile(Long id) {
        return null;
    }
}
