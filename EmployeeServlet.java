import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class EmployeeServlet extends HttpServlet {

    private List<Employee> employees = new ArrayList<>();

    @Override
    public void init() throws ServletException {
        // Initialize with sample data
        employees.add(new Employee(101, "John Doe", 50000));
        employees.add(new Employee(102, "Jane Smith", 60000));
        employees.add(new Employee(103, "Alice Johnson", 55000));
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String empIdParam = request.getParameter("empid");

        out.println("<h2>Employee Records</h2>");
        out.println("<form method='get' action='EmployeeServlet'>");
        out.println("Search by Employee ID: <input type='text' name='empid'>");
        out.println("<input type='submit' value='Search'>");
        out.println("</form><br>");

        out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Salary</th></tr>");

        boolean found = false;
        if (empIdParam != null && !empIdParam.isEmpty()) {
            int empId = Integer.parseInt(empIdParam);
            for (Employee e : employees) {
                if (e.id == empId) {
                    out.println("<tr><td>" + e.id + "</td><td>" + e.name + "</td><td>" + e.salary + "</td></tr>");
                    found = true;
                    break;
                }
            }
            if (!found) out.println("<tr><td colspan='3'>Employee not found</td></tr>");
        } else {
            for (Employee e : employees) {
                out.println("<tr><td>" + e.id + "</td><td>" + e.name + "</td><td>" + e.salary + "</td></tr>");
            }
        }

        out.println("</table>");
        out.close();
    }
}
