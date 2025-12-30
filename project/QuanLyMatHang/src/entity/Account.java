package entity;

public class Account 
{
	private String account;
	private String password;
	
	public Account() {}
	public Account(String account, String pasword)
	{
		this.account = account;
		this.password = pasword;
	}
	public String getAccount()
	{
		return this.account;
	}
	public void setAccount(String account)
	{
		this.account = account;
	}
	public String getPassword()
	{
		return this.password;
	}
	public void setPassword(String password)
	{
		this.password = password;
	}
}