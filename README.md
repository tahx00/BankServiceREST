## 📌 BanqueServiceRest-REST

**Description:**
A RESTful web service for bank operations.
It exposes endpoints to retrieve account details and perform transactions via JSON over HTTP.

---

### 🚀 How to Run

1. Clone the repository.

   ```bash
   git clone https://github.com/your-username/BanqueService-REST.git
   cd BanqueService-REST
   ```

2. Import the project into **Eclipse IDE** (as a Dynamic Web Project or Maven project).

3. Deploy the project on a Java EE application server such as **Apache Tomcat** or **WildFly**.

4. Start the server.

5. Test the REST endpoints:

   - Get account by ID:

     ```
     GET http://localhost:8080/BanqueServiceRest/accounts/1
     ```

   - Perform a transfer:

     ```
     POST http://localhost:8080/BanqueServiceRest/accounts/transfer
     Content-Type: application/json
     Body: { "from":1, "to":2, "amount":200 }
     ```

---

### 🛠️ Technologies Used

- Java EE (JAX-RS)
- REST API
- Eclipse IDE
- Apache Tomcat / WildFly

---

---
