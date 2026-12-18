# Blood Donor Management System

A role-based Java web application built with **Core Java, Servlets, JSP, JSTL, JDBC, and MySQL** following the **MVC + Service + DAO** architecture. It supports **Admins** (full donor CRUD and multi-filter search) and **Donors** (viewing a personal profile card and updating only their city and availability status).

**Repository:** [https://github.com/Uharshith/Blood_Donor_Management](https://github.com/Uharshith/Blood_Donor_Management)

---

## Technologies Used

### Backend & Core
- **Core Java** — OOP, POJOs/JavaBeans, Custom Exceptions (`DonorException`), Regex validation, Streams API
- **Java Servlets (`@WebServlet`)** — Front controller (`DonorServlet`) mapped to `/donor/*`
- **Servlet Filters (`Filter`)** — `AuthenticationFilter` for session-based access control on `/donor/*`
- **JDBC (Java Database Connectivity)** — `DriverManager`, `Connection`, `PreparedStatement`, `ResultSet`, try-with-resources
- **JavaServer Pages (JSP) & JSTL** — Dynamic rendering with JSTL Core (`<c:if>`, `<c:choose>`) and Expression Language (`EL`)

### Database & Server
- **MySQL** (`blood_donor_db`) — Relational database with a single `donors` table and composite search index
- **MySQL Connector/J** — JDBC driver for connecting Java to MySQL
- **Apache Tomcat v9.0** — Servlet container and web application server

### Frontend
- **HTML5** — Semantic forms, validation attributes (`required`, `disabled`), date inputs
- **CSS3** — Custom styling (`css/style.css`), responsive grid and card layouts (`profile.jsp`)

### Tools & Environment
- **Eclipse IDE** — Dynamic Web Project setup, server deployment, and debugging
- **MySQL Workbench** — Database schema creation and query testing
- **Git & GitHub** — Version control and repository hosting

---

## Features

### Admin
- View all registered donors with total donor count and available donor count.
- Search and filter donors by **blood group**, **city**, and **availability** using SQL `LIKE` wildcards.
- Add new donor records (`POST /donor/add`).
- Edit full donor details (`GET /donor/edit?id=...` → `POST /donor/update`).
- Delete donor records (`GET /donor/delete?id=...`).

### Donor
- View personal dashboard (`GET /donor/dashboard`) and big profile card (`GET /donor/profile`).
- Edit **only City and Availability** (`GET /donor/profile/edit` → `POST /donor/profile`).
- Read-only protection on **Full Name, Email, Blood Group, Mobile Number, and Last Donation Date**.
- `donor_id` is read securely from `HttpSession` (`sessionScope.user`) rather than hidden form fields, preventing unauthorized edits to other donors' records.

---

## Project Structure

```text
BloodDonor_Management/
├── src/main/java/com/demo/
│   ├── controller/
│   │   └── DonorServlet.java          # Front controller mapped to @WebServlet("/donor/*")
│   ├── dao/
│   │   ├── DonorDao.java              # DAO interface
│   │   └── DonorDaoImpl.java          # JDBC queries against the donors table
│   ├── exception/
│   │   └── DonorException.java        # Custom exception wrapping validation & SQL errors
│   ├── filter/
│   │   └── AuthenticationFilter.java  # Session guard for /donor/* routes
│   ├── model/
│   │   └── Donor.java                 # POJO / JavaBean
│   ├── service/
│   │   ├── DonorService.java          # Service interface
│   │   └── DonorServiceImpl.java      # Validation & business logic
│   └── util/
│       └── DBConnection.java          # MySQL JDBC connection utility
└── src/main/webapp/
    ├── css/
    │   └── style.css                  # Shared application stylesheet
    ├── admin-dashboard.jsp            # Admin donor list, stats & search filters
    ├── donor-dashboard.jsp            # Donor home dashboard
    ├── add-donor.jsp                  # Admin form to add a new donor
    ├── edit-donor.jsp                 # Admin form to edit full donor details
    ├── profile.jsp                    # Donor profile card view
    └── Donor_edit.jsp                 # Donor self-edit form (city & availability only)
