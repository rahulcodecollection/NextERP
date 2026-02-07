package com.example.nextERP;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

import java.sql.Connection;
import java.sql.DriverManager;

@SpringBootApplication
//@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class NextErpApplication {

	public static void main(String[] args) throws Exception {
		SpringApplication.run(NextErpApplication.class, args);
//        String url = "jdbc:sqlserver://localhost:1433;databaseName=icsr_db_08092025;encrypt=true;trustServerCertificate=true;";
//        String user = "sa";
//        String pass = "a123.";
//
//        Connection conn = DriverManager.getConnection(url, user, pass);
//        System.out.println("✅ Connected successfully!");
//        conn.close();
	}

}
