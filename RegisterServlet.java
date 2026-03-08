import java.io.*;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@javax.servlet.annotation.WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException{

String username=req.getParameter("username");
String password=req.getParameter("password");

try{

Connection con=DBConnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"insert into voters(username,password) values(?,?)");

ps.setString(1,username);
ps.setString(2,password);

ps.executeUpdate();

res.sendRedirect("success.html");

}catch(Exception e){
e.printStackTrace();
}

}
}