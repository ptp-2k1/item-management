package entity;

public class Receipt_Statistics 
{
	private String idStaff ;
	private String fullName;
	private int sumOfReceipt;
	private int sumOfGoods;
	private float totalValues;
	private float totalValuesMoon;
	
	public Receipt_Statistics() {}
	public Receipt_Statistics(String idStaff, String fullName, int sumOfReceipt, int sumOfGoods, float totalValues, float totalValuesMoon) 
	{
		this.idStaff = idStaff;
		this.fullName = fullName;
		this.sumOfReceipt = sumOfReceipt;
		this.sumOfGoods = sumOfGoods;
		this.totalValues = totalValues;
		this.totalValuesMoon = totalValuesMoon;
	}
	public String getIdStaff() 
	{
		return idStaff;
	}
	public void setIdStaff(String idStaff) 
	{
		this.idStaff = idStaff;
	}
	public String getFullName() 
	{
		return fullName;
	}
	public void setFullName(String fullName) 
	{
		this.fullName = fullName;
	}
	public int getSumOfReceipt() 
	{
		return sumOfReceipt;
	}
	public void setSumOfReceipt(int sumOfReceipt) 
	{
		this.sumOfReceipt = sumOfReceipt;
	}
	public int getSumOfGoods() 
	{
		return sumOfGoods;
	}
	public void setSumOfGoods(int sumOfGoods) 
	{
		this.sumOfGoods = sumOfGoods;
	}
	public float getTotalValues() 
	{
		return totalValues;
	}
	public void setTotalValues(float totalValues) 
	{
		this.totalValues = totalValues;
	}
	public float getTotalValuesMoon() 
	{
		return totalValuesMoon;
	}
	public void setTotalValuesMoon(float totalValuesMoon) 
	{
		this.totalValuesMoon = totalValuesMoon;
	}
	@Override
	public String toString() 
	{
		return "Receipt_Statistics [idStaff=" + idStaff + ", fullName=" + fullName + ", sumOfReceipt=" + sumOfReceipt
				+ ", sumOfGoods=" + sumOfGoods + ", totalValues=" + totalValues + ", totalValuesMoon=" + totalValuesMoon
				+ "]";
	}
}
