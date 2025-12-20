package com.univ.DAO;

import com.univ.DB.DBConnection;
import com.univ.DTO.CustomerDTO;
import java.sql.*;

public class CustomerDAO {

    public int insert(CustomerDTO dto) {
        int x = 0;
        try {
            Connection con1 = DBConnection.getConn();

            // query to insert
            PreparedStatement ps = con1.prepareStatement("insert into customer(cname,cadd,mob,type) values(?,?,?,?)");
            ps.setString(1, dto.getCname());
            ps.setString(2, dto.getCadd());
            ps.setInt(3, dto.getMob());
            ps.setInt(4, dto.getType());

            x = ps.executeUpdate();

        } catch (Exception tt) {
            System.out.println(tt);
        }
        return x;
    }
}
