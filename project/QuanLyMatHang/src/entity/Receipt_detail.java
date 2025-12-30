package entity;

public class Receipt_detail 
{
	private String idReceipt;
	private String idGoods;
	private int amount;
	private float price;
	
	public Receipt_detail() {}

	public Receipt_detail(String idReceipt, String idGoods, int amount, float price) 
	{
		this.idReceipt = idReceipt;
		this.idGoods = idGoods;
		this.amount = amount;
		this.price = price;
	}
	@Override
	public String toString() 
	{
		return "Receipt_detail [idReceipt=" + idReceipt + ", idGoods=" + idGoods + ", amount=" + amount + ", price="
				+ price + "]";
	}
	public String getIdReceipt() 
	{
		return idReceipt;
	}
	public void setIdReceipt(String idReceipt) 
	{
		this.idReceipt = idReceipt;
	}
	public String getIdGoods() 
	{
		return idGoods;
	}
	public void setIdGoods(String idGoods) 
	{
		this.idGoods = idGoods;
	}
	public int getAmount() 
	{
		return amount;
	}
	public void setAmount(int amount) 
	{
		this.amount = amount;
	}
	public float getPrice()
	{
		return price;
	}
	public void setPrice(float price) 
	{
		this.price = price;
	}
}
