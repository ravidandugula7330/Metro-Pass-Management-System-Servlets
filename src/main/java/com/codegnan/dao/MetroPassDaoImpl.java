package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.dto.MetroPass;
import com.codegnan.factory.ConnectionFactory;

public class MetroPassDaoImpl implements MetroPassDao {

    @Override
    public String save(MetroPass pass) {
        String status = "failure";

        String sql = "INSERT INTO metro_pass VALUES (?,?,?,?)";

        try (Connection con = ConnectionFactory.getConnection()) {

            // CHECK EXIST
            if (findById(pass.getPassId()) != null) {
                return "existed";
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, pass.getPassId());
            ps.setString(2, pass.getPassengerName());
            ps.setString(3, pass.getPassType());
            ps.setDouble(4, pass.getAmount());

            int count = ps.executeUpdate();
            if (count == 1) {
                status = "success";
            }

        } catch (Exception e) {
            e.printStackTrace(); // VERY IMPORTANT
        }
        return status;
    }

    @Override
    public MetroPass findById(int id) {
        MetroPass p = null;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("SELECT * FROM metro_pass WHERE pass_id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new MetroPass(
                        rs.getInt("pass_id"),
                        rs.getString("passenger_name"),
                        rs.getString("pass_type"),
                        rs.getDouble("amount")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    @Override
    public List<MetroPass> findAll() {
        List<MetroPass> list = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("SELECT * FROM metro_pass");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new MetroPass(
                        rs.getInt("pass_id"),
                        rs.getString("passenger_name"),
                        rs.getString("pass_type"),
                        rs.getDouble("amount")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public String update(MetroPass pass) {
        String status = "failure";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(
                             "UPDATE metro_pass SET passenger_name=?, pass_type=?, amount=? WHERE pass_id=?")) {

            ps.setString(1, pass.getPassengerName());
            ps.setString(2, pass.getPassType());
            ps.setDouble(3, pass.getAmount());
            ps.setInt(4, pass.getPassId());

            if (ps.executeUpdate() == 1) {
                status = "success";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public String delete(int id) {
        String status = "failure";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("DELETE FROM metro_pass WHERE pass_id=?")) {

            ps.setInt(1, id);
            if (ps.executeUpdate() == 1) {
                status = "success";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
