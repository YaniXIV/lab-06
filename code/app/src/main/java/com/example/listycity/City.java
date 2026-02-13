package com.example.listycity;

/**
 * This is a class that defines a City
 */

public class City implements Comparable<City> {
	private String city;
	private String province;

	City(String city, String province) {
		this.province = province;
		this.city = city;
	}

	String getCityName() {
		return this.city;
	}

	String getProvinceName() {
		return this.province;
	}

	@Override
	public int compareTo(City o) {
		City city = (City) o;
		return this.city.compareTo(city.getCityName()); // this.city refers to the city name
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof City))
			return false;
		City c = (City) o;
		return java.util.Objects.equals(city, c.city) &&
				java.util.Objects.equals(province, c.province);
	}

	@Override
	public int hashCode() {
		return java.util.Objects.hash(city, province);
	}

}
