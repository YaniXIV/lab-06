package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {

	/**
	 * This is a class that keeps track of a list of city objects
	 */
	private List<City> cities = new ArrayList<>();

	/**
	 * This adds a city to the list if the city does not already exist
	 * 
	 * @param city
	 *             this is a candidate city to add
	 */

	public void add(City city) {
		if (cities.contains(city)) {
			throw new IllegalArgumentException();
		}
		cities.add(city);
	}

	/**
	 * This returns a sorted list of cities
	 * 
	 * @return
	 *         Return the sorted list
	 */
	public List<City> getCities() {
		List<City> list = cities;
		Collections.sort(list);
		return list;
	}

	/**
	 * This returns a boolean value depending on if the input city is within the
	 * city list.
	 * 
	 * @param city
     *             this is a candidate city to check
	 *
	 * @return
	 *         return boolean
	 */

	public boolean hasCity(City city) {
		for (City c : cities) {
			if (c.equals(city)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * This deletes a city from the arraylist
	 *
	 * @param city
     *             this is a candidate city to delete
	 *
	 *
     */
	public void delete(City city) {
		for (City c : cities) {
			if (c.equals(city)) {
				cities.remove(c);
				return;
				// return to only remove the first instance
			}
		}
		throw new IllegalArgumentException("Item does not exist in citylist");
	}

	/**
	 * This returns the count of cities in the City list
	 * 
	 * @return
	 *         returns the number of cities type int
	 */

	public int countCities() {
		int counter = 0;
		for (City c : cities) {
			counter += 1;
		}
		return counter;

	}

}
