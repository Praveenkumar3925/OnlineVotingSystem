import java.io.*;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException{

String username=req.getParameter("username");
String password=req.getParameter("password");

try{

Connection con=DBConnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"SELECT * FROM voters WHERE username=? AND password=?");

ps.setString(1,username);
ps.setString(2,password);

ResultSet rs=ps.executeQuery();

if(rs.next()){

boolean voted=rs.getBoolean("has_voted");

if(voted){

// already voted
res.sendRedirect("alreadyVoted.html");

}else{

// store voter id in session
req.getSession().setAttribute("voterId",rs.getInt("voter_id"));

// go to voting page
res.sendRedirect("vote.html");

}

}else{

// invalid login
res.sendRedirect("invalidLogin.html");

}

}catch(Exception e){
e.printStackTrace();
}

}
}