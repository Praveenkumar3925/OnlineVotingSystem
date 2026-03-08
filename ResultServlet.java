import java.io.*;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ResultServlet")
public class ResultServlet extends HttpServlet {

protected void doGet(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException{

res.setContentType("text/html");
PrintWriter out=res.getWriter();

out.println("<html>");
out.println("<head>");
out.println("<title>Election Results</title>");

out.println("<style>");

out.println("body{font-family:Arial;background:#e9eef5;display:flex;justify-content:center;align-items:center;height:100vh;margin:0;}");

out.println(".box{background:white;padding:40px;border-radius:10px;width:420px;text-align:center;box-shadow:0 4px 15px rgba(0,0,0,0.2);}");

// blue top line
out.println(".box::before{content:'';display:block;height:5px;background:#2d6cdf;border-radius:10px 10px 0 0;margin:-40px -40px 20px -40px;}");

out.println(".result{margin:20px 0;text-align:left;}");

out.println(".bar{height:20px;background:#ddd;border-radius:10px;overflow:hidden;}");

out.println(".fill{height:100%;color:white;text-align:right;padding-right:5px;font-size:12px;}");

// logout button
out.println(".logout{margin-top:20px;padding:10px 20px;background:#2d6cdf;color:white;border:none;border-radius:5px;cursor:pointer;}");

out.println("</style>");

out.println("</head>");
out.println("<body>");

out.println("<div class='box'>");
out.println("<h2>Election Results</h2>");

try{

Connection con=DBConnection.getConnection();

Statement st=con.createStatement();

// total votes
ResultSet rsTotal=st.executeQuery("SELECT COUNT(*) FROM votes");

int totalVotes=0;

if(rsTotal.next()){
totalVotes=rsTotal.getInt(1);
}

// get results ordered by votes
ResultSet rs=st.executeQuery(
"SELECT c.candidate_name, COUNT(v.vote_id) AS votes " +
"FROM candidates c " +
"LEFT JOIN votes v ON c.candidate_id=v.candidate_id " +
"GROUP BY c.candidate_name " +
"ORDER BY votes DESC");

int rank=0;

while(rs.next()){

rank++;

String name=rs.getString("candidate_name");
int votes=rs.getInt("votes");

int percent=0;

if(totalVotes>0){
percent=(votes*100)/totalVotes;
}

// color based on rank
String color="#2ecc71"; // green

if(rank==2){
color="#f39c12"; // orange
}
else if(rank==3){
color="#e74c3c"; // red
}

out.println("<div class='result'>");
out.println("<p>"+name+" ("+votes+" votes)</p>");
out.println("<div class='bar'>");
out.println("<div class='fill' style='width:"+percent+"%;background:"+color+";'>"+percent+"%</div>");
out.println("</div>");
out.println("</div>");
}

}catch(Exception e){
e.printStackTrace();
}

out.println("<a href='login.html'><button class='logout'>Logout</button></a>");

out.println("</div>");
out.println("</body>");
out.println("</html>");

}
}