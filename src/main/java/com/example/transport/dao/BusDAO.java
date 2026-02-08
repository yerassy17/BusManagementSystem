package com.example.transport.dao;

import com.example.transport.domain.Bus;

import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class BusDAO {

    public void addBus(String number, int capacity, String route) {
        String sql = "INSERT INTO bus(number, capacity, route) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, number);
            ps.setInt(2, capacity);
            ps.setString(3, route);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getAllBuses() {
        String sql = "SELECT * FROM bus";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("number") + " " +
                                rs.getInt("capacity") + " " +
                                rs.getString("route")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateCapacity(int id, int capacity) {
        String sql = "UPDATE bus SET capacity = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, capacity);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateNumber(int id, String number) {
        String sql = "UPDATE bus SET number = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, number);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateRoute(int id, String route) {
        String sql = "UPDATE bus SET route = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, route);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteBus(int id) {
        String sql = "DELETE FROM bus WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Bus> findAll() {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT * FROM bus";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Bus bus = new Bus(
                        rs.getString("number"),
                        rs.getInt("capacity"),
                        rs.getString("route")
                );
                buses.add(bus);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return buses;
    }
}