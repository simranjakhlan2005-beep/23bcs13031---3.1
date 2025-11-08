import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;

class Attendance {
    int studentId;
    String date;
    String status;

    Attendance(int studentId, String date, String status) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
    }
}

public class AttendanceServlet extends HttpServlet {

    private List<Attendance> attendanceList = new ArrayList<>();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int studentId = Integer.parseInt(request.getParameter("studentId"));
        String date = request.getParameter("date");
        String status = request.getParameter("status");

        attendanceList.add(new Attendance(studentId, date, status));

        out.println("<h2>Attendance Recorded Successfully!</h2>");
        out.println("<p>Student ID: " + studentId + "</p>");
        out.println("<p>Date: " + date + "</p>");
        out.println("<p>Status: " + status + "</p>");
        out.println("<br><a href='attendance.jsp'>Back to Form</a>");

        // Display all records
        out.println("<h3>All Attendance Records:</h3>");
        out.println("<table border='1'><tr><th>Student ID</th><th>Date</th><th>Status</th></tr>");
        for (Attendance a : attendanceList) {
            out.println("<tr><td>" + a.studentId + "</td><td>" + a.date + "</td><td>" + a.status + "</td></tr>");
        }
        out.println("</table>");
    }
}
