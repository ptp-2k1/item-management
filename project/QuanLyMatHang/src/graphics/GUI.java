package graphics;

import entity.ItemStatistics;
import entity.Items;
import entity.PersonalInfo;
import entity.Receipt;
import entity.Receipt_Statistics;
import entity.Receipt_detail;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import dao.AccountDao;
import dao.ItemStatisticsDao;
import dao.ItemsDao;
import dao.PersonalInfoDao;
import dao.ReceiptDao;
import dao.Receipt_StatisticsDao;

public class GUI extends JFrame implements ActionListener, KeyListener
{
	private static final long serialVersionUID = 2528868813969089755L;
	private String sign = "đăâêôơưáắấéếíóốớúứýàằầèềìòồờùừỳảẳẩẻểỉỏổởủửỷãẵẫẽễĩõỗỡũữỹạặậẹệịọộợụự";
	private String staffId = "";
	private int selectedMenu = 0;
	private static int selectedMenuItem = 0;
	private int receiptManageHieght = 40;
	private int addSuppliesCount = 0;
	private int sort = 1;
	private static int page = 1;
	private static int clickPosition = -1;
	private static boolean clickData = false;
	private String[] suppliesNames = new String[21];
	private SubjectIntro subjectIntro = new SubjectIntro(720, 70, 470, 120, 18, 760, 120, 40, "Đồ án môn học: LẬP TRÌNH HƯỚNG ĐỐI TƯỢNG", "Giảng viên hướng dẫn: Nguyễn Trung Hiếu", new Color(0x178ee8), new Color(0xf5cc38), new ImageIcon("./icon/background.png").getImage());
	private SubjectIntro studentIntro = new SubjectIntro(0, 0, 0, 0, 15, 20, 25, 20, "Họ và tên:  Phùng Tín Phong                    -                     Nguyễn Thị Hiền                    -                    Nguyễn Trọng Nhân", "MSSV:       N19DCCN139                         -                     N20DCCN099                         -                    N20DCCN122", null, new Color(0xe1edf5), new ImageIcon("./icon/background.png").getImage());
	private SubjectIntro header = new SubjectIntro(0, 0, 0, 0, 0, 0, 0, 0, "", "", null, null, new ImageIcon("./icon/header.png").getImage());
	private JFrame sendEmailForm = new JFrame();
	private JFrame exportItemStatisticsForm = new JFrame();
	private JFrame exportReceiptStatisticsForm = new JFrame();
	private JPanel login = new JPanel();
	private JPanel createAccount = new JPanel();
	private JPanel fillAccount = new JPanel();
	private JPanel sectionHeader = new JPanel();
	private JPanel sectionFunction = new JPanel();
	private JPanel sectionShowInfo = new JPanel();
	private JPanel receiptTable = new JPanel();
	private JPanel receiptInfo = new JPanel();
	private JPanel receiptValue = new JPanel();
	private JTable reportData;
	private JLabel homePage = new JLabel();
	private JLabel studentInfo = new JLabel();
	private JLabel lineOne = new JLabel();
	private JLabel lineTwo = new JLabel();
	private JLabel lineThree = new JLabel();
	private JLabel lineFour = new JLabel();
	private JLabel showSurname = new JLabel();
	private JLabel showName = new JLabel();
	private JLabel showSex = new JLabel();
	private JLabel showInfo = new JLabel();
	private JLabel showInfoLabel1 = new JLabel();
	private JLabel showInfoLabel2 = new JLabel();
	private JLabel showInfoLabel3 = new JLabel();
	private JLabel showInfoLabel4 = new JLabel();
	private JLabel showInfoLabel5 = new JLabel();
	private JLabel showInfoLabel6 = new JLabel();
	private JLabel showInfoLabel7 = new JLabel();
	private JLabel showInfoLabel8 = new JLabel();
	private JLabel addSuppliesInfo = new JLabel();
	private JLabel dayInfo = new JLabel();
	private JLabel receiptIdInfo = new JLabel();
	private JLabel staffInfo = new JLabel();
	private JLabel totalAmountInfo = new JLabel();
	private JLabel totalPaymentInfo = new JLabel();
	private JLabel totalDiscountInfo = new JLabel();
	private JLabel finalPaymentInfo = new JLabel();
	private JLabel moneyReturnedInfo = new JLabel();
	private JLabel[] showData1 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private JLabel[] showData2 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private JLabel[] showData3 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private JLabel[] showData4 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private JLabel[] showData5 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private JLabel[] showData6 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private JLabel[] showData7 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private JLabel[] showData8 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private JLabel[] showData9 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private JLabel[] showData10 = new JLabel[] {new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel(), new JLabel()};
	private ArrayList<String> receiptStaffName = new ArrayList<String>();
	private ArrayList<JLabel[]> table = new ArrayList<JLabel[]>();
	private static ArrayList<Items> items = new ArrayList<Items>();
	private ArrayList<ItemStatistics> itemStatistics = new ArrayList<ItemStatistics>();
	private static ArrayList<Receipt> receipts = new ArrayList<Receipt>();
	private ArrayList<Receipt_Statistics> receiptsStatistics = new ArrayList<Receipt_Statistics>();
	private ArrayList<JComboBox<String>> itemNamesChoices = new ArrayList<JComboBox<String>>();
	private ArrayList<JTextField> quantityChoices = new ArrayList<JTextField>();
	private ArrayList<JTextField> discountChoices = new ArrayList<JTextField>();
	private ArrayList<JLabel> showTotalPayment = new ArrayList<JLabel>();
	private JTextField username = new JTextField();
	private JTextField createUsername = new JTextField();
	private JTextField createSurname = new JTextField();
	private JTextField createName = new JTextField();
	private JTextField createAddress = new JTextField();
	private JTextField createPhoneNumber = new JTextField();
	private static JTextField searchInfo = new JTextField();
	private JTextField showInfoTextField1 = new JTextField();
	private JTextField showInfoTextField2 = new JTextField();
	private JTextField showInfoTextField3 = new JTextField();
	private JTextField showInfoTextField4 = new JTextField();
	private JTextField moneyGivenInfo = new JTextField();
	private JTextField toEmailInfo = new JTextField();
	private JTextField fromEmailInfo = new JTextField();
	private JTextField subjectInfo = new JTextField();
	private JTextField headerInfo = new JTextField();
	private JTextField staffNameInfo = new JTextField();
	private JTextField dayExportInfo = new JTextField();
	private JPasswordField password = new JPasswordField();
	private JPasswordField createPassword = new JPasswordField();
	private static JPasswordField mailPassword = new JPasswordField();
	private ArrayList<JPasswordField> changePasswordTemp = new ArrayList<JPasswordField>();
	private JButton loginBtn = new JButton();
	private JButton createAccountBtn = new JButton();
	private JButton createPersonalProfileBtn = new JButton();
	private JButton submit = new JButton();
	private JButton create = new JButton();
	private JButton createConfirm = new JButton();
	private JButton add = new JButton();
	private JButton edit = new JButton();
	private JButton delete = new JButton();
	private JButton clear = new JButton();
	private JButton pageLeft = new JButton();
	private JButton pageRight = new JButton();
	private JButton addSupplies = new JButton();
	private JButton removeSupplies = new JButton();
	private JButton search = new JButton();
	private JButton changePassword = new JButton();
	private JButton resetPassword = new JButton();
	private JButton goBack = new JButton();
	private JButton confirm = new JButton();
	private JButton receiptRefresh = new JButton();
	private JButton receiptComplete = new JButton();
	private JButton sendEmail = new JButton();
	private JButton clearEmail = new JButton();
	private JButton closeEmail = new JButton();
	private JButton exportFile = new JButton();
	private JRadioButton asc = new JRadioButton(); 
	private JRadioButton desc = new JRadioButton();
	private ButtonGroup choices = new ButtonGroup();
	private JComboBox<String> createSex = new JComboBox<String>(new String[] {"Nam", "Nữ"});;
	private JComboBox<String> createBirthYear = new JComboBox<String>();
	private JComboBox<String> showInfoComboBox1 = new JComboBox<String>(new String[] {"Nam", "Nữ"});;
	private JComboBox<String> showInfoComboBox2 = new JComboBox<String>();
	private JMenuItem suppliesManage = new JMenuItem();
	private JMenuItem suppliesStatistics = new JMenuItem();
	private JMenuItem printSuppliesStatistics = new JMenuItem();
	private JMenuItem receiptManage = new JMenuItem();
	private JMenuItem receiptStatistics = new JMenuItem();
	private JMenuItem printReceiptStatistics = new JMenuItem();
	private JMenuItem personalInfo = new JMenuItem();
	private JMenuItem logout = new JMenuItem();
	
	public class SubjectIntro extends JPanel
	{
		private static final long serialVersionUID = 1275684384854353519L;
		private int shapeX;
		private int shapeY;
		private int shapeWidth;
		private int shapeHeight;
		private int fontSize;
		private int stringX;
		private int stringY;
		private int stringSpace;
		private String firstString;
		private String secondString;
		private Color shapeColor;
		private Color stringColor;
		private Image backgroundImage;
		
