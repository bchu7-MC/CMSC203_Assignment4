import static org.junit.Assert.*;

import java.util.Random;

import org.junit.Test;

public class StudentTest {
	
	@Test
	public void totalRentTestRandom()
	{
		Random rng = new Random();
		double rentOne = rng.nextDouble() * 10000.0;
		double rentTwo = rng.nextDouble() * 10000.0;
		double rentThree = rng.nextDouble() * 10000.0;
		double rentFour = rng.nextDouble() * 10000.0;
		double rentFive = rng.nextDouble() * 10000.0;
		
		double total = rentOne + rentTwo + rentThree + rentFour + rentFive;
		
		ManagementCompany mc = new ManagementCompany("test", "test");
		
		mc.addProperty(new Property("", "", rentOne, ""));
		mc.addProperty(new Property("", "", rentTwo, ""));
		mc.addProperty(new Property("", "", rentThree, ""));
		mc.addProperty(new Property("", "", rentFour, ""));
		mc.addProperty(new Property("", "", rentFive, ""));
		
		assertEquals(total, mc.totalRent(), 0.001);
	}
	
	@Test
	public void preventsMax()
	{
		ManagementCompany mc = new ManagementCompany("test", "test");
		for(int i = 0; i < ManagementCompany.MAX_PROPERTIES; i++)
		{
			mc.addProperty(new Property("", "", 0.0, ""));
		}
		
		int test = mc.addProperty(new Property("EXCESS", "excess", 1000.0, "excess"));
		assertEquals(test, -1);
	}
	
	@Test
	public void toStringTest()
	{
		ManagementCompany mc = new ManagementCompany("test", "test");
		for(int i = 0; i < ManagementCompany.MAX_PROPERTIES; i++)
		{
			mc.addProperty(new Property("name" + (i+1) , "city" + (i+1), 1000.0*(i+1), "owner" + (i+1)));
		}
		
		String expected = "" +
				"Management Company: test (Tax ID: test)\n" +
				"Properties:\n" +
				"\t1: name1, city1, Rent: $1000.00, Owner: owner1\n" +
				"\t2: name2, city2, Rent: $2000.00, Owner: owner2\n" +
				"\t3: name3, city3, Rent: $3000.00, Owner: owner3\n" +
				"\t4: name4, city4, Rent: $4000.00, Owner: owner4\n" +
				"\t5: name5, city5, Rent: $5000.00, Owner: owner5\n" +
				"Total Rent: $15000.00";
		
		assertEquals(mc.toString(), expected);
	}
	
	@Test
	public void gettersAndSetters()
	{
		Property p = new Property("name", "city", 100.0, "owner");
		
		assertEquals(p.getPropertyName(), "name");
		assertEquals(p.getCity(), "city");
		assertEquals(p.getRentAmount(), 100.0, 0.00001);
		assertEquals(p.getOwner(), "owner");
		
		p.setPropertyName("changed1");
		p.setCity("changed2");
		p.setRentAmount(200.0);
		p.setOwner("changed3");
		
		assertEquals(p.getPropertyName(), "changed1");
		assertEquals(p.getCity(), "changed2");
		assertEquals(p.getRentAmount(), 200.0, 0.00001);
		assertEquals(p.getOwner(), "changed3");
	}
	
	@Test
	public void constructersTest()
	{
		Property p1 = new Property();
		assertEquals(p1.getPropertyName(), "");
		assertEquals(p1.getCity(), "");
		assertEquals(p1.getRentAmount(), 0.0, 0.00001);
		assertEquals(p1.getOwner(), "");
		
		Property p2 = new Property(p1);
		assertNotSame(p1, p2);
	}
}
