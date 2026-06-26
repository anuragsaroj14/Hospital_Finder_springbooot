package com.nit.model;



	public class Hospital {

	    private int id;
	    private String city;
	    private String hospitalName;

	    public Hospital() {
	    }

	    public Hospital(int id, String city, String hospitalName) {
	        this.id = id;
	        this.city = city;
	        this.hospitalName = hospitalName;
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getCity() {
	        return city;
	    }

	    public void setCity(String city) {
	        this.city = city;
	    }

	    public String getHospitalName() {
	        return hospitalName;
	    }

	    public void setHospitalName(String hospitalName) {
	        this.hospitalName = hospitalName;
	    }
	}

