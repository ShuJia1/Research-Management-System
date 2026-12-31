# Research Management System

A full-stack research experiment management system built with **Spring Boot, Vue 3, and MySQL**. The application provides a unified interface for managing research datasets, tracking experiments, and analyzing evaluation metrics.

## 1. Project Overview

Research Management System is designed to simplify the management of research experiments and their evaluation results.

The system provides four main modules:

- **Dashboard** – Displays experiment statistics and recently created experiments.
- **Dataset Management** – Displays available datasets and their basic information.
- **Experiment Management** – Supports experiment creation, status updates, deletion, and listing.
- **Metric Analysis** – Records and displays evaluation metrics such as FID and SSIM.

## 2. Tech Stack

### Backend
- Java
- Spring Boot
- MyBatis
- JDBC Template
- MySQL

### Frontend
- Vue 3
- Vite
- Vue Router
- Element Plus
- Axios

## 3. Main Features

### Dashboard
- Displays the total number of experiments.
- Shows the number of running, completed, and pending experiments.
- Lists recently created experiments.
- Supports refreshing data from the backend.

### Dataset Management
- Retrieves dataset information from MySQL.
- Displays dataset names, task types, image counts, and descriptions.
- Calculates the total number of datasets and images.

### Experiment Management
- Creates new experiment records.
- Retrieves experiment information.
- Updates experiment statuses.
- Deletes experiment records.
- Supports JSON-formatted experiment configurations.

### Metric Analysis
- Records evaluation metrics associated with experiments.
- Supports metrics such as FID, SSIM, PSNR, and LPIPS.
- Displays metric records and their corresponding experiments.
- Provides metric-specific overviews.
- Supports adding and deleting metric records.

## 4. Project Structure

```text
Research-Management-System/
│
├── backend/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── org/example/
│           │       ├── controller/
│           │       ├── entity/
│           │       ├── repository/
│           │       ├── service/
│           │       └── mapper/
│           │
│           └── resources/
│               └── application.properties
│
├── frontend/
│   ├── src/
│   │   ├── api/
│   │   │   ├── request.js
│   │   │   ├── experiment.js
│   │   │   ├── dataset.js
│   │   │   └── metric.js
│   │   │
│   │   ├── components/
│   │   │   └── Layout.vue
│   │   │
│   │   ├── router/
│   │   │   └── index.js
│   │   │
│   │   ├── views/
│   │   │   ├── Dashboard.vue
│   │   │   ├── Dataset.vue
│   │   │   ├── Experiment.vue
│   │   │   └── Metric.vue
│   │   │
│   │   ├── App.vue
│   │   └── main.js
│   │
│   └── vite.config.js
│
└── README.md
```

## 5. Database Configuration

The project uses MySQL as its database.

Create a database named:

```sql
CREATE DATABASE research_management;
```

Configure the database connection in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/research_management?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

mybatis.configuration.map-underscore-to-camel-case=true
```

The main database tables include:

| Table | Description |
|---|---|
| dataset | Stores dataset information |
| experiment | Stores experiment configurations and statuses |
| metric | Stores experiment evaluation metrics |

The metric table uses a foreign key to associate metric records with experiments.

## 6. Getting Started

### Backend Setup

1. Configure the MySQL connection in `application.properties`.
2. Make sure the database and required tables have been created.
3. Open the backend project in IntelliJ IDEA.
4. Run the Spring Boot application.

The backend runs at:

```text
http://localhost:8080
```

### Frontend Setup

Navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Open the frontend in your browser:

```text
http://localhost:5173
```

The Vite development server proxies `/api` requests to the Spring Boot backend.

## 7. API Overview

| Method | Endpoint | Description |
|---|---|---|
| GET | `/experiments` | Retrieve all experiments |
| POST | `/experiments` | Create an experiment |
| PUT | `/experiments/{id}/status` | Update experiment status |
| DELETE | `/experiments/{id}` | Delete an experiment |
| GET | `/datasets` | Retrieve all datasets |
| POST | `/datasets` | Create a dataset |
| GET | `/metrics` | Retrieve all metric records |
| POST | `/metrics` | Create a metric record |
| DELETE | `/metrics/{id}` | Delete a metric record |

## 8. Future Improvements

Potential improvements include:

- Dataset editing and deletion.
- More advanced metric visualization and experiment comparisons.
- Automatic metric collection from experiment outputs.
- Experiment configuration and result file management.
- User authentication and access control.

## 9. Author

Developed as a personal full-stack project for research experiment management.

**Project:** Research Management System  
**Backend:** Spring Boot  
**Frontend:** Vue 3  
**Database:** MySQL