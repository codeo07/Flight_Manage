package com.flight.service;

 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.flight.dto.FlightDTO;
import com.flight.model.Flight;
 
 
@Service
public class FlightService {
	 List<Flight> FlightList = new ArrayList<Flight>();
	private String dbURL = "jdbc:mysql://localhost:3306/FlightDB?useSSL=false";
	private String username = "root";
	private String password = "Root123$";
	public Connection getConnection() {
		try {
			Connection con = DriverManager.getConnection(dbURL, username, password);
			System.out.println("connection reference is: " + con);
			if(con != null) {
				return con;
			}
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("connection failed");
		}
		return null;
	}
	
	
	public void addFlight(Flight flight) throws SQLException {

		Connection con = null;

		con = getConnection();

		System.out.println(con);

		String sql = "INSERT INTO Flight (id, flightNumber, airlineName, sourceflight, destination, price) VALUES (?, ?, ?, ?,?,?)";

		try {

			PreparedStatement prepStatement = con.prepareStatement(sql);

			prepStatement.setLong(1, flight.getFlightId());

			prepStatement.setString(2, flight.getFlightNumber());

			prepStatement.setString(3, flight.getAirlineName());

			prepStatement.setString(4, flight.getSource());
			
			prepStatement.setString(5, flight.getDestination());
			
			prepStatement.setDouble(6, flight.getPrice());

			
			int rowInserted = prepStatement.executeUpdate();

			if(rowInserted > 0) {

				System.out.println("Flight inserted successfully");

			}

		} catch (SQLException e) {

			e.printStackTrace();

		}finally {

			con.close();

		}

	}
 
	
//    public void addFlight(FlightDTO dto) {
//        Flight flight = new Flight();
//        flight.setFlightNumber(dto.getFlightNumber());
//        flight.setAirlineName(dto.getAirlineName());
//        flight.setSource(dto.getSource());
//        flight.setDestination(dto.getDestination());
//        flight.setPrice(dto.getPrice());
// 
//    }
 
    public List<Flight> viewFlights() {
    	String sql = "Select * from Flight";

		Connection con = null;

		Statement st;

		con = getConnection();

		try {

			st = con.createStatement();

			ResultSet rs =  st.executeQuery(sql);

			Flight u1 = new Flight();

			while(rs.next()) {

				u1.setFlightId(rs.getLong(1));

				u1.setFlightNumber(rs.getString(2));

				u1.setAirlineName(rs.getString(3));

				u1.setSource(rs.getString(4));
				
				u1.setDestination(rs.getString(5));
				
				u1.setPrice(rs.getDouble(6));

				FlightList.add(u1);
			}
			return FlightList;

		} catch (SQLException e) {

			e.printStackTrace();

		}
		return FlightList;
    }
 
}
 