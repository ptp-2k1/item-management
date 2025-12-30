package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import javax.swing.JOptionPane;
import entity.Receipt_Statistics;

public class Receipt_StatisticsDao 
{
	public static boolean getReceiptsStatistics(ArrayList<Receipt_Statistics> receip_StatisticstList) 
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstmt = null;
				String query = "select * from Receipt_Statistics";
				ResultSet rs = null;
				pstmt = connection.getCnn().prepareStatement(query);
				rs = pstmt.executeQuery();
				while(rs.next())
				{
					String idStaff = rs.getString("ID");
					String fullName = rs.getString("HOVATEN");
					int sumOfReceipt = rs.getInt("TONGHOADONLAP");
					int sumOfGoods = rs .getInt("TONGMHBAN");
					float totalValues = rs.getFloat("TONGTRIGIA");
					float totalValuesMoon = rs.getFloat("TONGTRIGIATRONGTHANG");
					Receipt_Statistics rcs = new Receipt_Statistics(idStaff, fullName, sumOfReceipt, sumOfGoods, totalValues, totalValuesMoon);
					receip_StatisticstList.add(rcs);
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
			JOptionPane.showOptionDialog(null, "Lấy thông tin hóa đơn thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
		
	}
	public static boolean findReceiptsStatistics(ArrayList<Receipt_Statistics> receip_StatisticstList, String id) 
	{
			try
			{	
				ConnectionDao connection = new ConnectionDao();
				if(connection.openConnection())
				{
					
					String query = "select * from Receipt_Statistics where HOVATEN like N'%"+id+"%'";
					PreparedStatement  pstmt = connection.getCnn().prepareStatement(query);
					ResultSet rs = pstmt.executeQuery();
					while(rs.next())
					{
						String idStaff = rs.getString("ID");
						String fullName = rs.getString("HOVATEN");
						int sumOfReceipt = rs.getInt("TONGHOADONLAP");
						int sumOfGoods = rs .getInt("TONGMHBAN");
						float totalValues = rs.getFloat("TONGTRIGIA");
						float totalValuesMoon = rs.getFloat("TONGTRIGIATRONGTHANG");
						Receipt_Statistics rcs = new Receipt_Statistics(idStaff, fullName, sumOfReceipt, sumOfGoods, totalValues, totalValuesMoon);
						receip_StatisticstList.add(rcs);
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
				JOptionPane.showOptionDialog(null, "Tìm hóa đơn thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return false;
			}
			
	}
	public static void sortUpByName(ArrayList<Receipt_Statistics> rcs) 
	{
		Comparator<Receipt_Statistics> cpr = new Comparator<Receipt_Statistics>() 
		{

			@Override
			public int compare(Receipt_Statistics o1, Receipt_Statistics o2) 
			{
				return o1.getFullName().compareTo(o2.getFullName());
			}
		};
		Collections.sort(rcs, cpr);
	}
	public static void sortDownByName(ArrayList<Receipt_Statistics> rcs) 
	{
		Comparator<Receipt_Statistics> cpr = new Comparator<Receipt_Statistics>() 
		{
			@Override
			public int compare(Receipt_Statistics o1, Receipt_Statistics o2) 
			{
				return o2.getFullName().compareTo(o1.getFullName());
			}
		};
		Collections.sort(rcs, cpr);
	}
}
