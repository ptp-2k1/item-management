package entity;

public class ItemStatistics 
{
	private String itemsCode;
	private String itemsName;
	private int quantitySold;
	private float price;
	private float totalRevenue;
	
	public ItemStatistics() {}
	public ItemStatistics(String itemsCode, String itemsName, int quantitySold, float price, float totalRevenue) 
	{
		this.itemsCode = itemsCode;
		this.itemsName = itemsName;
		this.quantitySold = quantitySold;
		this.price = price;
		this.totalRevenue = totalRevenue;
	}
	public String getItemsCode() 
	{
		return itemsCode;
	}
	public void setItemsCode(String itemsCode) 
	{
		this.itemsCode = itemsCode;
	}
	public String getItemsName() 
	{
		return itemsName;
	}
	public void setItemsName(String itemsName) 
	{
		this.itemsName = itemsName;
	}
	public int getQuantitySold() 
	{
		return quantitySold;
	}
	public void setQuantitySold(int quantitySold) 
	{
		this.quantitySold = quantitySold;
	}
	public float getPrice() 
	{
		return price;
	}
	public void setPrice(float price) 
	{
		this.price = price;
	}
	public float getTotalRevenue() 
	{
		return totalRevenue;
	}
	public void setTotalRevenue(float totalRevenue) 
	{
		this.totalRevenue = totalRevenue;
	}
}