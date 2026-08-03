package org.example;
import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) throws Exception {
        // 加载 MySQL 驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("MySQL 驱动加载成功！Maven 依赖生效！");
    }
}

