package com.example.listycity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {
	private CityList mockCityList() {
		CityList cityList = new CityList();
		cityList.add(mockCity());
		return cityList;
	}

	private City mockCity() {
		return new City("Edmonton", "Alberta");
	}

	@Test
	void testAdd() {
		CityList cityList = mockCityList();
		assertEquals(1, cityList.getCities().size());
		City city = new City("Regina", "saskatchewan");
        cityList.add(city);
		assertEquals(2, cityList.getCities().size());
		assertTrue(cityList.getCities().contains(city));
	}

	@Test
	void testAddException() {
		CityList cityList = mockCityList();
		City city = new City("foo", "bar");
		cityList.add(city);
		assertThrows(IllegalArgumentException.class, () -> {
			cityList.add(city);
		});
	}

	@Test
	void testGetCities() {
		CityList cityList = mockCityList();
		assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
		City city = new City("test", "ing...");
		cityList.add(city);
		assertEquals(0, city.compareTo(cityList.getCities().get(0)));
		assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
	}

	@Test
	void testCityExists() {
		CityList cityList = mockCityList();
		City city = new City("test", "ing");
		cityList.add(city);
		assertTrue(cityList.hasCity(city));
	}

	@Test
	void testCityNotExist() {
		CityList cityList = mockCityList();
		City city2 = new City("test", "Two");
		assertFalse(cityList.hasCity(city2));
	}

	@Test
	void testSameCityExist() {
		CityList cityList = mockCityList();
		City city1 = new City("twin", "cities");
		City city2 = new City("twin", "cities");
		cityList.add(city1);
		assertTrue(cityList.hasCity(city2)); // should eval to true.
	}

	@Test
	void testDeleteExists() {
		CityList cityList = mockCityList();
		City city1 = new City("Test", "TEST");
		cityList.add(city1);
		int size = cityList.countCities();
		cityList.delete(city1);
		assertTrue(cityList.countCities() == (size - 1)); // check size change
		assertTrue(!cityList.hasCity(city1)); // check not in list
	}

	@Test
	void testThrowsException() {
		CityList cityList = mockCityList();
		City city1 = new City("Test", "TEST");
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			cityList.delete(city1);
		});
		assertEquals("Item does not exist in citylist", exception.getMessage());
	}

	@Test
	void testEmptyCityList() {
		CityList cityList = new CityList();
		assertEquals(0, cityList.countCities());
	}

	@Test
	void testCountAdd() {
		CityList cityList = new CityList();
		assertEquals(0, cityList.countCities());
		City city1 = new City("Test", "TEST");
		cityList.add(city1);
		assertEquals(1, cityList.countCities());

	}

	@Test
	void testCountRemove() {
		CityList cityList = new CityList();
		City city1 = new City("Test", "TEST");
		cityList.add(city1);
		assertEquals(1, cityList.countCities());
		cityList.delete(city1);
		assertEquals(0, cityList.countCities());
	}

}
