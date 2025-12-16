package com.univ.DB;

import java.sql.*;

public class DBConnection implements DBConfig {

    public static Connection getConn() {
        Connection con = null;
        try {
            Class.forName(Driver);
            con = DriverManager.getConnection(URL, USER, PW);
        } catch (Exception tt) {
            System.out.println(tt);
        }
        return con;
    }
}
