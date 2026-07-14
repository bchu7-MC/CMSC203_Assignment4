
public class ManagementCompany {
	public static final int MAX_PROPERTIES = 5;
	private String name;
	private String taxId;
	private Property[] properties;
	private int propertyCount;
	
	public ManagementCompany(String n, String t) {
		this.name = n;
		this.taxId = t;
		this.properties = new Property[5];
		this.propertyCount = 0;
	}
	
	public ManagementCompany(ManagementCompany copy){
		this.name = copy.getName();
		this.taxId = copy.getTaxId();
		this.properties = new Property[5];
		//this.propertyCount = copy.propertyCount;
		for(int i = 0; i < MAX_PROPERTIES; i++)
		{
			if(copy.getProperty(i) != null)
			{
				this.properties[i] = new Property(copy.getProperty(i));
				this.propertyCount = i+1; //idk I got bored lol
			}
			else
			{
				break;
			}
		}
	}
	
	public Property getProperty(int n){
		return this.properties[n];
	}
	
	public String getName() {
		return this.name;
	}
	
	public String getTaxId() {
		return this.taxId;
	}
	
	
	/* UNUSED
	public void setName(String newValue) {
		this.name = newValue;
	}
	
	public void setTaxId(String newValue) {
		this.taxId = newValue;
	}
	
	public void setProperty(Property newValue, int n) {
		this.properties[n] = new Property(newValue);
	}
	
	public void setProperties(Property[] newValue) {
		int i;
		for(i = 0; i < newValue.length && i < 5; i++)
		{
			this.properties[i] = newValue[i];
		}
		
		for(; i < 5; i++)
		{
			this.properties[i] = null;
		}
	}
	*/
	
	public int addProperty(Property p) {
		if(this.propertyCount == 5)
		{
			return -1;
		}
		
		this.properties[this.propertyCount] = p;
		int toReturn = this.propertyCount;
		this.propertyCount++;
		return toReturn;
	}
	
	public double totalRent() {
		double sum = 0.0;
		for(int i = 0; i < this.propertyCount; i++)
		{
			sum += this.properties[i].getRentAmount();
		}
		return sum;
	}
	
	public int getPropertyCount() {
		return this.propertyCount;
	}
	
	public String toString() {
		String result = "" +
				"Management Company: %s (Tax ID: %s)\n" +
				"Properties:\n";
		result = String.format(result, this.name, this.taxId);
		for(int i = 0; i < this.propertyCount; i++)
		{
			String propertyInfo = "\t%d: %s\n";
			result += String.format(propertyInfo, (i+1), this.properties[i].toString());
		}
		result += "Total Rent: $%.2f";
		result = String.format(result, this.totalRent());
		return result;
	}
}
