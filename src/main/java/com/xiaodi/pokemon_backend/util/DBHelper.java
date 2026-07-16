package com.xiaodi.pokemon_backend.util;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DBHelper {
    private static final String URL = "jdbc:mysql://localhost:3306/pokemon_db";
    public static final String USER = "root";
    public static final String PASSWORD = "123456";

    //1.获取数据库连接
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }

    //2.关闭所有资源
    public static void closeAll(Connection conn, Statement stmt, ResultSet rs){
        try {
            if(rs != null){rs.close();}
            if (stmt != null){stmt.close();}
            if (conn != null){conn.close();}
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //通用的增删改方法
    public static int executeUpdate(String sql,Object...params){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try{
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i+1,params[i]);
            }
            return pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            closeAll(conn,pstmt,null);
        }

        return 0;
    }


    //通用的查询方法（SELECT）
    public static ResultSet executeQuery(String sql,Object...params){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i+1,params[i]);
            }

            return pstmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            closeAll(conn,pstmt,null);
        }

        return null;

    }

    public static List<Map<String,Object>> queryForList(String sql, Object...params){
        List<Map<String,Object>> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn=getConnection();
            pstmt = conn.prepareStatement(sql);
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i+1,params[i]);
            }
            rs = pstmt.executeQuery();

            //获取结果集的列信息
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()){
                Map<String,Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    Object value = rs.getObject(i);
                    row.put(columnName,value);
                }

                list.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            closeAll(conn,pstmt,rs);
        }

        return list;
    }
}
