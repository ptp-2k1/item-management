package entity;

public class Items 
{
	private String itemsCode;
	private String itemsName;
	private String unit;
	private float price;
	private int amount;
	
	public Items() {}
	public Items(String itemsCode, String itemsName, String unit, float price, int amount) 
	{
		this.itemsCode = itemsCode;
		this.itemsName = itemsName;
		this.unit = unit;
		this.price = price;
		this.amount = amount;
	}
	public String getItemsCode() 
	{
		return itemsCode;
	}
	public void setItemsCode(String itemscode) 
	{
		this.itemsCode = itemscode;
	}
	public String getItemsName() 
	{
		return itemsName;
	}
	public void setItemsName(String itemsName) 
	{
		this.itemsName = itemsName;
	}
	public String getUnit() 
	{
		return unit;
	}
	public void setUnit(String unit) 
	{
		this.unit = unit;
	}
	public float getPrice() 
	{
		return price;
	}
	public void setPrice(float price) 
	{
		this.price = price;
	}
	public int getAmount() 
	{
		return amount;
	}
	public void setAmount(int amount) 
	{
		this.amount = amount;
	}
}