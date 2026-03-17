import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class StudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Dynamic Page</title></head>");
        out.println("<body>");
        out.println("<form method='post' action='Form'>");
        out.println("<h1> ! Welcome to Student Registration Portal !</h1>");
        out.println("<p> Name :<input type='text' name='name' placeholder='Enter Your Name'></p>");
        out.println("<p> Email :<input type='text' name='email' placeholder='Enter Your Email'></p>");
        out.println("<p> Phone :<input type='text' name='phone' placeholder='Enter Your Phone Number'></p>");
        out.println("<p> State :<input type='text' name='state' placeholder='Enter Your State'></p>");
        out.println("<p> City :<input type='text' name='city' placeholder='Enter Your City'></p>");
        out.println("<p> Address :<input type='text' name='address' placeholder='Enter Your Address'></p>");
        out.println("<p> Course :<input type='text' name='course' placeholder='Enter Your Course'></p>");
        out.println("<p> Year :<input type='text' name='year' placeholder='Enter Your Year'></p>");
        out.println("<p> Age :<input type='text' name='age' placeholder='Enter Your Age'></p>");
        out.println("<input type='submit' value='Register'>");
        out.println("</form>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String state = request.getParameter("state");
        String city = request.getParameter("city");
        String address = request.getParameter("address");
        String course = request.getParameter("course");
        String year = request.getParameter("year");
        String age = request.getParameter("age");
        String Details = request.getParameter("Details");

        out.println("<html>");
        out.println("<head><title>Response Page</title></head>");
        out.println("<body>");
        out.println("<h2>Welcome Your Details</h2>");
        out.println("<table border='1'>");
        out.println(
                "<tr><th>Name</th><th>Email</th><th>Phone</th><th>State</th><th>City</th><th>Address</th><th>Course</th><th>Year</th><th>Age</th></tr>");
        out.println("<tr><td>" + name + "</td><td>" + email + "</td><td>" + phone + "</td><td>" + state + "</td><td>"
                + city + "</td><td>" + address + "</td><td>" + course + "</td><td>" + year + "</td><td>" + age
                + "</td></tr>");
        out.println("</table>");
        out.println("<h3>created by Rakesh</h3>");
        out.println("<br><a href='Form'>Go Back</a>");

        out.println("</body></html>");
    }
}