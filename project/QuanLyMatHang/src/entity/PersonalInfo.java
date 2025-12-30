package entity;

public class PersonalInfo 
{
	private String surname;
	private String name;
	private String sex;
	private String birthYear;
	private String address;
	private String phoneNumber;
	
	public PersonalInfo() {}
	public PersonalInfo(String surname, String name, String sex, String birthYear, String address, String phoneNumber)
	{
		this.surname = surname;
		this.name = name;
		this.sex = sex;
		this.birthYear = birthYear;
		this.address = address;
		this.phoneNumber = phoneNumber;
	}
	public String getSurname()
	{
		return this.surname;
	}
	public void setSurname(String surname)
	{
		this.surname = surname;
	}
	public String getName()
	{
		return this.name;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public String getSex()
	{
		return this.sex;
	}
	public void setSex(String sex)
	{
		this.sex = sex;
	}
	public String getBirthYear()
	{
		return this.birthYear;
	}
	public void setBirthYear(String birthYear)
	{
		this.birthYear = birthYear;
	}
	public String getAddress()
	{
		return this.address;
	}
	public void setAddress(String address)
	{
		this.address = address;
	}
	public String getPhoneNumber()
	{
		return this.phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber)
	{
		this.phoneNumber = phoneNumber;
	}
}