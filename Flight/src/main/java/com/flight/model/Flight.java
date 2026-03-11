package com.flight.model;


public class Flight {
    
    private Long flightId;

    private String flightNumber;
    private String airlineName;
    private String source;
    private String destination;
    private double price;
	public Flight(Long flightId, String flightNumber, String airlineName, String source, String destination,
			double price) {
		super();
		this.flightId = flightId;
		this.flightNumber = flightNumber;
		this.airlineName = airlineName;
		this.source = source;
		this.destination = destination;
		this.price = price;
	}
	
	public Flight() {
		this.flightId = 0L;
		this.flightNumber = null;
		this.airlineName = null;
		this.source = null;
		this.destination = null;
		this.price = 0;
	}
	
	public Long getFlightId() {
		return flightId;
	}
	public void setFlightId(Long flightId) {
		this.flightId = flightId;
	}
	public String getFlightNumber() {
		return flightNumber;
	}
	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}
	public String getAirlineName() {
		return airlineName;
	}
	public void setAirlineName(String airlineName) {
		this.airlineName = airlineName;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}

}
