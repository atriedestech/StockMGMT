package com.univ.DAO;

import com.univ.DB.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class PurchaseDAO {

  public String getInvNo() {
    String invno = "";
    try {
      Connection con1 = DBConnection.getConn();
      Statement stm = con1.createStatement();
      ResultSet rs = stm.executeQuery("select invno from purchase");

      while (rs.next()) {
        invno = rs.getString(1);
      }

      if (invno.isEmpty()) {
        invno = "ind-101";
      } else {
        String arr[] = new String[2];
        arr = invno.split("-");
        int x = Integer.parseInt(arr[1]);
        x = x + 1;
        invno = "Ind-" + x;
      }
    } catch (Exception tt) {
      System.out.println(tt);
    }
    return invno;
  }

  // get all products
  public List getProduct() {
    Vector p1 = new Vector();
    Vector p2 = new Vector();
    Vector p3 = new Vector();
    List lst = new ArrayList();

    try {
      Connection con1 = DBConnection.getConn();
      Statement stm = con1.createStatement();
      ResultSet rs = stm.executeQuery("select pid,pname,purprice from product");

      while (rs.next()) {
        p1.add(rs.getInt(1));
        p2.add(rs.getString(2));
        p3.add(rs.getInt(3));
      }
      lst.add(p1);
      lst.add(p2);
      lst.add(p3);

    } catch (Exception tt) {
      System.out.println(tt);
    }
    return lst;
  }

  // get customers list
  public List getCustomer() {
    Vector c1 = new Vector();
    Vector c2 = new Vector();
    List lst = new ArrayList();

    try {
      Connection con1 = DBConnection.getConn();
      Statement stm = con1.createStatement();
      ResultSet rs = stm.executeQuery("select cid,cname from customer where type=1");

      while (rs.next()) {
        c1.add(rs.getInt(1));
        c2.add(rs.getString(2));
      }
      lst.add(c1);
      lst.add(c2);

    } catch (Exception tt) {
      System.out.println(tt);
    }
    return lst;
  }
}
