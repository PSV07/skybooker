package com.skybooker;

import java.sql.Connection;
import java.sql.DriverManager;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 try {

	            Connection
	            con =
	                DriverManager.getConnection(
	                	"jdbc:sap://6857acbc-706d-4c4b-b699-b0c4d0f4addd.hana.prod-ap21.hanacloud.ondemand.com:443",
	                	"DBADMIN",
	                    "Hana@2005"
	                );

	            System.out.println("Connected"+ con);

	        } catch(Exception e) {
	            e.printStackTrace();
	        }
		 	
	}

}
