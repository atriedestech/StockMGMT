package com.univ.DAO;

import com.univ.DB.DBConnection;
import com.univ.DTO.ProductDTO;
import java.sql.*;

public class ProductDAO {

  public int insert(ProductDTO data) {
    int x = 0;
    try {
      Connection con1 = DBConnection.getConn();
      Statement stmt = con1.createStatement();

      // getting ids
      ResultSet rs1 = stmt.executeQuery("select pid from product");

      // insert product data
      PreparedStatement ps = con1.prepareStatement("insert into product(pname,purprice,salprice) values(?,?,?)");
      ps.setString(1, data.getPname());
      ps.setInt(2, data.getPurprice());
      ps.setInt(3, data.getSalprice());

      x = ps.executeUpdate();

      int pid = 0;
      // find last id
      while (rs1.next()) {
        pid = rs1.getInt(1);
      }

      // update stock table also
      if (x == 1) {
        pid = pid + 1;
        stmt.executeUpdate("insert into stock(prodid,qty) values(" + pid + ", 0 )");
      }
      con1.close();

    } catch (Exception tt) {
      System.out.println(tt);
    }
    return x;
  }
}
