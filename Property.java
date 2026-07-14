
public class Property {
	private String propertyName;
	private String city;
	private double rentAmount;
	private String owner;
	
	public Property(){
		this.propertyName = "";
		this.city = "";
		this.rentAmount = 0.0;
		this.owner = "";
	}
	
	public Property(String name, String c, double rent, String o){
		this.propertyName = name;
		this.city = c;
		this.rentAmount = rent;
		this.owner = o;
	}
	
	public Property(Property copy){
		this.propertyName = copy.getPropertyName();
		this.city = copy.getCity();
		this.rentAmount = copy.getRentAmount();
		this.owner = copy.getOwner();
	}
	
	public String getPropertyName(){
		return this.propertyName;
	}
	
	public String getCity(){
		return this.city;
	}
	
	public double getRentAmount() {
		return this.rentAmount;
	}
	
	public String getOwner() {
		return this.owner;
	}
	
	public void setPropertyName(String newValue) {
		this.propertyName = newValue;
	}
	
	public void setCity(String newValue) {
		this.city = newValue;
	}
	
	public void setRentAmount(double newValue) {
		this.rentAmount = newValue;
	}
	
	public void setOwner(String newValue) {
		this.owner = newValue;
	}
	
	public String toString() {
		String toFormat = "%s, %s, Rent: $%.2f, Owner: %s";
		return String.format(toFormat, this.propertyName, this.city, this.rentAmount, this.owner);
	}
}
