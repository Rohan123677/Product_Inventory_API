# Project Title : Simple Product Inventory API

## Description
This project is a lightweight, backend RESTful API designed to manage a product inventory system efficiently. Built using pure Java Servlets and Core Java concepts, it focuses heavily on data engineering, backend logic, and server-side processing without relying on complex database configurations or visual UI frameworks. 

### Key Features:
- **In-Memory Data Storage:** Uses optimized Java Collections (`ArrayList`) as a temporary high-performance data store.
- **RESTful Architecture:** Follows industry-standard semantic naming conventions (e.g., `/products`) using proper HTTP verbs.
- **Gatekeeper Validation Layer:** - *Syntactic Checks:* Ensures no mandatory fields (`productName`, `price`, `stockQuantity`) are sent as null or empty values.
  - *Semantic Business Logic:* Rejects incoming products if the price is less than or equal to zero, or if the stock count is a negative value.
- **Precise Server Tone Handling:** Dispatches exact HTTP status codes tailored to the execution outcome (`200 OK` for data fetching, `201 Created` for resource injection, `400 Bad Request` for data anomalies, and `500 Internal Server Error` for crash management).

---

## Technical Stack
- **Language:** Java (Advanced Java / J2EE)
- **Technologies:** Java Servlets (Jakarta API)
- **Server Platform:** Apache Tomcat (v10.x recommended)
- **Testing Interface:** Postman

---

## How to Run

Follow these instructions to set up and run the application locally on your system:

### Prerequisites
- Java Development Kit (JDK 17 or higher) Installed.
- Eclipse IDE for Enterprise Java Developers or IntelliJ IDEA Ultimate.
- Apache Tomcat Server (v10.x+) configured within your IDE.

### Setup and Execution Steps
1. **Clone/Import Project:** Import the project directory as a **Dynamic Web Project** (or Maven project) into your IDE.
2. **Project Architecture Alignment:** Ensure your source files match the standard structural directories:
   - Model layer placed under `com.decodelabs.inventory.model.Product`
   - Controller Servlet located under `com.decodelabs.inventory.servlet.ProductServlet`
3. **Deployment on Server:** - Right-click on the project root folder in your IDE.
   - Select **Run As** -> **Run on Server**.
   - Choose your configured **Apache Tomcat** instance and click **Finish**.
4. **Endpoint Access:** Once Tomcat initializes successfully, the base application endpoint will be live at:
   ```text
   http://localhost:8080/ProductInventoryAPI/products
