package dao;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import javax.swing.JOptionPane;
import entity.Receipt;
import entity.Receipt_detail;

public class ReceiptDao 
{
	public static boolean getReceipt(ArrayList<Receipt> receiptList, ArrayList<String> name) 
	{	
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstmt = null;
				String query = "select rc.MA,rc.SOLUONG,rc.TONGTRIGIA,rc.IDNHANVIEN,rc.NGAYLAP,psi.HO,psi.TEN from Receipt rc inner join PersonalInfo psi on rc.IDNHANVIEN = psi.ID";
				ResultSet rs = null;
				pstmt = connection.getCnn().prepareStatement(query);
				rs = pstmt.executeQuery();
				while(rs.next())
				{
					String id = rs.getString("MA");
					int numberOf = rs.getInt("SOLUONG");
					Float totalValuesrs = rs.getFloat("TONGTRIGIA");
					String idStaff = rs.getString("IDNHANVIEN");
					Date dateCreated = rs.getDate("NGAYLAP");
					String ho = rs.getString("HO");
					String ten = rs.getString("TEN");
					Receipt i= new Receipt(id, numberOf, totalValuesrs, idStaff, dateCreated);
					receiptList.add(i);
					String hoten = ho +" "+ ten;
					name.add(hoten);
					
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
	public static boolean getReceiptByIDstaff(String IdStaff, ArrayList<Receipt> receiptList, ArrayList<String> name) 
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				PreparedStatement pstmt = null;
				String query = "select rc.MA,rc.SOLUONG,rc.TONGTRIGIA,rc.IDNHANVIEN,rc.NGAYLAP,psi.HO,psi.TEN from Receipt rc inner join PersonalInfo psi on rc.IDNHANVIEN = psi.ID where rc.IDNHANVIEN ='"+IdStaff+"'";
				ResultSet rs = null;
				pstmt = connection.getCnn().prepareStatement(query);
				rs = pstmt.executeQuery();
				while(rs.next())
				{
					String id = rs.getString("MA");
					int numberOf = rs.getInt("SOLUONG");
					Float totalValuesrs = rs.getFloat("TONGTRIGIA");
					String idStaff = rs.getString("IDNHANVIEN");
					Date dateCreated = rs.getDate("NGAYLAP");
					String ho = rs.getString("HO");
					String ten = rs.getString("TEN");
					Receipt i= new Receipt(id, numberOf, totalValuesrs, idStaff, dateCreated);
					receiptList.add(i);
					String hoten = ho +" "+ ten;
					name.add(hoten);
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
	public static boolean findByIdReceipt(String idr, ArrayList<Receipt> receiptList, ArrayList<String> name) 
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				String sql = "select rc.MA,rc.SOLUONG,rc.TONGTRIGIA,rc.IDNHANVIEN,rc.NGAYLAP,psi.HO,psi.TEN from Receipt rc inner join PersonalInfo psi on rc.IDNHANVIEN = psi.ID WHERE MA LIKE '%"+ idr+"%'";
				PreparedStatement pstmt = connection.getCnn().prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery();
				while(rs.next()) {
					String id = rs.getString("MA");
					int numberOf = rs.getInt("SOLUONG");
					Float totalValuesrs = rs.getFloat("TONGTRIGIA");
					String idStaff = rs.getString("IDNHANVIEN");
					Date dateCreated = rs.getDate("NGAYLAP");
					String ho = rs.getString("HO");
					String ten = rs.getString("TEN");
					String hoten = ho + " " + ten;
					Receipt i= new Receipt(id, numberOf, totalValuesrs, idStaff, dateCreated);
					name.add(hoten);
					receiptList.add(i);
					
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
	public static boolean findByx2Id(String idr,String ids, ArrayList<Receipt> receiptList, ArrayList<String> name ) 
	{
		try
		{	
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				String sql = "select rc.MA,rc.SOLUONG,rc.TONGTRIGIA,rc.IDNHANVIEN,rc.NGAYLAP,psi.HO,psi.TEN from Receipt rc inner join PersonalInfo psi on rc.IDNHANVIEN = psi.ID WHERE MA LIKE '%"+ idr+"%'and IDNHANVIEN ='"+ids+"'";
				PreparedStatement pstmt = connection.getCnn().prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery();
				while(rs.next()) {
					String id = rs.getString("MA");
					int numberOf = rs.getInt("SOLUONG");
					Float totalValuesrs = rs.getFloat("TONGTRIGIA");
					String idStaff = rs.getString("IDNHANVIEN");
					Date dateCreated = rs.getDate("NGAYLAP");
					String ho = rs.getString("HO");
					String ten = rs.getString("TEN");
					String hoten = ho + " " + ten;
					Receipt i= new Receipt(id, numberOf, totalValuesrs, idStaff, dateCreated);
					name.add(hoten);
					receiptList.add(i);
					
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
	public static boolean findByIdReceipt_detail(String idr, ArrayList<Receipt_detail> receipt_detailList) {
		try
		{	
			
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection())
			{
				String sql = "select * from Receipt_detail where MAHOADON = ?";
				PreparedStatement pstmt = connection.getCnn().prepareStatement(sql);
				pstmt.setString(1, idr);
				ResultSet rs = pstmt.executeQuery();
				while(rs.next()) 
				{
					String id = rs.getString("MAHOADON");
					String idgood = rs.getString("MAMATHANG");
					int amount = rs.getInt("SOLUONG");
					float price = rs.getFloat("GIATIEN");
					Receipt_detail i = new Receipt_detail(id, idgood, amount, price);
					receipt_detailList.add(i);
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
			JOptionPane.showOptionDialog(null, "Tìm chi tiết hóa đơn thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public static boolean insertReceipt(Receipt rc, ArrayList<Receipt_detail> rcd) 
	{
		try
		{
			ConnectionDao connection = new ConnectionDao();
			if (connection.openConnection()) {
				String sql ="INSERT INTO Receipt (MA,SOLUONG,TONGTRIGIA,IDNHANVIEN,NGAYLAP) VALUES (?,?,?,?,?)";
				PreparedStatement pstmt = connection.getCnn().prepareStatement(sql);
				pstmt.setString(1,rc.getIdReceipt());
				pstmt.setInt(2,rc.getNumberOf());
				pstmt.setFloat(3,rc.getTotalValues());
				pstmt.setString(4,rc.getIdStaff());
				pstmt.setDate(5,rc.getDateCreated());
				pstmt.executeUpdate();
				pstmt.close();
				connection.closeConnection();
				
			}
			else
			{
				return false;
			}
		} 
		catch (Exception ex) 
		{
			JOptionPane.showOptionDialog(null, "Thêm hóa đơn thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
		try 
		{
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection()) 
			{
				for(Receipt_detail rdi : rcd) 
				{
					String sql1 ="SELECT SOLUONGTON FROM Item where MA = ?";
					PreparedStatement pstm1  = connection.getCnn().prepareStatement(sql1);
					pstm1.setString(1, rdi.getIdGoods());
					pstm1.execute();
					ResultSet rs = pstm1.executeQuery();
					rs.next();
					int soluongton = rs.getInt("SOLUONGTON");
					soluongton = soluongton - rdi.getAmount();
					pstm1.close();
					String sql = "insert into Receipt_detail (MAHOADON, MAMATHANG, SOLUONG, GIATIEN) values (?, ?, ?, ?) update Item set SOLUONGTON = ? where MA = ?";
					PreparedStatement pstm  = connection.getCnn().prepareStatement(sql);
					pstm.setString(1, rdi.getIdReceipt());
					pstm.setString(2, rdi.getIdGoods());
					pstm.setInt(3, rdi.getAmount());
					pstm.setFloat(4, rdi.getPrice());
					pstm.setInt(5, soluongton);
					pstm.setString(6, rdi.getIdGoods());
					pstm.executeUpdate();
					pstm.close();
				}
				connection.closeConnection();
				return true;
				
			}
			else 
			{
				return false;
			}
		} 
		catch (Exception ex) 
		{
			JOptionPane.showOptionDialog(null, "Thêm hóa đơn thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
		
	}
	public static boolean deleteReceipt(String idr, ArrayList<Receipt_detail> rcd) 
	{	
		try 
		{
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection()) 
			{
				for(Receipt_detail rdi : rcd) 
				{
					String sql1 ="SELECT SOLUONGTON FROM Item where MA = ?";
					PreparedStatement pstm1  = connection.getCnn().prepareStatement(sql1);
					pstm1.setString(1, rdi.getIdGoods());
					ResultSet rs = pstm1.executeQuery();
					rs.next();
					int soluongton = rs.getInt("SOLUONGTON");
					soluongton = soluongton + rdi.getAmount();
					pstm1.close();
					String sql = "delete from Receipt_detail where MAMATHANG = ? and MAHOADON = ? update Item set SOLUONGTON = ? where MA = ?";
					PreparedStatement pstm  = connection.getCnn().prepareStatement(sql);
					pstm.setString(1, rdi.getIdGoods());
					pstm.setString(2, rdi.getIdReceipt());
					pstm.setInt(3, soluongton);
					pstm.setString(4, rdi.getIdGoods());
					pstm.executeUpdate();
					pstm.close();
				}
				connection.closeConnection();
				
			}
			else 
			{
				return false;
			}
		} 
		catch (Exception ex) 
		{
			JOptionPane.showOptionDialog(null, "Xóa hóa đơn thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
		try 
		{
			ConnectionDao connection = new ConnectionDao();
			if(connection.openConnection()) 
			{
				
				String sql = "DELETE FROM Receipt  WHERE MA= ?";
				PreparedStatement pstmt = connection.getCnn().prepareStatement(sql);
				pstmt.setString(1, idr);
				pstmt.executeUpdate();
				pstmt.close();
				connection.closeConnection();
				return true;
			}
			else 
			{
				return false;
			}
		} 
		catch (Exception ex) 
		{
			JOptionPane.showOptionDialog(null, "Xóa hóa đơn thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI CẬP NHẬT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}		
	}
	public static void sortUpByIdReceipt(ArrayList<Receipt> rc) 
	{
		Comparator<Receipt> cpr = new Comparator<Receipt>() 
		{
			@Override
			public int compare(Receipt o1, Receipt o2) 
			{
				return o1.getIdReceipt().compareTo(o2.getIdReceipt());
			}
		};
		Collections.sort(rc, cpr);
	}
	public static void sortDownByIdReceipt(ArrayList<Receipt> rc) 
	{
		Comparator<Receipt> cpr = new Comparator<Receipt>() 
		{
			@Override
			public int compare(Receipt o1, Receipt o2) 
			{
				return o2.getIdReceipt().compareTo(o1.getIdReceipt());
			}
		};
		Collections.sort(rc, cpr);
	}
}
