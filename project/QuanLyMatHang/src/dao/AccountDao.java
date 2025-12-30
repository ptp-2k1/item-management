package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class AccountDao 
{
	public static int checkAccount(String userName, String password)
	{
		try
		{		
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query = "IF EXISTS(SELECT * FROM Account WHERE TAIKHOAN = ? AND MATKHAU = ?) SELECT MATKHAU FROM Account WHERE TAIKHOAN = ? AND MATKHAU = ? ELSE SELECT 'N'";
				ResultSet rs = null;
				String check = null;
				pstm = connection.getCnn().prepareStatement(query);
				pstm.setString(1, userName.trim());
				pstm.setString(2, password.trim());
				pstm.setString(3, userName.trim());
				pstm.setString(4, password.trim());
				rs = pstm.executeQuery();
				rs.next();
				check = rs.getString(1);
				rs.close();
				pstm.close();
				connection.closeConnection();
				if(check.equals(password.trim()))
				{
					return 1;
				}
				else
				{
					return 2;
				}
			}
			else
			{
				return 0;
			}
		}
		catch(SQLException ex)
		{
			JOptionPane.showOptionDialog(null, "Đăng nhập thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return 0;
		}
	}
	public static int createAccount(String userName, String password)
	{
		try
		{		
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				ResultSet rs = null;
				String check = null;
				String checkQuery = "IF EXISTS(SELECT * FROM Account WHERE TAIKHOAN = ?) SELECT 'Y' ELSE SELECT 'N'";
				String query = "INSERT INTO Account(TAIKHOAN,MATKHAU) VALUES(?,?)";
				pstm = connection.getCnn().prepareStatement(checkQuery);
				pstm.setString(1, userName.trim());
				rs = pstm.executeQuery();	
				rs.next();
				check = rs.getString(1);
				if(check.equals("N"))
				{
					pstm = connection.getCnn().prepareStatement(query);
					pstm.setString(1, userName.trim());
					pstm.setString(2, password.trim());
					pstm.executeUpdate();
					pstm.close();
					connection.closeConnection();
					return 1;
				}
				else
				{
					pstm.close();
					connection.closeConnection();
					return 2;
				}
			}
			else
			{
				return 0;
			}		
		}
		catch(SQLException ex)
		{
			JOptionPane.showOptionDialog(null, "Tạo tài khoản thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return 0;
		}
	}
	public static boolean updateAccount(String userName, String password)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query = "UPDATE Account SET MATKHAU = ? WHERE TAIKHOAN = ?";
				pstm = connection.getCnn().prepareStatement(query);
				pstm.setString(1, password.trim());
				pstm.setString(2, userName.trim());
				pstm.executeUpdate();
				pstm.close();
				connection.closeConnection();
				return true;
			}	
			else
			{
				return false;
			}
		}
		catch(SQLException ex)
		{
			JOptionPane.showOptionDialog(null, "Cập nhật mật khẩu thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static int resetPassword(String userName, String newPassword)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				ResultSet rs = null;
				String check = null;
				String checkQuery = "IF EXISTS(SELECT * FROM Account WHERE TAIKHOAN = ?) SELECT 'Y' ELSE SELECT 'N'";
				String query = "UPDATE Account SET MATKHAU = ? WHERE TAIKHOAN = ?";
				pstm = connection.getCnn().prepareStatement(checkQuery);
				pstm.setString(1, userName.trim());
				rs = pstm.executeQuery();	
				rs.next();
				check = rs.getString(1);
				if(check.equals("Y"))
				{
					pstm = connection.getCnn().prepareStatement(query);
					pstm.setString(1, newPassword);
					pstm.setString(2, userName.trim());
					pstm.executeUpdate();
					pstm.close();
					connection.getCnn().close();
					return 1;
				}
				else
				{
					pstm.close();
					connection.getCnn().close();
					return 2;
				}
			}	
			else
			{
				return 0;	
			}
		}
		catch(SQLException ex)
		{
			JOptionPane.showOptionDialog(null, "Reset mật khẩu thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return 0;
		}
	}
}
