package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import entity.PersonalInfo;

public class PersonalInfoDao 
{
	public static boolean checkPersonalInfo(String userName, PersonalInfo pi)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query = "IF EXISTS(SELECT * FROM PersonalInfo WHERE ID = ?) SELECT * FROM PersonalInfo WHERE ID = ? ELSE SELECT 'N'";
				ResultSet rs = null;
				String check = null;
				pstm = connection.getCnn().prepareStatement(query);
				pstm.setString(1, userName.trim());
				pstm.setString(2, userName.trim());
				rs = pstm.executeQuery();
				rs.next();
				check = rs.getString(1);
				if(check.equals("N"))
				{
					rs.close();
					pstm.close();
					connection.closeConnection();
					return false;
				}
				else
				{
					pi.setSurname(rs.getString(2));
					pi.setName(rs.getString(3));
					pi.setSex(rs.getString(4));
					pi.setAddress(rs.getString(5));
					pi.setPhoneNumber(rs.getString(6));
					pi.setBirthYear(rs.getString(7));
					rs.close();
					pstm.close();
					connection.closeConnection();
					return true;
				}
			}	
			else
			{
				return false;
			}
		}
		catch(SQLException ex)
		{
			JOptionPane.showOptionDialog(null, "Lấy thông tin cá nhân thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static boolean createPersonalInfo(String userName, String surname, String name, String sex, String birthYear, String address, String phoneNumber)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query = "INSERT INTO PersonalInfo(ID,HO,TEN,PHAI,NAMSINH,DIACHI,SDT) VALUES(?,?,?,?,?,?,?)";
				pstm = connection.getCnn().prepareStatement(query);
				pstm.setString(1, userName.toLowerCase().trim());
				pstm.setString(2, surname.trim());
				pstm.setString(3, name.trim());
				pstm.setString(4, sex.trim());
				pstm.setString(5, birthYear.trim());
				pstm.setString(6, address.trim());
				pstm.setString(7, phoneNumber.trim());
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
			JOptionPane.showOptionDialog(null, "Tạo hồ sơ cá nhân thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static boolean updatePersonalInfo(String userName, String surname, String name, String sex, String birthYear, String address, String phoneNumber)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query = "UPDATE PersonalInfo SET HO = ?, TEN = ?, PHAI = ?, NAMSINH = ?, DIACHI = ?, SDT = ? WHERE ID = ?";
				pstm = connection.getCnn().prepareStatement(query);
				pstm.setString(1, surname.trim());
				pstm.setString(2, name.trim());
				pstm.setString(3, sex.trim());
				pstm.setString(4, birthYear.trim());
				pstm.setString(5, address.trim());
				pstm.setString(6, phoneNumber.trim());
				pstm.setString(7, userName.toLowerCase().trim());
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
			JOptionPane.showOptionDialog(null, "Cập nhật thông tin cá nhân thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
}
