package nceh.ops;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import nceh.utilities.MySqlConnection;

public class OrderImpl implements OrdServices{
	static List<Order> olist = new ArrayList ();
    Scanner sc=new Scanner(System.in);
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		OrderImpl o = new OrderImpl();
		o.ordadd();
	    o.display();
//	    Order o1 = o.ordsearch(12);
//	    if(o1!=null)
//	    {
//	    	System.out.println(o1);
//	    }
//	    else
//	    {
//		System.out.println("order not found");
//	    }

	}

	@Override
	public void ordadd() throws ClassNotFoundException, SQLException {
		Connection conn=MySqlConnection.getConnection();
		String sqlinsr="insert into orders values(?,?,?,?)";
		PreparedStatement st=conn.prepareStatement(sqlinsr);
		System.out.println("Enter the order Id");
		int ordid=sc.nextInt();
		System.out.println("Enter the order Date");
		String orddate=sc.next();
		System.out.println("Enter the order qty");
		int ordqty=sc.nextInt();
		System.out.println("Enter the Product Id");
		int prdid=sc.nextInt();
		st.setInt(1, ordid);
		st.setString(2, orddate);
		st.setInt(3, ordqty);
		st.setInt(4, prdid);
		st.executeUpdate();
		System.out.println("Order details added");
	}

//	@Override
//	public Order ordsearch(int ordId) {
//		for(Order o:olist)
//		{
//			if(o.getOrdId()==ordId)
//				return o;
//		}
//		return null;
//	}
void getResult() throws ClassNotFoundException, SQLException {
    	
    	Connection conn = MySqlConnection.getConnection();
    	String sql = "select * from orders where ordid = ?";
    	System.out.println("enter the order id");
    	int ordid = sc.nextInt();
    	PreparedStatement st = conn.prepareStatement(sql);
    	st.setInt(1, ordid);
//    	ResultSet res = st.executeQuery();
    	st.executeUpdate();
}
//	@Override
//	public void display() {
//		System.out.println();

//		
//	}
void getResult1() throws ClassNotFoundException, SQLException {
	
	Connection conn = MySqlConnection.getConnection();
	String sql = "delete from orders where ordid = ?";
	System.out.println("enter the order id");
	int ordid = sc.nextInt();
	PreparedStatement st = conn.prepareStatement(sql);
	st.setInt(1, ordid);
//	ResultSet res = st.executeQuery();
	st.executeUpdate();
}
//
//	@Override
//	public void deleteord(int ordId) {
//		// TODO Auto-generated method stub
//		
//	}
//
//	@Override
//	public Order ordsearch(int ordId) {
//		// TODO Auto-generated method stub
//		return null;
//	}

@Override
public Order ordsearch(int ordId) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public void display() {
	// TODO Auto-generated method stub
	
}

@Override
public void deleteord(int ordId) {
	// TODO Auto-generated method stub
	
}

}