		public SubjectIntro(int shapeX, int shapeY, int shapeWidth, int shapeHeight, int fontSize, int stringX, int stringY, int stringSpace, String firstString, String secondString, Color shapeColor, Color stringColor, Image backgroundImage)
		{
			this.shapeX = shapeX;
			this.shapeY = shapeY;
			this.shapeWidth = shapeWidth;
			this.shapeHeight = shapeHeight;
			this.fontSize = fontSize;
			this.stringX = stringX;
			this.stringY = stringY;
			this.stringSpace = stringSpace;
			this.firstString = firstString;
			this.secondString = secondString;
			this.stringColor = stringColor;
			this.backgroundImage = backgroundImage;
			this.shapeColor = shapeColor;
		}
		public void paint(Graphics g)
		{
			Graphics2D g2d = (Graphics2D) g;
			super.paint(g);
			g2d.drawImage(this.backgroundImage, 0, 0, null);
			g2d.setPaint(this.shapeColor);
			g2d.fillOval(this.shapeX, this.shapeY, this.shapeWidth, this.shapeHeight);
			g2d.drawOval(this.shapeX, this.shapeY, this.shapeWidth, this.shapeHeight);
			g2d.setPaint(this.stringColor);
			g2d.setFont(new Font("Consolas", Font.BOLD, this.fontSize));
			g2d.drawString(this.firstString, this.stringX, this.stringY);
			g2d.setPaint(this.stringColor);
			g2d.setFont(new Font("Consolas", Font.BOLD, this.fontSize));
			g2d.drawString(this.secondString, this.stringX, this.stringY+this.stringSpace);
		}
	}
	private class CustomMouseListener implements MouseListener
	{
		private ArrayList<JFrame> showReceiptDetailList = new ArrayList<JFrame>();
		@Override
		public void mouseClicked(java.awt.event.MouseEvent e) {}
		@Override
		public void mousePressed(java.awt.event.MouseEvent e) 
		{
			for(int i=1; i<10; i++)
			{
				for(int j=0; j<6; j++)
				{
					if(e.getSource() == table.get(i)[j])
					{
						GUI.clickData = true;
						GUI.clickPosition = i-1;
						for(int k=0; k<6; k++)
						{
							table.get(i)[k].setBackground(Color.green);
						}
						if(GUI.selectedMenuItem == 2 && (((GUI.page*9) - 9) + (GUI.clickPosition) < GUI.receipts.size()))
						{
							JFrame showReceiptDetail = new JFrame();
							ArrayList<Receipt_detail> rcdtList = new ArrayList<Receipt_detail>();
							String[] headerNames = new String[] {"Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Tổng tiền bán được"};
							int[] cellCoordinate = new int[] {1, 151, 330, 478, 650};
							int height = 30;
							ReceiptDao.findByIdReceipt_detail(GUI.receipts.get(((GUI.page*9) - 9) + GUI.clickPosition).getIdReceipt(), rcdtList);
							showReceiptDetail.setTitle("CHI TIẾT HÓA ĐƠN");
							showReceiptDetail.setIconImage(new ImageIcon("./icon/receipt.png").getImage());
							showReceiptDetail.setResizable(false);
							showReceiptDetail.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
							showReceiptDetail.setLayout(null);
							showReceiptDetail.getContentPane().setBackground(Color.white);
							showReceiptDetail.setBounds(600, 10, 665, ((rcdtList.size()+1)*30)+38);
							this.showReceiptDetailList.add(showReceiptDetail);
							for(int l=0; l<4; l++)
							{
								JLabel cell = new JLabel();
								cell.setText(headerNames[l]);
								cell.setFont(new Font("Consolas", Font.BOLD, 14));
								cell.setBackground(Color.lightGray);
								cell.setBorder(BorderFactory.createLineBorder(Color.black, 1));
								cell.setHorizontalAlignment(JLabel.CENTER);
								cell.setVerticalAlignment(JLabel.CENTER);
								cell.setForeground(Color.black);
								cell.setOpaque(true);
								cell.setBounds(cellCoordinate[l], 0, cellCoordinate[l+1] - cellCoordinate[l], 30);
								showReceiptDetail.add(cell);
							}
							for(Receipt_detail rcdt : rcdtList)
							{
								for(int m=0; m<4; m++)
								{
									Locale locale = new Locale("vi", "VN");
									NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
									JLabel cell = new JLabel();
									if(m == 0)
									{
										cell.setText(rcdt.getIdGoods());
									}
									else if(m == 1)
									{
										if(GUI.findItemName(rcdt.getIdGoods()) != null)
										{
											cell.setText(GUI.findItemName(rcdt.getIdGoods()));
										}
										else
										{
											cell.setText("");
										}
									}
									else if(m == 2)
									{
										cell.setText(String.valueOf(rcdt.getAmount()));
									}
									else if(m == 3)
									{
										cell.setText(String.valueOf(numberFormat.format(rcdt.getPrice())));
									}
									cell.setFont(new Font("Times New Roman", Font.PLAIN, 14));
									cell.setBackground(Color.white);
									cell.setBorder(BorderFactory.createLineBorder(Color.black, 1));
									cell.setHorizontalAlignment(JLabel.CENTER);
									cell.setVerticalAlignment(JLabel.CENTER);
									cell.setForeground(Color.black);
									cell.setOpaque(true);
									cell.setBounds(cellCoordinate[m], height, cellCoordinate[m+1] - cellCoordinate[m], 30);
									showReceiptDetail.add(cell);
								}
								height = height + 30;
							}
							showReceiptDetail.setVisible(true);
						}
						break;
					}
					table.get(i)[j].setBackground(Color.white);
				}
			}
			for(int i=0; i<6; i++)
			{
				for(int j=0; j<6; j++)
				{
					if(e.getSource() == table.get(0)[j])
					{
						GUI.clickData = false;
						return;
					}
				}
			}
		}
		@Override
		public void mouseReleased(java.awt.event.MouseEvent e) {}
		@Override
		public void mouseEntered(java.awt.event.MouseEvent e) {}
		@Override
		public void mouseExited(java.awt.event.MouseEvent e) 
		{
			if(GUI.selectedMenuItem == 2)
			{
				for(JFrame showReceiptDetail : this.showReceiptDetailList)
				{
					showReceiptDetail.dispose();
				}
				this.showReceiptDetailList.clear();
			}
		}
	}
	public GUI()
	{
		this.setTitle("QUẢN LÝ MẶT HÀNG");
		this.setIconImage(new ImageIcon("./icon/icon.png").getImage());
		this.setSize(1285, 685);
		this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setLayout(null);
		this.getContentPane().setBackground(new Color(0x380580));
		this.setVisible(true);
		this.setUp();
		this.showIntro();
		this.showLogin();
		this.showCreateAccount();
		this.showFillAccount();
		this.showMainScreen();
		this.addShowInfo();
		this.login.setVisible(false);
		this.createAccount.setVisible(false);
		this.fillAccount.setVisible(false);
		this.sectionHeader.setVisible(false);
		this.sectionFunction.setVisible(false);
		this.sectionShowInfo.setVisible(false);
	}
	public void setUp()
	{
		this.table.add(this.showData1);
		this.table.add(this.showData2);
		this.table.add(this.showData3);
		this.table.add(this.showData4);
		this.table.add(this.showData5);
		this.table.add(this.showData6);
		this.table.add(this.showData7);
		this.table.add(this.showData8);
		this.table.add(this.showData9);
		this.table.add(this.showData10);
		for(int i=0; i<10; i++)
		{
			for(int j=0; j<6; j++)
			{
				if(i == 0)
				{
					table.get(i)[j].setFont(new Font("Consolas", Font.BOLD, 14));
					table.get(i)[j].setBackground(new Color(0xf0cdad));
				}
				else
				{
					table.get(i)[j].setFont(new Font("Times New Roman", Font.PLAIN, 14));
					table.get(i)[j].setBackground(Color.white);
				}
				table.get(i)[j].setBorder(BorderFactory.createLineBorder(new Color(0x211b7a), 1));
				table.get(i)[j].setHorizontalAlignment(JLabel.CENTER);
				table.get(i)[j].setVerticalAlignment(JLabel.CENTER);
				table.get(i)[j].setForeground(Color.black);
				table.get(i)[j].setOpaque(true);
				table.get(i)[j].addMouseListener(new CustomMouseListener());
			}
		}
	}
	public void addYear(JComboBox<String> cbb)
	{
		for(int i=1950; i <= Calendar.getInstance().get(Calendar.YEAR); i++)
		{
			cbb.addItem(String.valueOf(i));
		}
	}
	public void addItems(JComboBox<String> cbb)
	{
		for(Items item : GUI.items)
		{
			cbb.addItem(item.getItemsName());
		}
	}
	public boolean checkItemsName(String id, String name)
	{
		for(Items item : GUI.items)
		{
			if(!id.trim().equalsIgnoreCase(item.getItemsCode().trim()) && name.trim().equalsIgnoreCase(item.getItemsName().trim()))
			{
				return false;
			}
		}
		return true;
	}
	public boolean checkItemsAmount(String name, int amount)
	{
		for(Items item : GUI.items)
		{
			if(name.trim().equalsIgnoreCase(item.getItemsName().trim()) && amount > item.getAmount())
			{
				return false;
			}
		}
		return true;
	}
	public static String findItemName(String id)
	{
		for(Items i : GUI.items)
		{
			if(i.getItemsCode().equalsIgnoreCase(id))
			{
				return i.getItemsName();
			}
		}
		return null;
	}
	public void showIntro()
	{
		this.subjectIntro.setLayout(null);
		this.subjectIntro.setBounds(0, 0, 1285, 200);
		this.studentIntro.setLayout(null);
		this.studentIntro.setBounds(0, 590, 1285, 100);
		this.header.setLayout(null);
		this.header.setBounds(380, 195, 870, 130);
		this.homePage.setText("TRANG CHỦ");
		this.homePage.setIcon(new ImageIcon("./icon/homepage.png"));
		this.homePage.setIconTextGap(10);
		this.homePage.setFont(new Font("Consolas", Font.BOLD, 20));
		this.homePage.setVerticalAlignment(JLabel.CENTER);
		this.homePage.setVerticalTextPosition(JLabel.BOTTOM);
		this.homePage.setForeground(new Color(0xc1f296));
		this.homePage.setBounds(10, 210, 200, 60);
		this.loginBtn.setText("Đăng nhập");
		this.loginBtn.setFont(new Font("Consolas", Font.PLAIN, 15));
		this.loginBtn.setForeground(Color.white);
		this.loginBtn.setBackground(new Color(0x380580));
		this.loginBtn.setBorder(BorderFactory.createLineBorder(new Color(0x380580)));
		this.loginBtn.setFocusable(false);
		this.loginBtn.addActionListener(this);
		this.loginBtn.setBounds(47, 305, 100, 35);
		this.createAccountBtn.setText("Tạo tài khoản");
		this.createAccountBtn.setFont(new Font("Consolas", Font.PLAIN, 15));
		this.createAccountBtn.setForeground(Color.white);
		this.createAccountBtn.setBackground(new Color(0x380580));
		this.createAccountBtn.setBorder(BorderFactory.createLineBorder(new Color(0x380580)));
		this.createAccountBtn.setFocusable(false);
		this.createAccountBtn.addActionListener(this);
		this.createAccountBtn.setBounds(39, 375, 150, 35);
		this.createPersonalProfileBtn.setText("Tạo hồ sơ cá nhân");
		this.createPersonalProfileBtn.setFont(new Font("Consolas", Font.PLAIN, 15));
		this.createPersonalProfileBtn.setForeground(Color.white);
		this.createPersonalProfileBtn.setBackground(new Color(0x380580));
		this.createPersonalProfileBtn.setBorder(BorderFactory.createLineBorder(new Color(0x380580)));
		this.createPersonalProfileBtn.setFocusable(false);
		this.createPersonalProfileBtn.addActionListener(this);
		this.createPersonalProfileBtn.setBounds(56, 449, 150, 35);
		this.lineOne.setBorder(BorderFactory.createLineBorder(Color.white, 1));
		this.lineOne.setBounds(55, 340, 250, 1);
		this.lineTwo.setBorder(BorderFactory.createLineBorder(Color.white, 1));
		this.lineTwo.setBounds(55, 412, 250, 1);
		this.lineThree.setBorder(BorderFactory.createLineBorder(Color.white, 1));
		this.lineThree.setBounds(55, 484, 250, 1);
		this.lineFour.setBorder(BorderFactory.createLineBorder(new Color(0xf5dfc9), 1));
		this.lineFour.setBounds(12, 575, 1238, 2);
		this.studentInfo.setText("Thông tin sinh viên thực hiện");
		this.studentInfo.setIcon(new ImageIcon("./icon/student.png"));
		this.studentInfo.setIconTextGap(10);
		this.studentInfo.setFont(new Font("Consolas", Font.BOLD, 15));
		this.studentInfo.setVerticalAlignment(JLabel.CENTER);
		this.studentInfo.setVerticalTextPosition(JLabel.BOTTOM);
		this.studentInfo.setForeground(new Color(0xf5dfc9));
		this.studentInfo.setBounds(10, 535, 350, 35);
		this.add(this.subjectIntro);
		this.add(this.studentIntro);
		this.add(this.header);
		this.add(this.homePage);
		this.add(this.lineOne);
		this.add(this.loginBtn);
		this.add(this.createAccountBtn);
		this.add(this.createPersonalProfileBtn);
		this.add(this.lineTwo);
		this.add(this.lineThree);
		this.add(this.lineFour);
		this.add(this.studentInfo);
	}
	public void showLogin()
	{
		JLabel title = new JLabel();
		JLabel username = new JLabel();
		JLabel password = new JLabel();
		this.login.setLayout(null);
		this.login.setBorder(BorderFactory.createDashedBorder(Color.white));
		this.login.setBounds(380, 330, 500, 220);
		title.setText("ĐĂNG NHẬP");
		title.setIcon(new ImageIcon("./icon/login.png"));
		title.setIconTextGap(10);
		title.setFont(new Font("Consolas", Font.BOLD, 27));
		title.setHorizontalAlignment(JLabel.CENTER);
		title.setVerticalAlignment(JLabel.CENTER);
		title.setForeground(Color.black);
		title.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED, Color.orange, Color.white));
		title.setBounds(140, 10, 220, 60);
		username.setText("Tên tài khoản:");
		username.setFont(new Font("Consolas", Font.BOLD, 15));
		username.setHorizontalAlignment(JLabel.LEFT);
		username.setVerticalAlignment(JLabel.CENTER);
		username.setForeground(Color.black);
		username.setBackground(Color.orange);
		username.setOpaque(true);
		username.setBounds(10, 80, 130, 30);
		password.setText("Mật khẩu:");
		password.setFont(new Font("Consolas", Font.BOLD, 15));
		password.setHorizontalAlignment(JLabel.LEFT);
		password.setVerticalAlignment(JLabel.CENTER);
		password.setForeground(Color.black);
		password.setBackground(Color.orange);
		password.setOpaque(true);
		password.setBounds(10, 130, 130, 30);
		this.username.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.username.addKeyListener(this);
		this.username.setBounds(140, 80, 350, 30);
		this.password.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.password.addKeyListener(this);
		this.password.setBounds(140, 130, 350, 30);
		this.submit.setText("XÁC NHẬN");
		this.submit.setFont(new Font("Consolas", Font.BOLD, 15));
		this.submit.setForeground(Color.black);
		this.submit.setBackground(new Color(0x79ed79));
		this.submit.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.submit.setFocusable(false);
		this.submit.addActionListener(this);
		this.submit.setBounds(200, 170, 100, 40);
		this.login.add(title);
		this.login.add(username);
		this.login.add(password);
		this.login.add(this.username);
		this.login.add(this.password);
		this.login.add(this.submit);
		this.add(this.login);
	}
	public void showCreateAccount()
	{
		JLabel title = new JLabel();
		JLabel createUsername = new JLabel();
		JLabel createPassword = new JLabel();
		this.createAccount.setLayout(null);
		this.createAccount.setBackground(Color.blue);
		this.createAccount.setBorder(BorderFactory.createDashedBorder(Color.white));
		this.createAccount.setBounds(380, 330, 500, 220);
		title.setText("TẠO TÀI KHOẢN");
		title.setIcon(new ImageIcon("./icon/account.png"));
		title.setIconTextGap(10);
		title.setFont(new Font("Consolas", Font.BOLD, 27));
		title.setHorizontalAlignment(JLabel.CENTER);
		title.setVerticalAlignment(JLabel.CENTER);
		title.setForeground(Color.white);
		title.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED, Color.orange, Color.white));
		title.setBounds(110, 10, 285, 60);
		createUsername.setText("Tên tài khoản:");
		createUsername.setFont(new Font("Consolas", Font.BOLD, 15));
		createUsername.setHorizontalAlignment(JLabel.LEFT);
		createUsername.setVerticalAlignment(JLabel.CENTER);
		createUsername.setForeground(Color.black);
		createUsername.setBackground(Color.yellow);
		createUsername.setOpaque(true);
		createUsername.setBounds(10, 80, 130, 30);
		createPassword.setText("Mật khẩu:");
		createPassword.setFont(new Font("Consolas", Font.BOLD, 15));
		createPassword.setHorizontalAlignment(JLabel.LEFT);
		createPassword.setVerticalAlignment(JLabel.CENTER);
		createPassword.setForeground(Color.black);
		createPassword.setBackground(Color.yellow);
		createPassword.setOpaque(true);
		createPassword.setBounds(10, 130, 130, 30);
		this.createUsername.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.createUsername.addKeyListener(this);
		this.createUsername.setBounds(140, 80, 350, 30);
		this.createPassword.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.createPassword.addKeyListener(this);
		this.createPassword.setBounds(140, 130, 350, 30);
		this.create.setText("TẠO");
		this.create.setFont(new Font("Consolas", Font.BOLD, 15));
		this.create.setForeground(Color.black);
		this.create.setBackground(new Color(0x79ed79));
		this.create.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.create.setFocusable(false);
		this.create.addActionListener(this);
		this.create.setBounds(200, 170, 100, 40);
		this.createAccount.add(title);
		this.createAccount.add(createUsername);
		this.createAccount.add(createPassword);
		this.createAccount.add(this.createUsername);
		this.createAccount.add(this.createPassword);
		this.createAccount.add(this.create);
		this.add(this.createAccount);
	}
	public void showFillAccount()
	{
		JLabel title = new JLabel();
		JLabel surname = new JLabel();
		JLabel name = new JLabel();
		JLabel sex = new JLabel();
		JLabel birthYear = new JLabel();
		JLabel address = new JLabel();
		JLabel phoneNumber = new JLabel();
		this.fillAccount.setLayout(null);
		this.fillAccount.setBackground(new Color(0x4290f5));
		this.fillAccount.setBorder(BorderFactory.createDashedBorder(Color.white));
		this.fillAccount.setBounds(380, 330, 870, 220);
		title.setText("THÔNG TIN TÀI KHOẢN");
		title.setIcon(new ImageIcon("./icon/create.png"));
		title.setIconTextGap(10);
		title.setFont(new Font("Consolas", Font.BOLD, 27));
		title.setHorizontalAlignment(JLabel.CENTER);
		title.setVerticalAlignment(JLabel.CENTER);
		title.setVerticalTextPosition(JLabel.BOTTOM);
		title.setForeground(Color.black);
		title.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED, Color.orange, Color.white));
		title.setBounds(245, 10, 385, 60);
		surname.setText("Họ:");
		surname.setFont(new Font("Consolas", Font.BOLD, 15));
		surname.setHorizontalAlignment(JLabel.LEFT);
		surname.setVerticalAlignment(JLabel.CENTER);
		surname.setForeground(Color.black);
		surname.setBackground(Color.orange);
		surname.setOpaque(true);
		surname.setBounds(10, 80, 30, 30);
		name.setText("Tên:");
		name.setFont(new Font("Consolas", Font.BOLD, 15));
		name.setHorizontalAlignment(JLabel.LEFT);
		name.setVerticalAlignment(JLabel.CENTER);
		name.setForeground(Color.black);
		name.setBackground(Color.orange);
		name.setOpaque(true);
		name.setBounds(340, 80, 40, 30);
		sex.setText("Giới tính:");
		sex.setFont(new Font("Consolas", Font.BOLD, 15));
		sex.setHorizontalAlignment(JLabel.LEFT);
		sex.setVerticalAlignment(JLabel.CENTER);
		sex.setForeground(Color.black);
		sex.setBackground(Color.orange);
		sex.setOpaque(true);
		sex.setBounds(550, 80, 90, 30);
		birthYear.setText("Năm sinh:");
		birthYear.setFont(new Font("Consolas", Font.BOLD, 15));
		birthYear.setHorizontalAlignment(JLabel.LEFT);
		birthYear.setVerticalAlignment(JLabel.CENTER);
		birthYear.setForeground(Color.black);
		birthYear.setBackground(Color.orange);
		birthYear.setOpaque(true);
		birthYear.setBounds(710, 80, 80, 30);
		address.setText("Địa chỉ:");
		address.setFont(new Font("Consolas", Font.BOLD, 15));
		address.setHorizontalAlignment(JLabel.LEFT);
		address.setVerticalAlignment(JLabel.CENTER);
		address.setForeground(Color.black);
		address.setBackground(Color.orange);
		address.setOpaque(true);
		address.setBounds(10, 130, 70, 30);
		phoneNumber.setText("Số điện thoại:");
		phoneNumber.setFont(new Font("Consolas", Font.BOLD, 15));
		phoneNumber.setHorizontalAlignment(JLabel.LEFT);
		phoneNumber.setVerticalAlignment(JLabel.CENTER);
		phoneNumber.setForeground(Color.black);
		phoneNumber.setBackground(Color.orange);
		phoneNumber.setOpaque(true);
		phoneNumber.setBounds(550, 130, 130, 30);
		this.createSurname.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.createSurname.addKeyListener(this);
		this.createSurname.setBounds(40, 80, 290, 30);
		this.createName.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.createName.addKeyListener(this);
		this.createName.setBounds(380, 80, 160, 30);
		this.createAddress.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.createAddress.addKeyListener(this);
		this.createAddress.setBounds(80, 130, 460, 30);
		this.createPhoneNumber.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.createPhoneNumber.addKeyListener(this);
		this.createPhoneNumber.setBounds(680, 130, 180, 30);
		this.createSex.setSelectedIndex(-1);
		this.createSex.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.createSex.setEditable(false);
		this.createSex.addActionListener(this);
		this.createSex.addKeyListener(this);
		this.createSex.setBounds(640, 80, 60, 30);
		this.addYear(this.createBirthYear);
		this.createBirthYear.setSelectedIndex(-1);
		this.createBirthYear.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.createBirthYear.setEditable(false);
		this.createBirthYear.addActionListener(this);
		this.createBirthYear.addKeyListener(this);
		this.createBirthYear.setBounds(790, 80, 70, 30);
		this.createConfirm.setText("XÁC NHẬN");
		this.createConfirm.setFont(new Font("Consolas", Font.BOLD, 15));
		this.createConfirm.setForeground(Color.black);
		this.createConfirm.setBackground(new Color(0x79ed79));
		this.createConfirm.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.createConfirm.setFocusable(false);
		this.createConfirm.addActionListener(this);
		this.createConfirm.setBounds(410, 170, 80, 40);
		this.fillAccount.add(title);
		this.fillAccount.add(surname);
		this.fillAccount.add(name);
		this.fillAccount.add(sex);
		this.fillAccount.add(birthYear);
		this.fillAccount.add(address);
		this.fillAccount.add(phoneNumber);
		this.fillAccount.add(this.createSurname);
		this.fillAccount.add(this.createName);
		this.fillAccount.add(this.createAddress);
		this.fillAccount.add(this.createPhoneNumber);
		this.fillAccount.add(this.createSex);
		this.fillAccount.add(this.createBirthYear);
		this.fillAccount.add(this.createConfirm);
		this.add(this.fillAccount);
	}
	public void showMainScreen()
	{
		JLabel personalInfo = new JLabel();
		JLabel searchIcon = new JLabel();
		JLabel searchInfo = new JLabel();
		JLabel function = new JLabel();
		JLabel print = new JLabel();
		JMenuBar menu = new JMenuBar();
		JMenu account = new JMenu();
		JMenu supplies = new JMenu();
		JMenu receipt = new JMenu();
		this.sectionHeader.setLayout(null);
		this.sectionHeader.setBackground(new Color(0x37acf0));
		this.sectionHeader.setBorder(BorderFactory.createLineBorder(Color.black, 1));
		this.sectionHeader.setBounds(1, 1, 1269, 151);
		this.sectionFunction.setLayout(null);
		this.sectionFunction.setBackground(new Color(0x211b7a));
		this.sectionFunction.setBorder(BorderFactory.createLineBorder(Color.black, 1));
		this.sectionFunction.setBounds(0, 151, 211, 539);
		this.sectionShowInfo.setLayout(null);
		this.sectionShowInfo.setBackground(new Color(0x5f85e3));
		this.sectionShowInfo.setBorder(BorderFactory.createLineBorder(Color.black, 1));
		this.sectionShowInfo.setBounds(210, 151, 1068, 534);
		menu.setBounds(1, 1, 1267, 30);
		supplies.setText("Mặt hàng");
		receipt.setText("Hóa đơn");
		account.setText("Tài khoản");
		this.suppliesManage.setText("Quản lý mặt hàng");
		this.suppliesManage.setIcon(new ImageIcon("./icon/suppliesmanage.png"));
		this.suppliesManage.addActionListener(this);
		this.suppliesStatistics.setText("Thống kê mặt hàng");
		this.suppliesStatistics.setIcon(new ImageIcon("./icon/suppliesstatistics.png"));
		this.suppliesStatistics.addActionListener(this);
		this.printSuppliesStatistics.setText("In báo cáo");
		this.printSuppliesStatistics.setIcon(new ImageIcon("./icon/print.png"));
		this.printSuppliesStatistics.addActionListener(this);
		this.receiptManage.setText("Quản lý hóa đơn");
		this.receiptManage.setIcon(new ImageIcon("./icon/receiptmanage.png"));
		this.receiptManage.addActionListener(this);
		this.receiptStatistics.setText("Thống kê hóa đơn");
		this.receiptStatistics.setIcon(new ImageIcon("./icon/receiptstatistics.png"));
		this.receiptStatistics.addActionListener(this);
		this.printReceiptStatistics.setText("In báo cáo");
		this.printReceiptStatistics.setIcon(new ImageIcon("./icon/print.png"));
		this.printReceiptStatistics.addActionListener(this);
		this.personalInfo.setText("Thông tin cá nhân");
		this.personalInfo.setIcon(new ImageIcon("./icon/personal.png"));
		this.personalInfo.addActionListener(this);
		this.logout.setText("Đăng xuất");
		this.logout.setIcon(new ImageIcon("./icon/logout.png"));
		this.logout.addActionListener(this);
		personalInfo.setText("Thông tin nhân viên:");
		personalInfo.setIcon(new ImageIcon("./icon/staff.png"));
		personalInfo.setIconTextGap(5);
		personalInfo.setFont(new Font("Consolas", Font.BOLD, 15));
		personalInfo.setHorizontalAlignment(JLabel.CENTER);
		personalInfo.setVerticalAlignment(JLabel.CENTER);
		personalInfo.setForeground(Color.black);
		personalInfo.setBounds(16, 40, 200, 30);
		this.showSurname.setText("Họ:");
		this.showSurname.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showSurname.setHorizontalAlignment(JLabel.LEFT);
		this.showSurname.setVerticalAlignment(JLabel.CENTER);
		this.showSurname.setForeground(Color.black);
		this.showSurname.setBackground(new Color(0x9ad8fc));
		this.showSurname.setOpaque(true);
		this.showSurname.setBorder(BorderFactory.createLineBorder(Color.black));
		this.showSurname.setBounds(16, 80, 350, 25);
		this.showName.setText("Tên:");
		this.showName.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showName.setHorizontalAlignment(JLabel.LEFT);
		this.showName.setVerticalAlignment(JLabel.CENTER);
		this.showName.setForeground(Color.black);
		this.showName.setBackground(new Color(0x9ad8fc));
		this.showName.setOpaque(true);
		this.showName.setBorder(BorderFactory.createLineBorder(Color.black));
		this.showName.setBounds(516, 80, 350, 25);
		this.showSex.setText("Giới tính:");
		this.showSex.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showSex.setHorizontalAlignment(JLabel.LEFT);
		this.showSex.setVerticalAlignment(JLabel.CENTER);
		this.showSex.setForeground(Color.black);
		this.showSex.setBackground(new Color(0x9ad8fc));
		this.showSex.setOpaque(true);
		this.showSex.setBorder(BorderFactory.createLineBorder(Color.black));
		this.showSex.setBounds(1016, 80, 250, 25);
		searchInfo.setText("Tìm kiếm thông tin:");
		searchInfo.setFont(new Font("Consolas", Font.BOLD, 15));
		searchInfo.setHorizontalAlignment(JLabel.CENTER);
		searchInfo.setVerticalAlignment(JLabel.CENTER);
		searchInfo.setForeground(new Color(0xb4d4fa));
		searchInfo.setBackground(new Color(0x211b7a));
		searchInfo.setOpaque(true);
		searchInfo.setBounds(1, 110, 209, 40);
		searchIcon.setIcon(new ImageIcon("./icon/search.png"));
		searchIcon.setHorizontalAlignment(JLabel.CENTER);
		searchIcon.setVerticalAlignment(JLabel.CENTER);
		searchIcon.setBackground(new Color(0xa5f0e3));
		searchIcon.setOpaque(true);
		searchIcon.setBounds(211, 110, 80, 40);
		GUI.searchInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		GUI.searchInfo.addMouseListener(new MouseListener() 
			{

				@Override
				public void mouseClicked(MouseEvent e) {}
				@Override
				public void mousePressed(MouseEvent e) {}
				@Override
				public void mouseReleased(MouseEvent e) {}
				@Override
				public void mouseEntered(MouseEvent e) 
				{
					try 
					{
						Thread.sleep(200);
					} 
					catch (InterruptedException e1) 
					{
						return;
					}
					GUI.searchInfo.setText("");
				}
				@Override
				public void mouseExited(MouseEvent e) {}	
			}
		);
		GUI.searchInfo.addKeyListener(this);
		GUI.searchInfo.setBounds(289, 110, 900, 40);
		this.search.setIcon(new ImageIcon("./icon/go.png"));
		this.search.setFont(new Font("Consolas", Font.BOLD, 14));
		this.search.setBackground(new Color(0x211b7a));
		this.search.setBorder(BorderFactory.createLineBorder(Color.black, 1));
		this.search.setFocusable(false);
		this.search.addActionListener(this);
		this.search.setBounds(1189, 110,79, 40);
		function.setText("CHỨC NĂNG");
		function.setIcon(new ImageIcon("./icon/function.png"));
		function.setFont(new Font("Consolas", Font.BOLD, 20));
		function.setHorizontalAlignment(JLabel.CENTER);
		function.setVerticalAlignment(JLabel.CENTER);
		function.setForeground(Color.black);
		function.setBackground(new Color(0xb4d4fa));
		function.setOpaque(true);
		function.setBounds(2, 1, 208, 79);
		this.add.setText("THÊM");
		this.add.setIcon(new ImageIcon("./icon/add.png"));
		this.add.setFont(new Font("Consolas", Font.BOLD, 14));
		this.add.setForeground(Color.black);
		this.add.setBackground(Color.green);
		this.add.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.add.setFocusable(false);
		this.add.addActionListener(this);
		this.add.setBounds(45, 120, 120, 40);
		this.edit.setText("SỬA");
		this.edit.setIcon(new ImageIcon("./icon/edit.png"));
		this.edit.setFont(new Font("Consolas", Font.BOLD, 14));
		this.edit.setForeground(Color.black);
		this.edit.setBackground(Color.yellow);
		this.edit.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.edit.setFocusable(false);
		this.edit.addActionListener(this);
		this.edit.setBounds(45, 180, 120, 40);
		this.delete.setText("XOÁ");
		this.delete.setIcon(new ImageIcon("./icon/delete.png"));
		this.delete.setFont(new Font("Consolas", Font.BOLD, 14));
		this.delete.setForeground(Color.black);
		this.delete.setBackground(Color.red);
		this.delete.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.delete.setFocusable(false);
		this.delete.addActionListener(this);
		this.delete.setBounds(45, 240, 120, 40);
		this.clear.setText("LÀM MỚI");
		this.clear.setIcon(new ImageIcon("./icon/clear.png"));
		this.clear.setFont(new Font("Consolas", Font.BOLD, 14));
		this.clear.setForeground(Color.black);
		this.clear.setBackground(Color.magenta);
		this.clear.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.clear.setFocusable(false);
		this.clear.addActionListener(this);
		this.clear.setBounds(45, 300, 120, 40);
		print.setText("In theo:");
		print.setFont(new Font("Consolas", Font.BOLD, 15));
		print.setHorizontalAlignment(JLabel.LEFT);
		print.setVerticalAlignment(JLabel.CENTER);
		print.setForeground(new Color(0xb4d4fa));
		print.setBounds(10, 360, 100, 30);
		this.asc.setText("Tăng dần");
		this.asc.setFont(new Font("Consolas", Font.BOLD, 15));
		this.asc.setVerticalAlignment(JRadioButton.TOP);
		this.asc.setForeground(Color.white);
		this.asc.setBackground(new Color(0x211b7a));
		this.asc.setFocusable(false);
		this.asc.addActionListener(this);
		this.asc.setBounds(10, 395, 100, 50);
		this.desc.setText("Giảm dần");
		this.desc.setFont(new Font("Consolas", Font.BOLD, 15));
		this.desc.setVerticalAlignment(JRadioButton.TOP);
		this.desc.setForeground(Color.white);
		this.desc.setBackground(new Color(0x211b7a));
		this.desc.setFocusable(false);
		this.desc.addActionListener(this);
		this.desc.setBounds(110, 395, 95, 50);
		this.pageLeft.setIcon(new ImageIcon("./icon/left.png"));
		this.pageLeft.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.pageLeft.setFocusable(false);
		this.pageLeft.addActionListener(this);
		this.pageLeft.setBounds(15, 450, 80, 40);
		this.pageRight.setIcon(new ImageIcon("./icon/right.png"));
		this.pageRight.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.pageRight.setFocusable(false);
		this.pageRight.addActionListener(this);
		this.pageRight.setBounds(115, 450, 80, 40);
		this.showInfo.setIcon(new ImageIcon("./icon/showinfo.png"));
		this.showInfo.setIconTextGap(10);
		this.showInfo.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showInfo.setBorder(BorderFactory.createLineBorder(Color.black, 1));
		this.showInfo.setHorizontalAlignment(JLabel.CENTER);
		this.showInfo.setVerticalAlignment(JLabel.CENTER);
		this.showInfo.setForeground(Color.black);
		this.showInfo.setBackground(new Color(0x279fba));
		this.showInfo.setOpaque(true);
		this.showInfo.setVisible(false);
		this.showInfo.setBounds(0, 0, 1060, 80);
		supplies.add(this.suppliesManage);
		supplies.add(this.suppliesStatistics);
		supplies.add(this.printSuppliesStatistics);
		receipt.add(this.receiptManage);
		receipt.add(this.receiptStatistics);
		receipt.add(this.printReceiptStatistics);
		account.add(this.personalInfo);
		account.add(this.logout);
		menu.add(supplies);
		menu.add(receipt);
		menu.add(account);
		this.choices.add(this.asc);
		this.choices.add(this.desc);
		this.sectionHeader.add(menu);
		this.sectionHeader.add(personalInfo);
		this.sectionHeader.add(this.showSurname);
		this.sectionHeader.add(this.showName);
		this.sectionHeader.add(this.showSex);
		this.sectionHeader.add(searchInfo);
		this.sectionHeader.add(searchIcon);
		this.sectionHeader.add(GUI.searchInfo);
		this.sectionHeader.add(this.search);
		this.sectionFunction.add(function);
		this.sectionFunction.add(this.add);
		this.sectionFunction.add(this.edit);
		this.sectionFunction.add(this.delete);
		this.sectionFunction.add(print);
		this.sectionFunction.add(this.asc);
		this.sectionFunction.add(this.desc);
		this.sectionFunction.add(this.pageLeft);
		this.sectionFunction.add(this.pageRight);
		this.sectionFunction.add(this.clear);
		this.sectionShowInfo.add(this.showInfo);
		this.add(this.sectionHeader);
		this.add(this.sectionFunction);
		this.add(this.sectionShowInfo);
	}
	public void addShowInfo()
	{
		JLabel position = new JLabel();
		JLabel suppliesName = new JLabel();
		JLabel suppliesId = new JLabel();
		JLabel suppliesUnit = new JLabel();
		JLabel suppliesPrice = new JLabel();
		JLabel quantity = new JLabel();
		JLabel discount = new JLabel();
		JLabel totalValue = new JLabel();
		JLabel totalReceiptValueInfo = new JLabel();
		JLabel totalReceiptValue = new JLabel();
		JLabel receiptInfo = new JLabel();
		JLabel day = new JLabel();
		JLabel receiptId = new JLabel();
		JLabel staff = new JLabel();
		JLabel totalAmount = new JLabel();
		JLabel totalPayment = new JLabel();
		JLabel totalDiscount = new JLabel();
		JLabel finalPayment = new JLabel();
		JLabel moneyGiven = new JLabel();
		JLabel moneyReturned = new JLabel();
		position.setText("STT");
		position.setFont(new Font("Consolas", Font.BOLD, 14));
		position.setHorizontalAlignment(JLabel.CENTER);
		position.setVerticalAlignment(JLabel.CENTER);
		position.setForeground(Color.white);
		position.setBackground(new Color(0x4173c4));
		position.setOpaque(true);
		position.setBorder(BorderFactory.createLineBorder(Color.black));
		position.setBounds(0, 0, 50, 40);
		suppliesName.setText("Tên mặt hàng");
		suppliesName.setFont(new Font("Consolas", Font.BOLD, 14));
		suppliesName.setHorizontalAlignment(JLabel.CENTER);
		suppliesName.setVerticalAlignment(JLabel.CENTER);
		suppliesName.setForeground(Color.white);
		suppliesName.setBackground(new Color(0x4173c4));
		suppliesName.setOpaque(true);
		suppliesName.setBorder(BorderFactory.createLineBorder(Color.black));
		suppliesName.setBounds(50, 0, 120, 40);
		suppliesId.setText("Mã mặt hàng");
		suppliesId.setFont(new Font("Consolas", Font.BOLD, 14));
		suppliesId.setHorizontalAlignment(JLabel.CENTER);
		suppliesId.setVerticalAlignment(JLabel.CENTER);
		suppliesId.setForeground(Color.white);
		suppliesId.setBackground(new Color(0x4173c4));
		suppliesId.setOpaque(true);
		suppliesId.setBorder(BorderFactory.createLineBorder(Color.black));
		suppliesId.setBounds(170, 0, 120, 40);
		suppliesUnit.setText("Đơn vị");
		suppliesUnit.setFont(new Font("Consolas", Font.BOLD, 14));
		suppliesUnit.setHorizontalAlignment(JLabel.CENTER);
		suppliesUnit.setVerticalAlignment(JLabel.CENTER);
		suppliesUnit.setForeground(Color.white);
		suppliesUnit.setBackground(new Color(0x4173c4));
		suppliesUnit.setOpaque(true);
		suppliesUnit.setBorder(BorderFactory.createLineBorder(Color.black));
		suppliesUnit.setBounds(290, 0, 80, 40);
		suppliesPrice.setText("Đơn giá");
		suppliesPrice.setFont(new Font("Consolas", Font.BOLD, 14));
		suppliesPrice.setHorizontalAlignment(JLabel.CENTER);
		suppliesPrice.setVerticalAlignment(JLabel.CENTER);
		suppliesPrice.setForeground(Color.white);
		suppliesPrice.setBackground(new Color(0x4173c4));
		suppliesPrice.setOpaque(true);
		suppliesPrice.setBorder(BorderFactory.createLineBorder(Color.black));
		suppliesPrice.setBounds(370, 0, 90, 40);
		quantity.setText("Số lượng");
		quantity.setFont(new Font("Consolas", Font.BOLD, 14));
		quantity.setHorizontalAlignment(JLabel.CENTER);
		quantity.setVerticalAlignment(JLabel.CENTER);
		quantity.setForeground(Color.white);
		quantity.setBackground(new Color(0x4173c4));
		quantity.setOpaque(true);
		quantity.setBorder(BorderFactory.createLineBorder(Color.black));
		quantity.setBounds(460, 0, 80, 40);
		discount.setText("Giảm giá");
		discount.setFont(new Font("Consolas", Font.BOLD, 14));
		discount.setHorizontalAlignment(JLabel.CENTER);
		discount.setVerticalAlignment(JLabel.CENTER);
		discount.setForeground(Color.white);
		discount.setBackground(new Color(0x4173c4));
		discount.setOpaque(true);
		discount.setBorder(BorderFactory.createLineBorder(Color.black));
		discount.setBounds(540, 0, 80, 40);
		totalValue.setText("Thành tiền");
		totalValue.setFont(new Font("Consolas", Font.BOLD, 14));
		totalValue.setHorizontalAlignment(JLabel.CENTER);
		totalValue.setVerticalAlignment(JLabel.CENTER);
		totalValue.setForeground(Color.white);
		totalValue.setBackground(new Color(0x4173c4));
		totalValue.setOpaque(true);
		totalValue.setBorder(BorderFactory.createLineBorder(Color.black));
		totalValue.setBounds(620, 0,100, 40);
		totalReceiptValueInfo.setText("Tổng thanh toán >>");
		totalReceiptValueInfo.setFont(new Font("Times New Roman", Font.BOLD, 18));
		totalReceiptValueInfo.setHorizontalAlignment(JLabel.LEFT);
		totalReceiptValueInfo.setVerticalAlignment(JLabel.CENTER);
		totalReceiptValueInfo.setForeground(new Color(0x2d95d6));
		totalReceiptValueInfo.setBounds(10, 1, 200, 33);
		totalReceiptValue.setText("0 VND");
		totalReceiptValue.setFont(new Font("Times New Roman", Font.BOLD, 15));
		totalReceiptValue.setHorizontalAlignment(JLabel.RIGHT);
		totalReceiptValue.setVerticalAlignment(JLabel.CENTER);
		totalReceiptValue.setForeground(new Color(0x2d95d6));
		totalReceiptValue.setBounds(560, 1, 150, 33);
		receiptInfo.setText("<HTML><u>HÓA ĐƠN BÁN HÀNG</u></HTML>");
		receiptInfo.setFont(new Font("Consolas", Font.BOLD, 20));
		receiptInfo.setHorizontalAlignment(JLabel.CENTER);
		receiptInfo.setVerticalAlignment(JLabel.BOTTOM);
		receiptInfo.setForeground(new Color(0x990e45));
		receiptInfo.setBounds(70, 0, 200, 30);
		day.setText("Ngày:");
		day.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		day.setHorizontalAlignment(JLabel.LEFT);
		day.setVerticalAlignment(JLabel.CENTER);
		day.setForeground(Color.black);
		day.setBounds(10, 30, 50, 30);
		this.dayInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.dayInfo.setHorizontalAlignment(JLabel.RIGHT);
		this.dayInfo.setVerticalAlignment(JLabel.CENTER);
		this.dayInfo.setForeground(Color.black);
		this.dayInfo.setBounds(200, 30, 130, 30);
		receiptId.setText("Mã hóa đơn:");
		receiptId.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		receiptId.setHorizontalAlignment(JLabel.LEFT);
		receiptId.setVerticalAlignment(JLabel.CENTER);
		receiptId.setForeground(Color.black);
		receiptId.setBounds(10, 60, 320, 30);
		this.receiptIdInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.receiptIdInfo.setHorizontalAlignment(JLabel.RIGHT);
		this.receiptIdInfo.setVerticalAlignment(JLabel.CENTER);
		this.receiptIdInfo.setForeground(Color.black);
		this.receiptIdInfo.setBounds(110, 60, 220, 30);
		staff.setText("Nhân viên lập:");
		staff.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		staff.setHorizontalAlignment(JLabel.LEFT);
		staff.setVerticalAlignment(JLabel.CENTER);
		staff.setForeground(Color.black);
		staff.setBounds(10, 90, 320, 30);
		this.staffInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.staffInfo.setHorizontalAlignment(JLabel.RIGHT);
		this.staffInfo.setVerticalAlignment(JLabel.CENTER);
		this.staffInfo.setForeground(Color.black);
		this.staffInfo.setBounds(90, 90, 240, 30);
		totalAmount.setText("Tổng số lượng mặt hàng:");
		totalAmount.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		totalAmount.setHorizontalAlignment(JLabel.LEFT);
		totalAmount.setVerticalAlignment(JLabel.CENTER);
		totalAmount.setForeground(Color.black);
		totalAmount.setBounds(10, 120, 250, 30);
		this.totalAmountInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.totalAmountInfo.setHorizontalAlignment(JLabel.RIGHT);
		this.totalAmountInfo.setVerticalAlignment(JLabel.CENTER);
		this.totalAmountInfo.setForeground(Color.black);
		this.totalAmountInfo.setBounds(230, 120, 100, 30);
		totalPayment.setText("Tổng tiền phải trả:");
		totalPayment.setFont(new Font("Times New Roman", Font.BOLD, 15));
		totalPayment.setHorizontalAlignment(JLabel.LEFT);
		totalPayment.setVerticalAlignment(JLabel.CENTER);
		totalPayment.setForeground(Color.black);
		totalPayment.setBounds(10, 150, 200, 30);
		this.totalPaymentInfo.setFont(new Font("Times New Roman", Font.BOLD, 15));
		this.totalPaymentInfo.setHorizontalAlignment(JLabel.RIGHT);
		this.totalPaymentInfo.setVerticalAlignment(JLabel.CENTER);
		this.totalPaymentInfo.setForeground(Color.black);
		this.totalPaymentInfo.setBounds(210, 150, 120, 30);
		totalDiscount.setText("Tổng tiền được giảm:");
		totalDiscount.setFont(new Font("Times New Roman", Font.BOLD, 15));
		totalDiscount.setHorizontalAlignment(JLabel.LEFT);
		totalDiscount.setVerticalAlignment(JLabel.CENTER);
		totalDiscount.setForeground(Color.black);
		totalDiscount.setBounds(10, 180, 200, 30);
		this.totalDiscountInfo.setFont(new Font("Times New Roman", Font.BOLD, 15));
		this.totalDiscountInfo.setHorizontalAlignment(JLabel.RIGHT);
		this.totalDiscountInfo.setVerticalAlignment(JLabel.CENTER);
		this.totalDiscountInfo.setForeground(Color.black);
		this.totalDiscountInfo.setBounds(210, 180, 120, 30);
		finalPayment.setText("Còn lại:");
		finalPayment.setFont(new Font("Times New Roman", Font.BOLD, 15));
		finalPayment.setHorizontalAlignment(JLabel.LEFT);
		finalPayment.setVerticalAlignment(JLabel.CENTER);
		finalPayment.setForeground(Color.black);
		finalPayment.setBounds(10, 210, 100, 30);
		this.finalPaymentInfo.setFont(new Font("Times New Roman", Font.BOLD, 15));
		this.finalPaymentInfo.setHorizontalAlignment(JLabel.RIGHT);
		this.finalPaymentInfo.setVerticalAlignment(JLabel.CENTER);
		this.finalPaymentInfo.setForeground(Color.black);
		this.finalPaymentInfo.setBounds(210, 210, 120, 30);
		moneyGiven.setText("Tiền khách đưa:");
		moneyGiven.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		moneyGiven.setHorizontalAlignment(JLabel.LEFT);
		moneyGiven.setVerticalAlignment(JLabel.CENTER);
		moneyGiven.setForeground(Color.black);
		moneyGiven.setBounds(10, 240, 150, 30);
		this.moneyGivenInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.moneyGivenInfo.setBounds(210, 240, 125, 30);
		moneyReturned.setText("Tiền trả lại khách:");
		moneyReturned.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		moneyReturned.setHorizontalAlignment(JLabel.LEFT);
		moneyReturned.setVerticalAlignment(JLabel.CENTER);
		moneyReturned.setForeground(Color.black);
		moneyReturned.setBounds(10, 270, 150, 30);
		this.moneyReturnedInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.moneyReturnedInfo.setHorizontalAlignment(JLabel.RIGHT);
		this.moneyReturnedInfo.setVerticalAlignment(JLabel.CENTER);
		this.moneyReturnedInfo.setForeground(Color.black);
		this.moneyReturnedInfo.setBounds(140, 270, 190, 30);
		this.receiptRefresh.setText("Làm mới hóa đơn");
		this.receiptRefresh.setIcon(new ImageIcon("./icon/receiptrefresh.png"));
		this.receiptRefresh.setFont(new Font("Consolas", Font.BOLD, 14));
		this.receiptRefresh.setForeground(Color.black);
		this.receiptRefresh.setBackground(new Color(0xf7e5d5));
		this.receiptRefresh.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.receiptRefresh.setFocusable(false);
		this.receiptRefresh.addActionListener(this);
		this.receiptRefresh.setBounds(10, 300, 150, 25);
		this.receiptComplete.setText("Tính hóa đơn");
		this.receiptComplete.setIcon(new ImageIcon("./icon/receiptcomplete.png"));
		this.receiptComplete.setFont(new Font("Consolas", Font.BOLD, 14));
		this.receiptComplete.setForeground(Color.black);
		this.receiptComplete.setBackground(new Color(0xf7e5d5));
		this.receiptComplete.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.receiptComplete.setFocusable(false);
		this.receiptComplete.addActionListener(this);
		this.receiptComplete.setBounds(210, 300, 125, 25);
		this.receiptTable.setLayout(null);
		this.receiptTable.setBackground(Color.white);
		this.receiptTable.setBorder(BorderFactory.createLineBorder(Color.black, 1));
		this.receiptTable.setVisible(false);
		this.receiptTable.setBounds(0, 0, 720, 460);
		this.receiptValue.setLayout(null);
		this.receiptValue.setBackground(new Color(0xb3d2f2));
		this.receiptValue.setBorder(BorderFactory.createLineBorder(Color.gray, 1));
		this.receiptValue.setVisible(false);
		this.receiptValue.setBounds(1, 460, 718, 35);
		this.receiptInfo.setLayout(null);
		this.receiptInfo.setBackground(new Color(0xd2d5d6));
		this.receiptInfo.setBorder(BorderFactory.createLineBorder(Color.red, 3));
		this.receiptInfo.setVisible(false);
		this.receiptInfo.setBounds(720, 165, 340, 332);
		this.showInfoLabel1.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showInfoLabel1.setHorizontalAlignment(JLabel.LEFT);
		this.showInfoLabel1.setVerticalAlignment(JLabel.CENTER);
		this.showInfoLabel1.setForeground(Color.black);
		this.showInfoLabel1.setBackground(new Color(0x5f85e3));
		this.showInfoLabel1.setOpaque(true);
		this.showInfoLabel1.setVisible(false);
		this.showInfoLabel1.setBounds(20, 120, 200, 30);
		this.showInfoLabel2.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showInfoLabel2.setHorizontalAlignment(JLabel.LEFT);
		this.showInfoLabel2.setVerticalAlignment(JLabel.CENTER);
		this.showInfoLabel2.setForeground(Color.black);
		this.showInfoLabel2.setBackground(new Color(0x5f85e3));
		this.showInfoLabel2.setOpaque(true);
		this.showInfoLabel2.setVisible(false);
		this.showInfoLabel2.setBounds(20, 170, 200, 30);
		this.showInfoLabel3.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showInfoLabel3.setHorizontalAlignment(JLabel.LEFT);
		this.showInfoLabel3.setVerticalAlignment(JLabel.CENTER);
		this.showInfoLabel3.setForeground(Color.black);
		this.showInfoLabel3.setBackground(new Color(0x5f85e3));
		this.showInfoLabel3.setOpaque(true);
		this.showInfoLabel3.setVisible(false);
		this.showInfoLabel3.setBounds(20, 220, 200, 30);
		this.showInfoLabel4.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showInfoLabel4.setHorizontalAlignment(JLabel.LEFT);
		this.showInfoLabel4.setVerticalAlignment(JLabel.CENTER);
		this.showInfoLabel4.setForeground(Color.black);
		this.showInfoLabel4.setBackground(new Color(0x5f85e3));
		this.showInfoLabel4.setOpaque(true);
		this.showInfoLabel4.setVisible(false);
		this.showInfoLabel4.setBounds(20, 270, 200, 30);
		this.showInfoLabel5.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showInfoLabel5.setHorizontalAlignment(JLabel.LEFT);
		this.showInfoLabel5.setVerticalAlignment(JLabel.CENTER);
		this.showInfoLabel5.setForeground(Color.black);
		this.showInfoLabel5.setBackground(new Color(0x5f85e3));
		this.showInfoLabel5.setOpaque(true);
		this.showInfoLabel5.setVisible(false);
		this.showInfoLabel5.setBounds(20, 320, 200, 30);
		this.showInfoLabel6.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showInfoLabel6.setHorizontalAlignment(JLabel.LEFT);
		this.showInfoLabel6.setVerticalAlignment(JLabel.CENTER);
		this.showInfoLabel6.setForeground(Color.black);
		this.showInfoLabel6.setBackground(new Color(0x5f85e3));
		this.showInfoLabel6.setOpaque(true);
		this.showInfoLabel6.setVisible(false);
		this.showInfoLabel6.setBounds(20, 370, 200, 30);
		this.showInfoLabel7.setFont(new Font("Consolas", Font.BOLD, 15));
		this.showInfoLabel7.setHorizontalAlignment(JLabel.LEFT);
		this.showInfoLabel7.setVerticalAlignment(JLabel.CENTER);
		this.showInfoLabel7.setForeground(Color.black);
		this.showInfoLabel7.setBackground(new Color(0x5f85e3));
		this.showInfoLabel7.setOpaque(true);
		this.showInfoLabel7.setVisible(false);
		this.showInfoLabel7.setBounds(685, 220, 50, 30);
		this.showInfoLabel8.setIcon(new ImageIcon("./icon/receipt.png"));
		this.showInfoLabel8.setIconTextGap(10);
		this.showInfoLabel8.setFont(new Font("Consolas", Font.BOLD, 20));
		this.showInfoLabel8.setHorizontalAlignment(JLabel.CENTER);
		this.showInfoLabel8.setVerticalAlignment(JLabel.CENTER);
		this.showInfoLabel8.setForeground(Color.black);
		this.showInfoLabel8.setBackground(new Color(0x5f85e3));
		this.showInfoLabel8.setOpaque(true);
		this.showInfoLabel8.setVisible(false);
		this.showInfoLabel8.setBounds(769, 10, 250, 30);
		this.showInfoTextField1.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.showInfoTextField1.addKeyListener(this);
		this.showInfoTextField1.setVisible(false);
		this.showInfoTextField1.setBounds(220, 120, 290, 30);
		this.showInfoTextField2.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.showInfoTextField2.addKeyListener(this);
		this.showInfoTextField2.setVisible(false);
		this.showInfoTextField2.setBounds(220, 170, 160, 30);
		this.showInfoTextField3.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.showInfoTextField3.addKeyListener(this);
		this.showInfoTextField3.setVisible(false);
		this.showInfoTextField3.setBounds(220, 220, 460, 30);
		this.showInfoTextField4.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.showInfoTextField4.addKeyListener(this);
		this.showInfoTextField4.setVisible(false);
		this.showInfoTextField4.setBounds(220, 270, 180, 30);
		this.showInfoComboBox1.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.showInfoComboBox1.setEditable(false);
		this.showInfoComboBox1.addActionListener(this);
		this.showInfoComboBox1.addKeyListener(this);
		this.showInfoComboBox1.setVisible(false);
		this.showInfoComboBox1.setBounds(220, 320, 60, 30);
		this.showInfoComboBox2.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		this.showInfoComboBox2.setEditable(false);
		this.showInfoComboBox2.addActionListener(this);
		this.showInfoComboBox2.addKeyListener(this);
		this.showInfoComboBox2.setVisible(false);
		this.showInfoComboBox2.setBounds(220, 370, 70, 30);
		this.addSuppliesInfo.setText("Thêm/bớt mặt hàng vào hóa đơn:");
		this.addSuppliesInfo.setFont(new Font("Consolas", Font.BOLD, 15));
		this.addSuppliesInfo.setHorizontalAlignment(JLabel.LEFT);
		this.addSuppliesInfo.setVerticalAlignment(JLabel.CENTER);
		this.addSuppliesInfo.setForeground(Color.black);
		this.addSuppliesInfo.setBackground(new Color(0x5f85e3));
		this.addSuppliesInfo.setOpaque(true);
		this.addSuppliesInfo.setVisible(false);
		this.addSuppliesInfo.setBounds(725, 70, 260, 30);
		this.addSupplies.setIcon(new ImageIcon("./icon/addsupplies.png"));
		this.addSupplies.setBackground(new Color(0x5f85e3));
		this.addSupplies.setBorder(BorderFactory.createLineBorder(new Color(0x5f85e3)));
		this.addSupplies.setFocusable(false);
		this.addSupplies.addActionListener(this);
		this.addSupplies.setVisible(false);
		this.addSupplies.setBounds(985, 70, 40, 30);
		this.removeSupplies.setIcon(new ImageIcon("./icon/removesupplies.png"));
		this.removeSupplies.setBackground(new Color(0x5f85e3));
		this.removeSupplies.setBorder(BorderFactory.createLineBorder(new Color(0x5f85e3)));
		this.removeSupplies.setFocusable(false);
		this.removeSupplies.addActionListener(this);
		this.removeSupplies.setVisible(false);
		this.removeSupplies.setBounds(1025, 70, 40, 30);
		this.changePassword.setText("Đổi mật khẩu");
		this.changePassword.setFont(new Font("Consolas", Font.PLAIN, 15));
		this.changePassword.setHorizontalAlignment(JLabel.LEFT);
		this.changePassword.setForeground(Color.white);
		this.changePassword.setBackground(new Color(0x5f85e3));
		this.changePassword.setBorder(BorderFactory.createLineBorder(new Color(0x5f85e3)));
		this.changePassword.setFocusable(false);
		this.changePassword.addActionListener(this);
		this.changePassword.setVisible(false);
		this.changePassword.setBounds(20, 90, 150, 30);
		this.resetPassword.setText("Reset mật khẩu");
		this.resetPassword.setFont(new Font("Consolas", Font.PLAIN, 15));
		this.resetPassword.setHorizontalAlignment(JLabel.LEFT);
		this.resetPassword.setForeground(Color.white);
		this.resetPassword.setBackground(new Color(0x5f85e3));
		this.resetPassword.setBorder(BorderFactory.createLineBorder(new Color(0x5f85e3)));
		this.resetPassword.setFocusable(false);
		this.resetPassword.addActionListener(this);
		this.resetPassword.setVisible(false);
		this.resetPassword.setBounds(220, 90, 200, 30);
		this.goBack.setText("QUAY LẠI");
		this.goBack.setIcon(new ImageIcon("./icon/goback.png"));
		this.goBack.setFont(new Font("Consolas", Font.BOLD, 14));
		this.goBack.setForeground(Color.black);
		this.goBack.setBackground(Color.pink);
		this.goBack.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.goBack.setFocusable(false);
		this.goBack.addActionListener(this);
		this.goBack.setVisible(false);
		this.goBack.setBounds(790, 120, 120, 40);
		this.confirm.setText("HOÀN TẤT");
		this.confirm.setIcon(new ImageIcon("./icon/confirm.png"));
		this.confirm.setFont(new Font("Consolas", Font.BOLD, 14));
		this.confirm.setForeground(Color.black);
		this.confirm.setBackground(Color.cyan);
		this.confirm.setBorder(BorderFactory.createLineBorder(Color.black, 2));
		this.confirm.setFocusable(false);
		this.confirm.addActionListener(this);
		this.confirm.setVisible(false);
		this.confirm.setBounds(930, 120, 120, 40);
		this.receiptTable.add(position);
		this.receiptTable.add(suppliesName);
		this.receiptTable.add(suppliesId);
		this.receiptTable.add(suppliesUnit);
		this.receiptTable.add(suppliesPrice);
		this.receiptTable.add(quantity);
		this.receiptTable.add(discount);
		this.receiptTable.add(totalValue);
		this.receiptValue.add(totalReceiptValueInfo);
		this.receiptValue.add(totalReceiptValue);
		this.receiptInfo.add(receiptInfo);
		this.receiptInfo.add(day);
		this.receiptInfo.add(this.dayInfo);
		this.receiptInfo.add(receiptId);
		this.receiptInfo.add(this.receiptIdInfo);
		this.receiptInfo.add(staff);
		this.receiptInfo.add(this.staffInfo);
		this.receiptInfo.add(totalAmount);
		this.receiptInfo.add(this.totalAmountInfo);
		this.receiptInfo.add(totalPayment);
		this.receiptInfo.add(this.totalPaymentInfo);
		this.receiptInfo.add(totalDiscount);
		this.receiptInfo.add(this.totalDiscountInfo);
		this.receiptInfo.add(finalPayment);
		this.receiptInfo.add(this.finalPaymentInfo);
		this.receiptInfo.add(moneyGiven);
		this.receiptInfo.add(this.moneyGivenInfo);
		this.receiptInfo.add(moneyReturned);
		this.receiptInfo.add(this.moneyReturnedInfo);
		this.receiptInfo.add(this.receiptRefresh);
		this.receiptInfo.add(this.receiptComplete);
		this.sectionShowInfo.add(this.receiptTable);
		this.sectionShowInfo.add(this.receiptValue);
		this.sectionShowInfo.add(this.receiptInfo);
		this.sectionShowInfo.add(this.showInfoLabel1);
		this.sectionShowInfo.add(this.showInfoLabel2);
		this.sectionShowInfo.add(this.showInfoLabel3);
		this.sectionShowInfo.add(this.showInfoLabel4);
		this.sectionShowInfo.add(this.showInfoLabel5);
		this.sectionShowInfo.add(this.showInfoLabel6);
		this.sectionShowInfo.add(this.showInfoLabel7);
		this.sectionShowInfo.add(this.showInfoLabel8);
		this.sectionShowInfo.add(this.showInfoTextField1);
		this.sectionShowInfo.add(this.showInfoTextField2);
		this.sectionShowInfo.add(this.showInfoTextField3);
		this.sectionShowInfo.add(this.showInfoTextField4);
		this.sectionShowInfo.add(this.showInfoComboBox1);
		this.sectionShowInfo.add(this.showInfoComboBox2);
		this.sectionShowInfo.add(this.addSuppliesInfo);
		this.sectionShowInfo.add(this.addSupplies);
		this.sectionShowInfo.add(this.removeSupplies);
		this.sectionShowInfo.add(this.changePassword);
		this.sectionShowInfo.add(this.resetPassword);
		this.sectionShowInfo.add(this.goBack);
		this.sectionShowInfo.add(this.confirm);
	}
	public void showHomePage()
	{
		this.getContentPane().setBackground(new Color(0x380580));
		this.subjectIntro.setVisible(true);
		this.studentIntro.setVisible(true);
		this.header.setVisible(true);
		this.homePage.setVisible(true);
		this.studentInfo.setVisible(true);
		this.loginBtn.setVisible(true);
		this.createAccountBtn.setVisible(true);
		this.createPersonalProfileBtn.setVisible(true);
		this.lineOne.setVisible(true);
		this.lineTwo.setVisible(true);
		this.lineThree.setVisible(true);
		this.lineFour.setVisible(true);
		this.sectionHeader.setVisible(false);
		this.sectionFunction.setVisible(false);
		this.sectionShowInfo.setVisible(false);
		this.showInfo.setVisible(false);
	}
	public void showWorkSpace()
	{
		this.subjectIntro.setVisible(false);
		this.studentIntro.setVisible(false);
		this.header.setVisible(false);
		this.homePage.setVisible(false);
		this.studentInfo.setVisible(false);
		this.loginBtn.setVisible(false);
		this.createAccountBtn.setVisible(false);
		this.createPersonalProfileBtn.setVisible(false);
		this.lineOne.setVisible(false);
		this.lineTwo.setVisible(false);
		this.lineThree.setVisible(false);
		this.lineFour.setVisible(false);
		this.login.setVisible(false);
		this.sectionHeader.setVisible(true);
		this.sectionFunction.setVisible(true);
		this.sectionShowInfo.setVisible(true);
	}
	public void resetWorkSpace()
	{
		this.showInfo.setVisible(false);
		GUI.searchInfo.setText("");
		GUI.searchInfo.setEnabled(false);
		this.search.setEnabled(false);
		this.add.setEnabled(false);
		this.edit.setEnabled(false);
		this.delete.setEnabled(false);
		this.clear.setEnabled(false);	
		this.asc.setEnabled(false);
		this.desc.setEnabled(false);
		this.choices.clearSelection();
		this.pageLeft.setEnabled(false);
		this.pageRight.setEnabled(false);
		this.changePassword.setVisible(false);
		this.resetPassword.setVisible(false);
		this.showInfoLabel1.setVisible(false);
		this.showInfoLabel2.setVisible(false);
		this.showInfoLabel3.setVisible(false);
		this.showInfoLabel4.setVisible(false);
		this.showInfoLabel5.setVisible(false);
		this.showInfoLabel6.setVisible(false);
		this.showInfoLabel7.setVisible(false);
		this.showInfoLabel8.setVisible(false);
		this.showInfoTextField1.setVisible(false);
		this.showInfoTextField2.setVisible(false);
		this.showInfoTextField3.setVisible(false);
		this.showInfoTextField4.setVisible(false);
		this.showInfoComboBox1.setVisible(false);
		this.showInfoComboBox2.setVisible(false);
		this.receiptTable.setVisible(false);
		this.receiptValue.setVisible(false);
		this.receiptInfo.setVisible(false);
		this.addSuppliesInfo.setVisible(false);
		this.addSupplies.setVisible(false);
		this.removeSupplies.setVisible(false);
		this.goBack.setVisible(false);
		this.confirm.setVisible(false);
	}
	public void enableAll()
	{
		GUI.searchInfo.setText("");
		GUI.searchInfo.setEnabled(true);
		this.search.setEnabled(true);
		this.add.setEnabled(true);
		this.edit.setEnabled(true);
		this.delete.setEnabled(true);
		this.clear.setEnabled(true);
		this.asc.setSelected(true);
		this.asc.setEnabled(true);
		this.desc.setEnabled(true);
		this.pageLeft.setEnabled(true);
		this.pageRight.setEnabled(true);
		this.showInfoTextField1.setEnabled(true);
		this.showInfoTextField2.setEnabled(true);
		this.showInfoTextField3.setEnabled(true);
		this.showInfoTextField4.setEnabled(true);
		this.showInfoComboBox1.setEnabled(true);
		this.showInfoComboBox2.setEnabled(true);
		this.goBack.setEnabled(true);
		this.confirm.setEnabled(true);
	}
	public ArrayList<String[]> getListByType(int listType, int sort)
	{
		ArrayList<String[]> list = new ArrayList<String[]>();
		if(listType == 1)
		{
			Locale locale = new Locale("vi", "VN");
			NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
			if(sort == 0)
			{
				ItemsDao.orderByNameASC(GUI.items);
			}
			else if(sort == 1)
			{
				ItemsDao.orderByNameDESC(GUI.items);
			}
			for(Items i : GUI.items)
			{
				String[] temp = new String[5];
				temp[0] = i.getItemsCode();
				temp[1] = i.getItemsName();
				temp[2] = i.getUnit();
				temp[3] = String.valueOf(numberFormat.format(i.getPrice()));
				temp[4] = String.valueOf(i.getAmount());
				list.add(temp);
			}
			return list;
		}
		else if(listType == 2)
		{
			Locale locale = new Locale("vi", "VN");
			NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
			if(sort == 0)
			{
				ItemStatisticsDao.orderByNameASC(this.itemStatistics);
			}
			else if(sort == 1)
			{
				ItemStatisticsDao.orderByNameDESC(this.itemStatistics);
			}
			for(ItemStatistics i : this.itemStatistics)
			{
				String[] temp = new String[5];
				temp[0] = i.getItemsCode();
				temp[1] = i.getItemsName();
				temp[2] = String.valueOf(i.getQuantitySold());
				temp[3] = String.valueOf(numberFormat.format(i.getPrice()));
				temp[4] = String.valueOf(numberFormat.format(i.getTotalRevenue()));
				list.add(temp);
			}
			return list;
		}
		else if(listType == 3)
		{
			Locale locale = new Locale("vi", "VN");
			NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");  
			int j = 0;
			if(sort == 0)
			{
				ReceiptDao.sortUpByIdReceipt(GUI.receipts);
			}
			else if(sort == 1)
			{
				ReceiptDao.sortDownByIdReceipt(GUI.receipts);
			}
			for(Receipt i : GUI.receipts)
			{
				String[] temp = new String[5];
				temp[0] = i.getIdReceipt();
				temp[1] = String.valueOf(i.getNumberOf());
				temp[2] = String.valueOf(numberFormat.format(i.getTotalValues()));
				temp[3] = this.receiptStaffName.get(j);
				temp[4] = String.valueOf(formatter.format(i.getDateCreated()));
				list.add(temp);
				j++;
			}
			return list;
		}
		else if(listType == 4)
		{
			Locale locale = new Locale("vi", "VN");
			NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);  
			if(sort == 0)
			{
				Receipt_StatisticsDao.sortUpByName(this.receiptsStatistics);
			}
			else if(sort == 1)
			{
				Receipt_StatisticsDao.sortDownByName(this.receiptsStatistics);
			}
			for(Receipt_Statistics i :this.receiptsStatistics)
			{
				String[] temp = new String[5];
				temp[0] = i.getFullName() + " (" + i.getIdStaff() + ")";
				temp[1] = String.valueOf(i.getSumOfReceipt());
				temp[2] = String.valueOf(i.getSumOfGoods());
				temp[3] = String.valueOf(numberFormat.format(i.getTotalValues()));
				temp[4] = String.valueOf(numberFormat.format(i.getTotalValuesMoon()));
				list.add(temp);
			}
			return list;
		}
		else
		{
			return null;
		}
	}
	public void displayData(String[] headerName, ArrayList<String[]> list)
	{
		String[] data = new String[6];
		int start = 50;
		int[] cellCoordinate = new int[] {0, 40, 250, 440, 600, 800, 1060};
		for(int i=0; i<10; i++)
		{
			if(i!=0 && ((GUI.page*9) - 9) + (i-1)<list.size())
			{
				data[0] = String.valueOf(((GUI.page*9) - 9) + (i-1)+1);
				data[1] = list.get(((GUI.page*9) - 9) + (i-1))[0];  
				data[2] = list.get(((GUI.page*9) - 9) + (i-1))[1];
				data[3] = list.get(((GUI.page*9) - 9) + (i-1))[2];
				data[4] = list.get(((GUI.page*9) - 9) + (i-1))[3];
				data[5] = list.get(((GUI.page*9) - 9) + (i-1))[4];
			}
			else
			{
				data[0] = String.valueOf(((GUI.page*9) - 9) + (i-1)+1);
				data[1] = "";  
				data[2] = "";
				data[3] = "";
				data[4] = "";
				data[5] = "";
			}
			for(int j=0; j<6; j++)
			{
				if(i == 0)
				{
					table.get(i)[j].setText(headerName[j]);
					table.get(i)[j].setBounds(cellCoordinate[j], 0, cellCoordinate[j+1] - cellCoordinate[j], 50);
				}
				else
				{
					if(i<=list.size())
					{
						table.get(i)[j].setText(data[j]);
					}
					table.get(i)[j].setBounds(cellCoordinate[j], start, cellCoordinate[j+1] - cellCoordinate[j], 50);
				}
				this.sectionShowInfo.add(table.get(i)[j]);
			}
			if(i != 0)
			{
				start = start + 50;
			}
		}	
		this.sectionShowInfo.updateUI();
	}
	public void hideData()
	{
		for(int i=0; i<10; i++)
		{
			for(int j=0; j<6; j++)
			{
				this.sectionShowInfo.remove(table.get(i)[j]);
			}
		}	
		this.sectionShowInfo.updateUI();
	}
	public void resetData()
	{
		for(int i=1; i<10; i++)
		{
			for(int j=0; j<6; j++)
			{
				this.table.get(i)[j].setText("");
				this.table.get(i)[j].setBackground(Color.white);;
			}
		}	
		GUI.clickData = false;
		this.sectionShowInfo.updateUI();
	}
	public void movePage(int direction)
	{
		if(direction == 0)
		{
			if(GUI.page == 1)
			{
				JOptionPane.showOptionDialog(null, "Đã về đầu danh sách !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			GUI.page = GUI.page - 1;
			this.resetData();
			if(GUI.selectedMenuItem == 1)
			{
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Đơn vị tính", "Giá tiền", "Số lượng tồn"}, this.getListByType(1, this.sort));
			}
			else if(GUI.selectedMenuItem == 2)
			{
				this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
			}
			else if(GUI.selectedMenuItem == 6)
			{
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"}, this.getListByType(2, this.sort));
			}
			else if(GUI.selectedMenuItem == 7)
			{
				this.displayData(new String[] {"STT", "Nhân viên", "Tổng hóa đơn lập", "Tổng mặt hàng bán", "Tổng doanh thu", "Trong tháng " +  String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "(tháng hiện tại)"}, this.getListByType(4, this.sort));
			}
		}
		else if(direction == 1)
		{
			if(GUI.selectedMenuItem == 1)
			{
				if(GUI.page >= ((float)GUI.items.size()/9))
				{
					JOptionPane.showOptionDialog(null, "Đã hết danh sách !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				GUI.page = GUI.page + 1;
				this.resetData();
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Đơn vị tính", "Giá tiền", "Số lượng tồn"}, this.getListByType(1, this.sort));
			}
			else if(GUI.selectedMenuItem == 2)
			{
				if(page >= ((float)GUI.receipts.size()/9))
				{
					JOptionPane.showOptionDialog(null, "Đã hết danh sách !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				GUI.page = GUI.page + 1;
				this.resetData();
				this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
			}
			else if(GUI.selectedMenuItem == 6)
			{
				if(page >= ((float)this.itemStatistics.size()/9))
				{
					JOptionPane.showOptionDialog(null, "Đã hết danh sách !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				GUI.page = GUI.page + 1;
				this.resetData();
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"}, this.getListByType(2, this.sort));
			}
			else if(GUI.selectedMenuItem == 7)
			{
				if(page >= ((float)this.receiptsStatistics.size()/9))
				{
					JOptionPane.showOptionDialog(null, "Đã hết danh sách !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				GUI.page = GUI.page + 1;
				this.resetData();
				this.displayData(new String[] {"STT", "Nhân viên", "Tổng hóa đơn lập", "Tổng mặt hàng bán", "Tổng doanh thu", "Trong tháng " +  String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "(tháng hiện tại)"}, this.getListByType(4, this.sort));
			}
		}
	}
	public void displayShowInfo(String[] info, String[] data, Boolean[] status)
	{
		this.showInfoLabel1.setText(info[0]);
		this.showInfoLabel1.setVisible(true);
		this.showInfoLabel2.setText(info[1]);
		this.showInfoLabel2.setVisible(true);
		this.showInfoLabel3.setText(info[2]);
		this.showInfoLabel3.setVisible(true);
		this.showInfoLabel4.setText(info[3]);
		this.showInfoLabel4.setVisible(true);
		this.showInfoLabel5.setText(info[4]);
		this.showInfoLabel5.setVisible(true);
		this.showInfoLabel6.setText(info[5]);
		this.showInfoLabel6.setVisible(true);
		this.showInfoLabel7.setText(info[6]);
		this.showInfoLabel7.setVisible(true);
		this.showInfoLabel8.setText(info[7]);
		this.showInfoLabel8.setVisible(status[0]);
		this.changePassword.setVisible(status[1]);
		this.resetPassword.setVisible(status[2]);
		this.showInfoTextField1.setText(data[0]);
		this.showInfoTextField1.setVisible(status[3]);
		this.showInfoTextField2.setText(data[1]);
		this.showInfoTextField2.setVisible(status[4]);
		this.showInfoTextField3.setText(data[2]);
		this.showInfoTextField3.setVisible(status[5]);
		this.showInfoTextField4.setText(data[3]);
		this.showInfoTextField4.setVisible(status[6]);
		this.showInfoComboBox1.setVisible(status[7]);
		this.showInfoComboBox2.setVisible(status[8]);
		this.goBack.setVisible(status[9]);
		this.confirm.setVisible(status[10]);
	}
	public void initializeReceiptManage()
	{
		this.receiptTable.setVisible(true);
		this.receiptValue.setVisible(true);
		this.addSuppliesInfo.setVisible(true);
		this.addSupplies.setVisible(true);
		this.removeSupplies.setVisible(true);
		this.receiptInfo.setVisible(true);
		this.goBack.setVisible(true);
		this.confirm.setVisible(true);;
	}
	public void addSupplies()
	{
		if(this.addSuppliesCount == 21)
		{
			JOptionPane.showOptionDialog(null, "Chỉ được lập tối đa 21 mặt hàng trong 1 hóa đơn !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return;
		}
		JLabel position = new JLabel();
		JComboBox<String> itemName = new JComboBox<String>();
		JLabel itemId = new JLabel();
		JLabel itemUnit = new JLabel();
		JLabel itemPrice = new JLabel();
		JTextField quantity = new JTextField();
		JTextField discount = new JTextField();
		JLabel discountSign = new JLabel();
		JLabel totalValue = new JLabel();
		position.setText(String.valueOf(this.addSuppliesCount+1));
		position.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		position.setHorizontalAlignment(JLabel.CENTER);
		position.setVerticalAlignment(JLabel.CENTER);
		position.setBorder(BorderFactory.createLineBorder(Color.black));
		position.setBounds(0, this.receiptManageHieght, 50, 20);
		this.addItems(itemName);
		itemName.setSelectedIndex(-1);
		itemName.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		itemName.setEditable(false);
		itemName.addActionListener(this);
		itemName.setBounds(50, this.receiptManageHieght, 120, 20);
		itemId.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		itemId.setHorizontalAlignment(JLabel.CENTER);
		itemId.setVerticalAlignment(JLabel.CENTER);
		itemId.setBorder(BorderFactory.createLineBorder(Color.black));
		itemId.setBounds(170, this.receiptManageHieght, 120, 20);
		itemUnit.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		itemUnit.setHorizontalAlignment(JLabel.CENTER);
		itemUnit.setVerticalAlignment(JLabel.CENTER);
		itemUnit.setBorder(BorderFactory.createLineBorder(Color.black));
		itemUnit.setBounds(290, this.receiptManageHieght, 80, 20);
		itemPrice.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		itemPrice.setHorizontalAlignment(JLabel.CENTER);
		itemPrice.setVerticalAlignment(JLabel.CENTER);
		itemPrice.setBorder(BorderFactory.createLineBorder(Color.black));
		itemPrice.setBounds(370, this.receiptManageHieght, 90, 20);
		quantity.setText("0");
		quantity.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		quantity.setBorder(BorderFactory.createLineBorder(Color.black));
		quantity.addKeyListener(this);
		quantity.setBounds(460, this.receiptManageHieght, 80, 20);
		discount.setText("0");
		discount.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		discount.setBorder(BorderFactory.createLineBorder(Color.black));
		discount.addKeyListener(this);
		discount.setBounds(540, this.receiptManageHieght, 60, 20);
		discountSign.setText("%");
		discountSign.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		discountSign.setHorizontalAlignment(JLabel.CENTER);
		discountSign.setVerticalAlignment(JLabel.CENTER);
		discountSign.setBorder(BorderFactory.createLineBorder(Color.black));
		discountSign.setBounds(600, this.receiptManageHieght, 20, 20);
		totalValue.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		totalValue.setHorizontalAlignment(JLabel.CENTER);
		totalValue.setVerticalAlignment(JLabel.CENTER);
		totalValue.setBorder(BorderFactory.createLineBorder(Color.black));
		totalValue.setBounds(620, this.receiptManageHieght, 100, 20);
		this.itemNamesChoices.add(itemName);
		this.quantityChoices.add(quantity);
		this.discountChoices.add(discount);
		this.showTotalPayment.add(totalValue);
		this.receiptTable.add(position);
		this.receiptTable.add(itemName);
		this.receiptTable.add(itemId);
		this.receiptTable.add(itemUnit);
		this.receiptTable.add(itemPrice);
		this.receiptTable.add(quantity);
		this.receiptTable.add(discount);
		this.receiptTable.add(discountSign);
		this.receiptTable.add(totalValue);
		this.sectionShowInfo.updateUI();
		this.receiptManageHieght = this.receiptManageHieght + 20;
		this.addSuppliesCount = this.addSuppliesCount + 1;
	}
	public void removeSupplies()
	{
		if(this.addSuppliesCount == 0)
		{
			return;
		}
		for(int i=(this.addSuppliesCount*9)+7; i>=(this.addSuppliesCount*9)-1; i--)
		{
			this.receiptTable.remove(i);
		}
		this.suppliesNames[this.addSuppliesCount-1] = null;
		this.itemNamesChoices.remove(this.addSuppliesCount-1);
		this.quantityChoices.remove(this.addSuppliesCount-1);
		this.discountChoices.remove(this.addSuppliesCount-1);
		this.showTotalPayment.remove(this.addSuppliesCount-1);
		this.receiptTable.updateUI();
		this.receiptManageHieght = this.receiptManageHieght - 20;
		this.addSuppliesCount = this.addSuppliesCount - 1;
	}
	public void clearReceiptManage()
	{
		for(int i= (this.addSuppliesCount*9)+7; i>7; i--)
		{
			this.receiptTable.remove(i);
		}
		this.suppliesNames = new String[21];
		this.itemNamesChoices.clear();
		this.quantityChoices.clear();
		this.receiptTable.updateUI();
		this.receiptManageHieght = 40;
		this.addSuppliesCount = 0;
	}
	public void showChangePassword()
	{
		JPasswordField oldPassword = new JPasswordField();
		JPasswordField newPassword = new JPasswordField();
		JPasswordField newPasswordConfirm = new JPasswordField();
		oldPassword.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		oldPassword.addKeyListener(this);
		oldPassword.setBounds(220, 120, 200, 30);
		newPassword.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		newPassword.addKeyListener(this);
		newPassword.setBounds(220, 170, 200, 30);
		newPasswordConfirm.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		newPasswordConfirm.addKeyListener(this);
		newPasswordConfirm.setBounds(220, 220, 200, 30);
		this.changePasswordTemp.add(oldPassword);
		this.changePasswordTemp.add(newPassword);
		this.changePasswordTemp.add(newPasswordConfirm);
		this.sectionShowInfo.add(oldPassword);
		this.sectionShowInfo.add(newPassword);
		this.sectionShowInfo.add(newPasswordConfirm);
		this.sectionShowInfo.updateUI();
	}
	public void clearChangePassword()
	{
		for(JPasswordField pwd : this.changePasswordTemp)
		{
			this.sectionShowInfo.remove(pwd);
		}
		this.changePasswordTemp.clear();
	}
	public void disableShowInfo()
	{
		this.showInfoTextField1.setEnabled(false);
		this.showInfoTextField2.setEnabled(false);
		this.showInfoTextField3.setEnabled(false);
		this.showInfoTextField4.setEnabled(false);
		this.showInfoComboBox1.setEnabled(false);
		this.showInfoComboBox2.setEnabled(false);
		this.goBack.setEnabled(false);
		this.confirm.setEnabled(false);
	}
	public boolean sendEmail(String newPassword)
	{
		String toEmail = this.toEmailInfo.getText().trim();
		String fromEmail = this.fromEmailInfo.getText().trim();
		String subject = this.subjectInfo.getText().trim();
		Properties properties = new Properties();
	    properties.setProperty("mail.transport.protocol", "smtp");     
	    properties.setProperty("mail.host", "smtp.gmail.com");  
	    properties.put("mail.smtp.auth", "true"); 
	    properties.put("mail.smtp.starttls.enable", "true"); 
	    properties.put("mail.smtp.ssl.enable", "true"); 
	    properties.put("mail.smtp.port", "465");  
	    properties.put("mail.debug", "true");  
	    properties.put("mail.smtp.socketFactory.port", "465");  
	    properties.put("mail.smtp.socketFactory.class","javax.net.ssl.SSLSocketFactory");  
	    properties.put("mail.smtp.socketFactory.fallback", "false"); 
		Session session = Session.getDefaultInstance(properties, new Authenticator() 
		{
			@SuppressWarnings("deprecation")
			protected PasswordAuthentication getPasswordAuthentication()
			{
				return new PasswordAuthentication(fromEmail, GUI.mailPassword.getText().trim());
			}
		});
		try 
		{
			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(fromEmail));
			message.addRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
			message.setSubject(subject);
			message.setText("Mật khẩu mới được reset là: " + newPassword);
			Transport.send(message);
			return true;
		}
		catch(Exception ex)
		{
			JOptionPane.showOptionDialog(null, "Gửi email đã xảy ra lỗi, vui lòng kiểm tra lại các thông tin đã nhập !\nLỗi: " + ex.getMessage() + " !", "LỖI KẾT NỐI", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return false;
		}
	}
	public void exportReport()
	{
		try
		{
			int[] pos = {0, 1, 3, 5, 7, 9};
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet = wb.createSheet("Báo cáo");
			XSSFRow row = null;
			Cell cell = null;
			row = sheet.createRow(0);
			cell = row.createCell((this.reportData.getColumnCount()*2-1)/2, CellType.STRING);
			cell.setCellValue(this.headerInfo.getText().trim());
			row = sheet.createRow(1);
			cell = row.createCell(0, CellType.STRING);
			cell.setCellValue("Họ và tên nhân viên:");
			cell = row.createCell(3, CellType.STRING);
			cell.setCellValue(this.staffNameInfo.getText().trim());
			row = sheet.createRow(2);
			cell = row.createCell(0, CellType.STRING);
			cell.setCellValue("Ngày xuất:");
			cell = row.createCell(3, CellType.STRING);
			cell.setCellValue(this.dayExportInfo.getText().trim());
			row = sheet.createRow(4);
			for(int i=0; i<this.reportData.getColumnCount(); i++)
			{
				cell = row.createCell(pos[i], CellType.STRING);
				cell.setCellValue(this.reportData.getColumnName(i));
			}
			for(int i=0; i<this.reportData.getRowCount()-4; i++)
			{
				row = sheet.createRow(5+i);
				for(int j=0; j<reportData.getColumnCount(); j++)
				{
					cell = row.createCell(pos[j], CellType.STRING);
					cell.setCellValue(String.valueOf(this.reportData.getValueAt(i, j)));
				}					
			}
			JFileChooser fileChooser = new JFileChooser();
			fileChooser.setDialogTitle("Tạo tệp đễ lưu báo cáo");   
			int userSelection = fileChooser.showSaveDialog(this);	 
			if (userSelection == JFileChooser.APPROVE_OPTION) 
			{
			    File file = fileChooser.getSelectedFile();
			    String filename = fileChooser.getSelectedFile().toString();
			    if (!filename .endsWith(".xlsx"))
			    {
			    	filename = filename + ".xlsx";
			    	file = new File(filename);
			    }
			    try
			    {
			    	FileOutputStream fis = new FileOutputStream(file);
			    	wb.write(fis);
			    	fis.close();
			    	wb.close();
			    	this.exportItemStatisticsForm.dispose();
			    	this.exportReceiptStatisticsForm.dispose();
			    	JOptionPane.showOptionDialog(null, "Xuất báo cáo thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
			    }
			    catch(FileNotFoundException ex)
			    {
			    	wb.close();
			    	JOptionPane.showOptionDialog(null, "Không tìm thấy tệp, vui lòng kiểm tra lại đường dẫn hợp lệ !\nLỗi: " + ex.getMessage() + " !", "LỖI TRUY VẤN THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
			    }
			}
			wb.close();
			return;
		}
		catch(IOException ex)
		{
	    	JOptionPane.showOptionDialog(null, "Xuất báo cáo thất bại !\nLỗi: " + ex.getMessage() + " !", "LỖI XUẤT THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			return;
		}
	}
	@SuppressWarnings("deprecation")
	@Override
	public void actionPerformed(ActionEvent e) 
	{
		if(e.getSource() == this.loginBtn)
		{
			if(this.selectedMenu != 1)
			{
				this.login.setBackground(new Color(0xa405ed));
				this.username.setText("");
				this.password.setText("");
				this.createAccount.setVisible(false);
				this.fillAccount.setVisible(false);
				this.login.setVisible(true);
				this.selectedMenu = 1;
			}
			else
			{
				this.login.setVisible(false);
				this.selectedMenu = 0;
			}
		}
		if(e.getSource() == this.createAccountBtn)
		{
			if(this.selectedMenu != 2)
			{
				this.login.setBackground(Color.blue);
				this.username.setText("");
				this.password.setText("");
				this.createAccount.setVisible(false);
				this.fillAccount.setVisible(false);
				this.login.setVisible(true);
				this.selectedMenu = 2;
			}
			else
			{
				this.login.setVisible(false);
				this.selectedMenu = 0;
			}
		}
		if(e.getSource() == this.createPersonalProfileBtn)
		{
			if(this.selectedMenu != 3)
			{
				this.login.setBackground(new Color(0x4290f5));
				this.username.setText("");
				this.password.setText("");
				this.createAccount.setVisible(false);
				this.fillAccount.setVisible(false);
				this.login.setVisible(true);
				this.selectedMenu = 3;
			}
			else
			{
				this.login.setVisible(false);
				this.selectedMenu = 0;
			}
		}
		if(e.getSource() == this.submit)
		{
			if(this.username.getText().isBlank() || this.username.getText().isEmpty())
			{
				JOptionPane.showOptionDialog(null, "Tên tài khoản không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(this.password.getText().isBlank() || this.password.getText().isEmpty())
			{
				JOptionPane.showOptionDialog(null, "Mật khẩu không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(this.selectedMenu == 1)
			{
				if(AccountDao.checkAccount(this.username.getText().trim(), this.password.getText().trim()) == 1)
				{
					PersonalInfo pi = new PersonalInfo();
					if(PersonalInfoDao.checkPersonalInfo(this.username.getText().trim(), pi))
					{
						this.staffId = this.username.getText().trim().toLowerCase();
						this.showSurname.setText("Họ: " + pi.getSurname());
						this.showName.setText("Tên: " + pi.getName());
						this.showSex.setText("Giới tính: " + pi.getSex());
						this.personalInfo.setEnabled(true);
					}
					else
					{
						this.showSurname.setText("Họ: CHƯA CÓ HỒ SƠ");
						this.showName.setText("Tên: CHƯA CÓ HỒ SƠ");
						this.showSex.setText("Giới tính: CHƯA CÓ HỒ SƠ");
						this.personalInfo.setEnabled(false);
					}
					if(this.username.getText().trim().equalsIgnoreCase("sa"))
					{
						this.suppliesStatistics.setEnabled(true);
						this.printSuppliesStatistics.setEnabled(true);
						this.receiptStatistics.setEnabled(true);
						this.printReceiptStatistics.setEnabled(true);
					}
					else
					{
						this.suppliesStatistics.setEnabled(false);
						this.printSuppliesStatistics.setEnabled(false);
						this.receiptStatistics.setEnabled(false);
						this.printReceiptStatistics.setEnabled(false);
					}
					this.showWorkSpace();
					this.resetWorkSpace();
					return;
				}
				else if(AccountDao.checkAccount(this.username.getText().trim(), this.password.getText().trim()) == 2)
				{
					JOptionPane.showOptionDialog(null, "Tài khoản hoặc mật khẩu không đúng !", "LỖI ĐĂNG NHẬP", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
			}
			if(this.selectedMenu == 2)
			{
				if(AccountDao.checkAccount(this.username.getText().trim(), this.password.getText().trim()) == 1)
				{
					if(!this.username.getText().trim().equalsIgnoreCase("sa"))
					{
						JOptionPane.showOptionDialog(null, "Tài khoản này không được quyền tạo tài khoản khác!", "LỖI ĐĂNG NHẬP", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
					else
					{
						this.login.setVisible(false);
						this.createAccount.setVisible(true);
						this.selectedMenu = 4;
					}
				}
				else if(AccountDao.checkAccount(this.username.getText().trim(), this.password.getText().trim()) == 2)
				{
					JOptionPane.showOptionDialog(null, "Tài khoản hoặc mật khẩu không đúng !", "LỖI ĐĂNG NHẬP", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
			}
			if(this.selectedMenu == 3)
			{
				if(AccountDao.checkAccount(this.username.getText().trim(), this.password.getText().trim()) == 1)
				{
					PersonalInfo pi = new PersonalInfo();
					if(PersonalInfoDao.checkPersonalInfo(this.username.getText().trim(), pi))
					{
						JOptionPane.showOptionDialog(null, "Tài khoản này đã tạo hồ sơ cá nhân !", "HỆ THÔNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
					this.createSurname.setText("");
					this.createName.setText("");
					this.createAddress.setText("");
					this.createPhoneNumber.setText("");
					this.createSex.setSelectedIndex(-1);
					this.createBirthYear.setSelectedIndex(-1);
					this.login.setVisible(false);
					this.fillAccount.setVisible(true);
					this.selectedMenu = 5;
				}
				else
				{
					JOptionPane.showOptionDialog(null, "Tài khoản hoặc mật khẩu không đúng !", "LỖI ĐĂNG NHẬP", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
			}
		}
		if(e.getSource() == this.create)
		{
			if(this.createUsername.getText().isBlank() || this.createUsername.getText().isEmpty())
			{
				JOptionPane.showOptionDialog(null, "Tên tài khoản không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(this.createPassword.getText().isBlank() || this.createPassword.getText().isEmpty())
			{
				JOptionPane.showOptionDialog(null, "Mật khẩu không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(AccountDao.createAccount(this.createUsername.getText().toLowerCase().trim(), this.createPassword.getText().trim()) == 1)
			{
				JOptionPane.showOptionDialog(null, "Tạo tài khoản thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				this.createUsername.setText("");
				this.createPassword.setText("");
			}
			else if(AccountDao.createAccount(this.createUsername.getText().toLowerCase().trim(), this.createPassword.getText().trim()) == 2)
			{
				JOptionPane.showOptionDialog(null, "Tên tài khoản bị trùng !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			}
		}
		if(e.getSource() == this.createConfirm)
		{
			if(this.createSurname.getText().isBlank() || this.createSurname.getText().isEmpty())
			{
				JOptionPane.showOptionDialog(null, "Vui lòng nhập đầy đủ ít nhất các thông tin họ, tên và giới tính !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(this.createName.getText().isBlank() || this.createName.getText().isEmpty())
			{
				JOptionPane.showOptionDialog(null, "Vui lòng nhập đầy đủ ít nhất các thông tin họ, tên và giới tính !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(this.createSex.getSelectedIndex() == -1)
			{
				JOptionPane.showOptionDialog(null, "Vui lòng nhập đầy đủ ít nhất các thông tin họ, tên và giới tính !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(this.createPhoneNumber.getText().trim().length() != 0 && this.createPhoneNumber.getText().trim().length() != 10)
			{
				JOptionPane.showOptionDialog(null, "Số điện thoại phải có 10 số !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			boolean check = false;
			for(int i=0; i<this.createSurname.getText().trim().length()-1; i++)
			{
				for(int j=0; j<this.sign.length()-1; j++)
				{
					if(this.sign.charAt(j) == this.createSurname.getText().trim().charAt(i) || this.sign.toUpperCase().charAt(j) == this.createSurname.getText().trim().charAt(i))
					{
						check = true;
						break;
					}
					check = false;
				}
				if(check)
				{
					continue;
				}
				if(!((this.createSurname.getText().trim().charAt(i) >= 'a' && this.createSurname.getText().trim().charAt(i) <= 'z') || (this.createSurname.getText().trim().charAt(i) >= 'A' && this.createSurname.getText().trim().charAt(i) <= 'Z') || this.createSurname.getText().trim().charAt(i) == ' '))
				{
					JOptionPane.showOptionDialog(null, "Trong họ không được chứa số hoặc ký tự !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
			}
			for(int i=0; i<this.createName.getText().trim().length()-1; i++)
			{
				for(int j=0; j<this.sign.length()-1; j++)
				{
					if(this.sign.charAt(j) == this.createName.getText().trim().charAt(i) || this.sign.toUpperCase().charAt(j) == this.createName.getText().trim().charAt(i))
					{
						check = true;
						break;
					}
					check = false;
				}
				if(check)
				{
					continue;
				}
				if(!((this.createName.getText().trim().charAt(i) >= 'a' && this.createName.getText().trim().charAt(i) <= 'z') || (this.createName.getText().trim().charAt(i) >= 'A' && this.createName.getText().trim().charAt(i) <= 'Z') || this.createName.getText().trim().charAt(i) == ' '))
				{
					JOptionPane.showOptionDialog(null, "Trong tên không được chứa số hoặc ký tự !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
			}
			for(int i=0; i<this.createPhoneNumber.getText().trim().length()-1; i++)
			{
				if(!(this.createPhoneNumber.getText().trim().charAt(i) >= '0' && this.createPhoneNumber.getText().trim().charAt(i) <= '9'))
				{
					JOptionPane.showOptionDialog(null, "Trong số điện thoại chỉ được chứa số !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
			}
			String surname = this.createSurname.getText().trim();
			String name = this.createName.getText().trim();
			String sex = this.createSex.getSelectedItem().toString();
			String address = this.createAddress.getText().trim();
			String phoneNumber = this.createPhoneNumber.getText().trim();
			String birthYear = "";
			if(this.createBirthYear.getSelectedIndex() == -1)
			{
				birthYear = "";
			}
			else
			{
				birthYear = this.createBirthYear.getSelectedItem().toString();
			}
			if(PersonalInfoDao.createPersonalInfo(this.username.getText().toLowerCase().trim(), surname, name, sex, birthYear, address, phoneNumber))
			{
				JOptionPane.showOptionDialog(null, "Tạo hồ sơ cá nhân thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				this.fillAccount.setVisible(false);
			}
		}
		if(e.getSource() == this.search)
		{
			if(GUI.searchInfo.getText().isBlank() || GUI.searchInfo.getText().isEmpty())
			{
				JOptionPane.showOptionDialog(null, "Vui lòng nhập thông tin cần tìm kiếm !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			this.sort = 0;
			GUI.page = 1;
			this.asc.setSelected(true);
			if(GUI.selectedMenuItem == 1)
			{
				GUI.items.clear();
				if(ItemsDao.findByItemsName(GUI.searchInfo.getText().trim(), GUI.items))
				{
					this.resetData();
					this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Đơn vị tính", "Giá tiền", "Số lượng tồn"}, this.getListByType(1, this.sort));
				}
			}
			else if(GUI.selectedMenuItem == 2)
			{
				GUI.receipts.clear();
				this.receiptStaffName.clear();
				if(this.staffId.trim().equalsIgnoreCase("sa"))
				{
					if(ReceiptDao.findByIdReceipt(GUI.searchInfo.getText().trim(), GUI.receipts, this.receiptStaffName))
					{
						this.resetData();
						this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
					}
				}
				else
				{
					if(ReceiptDao.findByx2Id(GUI.searchInfo.getText().trim(), this.staffId.trim(), GUI.receipts, this.receiptStaffName))
					{
						this.resetData();
						this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
					}
				}
			}
			else if(GUI.selectedMenuItem == 6)
			{
				this.itemStatistics.clear();
				if(ItemStatisticsDao.findByItemsName(GUI.searchInfo.getText().trim(), this.itemStatistics))
				{
					this.resetData();
					this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"}, this.getListByType(2, this.sort));
				}
			}
			else if(GUI.selectedMenuItem == 7)
			{
				this.receiptsStatistics.clear();
				if(Receipt_StatisticsDao.findReceiptsStatistics(this.receiptsStatistics, GUI.searchInfo.getText().trim()))
				{
					this.resetData();
					this.displayData(new String[] {"STT", "Nhân viên", "Tổng hóa đơn lập", "Tổng mặt hàng bán", "Tổng doanh thu", "Trong tháng " +  String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "(tháng hiện tại)"}, this.getListByType(4, this.sort));
				}
			}
		}
		if(e.getSource() == this.add)
		{
			this.hideData();
			GUI.searchInfo.setText("");
			GUI.searchInfo.setEnabled(false);
			this.add.setEnabled(false);
			this.edit.setEnabled(false);
			this.delete.setEnabled(false);
			this.asc.setEnabled(false);
			this.desc.setEnabled(false);
			this.pageLeft.setEnabled(false);
			this.pageRight.setEnabled(false);
			if(GUI.selectedMenuItem == 1)
			{
				this.showInfo.setText("Điền đầy đủ và kiểm tra các thông tin bắt buộc trước khi thêm");
				this.showInfo.setVisible(true);
				this.displayShowInfo(new String[] {"Tên hàng:", "Đơn vị tính:", "Giá tiền:", "Số lượng tồn:", "", "", "VND", ""}, new String[] {"", "", "", ""}, new Boolean[] {false, false, false, true, true, true, true, false, false, true, true});
			}
			if(GUI.selectedMenuItem == 2)
			{
				GUI.items.clear();
				if(ItemsDao.getItems(GUI.items))
				{
					String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
					String month = String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1);
					String day = String.valueOf(Calendar.getInstance().get(Calendar.DAY_OF_MONTH));
					String hour = String.valueOf(Calendar.getInstance().get(Calendar.HOUR_OF_DAY));
					String minute = String.valueOf(Calendar.getInstance().get(Calendar.MINUTE));
					String second = String.valueOf(Calendar.getInstance().get(Calendar.SECOND));
					this.dayInfo.setText(Calendar.getInstance().get(Calendar.DAY_OF_MONTH) + "/" + String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "/" + Calendar.getInstance().get(Calendar.YEAR));
					this.receiptIdInfo.setText(this.staffId + year + month + day + hour + minute + second);
					this.staffInfo.setText(this.showSurname.getText().replaceFirst("Họ: ", "") + " " + this.showName.getText().replaceFirst("Tên: ", ""));
					this.totalAmountInfo.setText("0");
					this.totalPaymentInfo.setText("0");
					this.totalDiscountInfo.setText("0");
					this.finalPaymentInfo.setText("0");
					this.moneyGivenInfo.setText("");
					this.moneyReturnedInfo.setText("0");
					this.search.setEnabled(false);
					ItemsDao.orderByNameASC(GUI.items);
					this.initializeReceiptManage();
					this.displayShowInfo(new String[] {"", "", "", "", "", "", "", "QUẢN LÝ HÓA ĐƠN"}, new String[] {"", "", "", ""}, new Boolean[] {true, false, false, false, false, false, false, false, false, true, true});
				}
			}
		}
		if(e.getSource() == this.edit)
		{
			if(GUI.selectedMenuItem == 1 && GUI.clickData)
			{
				if(!(((GUI.page*9) - 9) + (GUI.clickPosition) < GUI.items.size()))
				{
					JOptionPane.showOptionDialog(null, "Chưa có mặt hàng nào được chọn để sửa !\nNhấn chuột trái lên dòng chứa mặt hàng cần chọn !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				Locale locale = new Locale("vi", "VN");
				NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
				String name = GUI.items.get(((GUI.page*9) - 9) + GUI.clickPosition).getItemsName();
				String unit = GUI.items.get(((GUI.page*9) - 9) + GUI.clickPosition).getUnit();
				String price = String.valueOf(numberFormat.format(GUI.items.get(((GUI.page*9) - 9) + GUI.clickPosition).getPrice())).substring(0, String.valueOf(numberFormat.format(GUI.items.get(((GUI.page*9) - 9) + GUI.clickPosition).getPrice())).length()-2).replace(".", "").trim();
				String amount = String.valueOf(GUI.items.get(((GUI.page*9) - 9) + GUI.clickPosition).getAmount());
				GUI.searchInfo.setText("");
				GUI.searchInfo.setEnabled(false);
				this.edit.setEnabled(false);
				this.displayShowInfo(new String[] {"Tên hàng:", "Đơn vị tính:", "Giá tiền:", "Số lượng tồn:", "", "", "VND", ""}, new String[] {name, unit, price, amount}, new Boolean[] {false, false, false, true, true, true, true, false, false, true, true});
			}
			if(GUI.selectedMenuItem == 1 && !GUI.clickData)
			{
				JOptionPane.showOptionDialog(null, "Chưa có mặt hàng nào được chọn để sửa !\nNhấn chuột trái lên dòng chứa mặt hàng cần chọn !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(GUI.selectedMenuItem == 3)
			{
				this.clear.setEnabled(true);
				this.showInfoTextField1.setEnabled(true);
				this.showInfoTextField2.setEnabled(true);
				this.showInfoTextField3.setEnabled(true);
				this.showInfoTextField4.setEnabled(true);
				this.showInfoComboBox1.setEnabled(true);
				this.showInfoComboBox2.setEnabled(true);
				this.confirm.setEnabled(true);
			}
			this.hideData();
			this.showInfo.setText("Điền đầy đủ và kiểm tra các thông tin bắt buộc trước khi sửa");
			this.showInfo.setVisible(true);
			this.add.setEnabled(false);
			this.delete.setEnabled(false);
			this.asc.setEnabled(false);
			this.desc.setEnabled(false);
			this.pageLeft.setEnabled(false);
			this.pageRight.setEnabled(false);
		}
		if(e.getSource() == this.delete)
		{
			if(GUI.selectedMenuItem == 1 && GUI.clickData)
			{
				if(!(((GUI.page*9) - 9) + (GUI.clickPosition) < GUI.items.size()))
				{
					JOptionPane.showOptionDialog(null, "Chưa có mặt hàng nào được chọn để xóa !\nNhấn chuột trái lên dòng chứa mặt hàng cần chọn !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				int choice = JOptionPane.showOptionDialog(null, "Có chắc chắn muốn xóa ?", "XÁC NHẬN XÓA DỮ LIỆU", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[]{"Có", "Không"}, 1);
				if(choice == 0)
				{
					if(ItemsDao.checkItems(GUI.items.get(((GUI.page*9) - 9) + GUI.clickPosition).getItemsCode()) == 1)
					{
						JOptionPane.showOptionDialog(null, "Không thể xóa mặt hàng này vì đã được lập hóa đơn !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
					if(ItemsDao.deleteItems(GUI.items.get(((GUI.page*9) - 9) + GUI.clickPosition).getItemsCode()))
					{
						JOptionPane.showOptionDialog(null, "Xóa mặt hàng thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						GUI.items.clear();
						if(ItemsDao.getItems(GUI.items))
						{
							this.resetData();
							this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Đơn vị tính", "Giá tiền", "Số lượng tồn"}, this.getListByType(1, this.sort));
						}
						return;
					}
				}
			}
			if(GUI.selectedMenuItem == 1 && !GUI.clickData)
			{
				JOptionPane.showOptionDialog(null, "Chưa có mặt hàng nào được chọn để xóa !\nNhấn chuột trái lên dòng chứa mặt hàng cần chọn !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			}
			if(GUI.selectedMenuItem == 2 && GUI.clickData)
			{
				if(!(((GUI.page*9) - 9) + (GUI.clickPosition) < GUI.receipts.size()))
				{
					JOptionPane.showOptionDialog(null, "Chưa có hóa đơn nào được chọn để xóa !\nNhấn chuột trái lên dòng chứa hóa đơn cần chọn !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				int choice = JOptionPane.showOptionDialog(null, "Có chắc chắn muốn xóa ?", "XÁC NHẬN XÓA DỮ LIỆU", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[]{"Có", "Không"}, 1);
				if(choice == 0)
				{
					ArrayList<Receipt_detail> rcdt = new ArrayList<Receipt_detail>();
					ReceiptDao.findByIdReceipt_detail(GUI.receipts.get(((GUI.page*9) - 9) + GUI.clickPosition).getIdReceipt(), rcdt);
					if(ReceiptDao.deleteReceipt(GUI.receipts.get(((GUI.page*9) - 9) + GUI.clickPosition).getIdReceipt(), rcdt))
					{
						JOptionPane.showOptionDialog(null, "Xóa hóa đơn thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						GUI.receipts.clear();
						if(ReceiptDao.getReceipt(GUI.receipts, this.receiptStaffName))
						{
							this.resetData();
							this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
						}
						return;
					}
				}
			}
			if(GUI.selectedMenuItem == 2 && !GUI.clickData)
			{
				JOptionPane.showOptionDialog(null, "Chưa có hóa đơn nào được chọn để xóa !\nNhấn chuột trái lên dòng chứa hóa đơn cần chọn !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			}
		}
		if(e.getSource() == this.clear)
		{
			this.sort = 0;
			this.asc.setSelected(true);
			if(GUI.selectedMenuItem == 1)
			{
				GUI.items.clear();
				if(ItemsDao.getItems(GUI.items))
				{
					this.resetData();
					this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Đơn vị tính", "Giá tiền", "Số lượng tồn"}, this.getListByType(1, this.sort));
				}
				this.showInfoTextField1.setText("");
				this.showInfoTextField2.setText("");
				this.showInfoTextField3.setText("");
				this.showInfoTextField4.setText("");
			}
			if(GUI.selectedMenuItem == 2)
			{
				GUI.receipts.clear();
				if(this.staffId.trim().equalsIgnoreCase("sa"))
				{
					if(ReceiptDao.getReceipt(GUI.receipts, this.receiptStaffName) && ItemsDao.getItems(GUI.items))
					{
						this.resetData();
						this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
					}
				}
				else
				{
					if(ReceiptDao.getReceiptByIDstaff(this.staffId.trim(), GUI.receipts, this.receiptStaffName) && ItemsDao.getItems(GUI.items))
					{
						this.resetData();
						this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
					}
				}
				this.clearReceiptManage();
			}
			if(GUI.selectedMenuItem == 3)
			{
				this.showInfoTextField1.setText("");
				this.showInfoTextField2.setText("");
				this.showInfoTextField3.setText("");
				this.showInfoTextField4.setText("");
				this.showInfoComboBox1.setSelectedIndex(-1);
				this.showInfoComboBox2.setSelectedIndex(-1);
			}
			if(GUI.selectedMenuItem == 4)
			{
				for(JPasswordField pwd : this.changePasswordTemp)
				{
					pwd.setText("");
				}
			}
			if(GUI.selectedMenuItem == 5)
			{
				this.showInfoTextField1.setText("");
			}
			if(GUI.selectedMenuItem == 6)
			{
				this.itemStatistics.clear();
				if(ItemStatisticsDao.getItems(this.itemStatistics))
				{
					this.resetData();
					this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"}, this.getListByType(2, this.sort));
				}
			}
			if(GUI.selectedMenuItem == 7)
			{
				this.receiptsStatistics.clear();
				if(Receipt_StatisticsDao.getReceiptsStatistics(this.receiptsStatistics))
				{
					this.resetData();
					this.displayData(new String[] {"STT", "Nhân viên", "Tổng hóa đơn lập", "Tổng mặt hàng bán", "Tổng doanh thu", "Trong tháng " +  String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "(tháng hiện tại)"}, this.getListByType(4, this.sort));
				}
			}
		}
		if(e.getSource() == this.addSupplies)
		{
			if(this.addSuppliesCount == 0)
			{
				this.addSupplies();
			}
			else if(this.suppliesNames[this.addSuppliesCount-1] == null)
			{
				JOptionPane.showOptionDialog(null, "Chưa chọn mặt hàng thứ " + String.valueOf(this.addSuppliesCount) + " !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			else
			{
				this.addSupplies();
			}	
		}
		if(e.getSource() == this.removeSupplies)
		{
			this.removeSupplies();
		}
		if(e.getSource() == this.receiptRefresh)
		{
			String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			String month = String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1);
			String day = String.valueOf(Calendar.getInstance().get(Calendar.DAY_OF_MONTH));
			String hour = String.valueOf(Calendar.getInstance().get(Calendar.HOUR_OF_DAY));
			String minute = String.valueOf(Calendar.getInstance().get(Calendar.MINUTE));
			String second = String.valueOf(Calendar.getInstance().get(Calendar.SECOND));
			this.dayInfo.setText(Calendar.getInstance().get(Calendar.DAY_OF_MONTH) + "/" + String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "/" + Calendar.getInstance().get(Calendar.YEAR));
			this.receiptIdInfo.setText(this.staffId + year + month + day + hour + minute + second);
			this.staffInfo.setText(this.showSurname.getText().replaceFirst("Họ: ", "") + " " + this.showName.getText().replaceFirst("Tên: ", ""));
			this.totalAmountInfo.setText("0");
			this.totalPaymentInfo.setText("0");
			this.totalDiscountInfo.setText("0");
			this.finalPaymentInfo.setText("0");
			this.moneyGivenInfo.setText("");
			this.moneyReturnedInfo.setText("0");
		}
		if(e.getSource() == this.receiptComplete)
		{
			if(this.addSuppliesCount == 0)
			{
				JOptionPane.showOptionDialog(null, "Không thể lập hóa đơn mà không có mặt hàng nào !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(this.suppliesNames[this.addSuppliesCount-1] == null)
			{
				JOptionPane.showOptionDialog(null, "Chưa chọn mặt hàng thứ " + String.valueOf(this.addSuppliesCount) + " !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			for(int i=0; i<this.addSuppliesCount; i++)
			{
				if(this.quantityChoices.get(i).getText().trim().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Chưa nhập số lượng của mặt hàng " + (i+1) + " !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				for(int j=0; j<this.quantityChoices.get(i).getText().trim().length(); j++)
				{
					if(!(this.quantityChoices.get(i).getText().trim().charAt(j) >= '0' && this.quantityChoices.get(i).getText().trim().charAt(j) <= '9'))
					{
						JOptionPane.showOptionDialog(null, "Số lượng của mặt hàng thứ " + (i+1) + " chỉ được nhập số hoặc chỉ nhập lớn hơn 0 !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
				}
				if(Integer.parseInt(this.quantityChoices.get(i).getText().trim()) == 0)
				{
					JOptionPane.showOptionDialog(null, "Số lượng của mặt hàng thứ " + (i+1) + " phải lớn hơn 0 !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(!this.checkItemsAmount(this.itemNamesChoices.get(i).getSelectedItem().toString().trim(), Integer.parseInt(this.quantityChoices.get(i).getText().trim())))
				{
					JOptionPane.showOptionDialog(null, "Số lượng của mặt hàng thứ " + (i+1) + " đã vượt quá số lượng tồn trong kho !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.discountChoices.get(i).getText().trim().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Chưa nhập khoản giảm giá của mặt hàng " + (i+1) + " !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				for(int j=0; j<this.discountChoices.get(i).getText().trim().length(); j++)
				{
					if(!(this.discountChoices.get(i).getText().trim().charAt(j) >= '0' && this.discountChoices.get(i).getText().trim().charAt(j) <= '9'))
					{
						JOptionPane.showOptionDialog(null, "Khoản giảm giá của mặt hàng thứ " + (i+1) + " chỉ được nhập số hoặc, chỉ nhập lớn hơn hoặc bằng 0 !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
				}
				if(Integer.parseInt(this.discountChoices.get(i).getText().trim()) > 100)
				{
					JOptionPane.showOptionDialog(null, "Khoản giảm giá của mặt hàng thứ " + (i+1) + " phải không được lớn hơn 100% !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
			}
			if(!this.moneyGivenInfo.getText().trim().isEmpty())
			{
				for(int i=0;i<this.moneyGivenInfo.getText().trim().length(); i++)
				{
					if(!(this.moneyGivenInfo.getText().trim().charAt(i) >= '0' && this.moneyGivenInfo.getText().trim().charAt(i) <= '9'))
					{
						JOptionPane.showOptionDialog(null, "Tiền khách đưa chỉ được nhập số hoặc, chỉ nhập lớn hơn hoặc bằng 0 và dưới 10 tỉ đồng !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
				}
				if(this.moneyGivenInfo.getText().trim().length() > 10)
				{
					JOptionPane.showOptionDialog(null, "Chỉ được phép lập hóa đơn có tổng trị giá dưới 10 tỉ đồng !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
			}
			Locale locale = new Locale("vi", "VN");
			NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
			int amount = 0;
			float tempPrice = 0;
			float tempDiscountPrice = 0;
			float price = 0;
			float discountPrice = 0;
			for(int i=0; i<this.addSuppliesCount; i++)
			{
				tempPrice = ((float) Integer.parseInt(this.quantityChoices.get(i).getText().trim()) * (float) GUI.items.get(this.itemNamesChoices.get(i).getSelectedIndex()).getPrice());
				tempDiscountPrice = ((float) Integer.parseInt(this.quantityChoices.get(i).getText().trim()) * (float) GUI.items.get(this.itemNamesChoices.get(i).getSelectedIndex()).getPrice() * ((float) Integer.parseInt(this.discountChoices.get(i).getText().trim())/(float) 100));
				amount = amount + Integer.parseInt(this.quantityChoices.get(i).getText().trim());
				price = price + tempPrice;
				discountPrice = discountPrice + tempDiscountPrice;
				this.showTotalPayment.get(i).setText(String.valueOf(numberFormat.format(tempPrice-tempDiscountPrice)).substring(0, String.valueOf(numberFormat.format(tempPrice-tempDiscountPrice)).length()-2));
			}
			String totalAmountInfo = String.valueOf(amount);
			String totalPaymentInfo = String.valueOf(numberFormat.format(price));
			String totalDiscountInfo = String.valueOf(numberFormat.format(discountPrice));
			String finalPaymentInfo = String.valueOf(numberFormat.format(price - discountPrice));
			JLabel totalPaymentValue = (JLabel) this.receiptValue.getComponent(1);
			this.totalAmountInfo.setText(totalAmountInfo);
			this.totalDiscountInfo.setText(totalDiscountInfo.substring(0, totalDiscountInfo.length()-2));
			this.totalPaymentInfo.setText(totalPaymentInfo.substring(0, totalPaymentInfo.length()-2));
			this.finalPaymentInfo.setText(finalPaymentInfo.substring(0, finalPaymentInfo.length()-2));
			totalPaymentValue.setText(finalPaymentInfo.substring(0, finalPaymentInfo.length()-2) + " VND");
			if(!this.moneyGivenInfo.getText().trim().isEmpty())
			{
				String moneyReturnedInfo = String.valueOf(numberFormat.format((float) Long.parseLong(this.moneyGivenInfo.getText().trim()) - (float)(price - discountPrice)));
				if((float) Long.parseLong(this.moneyGivenInfo.getText().trim()) - (price - discountPrice) >= 0)
				{
					this.moneyReturnedInfo.setText(moneyReturnedInfo.substring(0, moneyReturnedInfo.length()-2));
				}
				else
				{
					this.moneyReturnedInfo.setText("khách đưa thiếu " + moneyReturnedInfo.substring(0, moneyReturnedInfo.length()-2).replace("-", ""));
				}
			}

		}
		if(e.getSource() == this.changePassword)
		{
			this.showChangePassword();
			this.edit.setEnabled(false);
			this.clear.setEnabled(true);
			this.goBack.setEnabled(true);
			this.confirm.setEnabled(true);
			GUI.selectedMenuItem = 4;
			if(!this.username.getText().trim().equalsIgnoreCase("sa"))
			{
				this.displayShowInfo(new String[] {"Nhập mật khẩu cũ:", "Nhập mật khẩu mới:", "Nhập lại mật khẩu mới:", "", "", "", "", ""}, new String[] {"", "", "", ""}, new Boolean[] {false, true, false, false, false, false, false, false, false, true, true});
			}
			else
			{
				this.displayShowInfo(new String[] {"Nhập mật khẩu cũ:", "Nhập mật khẩu mới:", "Nhập lại mật khẩu mới:", "", "", "", "", ""}, new String[] {"", "", "", ""}, new Boolean[] {false, true, true, false, false, false, false, false, false, true, true});
			}
		}
		if(e.getSource() == this.resetPassword)
		{
			this.clearChangePassword();
			this.showInfoTextField1.setEnabled(true);
			this.edit.setEnabled(false);
			this.clear.setEnabled(true);
			this.goBack.setEnabled(true);
			this.confirm.setEnabled(true);
			this.displayShowInfo(new String[] {"Nhập tên tài khoản:", "", "", "", "", "", "", ""}, new String[] {"", "", "", ""}, new Boolean[] {false, true, true, true, false, false, false, false, false, true, true});
			GUI.selectedMenuItem = 5;
		}
		if(e.getSource() == this.goBack)
		{
			this.sort = 0;
			this.asc.setSelected(true);
			if(GUI.selectedMenuItem == 1)
			{
				GUI.items.clear();
				if(ItemsDao.getItems(GUI.items))
				{
					this.showInfo.setVisible(false);
					this.resetWorkSpace();
					this.enableAll();
					this.resetData();
					GUI.searchInfo.setText("Nhập tên mặt hàng ở đây");
					this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Đơn vị tính", "Giá tiền", "Số lượng tồn"}, this.getListByType(1, this.sort));
				}
			}
			if(GUI.selectedMenuItem == 2)
			{
				GUI.items.clear();
				GUI.receipts.clear();
				if(this.staffId.trim().equalsIgnoreCase("sa"))
				{
					if(ReceiptDao.getReceipt(GUI.receipts, this.receiptStaffName) && ItemsDao.getItems(GUI.items))
					{
						this.clearReceiptManage();
						this.resetWorkSpace();
						this.enableAll();
						this.resetData();
						this.edit.setEnabled(false);
						GUI.searchInfo.setText("Nhập mã hóa đơn ở đây");
						this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
					}
				}
				else
				{
					if(ReceiptDao.getReceiptByIDstaff(this.staffId.trim(), GUI.receipts, this.receiptStaffName) && ItemsDao.getItems(GUI.items))
					{
						this.clearReceiptManage();
						this.resetWorkSpace();
						this.enableAll();
						this.resetData();
						this.edit.setEnabled(false);
						this.delete.setEnabled(false);
						GUI.searchInfo.setText("Nhập mã hóa đơn ở đây");
						this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
					}
				}
			}
			if(GUI.selectedMenuItem == 4)
			{
				PersonalInfo pi = new PersonalInfo();
				this.edit.setEnabled(true);
				this.clear.setEnabled(false);
				this.clearChangePassword();
				this.disableShowInfo();
				GUI.selectedMenuItem = 3;
				if(!this.username.getText().trim().equalsIgnoreCase("sa"))
				{
					this.displayShowInfo(new String[] {"Họ:", "Tên:", "Địa chỉ", "Số điện thoại:", "Giới tính:", "Năm sinh:", "", ""}, new String[] {"", "", "", ""}, new Boolean[] {false, true, false, true, true, true, true, true, true, false, true});
				}
				else
				{
					this.displayShowInfo(new String[] {"Họ:", "Tên:", "Địa chỉ", "Số điện thoại:", "Giới tính:", "Năm sinh:", "", ""}, new String[] {"", "", "", ""}, new Boolean[] {false, true, true, true, true, true, true, true, true, false, true});
				}
				PersonalInfoDao.checkPersonalInfo(this.username.getText().trim(), pi);
				this.showInfoTextField1.setText(pi.getSurname());
				this.showInfoTextField2.setText(pi.getName());
				this.showInfoTextField3.setText(pi.getAddress());
				this.showInfoTextField4.setText(pi.getPhoneNumber());
				if(pi.getSex().equals("Nam") || pi.getSex().equals("Nữ"))
				{
					this.showInfoComboBox1.setSelectedItem(pi.getSex().toString());
				}
				else
				{
					this.showInfoComboBox1.setSelectedIndex(-1);
				}
				this.addYear(this.showInfoComboBox2);
				if(pi.getBirthYear().equals(""))
				{
					this.showInfoComboBox2.setSelectedIndex(-1);
					
				}
				else
				{
					this.showInfoComboBox2.setSelectedItem(pi.getBirthYear().toString());
				}
			}
			if(GUI.selectedMenuItem == 5)
			{
				PersonalInfo pi = new PersonalInfo();
				this.edit.setEnabled(true);
				this.clear.setEnabled(false);
				this.disableShowInfo();
				GUI.selectedMenuItem = 3;
				if(!this.username.getText().trim().equalsIgnoreCase("sa"))
				{
					this.displayShowInfo(new String[] {"Họ:", "Tên:", "Địa chỉ", "Số điện thoại:", "Giới tính:", "Năm sinh:", "", ""}, new String[] {"", "", "", ""}, new Boolean[] {false, true, false, true, true, true, true, true, true, false, true});
				}
				else
				{
					this.displayShowInfo(new String[] {"Họ:", "Tên:", "Địa chỉ", "Số điện thoại:", "Giới tính:", "Năm sinh:", "", ""}, new String[] {"", "", "", ""}, new Boolean[] {false, true, true, true, true, true, true, true, true, false, true});
				}
				PersonalInfoDao.checkPersonalInfo(this.username.getText().trim(), pi);
				this.showInfoTextField1.setText(pi.getSurname());
				this.showInfoTextField2.setText(pi.getName());
				this.showInfoTextField3.setText(pi.getAddress());
				this.showInfoTextField4.setText(pi.getPhoneNumber());
				if(pi.getSex().equals("Nam") || pi.getSex().equals("Nữ"))
				{
					this.showInfoComboBox1.setSelectedItem(pi.getSex().toString());
				}
				else
				{
					this.showInfoComboBox1.setSelectedIndex(-1);
				}
				this.addYear(this.showInfoComboBox2);
				if(pi.getBirthYear().equals(""))
				{
					this.showInfoComboBox2.setSelectedIndex(-1);
					
				}
				else
				{
					this.showInfoComboBox2.setSelectedItem(pi.getBirthYear().toString());
				}
			}
		}
		if(e.getSource() == this.confirm)
		{
			if(GUI.selectedMenuItem == 1)
			{
				if(this.showInfoTextField1.getText().isBlank() || this.showInfoTextField1.getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Tên hàng không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.showInfoTextField2.getText().isBlank() || this.showInfoTextField2.getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Đơn vị tính không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.showInfoTextField3.getText().isBlank() || this.showInfoTextField3.getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Giá tiền không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.showInfoTextField4.getText().isBlank() || this.showInfoTextField4.getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Số lượng tồn không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(!this.checkItemsName(GUI.items.get(((GUI.page*9) - 9) + GUI.clickPosition).getItemsCode().trim(), this.showInfoTextField1.getText().trim()))
				{
					JOptionPane.showOptionDialog(null, "Tên mặt hàng đã trùng với mặt hàng có sẵn !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				boolean check = false;
				for(int i=0; i<this.showInfoTextField2.getText().trim().length()-1; i++)
				{
					for(int j=0; j<this.sign.length()-1; j++)
					{
						if(this.sign.charAt(j) == this.showInfoTextField2.getText().trim().charAt(i) || this.sign.toUpperCase().charAt(j) == this.showInfoTextField2.getText().trim().charAt(i))
						{
							check = true;
							break;
						}
						check = false;
					}
					if(check)
					{
						continue;
					}
					if(!((this.showInfoTextField2.getText().trim().charAt(i) >= 'a' && this.showInfoTextField2.getText().trim().charAt(i) <= 'z') || (this.showInfoTextField2.getText().trim().charAt(i) >= 'A' && this.showInfoTextField2.getText().trim().charAt(i) <= 'Z') || this.showInfoTextField2.getText().trim().charAt(i) == ' '))
					{
						JOptionPane.showOptionDialog(null, "Trong đơn vị tính không được chứa số hoặc ký tự !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
				}
				for(int i=0; i<this.showInfoTextField3.getText().trim().length()-1; i++)
				{
					if(!(this.showInfoTextField3.getText().trim().charAt(i) >= '0' && this.showInfoTextField3.getText().trim().charAt(i) <= '9'))
					{
						JOptionPane.showOptionDialog(null, "Giá tiền chỉ được chứa số và, phải lớn hơn 0 và dưới 10 tỉ đồng !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
				}
				if((float) Integer.parseInt(this.showInfoTextField3.getText().trim()) <= 0)
				{
					JOptionPane.showOptionDialog(null, "Giá tiền phải lớn hơn 0 !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.showInfoTextField3.getText().trim().length() > 10)
				{
					JOptionPane.showOptionDialog(null, "Giá tiền chỉ được phép nhập dưới 10 tỉ đồng !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				for(int i=0; i<this.showInfoTextField4.getText().trim().length()-1; i++)
				{
					if(!(this.showInfoTextField4.getText().trim().charAt(i) >= '0' && this.showInfoTextField4.getText().trim().charAt(i) <= '9'))
					{
						JOptionPane.showOptionDialog(null, "Số lượng tồn chỉ được chứa số !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
				}
				String id;
				String name;
				String unit;
				float price;
				int amount;
				Items i;
				if(!GUI.clickData)
				{
					Random rand = new Random();
					id = String.valueOf(rand.hashCode());
					name = this.showInfoTextField1.getText().trim();
					unit = this.showInfoTextField2.getText().trim().toLowerCase();
					price = (float) Long.parseLong(this.showInfoTextField3.getText().trim());
					amount = Integer.parseInt(this.showInfoTextField4.getText().trim());
					i = new Items(id, name, unit, price, amount);
					if(ItemsDao.insertItems(i))
					{
						JOptionPane.showOptionDialog(null, "Thêm mặt hàng thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						this.showInfoTextField1.setText("");
						this.showInfoTextField2.setText("");
						this.showInfoTextField3.setText("");
						this.showInfoTextField4.setText("");

					}
				}
				else
				{
					id = GUI.items.get(((GUI.page*9) - 9) + GUI.clickPosition).getItemsCode();
					name = this.showInfoTextField1.getText().trim();
					unit = this.showInfoTextField2.getText().trim().toLowerCase();
					price = (float) Long.parseLong(this.showInfoTextField3.getText().trim());
					amount = Integer.parseInt(this.showInfoTextField4.getText().trim());
					i = new Items(id, name, unit, price, amount);
					if(ItemsDao.updateItems(i))
					{
						JOptionPane.showOptionDialog(null, "Cập nhật mặt hàng thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					}
				}
			}
			if(GUI.selectedMenuItem == 2)
			{
				Locale locale = new Locale("vi", "VN");
				NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
				java.sql.Date date;
				try 
				{
					date = new java.sql.Date(new java.util.Date().getTime());
				} 
				catch (Exception ex) 
				{
					JOptionPane.showOptionDialog(null, "Đã xảy ra lỗi !", "LỖI LẤY THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				} 
				String receiptId = this.receiptIdInfo.getText().trim();
				String totalAmount = this.totalAmountInfo.getText().trim();
				String totalPayment = String.valueOf(numberFormat.format((float)Integer.parseInt(this.finalPaymentInfo.getText().trim().replace(".", ""))));
				String staffId = this.staffId.trim();
				Receipt rc = new Receipt(receiptId, Integer.parseInt(totalAmount), (float) Integer.parseInt(this.finalPaymentInfo.getText().trim().replace(".", "")), staffId, date);
				ArrayList<Receipt_detail> rcdtList = new ArrayList<Receipt_detail>();
				for(int i=0; i<this.addSuppliesCount; i++)
				{
					Receipt_detail rcdt = new Receipt_detail(this.receiptIdInfo.getText().trim(), ((JLabel) this.receiptTable.getComponent(((i+1)*9)+7-6)).getText().trim(), Integer.parseInt(this.quantityChoices.get(i).getText().trim()), (float) Integer.parseInt(this.showTotalPayment.get(i).getText().trim().replace(".", "")));
					rcdtList.add(rcdt);
				}
				if(ReceiptDao.insertReceipt(rc, rcdtList))
				{
					String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
					String month = String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1);
					String day = String.valueOf(Calendar.getInstance().get(Calendar.DAY_OF_MONTH));
					String hour = String.valueOf(Calendar.getInstance().get(Calendar.HOUR_OF_DAY));
					String minute = String.valueOf(Calendar.getInstance().get(Calendar.MINUTE));
					String second = String.valueOf(Calendar.getInstance().get(Calendar.SECOND));
					this.dayInfo.setText(Calendar.getInstance().get(Calendar.DAY_OF_MONTH) + "/" + String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "/" + Calendar.getInstance().get(Calendar.YEAR));
					this.receiptIdInfo.setText(this.staffId + year + month + day + hour + minute + second);
					this.staffInfo.setText(this.showSurname.getText().replaceFirst("Họ: ", "") + " " + this.showName.getText().replaceFirst("Tên: ", ""));
					this.totalAmountInfo.setText("0");
					this.totalPaymentInfo.setText("0");
					this.totalDiscountInfo.setText("0");
					this.finalPaymentInfo.setText("0");
					this.moneyGivenInfo.setText("");
					this.moneyReturnedInfo.setText("0");
					this.clearReceiptManage();
					JOptionPane.showOptionDialog(null, "Lập hóa đơn thành công !\nMã hóa đơn: " + receiptId + "\nTổng số mặt hàng bán: " + totalAmount + "\nTổng tiền thu: " + totalPayment + "\nMã nhân viên: " + staffId + "\nNgày lập hóa đơn: " + this.dayInfo.getText(), "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				}		
			}
			if(GUI.selectedMenuItem == 3)
			{
				if(this.showInfoTextField1.getText().isBlank() || this.showInfoTextField1.getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Không để trống các thông tin họ, tên và giới tính !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.showInfoTextField2.getText().isBlank() || this.showInfoTextField2.getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Không để trống các thông tin họ, tên và giới tính !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.showInfoComboBox1.getSelectedIndex() == -1)
				{
					JOptionPane.showOptionDialog(null, "Không để trống các thông tin họ, tên và giới tính !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.showInfoTextField4.getText().trim().length() != 0 && this.showInfoTextField4.getText().trim().length() != 10)
				{
					JOptionPane.showOptionDialog(null, "Số điện thoại phải có 10 số !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				boolean check = false;
				for(int i=0; i<this.showInfoTextField1.getText().trim().length()-1; i++)
				{
					for(int j=0; j<this.sign.length()-1; j++)
					{
						if(this.sign.charAt(j) == this.showInfoTextField1.getText().trim().charAt(i) || this.sign.toUpperCase().charAt(j) == this.showInfoTextField1.getText().trim().charAt(i))
						{
							check = true;
							break;
						}
						check = false;
					}
					if(check)
					{
						continue;
					}
					if(!((this.showInfoTextField1.getText().trim().charAt(i) >= 'a' && this.showInfoTextField1.getText().trim().charAt(i) <= 'z') || (this.showInfoTextField1.getText().trim().charAt(i) >= 'A' && this.showInfoTextField1.getText().trim().charAt(i) <= 'Z') || this.showInfoTextField1.getText().trim().charAt(i) == ' '))
					{
						JOptionPane.showOptionDialog(null, "Trong họ không được chứa số hoặc ký tự !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
				}
				for(int i=0; i<this.showInfoTextField2.getText().trim().length()-1; i++)
				{
					for(int j=0; j<this.sign.length()-1; j++)
					{
						if(this.sign.charAt(j) == this.showInfoTextField2.getText().trim().charAt(i) || this.sign.toUpperCase().charAt(j) == this.showInfoTextField2.getText().trim().charAt(i))
						{
							check = true;
							break;
						}
						check = false;
					}
					if(check)
					{
						continue;
					}
					if(!((this.showInfoTextField2.getText().trim().charAt(i) >= 'a' && this.showInfoTextField2.getText().trim().charAt(i) <= 'z') || (this.showInfoTextField2.getText().trim().charAt(i) >= 'A' && this.showInfoTextField2.getText().trim().charAt(i) <= 'Z') || this.showInfoTextField2.getText().trim().charAt(i) == ' '))
					{
						JOptionPane.showOptionDialog(null, "Trong tên không được chứa số hoặc ký tự !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
				}
				for(int i=0; i<this.showInfoTextField4.getText().trim().length()-1; i++)
				{
					if(!(this.showInfoTextField4.getText().trim().charAt(i) >= '0' && this.showInfoTextField4.getText().trim().charAt(i) <= '9'))
					{
						JOptionPane.showOptionDialog(null, "Trong số điện thoại chỉ được chứa số !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
						return;
					}
				}
				String surname = this.showInfoTextField1.getText().trim();
				String name = this.showInfoTextField2.getText().trim();
				String sex = this.showInfoComboBox1.getSelectedItem().toString();
				String address = this.showInfoTextField3.getText().trim();
				String phoneNumber = this.showInfoTextField4.getText().trim();
				String birthYear = "";
				if(this.showInfoComboBox2.getSelectedIndex() == -1)
				{
					birthYear = "";
				}
				else
				{
					birthYear = this.showInfoComboBox2.getSelectedItem().toString();
				}
				if(PersonalInfoDao.updatePersonalInfo(this.username.getText().toLowerCase().trim(), surname, name, sex, birthYear, address, phoneNumber))
				{
					JOptionPane.showOptionDialog(null, "Cập nhật thông tin cá nhân thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					this.showSurname.setText("Họ: " + this.showInfoTextField1.getText().trim());
					this.showName.setText("Tên: " + this.showInfoTextField2.getText().trim());
					this.showSex.setText("Giới tính: " + this.showInfoComboBox1.getSelectedItem().toString().trim());
					this.showInfo.setVisible(false);
					this.clear.setEnabled(false);
					this.disableShowInfo();
				}
			}
			if(GUI.selectedMenuItem == 4)
			{
				if(this.changePasswordTemp.get(0).getText().isBlank() || this.changePasswordTemp.get(0).getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Vui lòng nhập mật khẩu cũ để xác nhận !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.changePasswordTemp.get(1).getText().isBlank() || this.changePasswordTemp.get(1).getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Vui lòng nhập mật khẩu mới !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(this.changePasswordTemp.get(2).getText().isBlank() || this.changePasswordTemp.get(2).getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Vui lòng xác nhận lại mật khẩu mới !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(!this.changePasswordTemp.get(0).getText().trim().equals(this.password.getText().trim()))
				{
					JOptionPane.showOptionDialog(null, "Nhập mật khẩu cũ không chính xác !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(!this.changePasswordTemp.get(1).getText().equalsIgnoreCase(changePasswordTemp.get(2).getText()))
				{
					JOptionPane.showOptionDialog(null, "Xác nhận lại mật khẩu mới không đúng !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				if(AccountDao.updateAccount(this.username.getText().toLowerCase().trim(), changePasswordTemp.get(1).getText().trim()))
				{
					JOptionPane.showOptionDialog(null, "Cập nhật mật khẩu thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					for(JPasswordField pwd : this.changePasswordTemp)
					{
						pwd.setText("");
					}
				}	
			}
			if(GUI.selectedMenuItem == 5)
			{
				if(this.showInfoTextField1.getText().isBlank() || this.showInfoTextField1.getText().isEmpty())
				{
					JOptionPane.showOptionDialog(null, "Vui lòng nhập tên tài khoản cần reset password !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
					return;
				}
				JLabel title = new JLabel();
				JLabel toEmail = new JLabel();
				JLabel fromEmail = new JLabel();
				JLabel fromEmailPassword = new JLabel();
				JLabel subject = new JLabel();
				this.sendEmailForm.setTitle("GỬI MAIL");
				this.sendEmailForm.setIconImage(new ImageIcon("./icon/mail.png").getImage());
				this.sendEmailForm.setSize(500, 350);
				this.sendEmailForm.setResizable(false);
				this.sendEmailForm.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
				this.sendEmailForm.setLocationRelativeTo(null);
				this.sendEmailForm.setLayout(null);
				this.sendEmailForm.getContentPane().setBackground(new Color(0xbac6d9));
				this.sendEmailForm.setVisible(true);
				title.setText("NHẬP THÔNG TIN MAIL NHẬN MẬT KHẨU MỚI");
				title.setFont(new Font("Consolas", Font.BOLD, 20));
				title.setHorizontalAlignment(JLabel.CENTER);
				title.setVerticalAlignment(JLabel.CENTER);
				title.setForeground(new Color(0xd41343));
				title.setBounds(10, 10, 480, 50);
				toEmail.setText("Gửi đến email:");
				toEmail.setFont(new Font("Consolas", Font.BOLD, 15));
				toEmail.setHorizontalAlignment(JLabel.LEFT);
				toEmail.setVerticalAlignment(JLabel.CENTER);
				toEmail.setForeground(Color.black);
				toEmail.setBounds(20, 50, 200, 50);
				fromEmail.setText("Từ email:");
				fromEmail.setFont(new Font("Consolas", Font.BOLD, 15));
				fromEmail.setHorizontalAlignment(JLabel.LEFT);
				fromEmail.setVerticalAlignment(JLabel.CENTER);
				fromEmail.setForeground(Color.black);
				fromEmail.setBounds(20, 100, 200, 50);
				fromEmailPassword.setText("Mật khẩu email gửi:");
				fromEmailPassword.setFont(new Font("Consolas", Font.BOLD, 15));
				fromEmailPassword.setHorizontalAlignment(JLabel.LEFT);
				fromEmailPassword.setVerticalAlignment(JLabel.CENTER);
				fromEmailPassword.setForeground(Color.black);
				fromEmailPassword.setBounds(20, 150, 200, 50);
				subject.setText("Chủ đề:");
				subject.setFont(new Font("Consolas", Font.BOLD, 15));
				subject.setHorizontalAlignment(JLabel.LEFT);
				subject.setVerticalAlignment(JLabel.CENTER);
				subject.setForeground(Color.black);
				subject.setBounds(20, 200, 200, 50);
				this.toEmailInfo.setText("");
				this.toEmailInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				this.toEmailInfo.setBounds(220, 60, 200, 30);
				this.fromEmailInfo.setText("");
				this.fromEmailInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				this.fromEmailInfo.setBounds(220, 110, 200, 30);
				GUI.mailPassword.setText("");
				GUI.mailPassword.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				GUI.mailPassword.setBounds(220, 160, 200, 30);
				this.subjectInfo.setText("");
				this.subjectInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				this.subjectInfo.setBounds(220, 210, 200, 30);
				this.sendEmail.setText("Gửi email");
				this.sendEmail.setFont(new Font("Consolas", Font.BOLD, 15));
				this.sendEmail.setForeground(Color.black);
				this.sendEmail.setBackground(new Color(0xa3b4d6));
				this.sendEmail.setBorder(BorderFactory.createEtchedBorder(Color.gray, new Color(0xa3b4d6)));
				this.sendEmail.setFocusable(false);
				this.sendEmail.addActionListener(this);
				this.sendEmail.setBounds(50, 270, 100, 30);
				this.clearEmail.setText("Làm mới");
				this.clearEmail.setFont(new Font("Consolas", Font.BOLD, 15));
				this.clearEmail.setForeground(Color.black);
				this.clearEmail.setBackground(new Color(0xa3b4d6));
				this.clearEmail.setBorder(BorderFactory.createEtchedBorder(Color.gray, new Color(0xa3b4d6)));
				this.clearEmail.setFocusable(false);
				this.clearEmail.addActionListener(this);
				this.clearEmail.setBounds(200, 270, 100, 30);
				this.closeEmail.setText("Hủy bỏ");
				this.closeEmail.setFont(new Font("Consolas", Font.BOLD, 15));
				this.closeEmail.setForeground(Color.black);
				this.closeEmail.setBackground(new Color(0xa3b4d6));
				this.closeEmail.setBorder(BorderFactory.createEtchedBorder(Color.gray, new Color(0xa3b4d6)));
				this.closeEmail.setFocusable(false);
				this.closeEmail.addActionListener(this);
				this.closeEmail.setBounds(350, 270, 100, 30);
				this.sendEmailForm.add(title);
				this.sendEmailForm.add(toEmail);
				this.sendEmailForm.add(fromEmail);
				this.sendEmailForm.add(fromEmailPassword);
				this.sendEmailForm.add(subject);
				this.sendEmailForm.add(this.toEmailInfo);
				this.sendEmailForm.add(this.fromEmailInfo);
				this.sendEmailForm.add(GUI.mailPassword);
				this.sendEmailForm.add(this.subjectInfo);
				this.sendEmailForm.add(this.sendEmail);
				this.sendEmailForm.add(this.clearEmail);
				this.sendEmailForm.add(this.closeEmail);
			}
		}
		if(e.getSource() == this.sendEmail)
		{
			String newPassword = String.valueOf(new Random().hashCode());
			int check = AccountDao.resetPassword(this.showInfoTextField1.getText().trim(), newPassword);
			if(check == 1)
			{
				if(this.sendEmail(newPassword.trim()))
				{
					JOptionPane.showOptionDialog(null, "Reset mật khẩu và gửi mail thành công !", "HỆ THỐNG", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				}
			}
			else if(check == 2)
			{
				JOptionPane.showOptionDialog(null, "Tên tài khoản không đúng !", "LỖI ĐĂNG NHẬP", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
			}
			return;
		}
		if(e.getSource() == this.clearEmail)
		{
			this.toEmailInfo.setText("");
			this.fromEmailInfo.setText("");
			GUI.mailPassword.setText("");
			this.subjectInfo.setText("");
		}
		if(e.getSource() == this.closeEmail)
		{
			int choice = JOptionPane.showOptionDialog(null, "Mật khẩu sẽ không được reset nếu hủy bỏ !\nChắc chắn hủy bỏ ?", "HỆ THỐNG", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null, new String[]{"Có", "Không"}, 1);
			if(choice == 0)
			{
				this.sendEmailForm.dispose();
				return;
			}
		}
		if(e.getSource() == this.exportFile)
		{
			if(this.headerInfo.getText().isBlank() || this.headerInfo.getText().isEmpty())
			{
				JOptionPane.showOptionDialog(null, "Tiêu đề không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			if(this.staffNameInfo.getText().isBlank() || this.staffNameInfo.getText().isEmpty())
			{
				JOptionPane.showOptionDialog(null, "Họ tên nhân viên không được để trống !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
				return;
			}
			this.exportReport();
		}
		if(e.getSource() == this.asc)
		{
			this.sort = 0;
			this.resetData();
			if(GUI.selectedMenuItem == 1)
			{
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Đơn vị tính", "Giá tiền", "Số lượng tồn"}, this.getListByType(1, this.sort));
			}
			else if(GUI.selectedMenuItem == 2)
			{
				this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
			}
			else if(GUI.selectedMenuItem == 6)
			{
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"}, this.getListByType(2, this.sort));
			}
			else if(GUI.selectedMenuItem == 7)
			{
				this.displayData(new String[] {"STT", "Nhân viên", "Tổng hóa đơn lập", "Tổng mặt hàng bán", "Tổng doanh thu", "Trong tháng " +  String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "(tháng hiện tại)"}, this.getListByType(4, this.sort));this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"}, this.getListByType(4, this.sort));
			}		
		}
		if(e.getSource() == this.desc)
		{
			this.sort = 1;
			this.resetData();
			if(GUI.selectedMenuItem == 1)
			{
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Đơn vị tính", "Giá tiền", "Số lượng tồn"}, this.getListByType(1, this.sort));
			}
			else if(GUI.selectedMenuItem == 2)
			{
				this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
			}
			else if(GUI.selectedMenuItem == 6)
			{
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"}, this.getListByType(2, this.sort));
			}
			else if(GUI.selectedMenuItem == 7)
			{
				this.displayData(new String[] {"STT", "Nhân viên", "Tổng hóa đơn lập", "Tổng mặt hàng bán", "Tổng doanh thu", "Trong tháng " +  String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "(tháng hiện tại)"}, this.getListByType(4, this.sort));this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"}, this.getListByType(4, this.sort));
			}	
		}
		if(e.getSource() == this.pageLeft)
		{
			this.movePage(0);
		}
		if(e.getSource() == this.pageRight)
		{
			this.movePage(1);
		}
		if(GUI.selectedMenuItem == 2 && this.itemNamesChoices.size() != 0)
		{
			for(int i=0; i<this.itemNamesChoices.size(); i++)
			{
				if(e.getSource() == this.itemNamesChoices.get(i))
				{
					for(String name : this.suppliesNames)
					{
						if(this.itemNamesChoices.get(i).getSelectedItem().toString().equalsIgnoreCase(name))
						{
							JOptionPane.showOptionDialog(null, "Mặt hàng này đã được chọn phía trên nên không thể chọn lại !", "LỖI NHẬP THÔNG TIN", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE, null, new String[]{"Xác nhận"}, 0);
							this.suppliesNames[i] = null;
							this.itemNamesChoices.get(i).setSelectedIndex(-1);
							return;
						}	
					}
					Locale locale = new Locale("vi", "VN");
					NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
					JLabel suppliesId = (JLabel) this.receiptTable.getComponent(((i+1)*9)+7-6);
					JLabel suppliesUnit = (JLabel) this.receiptTable.getComponent(((i+1)*9)+7-5);
					JLabel suppliesPrice = (JLabel) this.receiptTable.getComponent(((i+1)*9)+7-4);
					suppliesId.setText(GUI.items.get(this.itemNamesChoices.get((i+1)-1).getSelectedIndex()).getItemsCode());
					suppliesUnit.setText(GUI.items.get(this.itemNamesChoices.get((i+1)-1).getSelectedIndex()).getUnit());
					suppliesPrice.setText(String.valueOf(numberFormat.format(GUI.items.get(this.itemNamesChoices.get(i).getSelectedIndex()).getPrice())));
					this.suppliesNames[i] = GUI.items.get(this.itemNamesChoices.get(i).getSelectedIndex()).getItemsName();
					return;
				}
			}
		}
		if(e.getSource() == this.suppliesManage)
		{
			this.sort = 0;
			GUI.page = 1;
			GUI.items.clear();
			if(ItemsDao.getItems(GUI.items))
			{
				this.clearReceiptManage();
				this.clearChangePassword();
				this.resetWorkSpace();
				this.enableAll();
				this.resetData();
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Đơn vị tính", "Giá tiền", "Số lượng tồn"}, this.getListByType(1, this.sort));
				GUI.searchInfo.setText("Nhập tên mặt hàng ở đây");
			}
			GUI.selectedMenuItem = 1;
		}
		if(e.getSource() == this.suppliesStatistics)
		{
			this.sort = 0;
			GUI.page = 1;
			this.itemStatistics.clear();
			if(ItemStatisticsDao.getItems(this.itemStatistics))
			{
				this.clearReceiptManage();
				this.clearChangePassword();
				this.resetWorkSpace();
				this.enableAll();
				this.resetData();
				this.displayData(new String[] {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"}, this.getListByType(2, this.sort));
				this.showInfo.setVisible(false);
				this.add.setEnabled(false);
				this.edit.setEnabled(false);
				this.delete.setEnabled(false);
				GUI.searchInfo.setText("Nhập tên mặt hàng ở đây");
			}
			GUI.selectedMenuItem = 6;
		}
		if(e.getSource() == this.printSuppliesStatistics)
		{
			this.itemStatistics.clear();
			if(ItemStatisticsDao.getItems(this.itemStatistics))
			{
				Locale locale = new Locale("vi", "VN");
				NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
				String[] headerName = {"STT", "Mã mặt hàng", "Tên mặt hàng", "Số lượng đã bán", "Giá tiền hiện tại", "Tổng doanh thu"};
				String [][] dataPreview = new String [this.itemStatistics.size()+4][6];
				JLabel header = new JLabel();
				JLabel staffName = new JLabel();
				JLabel dayExport = new JLabel();
				JLabel preview = new JLabel();
				JScrollPane scrollPane;
				for(int i=0; i<this.itemStatistics.size(); i++)
				{
					dataPreview[i][0] = String.valueOf(i+1);
					dataPreview[i][1] = this.itemStatistics.get(i).getItemsCode();
					dataPreview[i][2] = this.itemStatistics.get(i).getItemsName();
					dataPreview[i][3] = String.valueOf(this.itemStatistics.get(i).getQuantitySold());
					dataPreview[i][4] = String.valueOf(numberFormat.format(this.itemStatistics.get(i).getPrice()));
					dataPreview[i][5] = String.valueOf(numberFormat.format(this.itemStatistics.get(i).getTotalRevenue()));
				}
				this.exportItemStatisticsForm.setTitle("XUẤT BÁO CÁO EXCEL");
				this.exportItemStatisticsForm.setIconImage(new ImageIcon("./icon/excel.png").getImage());
				this.exportItemStatisticsForm.setSize(1050, 500);
				this.exportItemStatisticsForm.setResizable(false);
				this.exportItemStatisticsForm.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
				this.exportItemStatisticsForm.setLocationRelativeTo(null);
				this.exportItemStatisticsForm.setLayout(null);
				this.exportItemStatisticsForm.getContentPane().setBackground(new Color(0x09822e));
				this.exportItemStatisticsForm.setVisible(true);
				header.setText("Tiêu đề:");
				header.setFont(new Font("Consolas", Font.BOLD, 15));
				header.setHorizontalAlignment(JLabel.LEFT);
				header.setVerticalAlignment(JLabel.CENTER);
				header.setForeground(Color.white);
				header.setBounds(10, 10, 200, 30);
				staffName.setText("Họ tên nhân viên:");
				staffName.setFont(new Font("Consolas", Font.BOLD, 15));
				staffName.setHorizontalAlignment(JLabel.LEFT);
				staffName.setVerticalAlignment(JLabel.CENTER);
				staffName.setForeground(Color.white);
				staffName.setBounds(10, 40, 200, 30);
				dayExport.setText("Ngày xuất:");
				dayExport.setFont(new Font("Consolas", Font.BOLD, 15));
				dayExport.setHorizontalAlignment(JLabel.LEFT);
				dayExport.setVerticalAlignment(JLabel.CENTER);
				dayExport.setForeground(Color.white);
				dayExport.setBounds(10, 70, 200, 30);
				preview.setText("Dữ liệu xem trước:");
				preview.setFont(new Font("Consolas", Font.BOLD, 15));
				preview.setHorizontalAlignment(JLabel.LEFT);
				preview.setVerticalAlignment(JLabel.CENTER);
				preview.setForeground(Color.yellow);
				preview.setBounds(10, 100, 200, 30);
				this.headerInfo.setText("");
				this.headerInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				this.headerInfo.setBounds(220, 10, 400, 25);
				this.staffNameInfo.setText("");
				this.staffNameInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				this.staffNameInfo.setBounds(220, 40, 400, 25);
				this.dayExportInfo.setText(Calendar.getInstance().get(Calendar.DAY_OF_MONTH) + "/" + String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "/" + Calendar.getInstance().get(Calendar.YEAR));
				this.dayExportInfo.setEditable(false);
				this.dayExportInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				this.dayExportInfo.setBounds(220, 70, 400, 25);
				this.reportData = new JTable(dataPreview, headerName) 
				{
					private static final long serialVersionUID = 1L;
					public boolean editCellAt(int row, int column, java.util.EventObject e) 
			         {
			             return false;
			         }
				};
				scrollPane = new JScrollPane(this.reportData);
				scrollPane.setBounds(0, 130, 1040, 400);
				this.exportFile.setText("Xuất báo cáo");
				this.exportFile.setFont(new Font("Consolas", Font.BOLD, 15));
				this.exportFile.setForeground(Color.black);
				this.exportFile.setBackground(new Color(0xbcc2b4));
				this.exportFile.setBorder(BorderFactory.createEtchedBorder(Color.gray, new Color(0xa3b4d6)));
				this.exportFile.setFocusable(false);
				this.exportFile.addActionListener(this);
				this.exportFile.setBounds(910, 100, 120, 25);
				this.exportItemStatisticsForm.add(header);
				this.exportItemStatisticsForm.add(staffName);
				this.exportItemStatisticsForm.add(dayExport);
				this.exportItemStatisticsForm.add(preview);
				this.exportItemStatisticsForm.add(this.headerInfo);
				this.exportItemStatisticsForm.add(this.staffNameInfo);
				this.exportItemStatisticsForm.add(this.dayExportInfo);;
				this.exportItemStatisticsForm.add(scrollPane);
				this.exportItemStatisticsForm.add(this.exportFile);
			}
		}
		if(e.getSource() == this.receiptManage)
		{
			this.sort = 0;
			GUI.page = 1;
			GUI.receipts.clear();
			this.receiptStaffName.clear();
			if(this.staffId.trim().equalsIgnoreCase("sa"))
			{
				if(ReceiptDao.getReceipt(GUI.receipts, this.receiptStaffName) && ItemsDao.getItems(GUI.items))
				{
					this.clearReceiptManage();
					this.clearChangePassword();
					this.resetWorkSpace();
					this.enableAll();
					this.edit.setEnabled(false);
					this.resetData();
					this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
					GUI.searchInfo.setText("Nhập mã hóa đơn ở đây");
				}
			}
			else
			{
				if(ReceiptDao.getReceiptByIDstaff(this.staffId.trim(), GUI.receipts, this.receiptStaffName) && ItemsDao.getItems(GUI.items))
				{
					this.clearReceiptManage();
					this.clearChangePassword();
					this.resetWorkSpace();
					this.enableAll();
					this.edit.setEnabled(false);
					this.delete.setEnabled(false);
					this.resetData();
					this.displayData(new String[] {"STT", "Mã hóa đơn", "Số lượng mặt hàng", "Tổng trị giá", "Nhân viên lập", "Ngày lập"}, this.getListByType(3, this.sort));
					GUI.searchInfo.setText("Nhập mã hóa đơn ở đây");
				}
			}
			GUI.selectedMenuItem = 2;
		}
		if(e.getSource() == this.receiptStatistics)
		{
			this.sort = 0;
			GUI.page = 1;
			this.receiptsStatistics.clear();
			if(Receipt_StatisticsDao.getReceiptsStatistics(this.receiptsStatistics))
			{
				this.clearReceiptManage();
				this.clearChangePassword();
				this.resetWorkSpace();
				this.enableAll();
				this.resetData();
				this.displayData(new String[] {"STT", "Nhân viên", "Tổng hóa đơn lập", "Tổng mặt hàng bán", "Tổng doanh thu", "Trong tháng " +  String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "(tháng hiện tại)"}, this.getListByType(4, this.sort));
				this.showInfo.setVisible(false);
				this.add.setEnabled(false);
				this.edit.setEnabled(false);
				this.delete.setEnabled(false);
				GUI.searchInfo.setText("Nhập họ tên nhân viên ở đây");
			}
			GUI.selectedMenuItem = 7;
			
		}
		if(e.getSource() == this.printReceiptStatistics)
		{
			this.receiptsStatistics.clear();
			if(Receipt_StatisticsDao.getReceiptsStatistics(this.receiptsStatistics))
			{
				Locale locale = new Locale("vi", "VN");
				NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
				String[] headerName = {"STT", "Nhân viên", "Tổng hóa đơn lập", "Tổng mặt hàng bán", "Tổng doanh thu", "Trong tháng " +  String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "(tháng hiện tại)"};
				String [][] dataPreview = new String [this.receiptsStatistics.size()+4][6];
				JLabel header = new JLabel();
				JLabel staffName = new JLabel();
				JLabel dayExport = new JLabel();
				JLabel preview = new JLabel();
				JScrollPane scrollPane;
				for(int i=0; i<this.receiptsStatistics.size(); i++)
				{
					dataPreview[i][0] = String.valueOf(i+1);
					dataPreview[i][1] = this.receiptsStatistics.get(i).getFullName() + " (" + this.receiptsStatistics.get(i).getIdStaff() + ")";
					dataPreview[i][2] = String.valueOf(this.receiptsStatistics.get(i).getSumOfReceipt());
					dataPreview[i][3] = String.valueOf(this.receiptsStatistics.get(i).getSumOfGoods());
					dataPreview[i][4] = String.valueOf(numberFormat.format(this.receiptsStatistics.get(i).getTotalValues()));
					dataPreview[i][5] = String.valueOf(numberFormat.format(this.receiptsStatistics.get(i).getTotalValuesMoon()));
				}
				this.exportReceiptStatisticsForm.setTitle("XUẤT BÁO CÁO EXCEL");
				this.exportReceiptStatisticsForm.setIconImage(new ImageIcon("./icon/excel.png").getImage());
				this.exportReceiptStatisticsForm.setSize(1050, 500);
				this.exportReceiptStatisticsForm.setResizable(false);
				this.exportReceiptStatisticsForm.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
				this.exportReceiptStatisticsForm.setLocationRelativeTo(null);
				this.exportReceiptStatisticsForm.setLayout(null);
				this.exportReceiptStatisticsForm.getContentPane().setBackground(new Color(0x09822e));
				this.exportReceiptStatisticsForm.setVisible(true);
				header.setText("Tiêu đề:");
				header.setFont(new Font("Consolas", Font.BOLD, 15));
				header.setHorizontalAlignment(JLabel.LEFT);
				header.setVerticalAlignment(JLabel.CENTER);
				header.setForeground(Color.white);
				header.setBounds(10, 10, 200, 30);
				staffName.setText("Họ tên nhân viên:");
				staffName.setFont(new Font("Consolas", Font.BOLD, 15));
				staffName.setHorizontalAlignment(JLabel.LEFT);
				staffName.setVerticalAlignment(JLabel.CENTER);
				staffName.setForeground(Color.white);
				staffName.setBounds(10, 40, 200, 30);
				dayExport.setText("Ngày xuất:");
				dayExport.setFont(new Font("Consolas", Font.BOLD, 15));
				dayExport.setHorizontalAlignment(JLabel.LEFT);
				dayExport.setVerticalAlignment(JLabel.CENTER);
				dayExport.setForeground(Color.white);
				dayExport.setBounds(10, 70, 200, 30);
				preview.setText("Dữ liệu xem trước:");
				preview.setFont(new Font("Consolas", Font.BOLD, 15));
				preview.setHorizontalAlignment(JLabel.LEFT);
				preview.setVerticalAlignment(JLabel.CENTER);
				preview.setForeground(Color.yellow);
				preview.setBounds(10, 100, 200, 30);
				this.headerInfo.setText("");
				this.headerInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				this.headerInfo.setBounds(220, 10, 400, 25);
				this.staffNameInfo.setText("");
				this.staffNameInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				this.staffNameInfo.setBounds(220, 40, 400, 25);
				this.dayExportInfo.setText(Calendar.getInstance().get(Calendar.DAY_OF_MONTH) + "/" + String.valueOf(Calendar.getInstance().get(Calendar.MONTH)+1) + "/" + Calendar.getInstance().get(Calendar.YEAR));
				this.dayExportInfo.setEditable(false);
				this.dayExportInfo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
				this.dayExportInfo.setBounds(220, 70, 400, 25);
				this.reportData = new JTable(dataPreview, headerName)
				{
					private static final long serialVersionUID = 1L;
					public boolean editCellAt(int row, int column, java.util.EventObject e) 
			        {
			             return false;
			        }
				};
				scrollPane = new JScrollPane(this.reportData);
				scrollPane.setBounds(0, 130, 1040, 400);
				this.exportFile.setText("Xuất báo cáo");
				this.exportFile.setFont(new Font("Consolas", Font.BOLD, 15));
				this.exportFile.setForeground(Color.black);
				this.exportFile.setBackground(new Color(0xbcc2b4));
				this.exportFile.setBorder(BorderFactory.createEtchedBorder(Color.gray, new Color(0xa3b4d6)));
				this.exportFile.setFocusable(false);
				this.exportFile.addActionListener(this);
				this.exportFile.setBounds(910, 100, 120, 25);
				this.exportReceiptStatisticsForm.add(header);
				this.exportReceiptStatisticsForm.add(staffName);
				this.exportReceiptStatisticsForm.add(dayExport);
				this.exportReceiptStatisticsForm.add(preview);
				this.exportReceiptStatisticsForm.add(this.headerInfo);
				this.exportReceiptStatisticsForm.add(this.staffNameInfo);
				this.exportReceiptStatisticsForm.add(this.dayExportInfo);;
				this.exportReceiptStatisticsForm.add(scrollPane);
				this.exportReceiptStatisticsForm.add(this.exportFile);
			}
		}
		if(e.getSource() == this.personalInfo)
		{
			PersonalInfo pi = new PersonalInfo();
			String surname = "";
			String name = "";
			String address = "";
			String phoneNumber = "";
			this.hideData();
			this.clearReceiptManage();
			this.resetWorkSpace();
			PersonalInfoDao.checkPersonalInfo(this.username.getText().trim(), pi);
			surname = pi.getSurname();
			name = pi.getName();
			address = pi.getAddress();
			phoneNumber = pi.getPhoneNumber();
			if(pi.getSex().equals("Nam") || pi.getSex().equals("Nữ"))
			{
				this.showInfoComboBox1.setSelectedItem(pi.getSex().toString());
			}
			else
			{
				this.showInfoComboBox1.setSelectedIndex(-1);
			}
			this.addYear(this.showInfoComboBox2);
			if(pi.getBirthYear().equals(""))
			{
				this.showInfoComboBox2.setSelectedIndex(-1);
				
			}
			else
			{
				this.showInfoComboBox2.setSelectedItem(pi.getBirthYear().toString());
			}
			this.disableShowInfo();
			this.edit.setEnabled(true);
			GUI.selectedMenuItem = 3;
			if(!this.username.getText().trim().equalsIgnoreCase("sa"))
			{
				this.displayShowInfo(new String[] {"Họ:", "Tên:", "Địa chỉ", "Số điện thoại:", "Giới tính:", "Năm sinh:", "", ""}, new String[] {surname, name, address, phoneNumber}, new Boolean[] {false, true, false, true, true, true, true, true, true, false, true});
			}
			else
			{
				this.displayShowInfo(new String[] {"Họ:", "Tên:", "Địa chỉ", "Số điện thoại:", "Giới tính:", "Năm sinh:", "", ""}, new String[] {surname, name, address, phoneNumber}, new Boolean[] {false, true, true, true, true, true, true, true, true, false, true});
			}
		}
		if(e.getSource() == this.logout)
		{
			GUI.items.clear();
			this.resetData();
			this.hideData();
			this.clearReceiptManage();
			this.clearChangePassword();
			this.showHomePage();
			this.selectedMenu = 0;
		}
	}
	@Override
	public void keyTyped(KeyEvent e) {}
	@Override
	public void keyPressed(KeyEvent e) {}
	@Override
	public void keyReleased(KeyEvent e) 
	{
		if(e.isActionKey() || e.isAltDown() || e.isAltGraphDown() || e.isConsumed() || e.isControlDown() || e.isMetaDown() || e.isShiftDown())
		{
			return;
		}
		if(e.getSource() == this.createSurname)
		{ 
			for(int i=0; i< this.sign.length(); i++)
			{
				if(this.sign.charAt(i) == e.getKeyChar() || this.sign.toUpperCase().charAt(i) == e.getKeyChar())
				{
					return;
				}
			}
			if(!((e.getKeyChar() >= 'a' && e.getKeyChar() <= 'z') || (e.getKeyChar() >= 'A' && e.getKeyChar() <= 'Z') || e.getKeyCode() == 8 || e.getKeyCode() == 16 || e.getKeyCode() == 17 || e.getKeyCode() == 18 || e.getKeyCode() == 32))
			{
				if(this.createSurname.getText().length() == 0)
				{
					this.createSurname.setText("");
				}
				else
				{
					String temp = this.createSurname.getText().substring(0, this.createSurname.getText().length()-1);
					this.createSurname.setText(temp);
				}
			}
		}
		if(e.getSource() == this.createName)
		{ 
			for(int i=0; i< this.sign.length(); i++)
			{
				if(this.sign.charAt(i) == e.getKeyChar() || this.sign.toUpperCase().charAt(i) == e.getKeyChar())
				{
					return;
				}
			}
			if(!((e.getKeyChar() >= 'a' && e.getKeyChar() <= 'z') || (e.getKeyChar() >= 'A' && e.getKeyChar() <= 'Z') || e.getKeyCode() == 8 || e.getKeyCode() == 16 || e.getKeyCode() == 17 || e.getKeyCode() == 18 || e.getKeyCode() == 32))
			{
				if(this.createName.getText().length() == 0)
				{
					this.createName.setText("");
				}
				else
				{
					String temp = this.createName.getText().substring(0, this.createName.getText().length()-1);
					this.createName.setText(temp);
				}
			}
		}
		
		if(e.getSource() == this.createPhoneNumber)
		{ 
			if(!((e.getKeyChar() >= '0' && e.getKeyChar() <= '9') || e.getKeyCode() == 8 || e.getKeyCode() == 16 || e.getKeyCode() == 17 || e.getKeyCode() == 18 || e.getKeyCode() == 32))
			{
				if(this.createPhoneNumber.getText().length() == 0)
				{
					this.createPhoneNumber.setText("");
				}
				else
				{
					String temp = this.createPhoneNumber.getText().substring(0, this.createPhoneNumber.getText().length()-1);
					this.createPhoneNumber.setText(temp);
				}
			}
		}
		if(e.getSource() == this.showInfoTextField2 && GUI.selectedMenuItem == 1)
		{ 
			for(int i=0; i< this.sign.length(); i++)
			{
				if(this.sign.charAt(i) == e.getKeyChar() || this.sign.toUpperCase().charAt(i) == e.getKeyChar())
				{
					return;
				}
			}
			if(!((e.getKeyChar() >= 'a' && e.getKeyChar() <= 'z') || (e.getKeyChar() >= 'A' && e.getKeyChar() <= 'Z') || e.getKeyCode() == 8 || e.getKeyCode() == 16 || e.getKeyCode() == 17 || e.getKeyCode() == 18 || e.getKeyCode() == 32))
			{
				if(this.showInfoTextField2.getText().length() == 0)
				{
					this.showInfoTextField2.setText("");
				}
				else
				{
					String temp = this.showInfoTextField2.getText().substring(0, this.showInfoTextField2.getText().length()-1);
					this.showInfoTextField2.setText(temp);
				}
			}
		}
		if(e.getSource() == this.showInfoTextField3 && GUI.selectedMenuItem == 1)
		{ 
			if(!((e.getKeyChar() >= '0' && e.getKeyChar() <= '9') || e.getKeyCode() == 8 || e.getKeyCode() == 16 || e.getKeyCode() == 17 || e.getKeyCode() == 18 || e.getKeyCode() == 32))
			{
				if(this.showInfoTextField3.getText().length() == 0)
				{
					this.showInfoTextField3 .setText("");
				}
				else
				{
					String temp = this.showInfoTextField3.getText().substring(0, this.showInfoTextField3.getText().length()-1);
					this.showInfoTextField3.setText(temp);
				}
			}
		}
		if(e.getSource() == this.showInfoTextField4 && GUI.selectedMenuItem == 1)
		{ 
			if(!((e.getKeyChar() >= '0' && e.getKeyChar() <= '9') || e.getKeyCode() == 8 || e.getKeyCode() == 16 || e.getKeyCode() == 17 || e.getKeyCode() == 18 || e.getKeyCode() == 32))
			{
				if(this.showInfoTextField4.getText().length() == 0)
				{
					this.showInfoTextField4 .setText("");
				}
				else
				{
					String temp = this.showInfoTextField4.getText().substring(0, this.showInfoTextField4.getText().length()-1);
					this.showInfoTextField4.setText(temp);
				}
			}
		}
		if(e.getSource() == this.showInfoTextField1 && GUI.selectedMenuItem == 3)
		{ 
			for(int i=0; i< this.sign.length(); i++)
			{
				if(this.sign.charAt(i) == e.getKeyChar() || this.sign.toUpperCase().charAt(i) == e.getKeyChar())
				{
					return;
				}
			}
			if(!((e.getKeyChar() >= 'a' && e.getKeyChar() <= 'z') || (e.getKeyChar() >= 'A' && e.getKeyChar() <= 'Z') || e.getKeyCode() == 8 || e.getKeyCode() == 16 || e.getKeyCode() == 17 || e.getKeyCode() == 18 || e.getKeyCode() == 32))
			{
				if(this.showInfoTextField1.getText().length() == 0)
				{
					this.showInfoTextField1.setText("");
				}
				else
				{
					String temp = this.showInfoTextField1.getText().substring(0, this.showInfoTextField1.getText().length()-1);
					this.showInfoTextField1.setText(temp);
				}
			}
		}
		if(e.getSource() == this.showInfoTextField2 && GUI.selectedMenuItem == 3)
		{ 
			for(int i=0; i< this.sign.length(); i++)
			{
				if(this.sign.charAt(i) == e.getKeyChar() || this.sign.toUpperCase().charAt(i) == e.getKeyChar())
				{
					return;
				}
			}
			if(!((e.getKeyChar() >= 'a' && e.getKeyChar() <= 'z') || (e.getKeyChar() >= 'A' && e.getKeyChar() <= 'Z') || e.getKeyCode() == 8 || e.getKeyCode() == 16 || e.getKeyCode() == 17 || e.getKeyCode() == 18 || e.getKeyCode() == 32))
			{
				if(this.showInfoTextField2.getText().length() == 0)
				{
					this.showInfoTextField2.setText("");
				}
				else
				{
					String temp = this.showInfoTextField2.getText().substring(0, this.showInfoTextField2.getText().length()-1);
					this.showInfoTextField2.setText(temp);
				}
			}
		}
		if(e.getSource() == this.showInfoTextField4 && GUI.selectedMenuItem == 3)
		{ 
			if(!((e.getKeyChar() >= '0' && e.getKeyChar() <= '9') || e.getKeyCode() == 8 || e.getKeyCode() == 16 || e.getKeyCode() == 17 || e.getKeyCode() == 18 || e.getKeyCode() == 32))
			{
				if(this.showInfoTextField4.getText().length() == 0)
				{
					this.showInfoTextField4 .setText("");
				}
				else
				{
					String temp = this.showInfoTextField4.getText().substring(0, this.showInfoTextField4.getText().length()-1);
					this.showInfoTextField4.setText(temp);
				}
			}
		}
	}
}