import java.io.*;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/VoteServlet")
public class VoteServlet extends HttpServlet {

protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException{

HttpSession session=req.getSession();

Integer voterId=(Integer)session.getAttribute("voterId");

if(voterId==null){
res.sendRedirect("login.html");
return;
}

int candidateId=Integer.parseInt(req.getParameter("candidate"));

try{

Connection con=DBConnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"insert into votes(voter_id,candidate_id) values(?,?)");

ps.setInt(1,voterId);
ps.setInt(2,candidateId);

ps.executeUpdate();

PreparedStatement ps2=con.prepareStatement(
"update voters set has_voted=1 where voter_id=?");

ps2.setInt(1,voterId);

ps2.executeUpdate();

res.sendRedirect("VoteSuccess.html");

}catch(Exception e){
e.printStackTrace();
}

}
}