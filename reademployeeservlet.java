package com.example.getstarted.basicactions;

import com.example.getstarted.daos.EmployeeDao;
import com.example.getstarted.daos.objects.Employee;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//start example
@SuppressWarnings("serial")
public class ReadEmployeeServlet extends HttpServlet{
    private final Logger logger = Logger.getLogger(ReadEmployeeServlet.class.getName());

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException,
        ServletException{
            Long id = Long.decode(req.getParameter("id"));
            EmployeeDao dao = (EmployeeDao) this.getServletContext().getAttribute("dao");

            try{
                Employee employee = dao.readEmployee(id);

                logger.log(LEVEL.INFO, "Read employee with id{0}", id);

                req.setAttribute("employee", employee);
                req.setAttribute("page", "view");
                req.getRequestDispatcher("/base.jsp").forward(req, resp);


            }   catch (Exception e){
                throw new ServletException("Error reading employee details", e);
            }

        }
}