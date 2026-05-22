import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Model {
	Connection con=null;
	PreparedStatement pst=null;
private String uname;
private String email;
private String upass;
private String ucity;
private int rowsAffected;
public String getUname() {
	return uname;
}
public void setUname(String uname) {
	this.uname = uname;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getUpass() {
	return upass;
}
public void setUpass(String upass) {
	this.upass = upass;
}
public String getUcity() {
	return ucity;
}
public void setUcity(String ucity) {
	this.ucity = ucity;
}
public int register() {
	try {
		 con=JavaUtil.getConnection();
	
	
	String sql="insert into user_info (uname,upass,email,ucity) values(?,?,?,?)";
	
		pst = con.prepareStatement(sql);
	 pst.setString(1, uname);
	 pst.setString(2, upass);
	 pst.setString(3, email);
	 pst.setString(4, ucity);
		 rowsAffected =pst.executeUpdate();
		
		
		JavaUtil.closeConnection(con, pst);
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return rowsAffected;
	

}
}
