package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import javax.swing.JOptionPane;
import entity.ItemStatistics;


public class ItemStatisticsDao
{
	public static boolean getItems(ArrayList<ItemStatistics> ItemsList)
	{	
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query = "SELECT * FROM Item_Statistics ";
				ResultSet rs = null;
				pstm = connection.getCnn().prepareStatement(query);
				rs = pstm.executeQuery();
				while(rs.next())
				{
					ItemStatistics i= new ItemStatistics(rs.getString("MA"), rs.getString("TEN"),rs.getInt("SOLUONGDABAN"),rs.getFloat("GIATIENHIENTAI"),rs.getFloat("TONGDOANHTHU"));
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
			JOptionPane.showOptionDialog(null, "Lấy thông tin mặt hàng thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static boolean findByItemsName(String itemsName, ArrayList<ItemStatistics> ItemsList)
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstm = null;
				String query =  "SELECT * FROM Item_Statistics WHERE TEN LIKE N'%" + itemsName + "%'";
				pstm = connection.getCnn().prepareStatement(query);
				ResultSet rs = null;
				rs = pstm.executeQuery();
				while(rs.next())
				{
					ItemStatistics i= new ItemStatistics(rs.getString("MA"), rs.getString("TEN"),rs.getInt("SOLUONGDABAN"),rs.getFloat("GIATIENHIENTAI"),rs.getFloat("TONGDOANHTHU"));			       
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
	public static void orderByNameASC(ArrayList<ItemStatistics> ItemsList)
	{
	    Comparator<ItemStatistics> com = new Comparator<ItemStatistics>()
	    {

			@Override
			public int compare(ItemStatistics o1, ItemStatistics o2) 
			{
				return o1.getItemsName().compareTo(o2.getItemsName());
			}	    	
		};
	    Collections.sort(ItemsList, com);
	}
	public static void orderByNameDESC(ArrayList<ItemStatistics> ItemsList)
	{
	    Comparator<ItemStatistics> com = new Comparator<ItemStatistics>()
	    {

			@Override
			public int compare(ItemStatistics o1, ItemStatistics o2) 
			{
				return o2.getItemsName().compareTo(o1.getItemsName());
			}	    	
		};
	    Collections.sort(ItemsList, com);  
	}
}