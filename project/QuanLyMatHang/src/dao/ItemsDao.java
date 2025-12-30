package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import javax.swing.JOptionPane;
import entity.Items;

public class ItemsDao
{
	public static boolean getItems(ArrayList<Items> ItemsList)
	{	
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstmt = null;
				String query = "SELECT * FROM Item ";
				ResultSet rs = null;
				pstmt = connection.getCnn().prepareStatement(query);
				rs = pstmt.executeQuery();
				while(rs.next())
				{
					Items i= new Items(rs.getString("MA"), rs.getString("TEN"),rs.getString("DONVITINH"),rs.getFloat("GIATIEN"),rs.getInt("SOLUONGTON"));
					ItemsList.add(i);
				}	
					rs.close();
					pstmt.close();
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
			JOptionPane.showOptionDialog(null, "Lấy thông tin mặt hàng thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static boolean insertItems(Items i)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query = "INSERT INTO Item(MA,TEN, DONVITINH, GIATIEN, SOLUONGTON) VALUES(?,?,?,?,?)";	
				pstm = connection.getCnn().prepareStatement(query);
				pstm.setString(1, i.getItemsCode());
				pstm.setString(2, i.getItemsName());
				pstm.setString(3, i.getUnit());
				pstm.setFloat(4, i.getPrice());
				pstm.setInt(5, i.getAmount());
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
			JOptionPane.showOptionDialog(null, "Thêm mặt hàng thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static boolean updateItems(Items i)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query = "UPDATE Item SET TEN=?, DONVITINH=?, GIATIEN=?, SOLUONGTON=? WHERE MA = ? ";
				pstm = connection.getCnn().prepareStatement(query); 
				pstm.setString(1, i.getItemsName());
				pstm.setString(2, i.getUnit());
				pstm.setFloat(3, i.getPrice());
				pstm.setInt(4, i.getAmount());
				pstm.setString(5, i.getItemsCode());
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
			JOptionPane.showOptionDialog(null, "Cập nhật mặt hàng thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static boolean deleteItems(String itemsCode)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query =  "DELETE FROM Item WHERE MA = ? ";
				pstm = connection.getCnn().prepareStatement(query);
				pstm.setString(1, itemsCode);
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
			JOptionPane.showOptionDialog(null, "Xóa mặt hàng thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static boolean findByItemsName(String itemsName, ArrayList<Items> ItemsList)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query =  "SELECT * FROM Item WHERE TEN LIKE '%" + itemsName + "%'";
				pstm = connection.getCnn().prepareStatement(query);
				ResultSet rs = null;
				rs = pstm.executeQuery();
				while(rs.next())
				{
					Items i= new Items(rs.getString("MA"), rs.getString("TEN"),rs.getString("DONVITINH"),rs.getFloat("GIATIEN"),rs.getInt("SOLUONGTON"));
					ItemsList.add(i);
				}
				rs.close();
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
			JOptionPane.showOptionDialog(null, " Tìm mặt hàng thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static void orderByNameASC(ArrayList<Items> ItemsList)
	{
	    Comparator<Items> com = new Comparator<Items>()
	    {
			@Override
			public int compare(Items o1, Items o2) 
			{
				return o1.getItemsName().compareTo(o2.getItemsName());
			}
	    };
	    Collections.sort(ItemsList, com); 
	}
	public static void orderByNameDESC(ArrayList<Items> ItemsList)
	{
	    Comparator<Items> com = new Comparator<Items>()
	    {
			@Override
			public int compare(Items o1, Items o2) 
			{
				return o2.getItemsName().compareTo(o1.getItemsName());
			}
	    };
	    Collections.sort(ItemsList, com);
	  
	}
	public static int checkItems(String itemCode)
	{
		try
		{		
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query = "IF EXISTS(SELECT * FROM Receipt_detail WHERE MAMATHANG = ?) SELECT 'Y' ELSE SELECT 'N'";
				ResultSet rs = null;
				String check = null;
				pstm = connection.getCnn().prepareStatement(query);
				pstm.setString(1, itemCode.trim());
				rs =pstm.executeQuery();
				rs.next();
				check = rs.getString(1);
				rs.close();
				pstm.close();
				connection.closeConnection();
				if(check.equals("Y"))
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
			JOptionPane.showOptionDialog(null, "Kiểm tra mặt hàng thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return 0;
		}
	}
}