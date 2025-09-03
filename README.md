🏥 Health System API

A RESTful API for managing healthcare-related data such as patients, doctors, appointments, prescriptions, medical records, and billing.
Built with Java (JAX-RS), the project demonstrates client-server architecture, OOP principles, and CRUD operations using DAOs with in-memory storage.

🚀 Features

Patients & Doctors – Create, view, update, and delete records

Appointments – Schedule and manage patient–doctor appointments

Medical Records – Store and retrieve patient health history

Prescriptions – Manage doctor-prescribed medications

Billing – Track invoices, payments, and outstanding balances

Search & Filtering – Endpoints to retrieve records by ID, date, specialization, or patient health status

🛠️ Tech Stack

Language: Java

Framework: JAX-RS (RESTful Web Services)

Server: Apache Tomcat (localhost)

Data Layer: Java ArrayLists with DAOs (simulated database)

⚙️ Setup Instructions
✅ Prerequisites

NetBeans IDE

Apache Tomcat

📥 Installation & Running

Clone this repository:

git clone https://github.com/your-username/health-system-api.git


Open NetBeans IDE.

Go to File → Open Project and select the cloned folder.

Right-click on the project → Run to deploy it on Tomcat localhost.

📌 Base URL:

http://localhost/CSA_CW_Final/rest

📌 API Endpoints
👨‍⚕️ Patients

GET /patients → Fetch all patients

GET /patients/{id} → Fetch patient by ID

GET /patients/health/{status} → Fetch patients by health status

POST /patients → Add new patient

PUT /patients/{id} → Update patient

DELETE /patients/{id} → Delete patient

🩺 Doctors

GET /doctors → Fetch all doctors

GET /doctors/{id} → Fetch doctor by ID

GET /doctors/specialization/{specialization} → Fetch by specialization

POST /doctors → Add new doctor

PUT /doctors/{id} → Update doctor

DELETE /doctors/{id} → Delete doctor

📅 Appointments

GET /appointments → Fetch all appointments

GET /appointments/{id} → Fetch appointment by ID

GET /appointments/date/{date} → Fetch by date

POST /appointments → Schedule new appointment

PUT /appointments/{id} → Update appointment

DELETE /appointments/{id} → Cancel appointment

(Similar endpoints exist for Medical Records, Prescriptions, and Billing.)

📚 Concepts Demonstrated

Object-Oriented Programming (OOP): Encapsulation, inheritance, polymorphism through model classes

Client-Server Architecture: Separation of resource classes (endpoints) and data access objects (DAOs)

REST Principles: CRUD operations, resource-based endpoints, stateless communication
