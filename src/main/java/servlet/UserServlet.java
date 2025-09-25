/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.User;
import dao.UserDAO;

/**
 *
 * @author ThachHien
 */
@WebServlet(name = "UserServlet", urlPatterns = {"/UserServlet"})
public class UserServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "new":
                showForm(response);
                break;

            case "insert":
                insertUser(request, response);
                break;

            case "list":
                listUsers(request, response);
                break;

            case "edit":
                showEditForm(request, response);
                break;

            case "update":
                updateUser(request, response);
                break;

            case "delete":
                deleteUser(request, response);
                break;

            default:
                listUsers(request, response);
                break;
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    // ================== Các method xử lý ==================
    private void listUsers(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            List<User> list = userDAO.selectAllUsers();

            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>User List</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='list-container'>");
            out.println("<h2>User List</h2>");

            out.println("<div class='links'>");
            out.println("<a href='UserServlet?action=new' class='add'>➕ Add New User</a>");
            out.println("<a href='index.html' class='home'>🏠 Home</a>");
            out.println("</div>");

            out.println("<table>");
            out.println("<thead><tr><th>ID</th><th>Name</th><th>Email</th><th>Country</th><th>Action</th></tr></thead>");
            out.println("<tbody>");

            for (User u : list) {
                out.println("<tr>"
                        + "<td>" + u.getId() + "</td>"
                        + "<td>" + u.getName() + "</td>"
                        + "<td>" + u.getEmail() + "</td>"
                        + "<td>" + u.getCountry() + "</td>"
                        + "<td>"
                        + "<a href='UserServlet?action=edit&id=" + u.getId() + "' class='btn'>✏ Edit</a> "
                        + "<a href='UserServlet?action=delete&id=" + u.getId() + "' class='btn' style='background:#e74c3c'>🗑 Delete</a>"
                        + "</td></tr>");
            }

            out.println("</tbody></table>");
            out.println("</div>");
            out.println("</body></html>");
        }
    }

    private void showForm(HttpServletResponse response) {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Add User</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='form-container'>");
            out.println("<h2>Add New User</h2>");

            out.println("<form method='POST' action='UserServlet'>");
            out.println("<input type='hidden' name='action' value='insert'/>");

            out.println("<label>Name</label>");
            out.println("<input type='text' name='name' required>");

            out.println("<label>Password</label>");
            out.println("<input type='password' name='password' required>");

            out.println("<label>Email</label>");
            out.println("<input type='email' name='email' required>");

            out.println("<label>Country</label>");
            out.println("<select name='country'>");
            out.println("<option value='Vietnam'>Vietnam</option>");
            out.println("<option value='US'>US</option>");
            out.println("<option value='Lao'>Lao</option>");
            out.println("<option value='Singapore'>Singapore</option>");
            out.println("</select>");

            out.println("<input type='submit' value='Save'>");
            out.println("</form>");

            out.println("<div class='links'>");
            out.println("<a href='UserServlet?action=list' class='btn'>⬅ Back to List</a>");
            out.println("<a href='index.html' class='home'>🏠 Home</a>");
            out.println("</div>");

            out.println("</div>");
            out.println("</body></html>");
        } catch (IOException ex) {
            System.out.println("Lỗi: " + ex.getMessage());
        }
    }

    private void insertUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String name = request.getParameter("name");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String country = request.getParameter("country");

        User newUser = new User(name, password, email, country);
        userDAO.insertUser(newUser);

        response.sendRedirect("UserServlet?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        User u = userDAO.selectUser(id);

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Edit User</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='form-container'>");
            out.println("<h2>Edit User</h2>");

            out.println("<form method='POST' action='UserServlet'>");
            out.println("<input type='hidden' name='action' value='update'/>");
            out.println("<input type='hidden' name='id' value='" + u.getId() + "'/>");

            out.println("<label>Name</label>");
            out.println("<input type='text' name='name' value='" + u.getName() + "' required>");

            out.println("<label>Password</label>");
            out.println("<input type='password' name='password' value='" + u.getPassword() + "' required>");

            out.println("<label>Email</label>");
            out.println("<input type='email' name='email' value='" + u.getEmail() + "' required>");

            out.println("<label>Country</label>");
            out.println("<select name='country'>");
            String[] countries = {"Vietnam", "US", "Lao", "Singapore"};
            for (String c : countries) {
                if (c.equals(u.getCountry())) {
                    out.println("<option value='" + c + "' selected>" + c + "</option>");
                } else {
                    out.println("<option value='" + c + "'>" + c + "</option>");
                }
            }
            out.println("</select>");

            out.println("<input type='submit' value='Update'>");
            out.println("</form>");

            out.println("<div class='links'>");
            out.println("<a href='UserServlet?action=list' class='btn'>⬅ Back to List</a>");
            out.println("<a href='index.html' class='home'>🏠 Home</a>");
            out.println("</div>");

            out.println("</div>");
            out.println("</body></html>");
        }
    }

    private void updateUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String country = request.getParameter("country");

        User u = new User(id, name, password, email, country);
        userDAO.updateUser(u);

        response.sendRedirect("UserServlet?action=list");
    }

    private void deleteUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        userDAO.deleteUser(id);
        response.sendRedirect("UserServlet?action=list");
    }

}
