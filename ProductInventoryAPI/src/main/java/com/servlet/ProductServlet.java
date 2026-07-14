package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.entity.Product;

/**
 * Servlet implementation class ProductServlet
 */
@WebServlet("/Products")
public class ProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	// IN-MEMORY DATA STORAGE (No DB configuration required)
    private static final List<Product> inventoryDatabase = new ArrayList<>();
    private static final AtomicInteger idGenerator = new AtomicInteger(101); // Standard IDs starting from 101

    // Initial Static Dummy Data populating RAM
    static {
        inventoryDatabase.add(new Product(idGenerator.getAndIncrement(), "Wireless Mouse", 499.50, 25));
        inventoryDatabase.add(new Product(idGenerator.getAndIncrement(), "Mechanical Keyboard", 1999.00, 12));
    }
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProductServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
//	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // Memory ArrayList elements to JSON Array translation loop
            StringBuilder jsonArray = new StringBuilder();
            jsonArray.append("[");
            for (int i = 0; i < inventoryDatabase.size(); i++) {
                jsonArray.append(inventoryDatabase.get(i).toJsonString());
                if (i < inventoryDatabase.size() - 1) {
                    jsonArray.append(",");
                }
            }
            jsonArray.append("]");

            // SUCCESS TONE: Returns HTTP 200 OK
            response.setStatus(HttpServletResponse.SC_OK); 
            out.print("{\"status\":\"success\", \"inventory\":" + jsonArray.toString() + "}");

        } catch (Exception e) {
            // CRASH PROTOCOL: Returns HTTP 500 Internal Error
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"status\":\"error\", \"message\":\"Internal Application Crash Handling triggered.\"}");
        }
        out.flush();
    

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		doGet(request, response);
		response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        // Catching query parameters from the client request
        String nameParam = request.getParameter("productName");
        String priceParam = request.getParameter("price");
        String stockParam = request.getParameter("stockQuantity");

        // --- THE GATEKEEPER LAYER: INPUT VALIDATIONS ---
        
        // Rule 1: Syntactic check (Null values array structure test)
        if (nameParam == null || nameParam.trim().isEmpty() || priceParam == null || stockParam == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // HTTP 400
            out.print("{\"status\":\"fail\", \"error\":\"Validation Failed: All parameters (productName, price, stockQuantity) are strictly mandatory.\"}");
            out.flush();
            return; // Early exit strategy
        }

        try {
            double price = Double.parseDouble(priceParam.trim());
            int stockQuantity = Integer.parseInt(stockParam.trim());

            // Rule 2: Semantic check (Business Rules Validation)
            if (price <= 0.0) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // HTTP 400
                out.print("{\"status\":\"fail\", \"error\":\"Validation Failed: Product price must be greater than zero.\"}");
                out.flush();
                return;
            }

            if (stockQuantity < 0) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // HTTP 400
                out.print("{\"status\":\"fail\", \"error\":\"Validation Failed: Stock quantity cannot be negative values.\"}");
                out.flush();
                return;
            }

            // SUCCESS FLOW: Validation processing completed cleanly
            int newId = idGenerator.getAndIncrement();
            Product newProduct = new Product(newId, nameParam.trim(), price, stockQuantity);
            inventoryDatabase.add(newProduct);

            // CREATION TONE: Returns HTTP 201 Created
            response.setStatus(HttpServletResponse.SC_CREATED);
            out.print("{\"status\":\"success\", \"message\":\"Product registered successfully inside storage memory.\", \"product\":" + newProduct.toJsonString() + "}");

        } catch (NumberFormatException nfe) {
            // Syntactic failure check for unexpected non-numeric character strings
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // HTTP 400
            out.print("{\"status\":\"fail\", \"error\":\"Validation Failed: Price and stockQuantity must contain valid numeric format characters.\"}");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // HTTP 500
            out.print("{\"status\":\"error\", \"message\":\"An unexpected persistent runtime error occurred.\"}");
        }
        out.flush();
    }
	

}
