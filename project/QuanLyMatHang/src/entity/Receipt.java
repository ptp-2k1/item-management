package entity;
import java.sql.Date;

public class Receipt 
{
	private String idReceipt;
	private int numberOf;
	private Float totalValues;
	private String idStaff;
	private Date dateCreated;
	
	public Receipt() {}
	public Receipt(String idReceipt, int numberOf, Float totalValues, String idStaff, Date dateCreated) 
	{
		this.idReceipt = idReceipt;
		this.numberOf = numberOf;
		this.totalValues = totalValues;
		this.idStaff = idStaff;
		this.dateCreated = dateCreated;
	}
	public String getIdReceipt() 
	{
		return idReceipt;
	}
	public void setIdReceipt(String idReceipt) 
	{
		this.idReceipt = idReceipt;
	}
	public int getNumberOf() 
	{
		return numberOf;
	}
	public void setNumberOf(int numberOf) 
	{
		this.numberOf = numberOf;
	}
	public Float getTotalValues() 
	{
		return totalValues;
	}
	public void setTotalValues(Float totalValues) 
	{
		this.totalValues = totalValues;
	}
	public String getIdStaff() 
	{
		return idStaff;
	}
	public void setIdStaff(String idStaff) 
	{
		this.idStaff = idStaff;
	}
	public Date getDateCreated() 
	{
		return dateCreated;
	}
	public void setDateCreated(Date dateCreated) 
	{
		this.dateCreated = dateCreated;
	}
	@Override
	public String toString() 
	{
		return "Receipt [idReceipt=" + idReceipt + ", numberOf=" + numberOf + ", totalValues=" + totalValues
				+ ", idStaff=" + idStaff + ", dateCreated=" + dateCreated + "]";
	}
}
