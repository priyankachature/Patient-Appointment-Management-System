# PAMS - Patient Appointment Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.4-green)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3.7-purple)

## 📋 Overview

PAMS (Patient Appointment Management System) is a comprehensive web-based healthcare management platform that streamlines the appointment booking process between patients, doctors, and healthcare administrators. The system provides role-based access control and real-time appointment management capabilities.

## ✨ Features

### 👤 For Patients
- **User Registration & Authentication** - Secure account creation with validation
- **Appointment Booking** - Real-time doctor availability and slot selection
- **Appointment Management** - View history, cancel appointments (with 30-minute restriction)
- **Profile Management** - Update personal information and contact details
- **Email Notifications** - Automatic confirmation and cancellation emails

### 👨‍⚕️ For Doctors
- **Schedule Management** - Set and update availability hours
- **Appointment Dashboard** - View daily/weekly appointments
- **Patient Management** - Access patient information for scheduled appointments
- **Appointment Completion** - Mark appointments as completed
- **Real-time Updates** - Automatic schedule refresh every 30 seconds

### 👨‍💼 For Administrators
- **User Management** - View, create, and delete user accounts
- **System Monitoring** - Access system logs and audit trails
- **Notification Management** - Monitor email notifications
- **Admin Creation** - Add new administrator accounts
- **Role-based Access** - Super Admin and Admin role differentiation

## 🛠️ Technology Stack

### Backend
- **Java 17** - Programming language
- **Spring Boot 3.5.4** - Application framework
- **Spring Data JPA** - Database abstraction layer
- **MySQL 8** - Primary database
- **Spring Validation** - Input validation
- **Spring Mail** - Email notifications
- **Springdoc OpenAPI** - API documentation
- **Lombok** - Code generation

### Frontend
- **HTML5 & CSS3** - Markup and styling
- **Bootstrap 5.3.7** - UI framework with blue theme
- **jQuery 3.6.0** - JavaScript library
- **Bootstrap Icons** - Icon library

## 🚀 Quick Start

### Prerequisites
- **Java 17** or higher
- **Maven 3.6+**
- **MySQL 8.0+**
- **Git**

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd PAMSApplication-1
   ```

2. **Database Setup**
   ```sql
   CREATE DATABASE test;
   CREATE USER 'root'@'localhost' IDENTIFIED BY 'root';
   GRANT ALL PRIVILEGES ON test.* TO 'root'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. **Configure Application Properties**
   Update `src/main/resources/application.properties` if needed:
   ```properties
   spring.datasource.url=jdbc:mysql://127.0.0.1:3306/test
   spring.datasource.username=root
   spring.datasource.password=root
   ```

4. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

5. **Access the Application**
   - Main Application: http://localhost:8080
   - API Documentation: http://localhost:8080/swagger-ui.html

## 📁 Project Structure

```
PAMSApplication-1/
├── src/main/
│   ├── java/com/example/
│   │   ├── controller/          # REST API controllers
│   │   │   ├── AuthController.java
│   │   │   ├── PatientController.java
│   │   │   ├── DoctorController.java
│   │   │   ├── AdminController.java
│   │   │   └── AppointmentController.java
│   │   ├── service/             # Business logic layer
│   │   │   ├── PatientService.java
│   │   │   ├── DoctorService.java
│   │   │   ├── AdminService.java
│   │   │   ├── AppointmentService.java
│   │   │   ├── NotificationService.java
│   │   │   └── SystemLogService.java
│   │   ├── model/               # JPA entities
│   │   │   ├── Patient.java
│   │   │   ├── Doctor.java
│   │   │   ├── Admin.java
│   │   │   ├── Appointment.java
│   │   │   ├── Notification.java
│   │   │   └── SystemLog.java
│   │   ├── repository/          # Data access layer
│   │   │   └── [Various Repository interfaces]
│   │   ├── dto/                 # Data transfer objects
│   │   │   ├── LoginRequest.java
│   │   │   ├── LoginResponse.java
│   │   │   └── UserDto.java
│   │   └── PamsApplication1Application.java
│   └── resources/
│       ├── static/              # Frontend assets
│       │   ├── css/style.css
│       │   ├── js/app.js
│       │   └── [HTML pages]
│       └── application.properties
├── logs/                        # Application logs
├── pom.xml                      # Maven dependencies
└── README.md
```

## 🌐 User Interface Pages

| Page | Purpose | Access Level |
|------|---------|--------------|
| `index.html` | Landing page | Public |
| `login.html` | User authentication | Public |
| `register.html` | Patient/Doctor registration | Public |
| `patient_dashboard.html` | Patient appointment management | Patient |
| `patient_profile.html` | Patient profile editing | Patient |
| `doctor_dashboard.html` | Doctor schedule management | Doctor |
| `admin_dashboard.html` | Administrator panel | Admin |
| `add_admin.html` | Create new administrators | Admin |
| `user_profile.html` | View user details | Admin |
| `system_logs.html` | System audit logs | Admin |
| `notifications.html` | Email notification logs | Admin |

## 🔐 Authentication & Security

### Role-Based Access Control
- **PATIENT** - Can book/cancel appointments, update profile
- **DOCTOR** - Can manage schedule, mark appointments complete
- **ADMIN** - Can manage users, view logs
- **SUPER_ADMIN** - Full system access (cannot be deleted)

### Password Requirements
- Minimum 8 characters
- At least one uppercase letter
- At least one lowercase letter  
- At least one digit
- At least one special character
- No spaces allowed

### Data Validation
- **Email**: Valid email format with uniqueness constraint
- **Phone**: Indian phone number format (10 digits starting with 6-9)
- **Name**: 2-50 characters, letters and spaces only
- **Date of Birth**: Cannot be future date
- **Appointment**: Cannot book past time slots

## 📊 Database Schema

### Core Tables
- **Patient** - Patient information and credentials
- **Doctor** - Doctor profiles with specialization and availability
- **Admin** - Administrator accounts with role hierarchy
- **Appointment** - Appointment records with status tracking
- **SystemLog** - Audit trail for all system actions
- **Notification** - Email notification history

### Appointment Status Flow
```
BOOKED → COMPLETED (by doctor)
BOOKED → CANCELED (by patient/admin)
```

## 🔧 Configuration

### Database Configuration
```properties
spring.datasource.url=jdbc:mysql://127.0.0.1:3306/test
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

### Email Configuration
```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=pams.notification@gmail.com
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

### Server Configuration
```properties
server.port=8080
logging.file.name=logs/pams-app.log
```

## 🚀 API Endpoints

### Authentication
- `POST /api/auth/login` - User login

### Patient Management
- `POST /api/patients` - Register new patient
- `GET /api/patients/{id}` - Get patient details
- `PUT /api/patients/{id}` - Update patient profile
- `GET /api/patients/{id}/appointments/history` - View appointment history

### Doctor Management
- `POST /api/doctors/add` - Register new doctor
- `GET /api/doctors` - List all doctors
- `GET /api/doctors/{id}/schedule` - View doctor schedule
- `GET /api/doctors/{id}/time-slots` - Get available time slots
- `PUT /api/doctors/{id}/availability` - Update availability

### Appointment Management
- `POST /api/appointments` - Book new appointment
- `DELETE /api/appointments/{id}` - Cancel appointment
- `PUT /api/appointments/{id}/complete` - Mark as completed

### Admin Operations
- `GET /api/admin/users` - List all users
- `POST /api/admin/users` - Create admin user
- `DELETE /api/admin/users/{role}/{id}` - Delete user
- `GET /api/admin/system-logs` - View system logs
- `GET /api/admin/notifications` - View notifications

## 💻 Development

### Running in Development Mode
```bash
mvn spring-boot:run
```

### Building for Production
```bash
mvn clean package
java -jar target/PAMSApplication-1-0.0.1-SNAPSHOT.jar
```

### Testing
```bash
mvn test
```

## 📝 Usage Examples

### Patient Workflow
1. Register at `/register.html`
2. Login at `/login.html`
3. Book appointments at `/patient_dashboard.html`
4. Manage profile at `/patient_profile.html`

### Doctor Workflow
1. Register through admin or registration page
2. Login and access `/doctor_dashboard.html`
3. Set availability hours
4. View and manage appointments

### Admin Workflow
1. Login with admin credentials
2. Access `/admin_dashboard.html`
3. Manage users, view logs, monitor system

## 🎯 Business Rules

### Appointment Booking
- **30-minute advance booking** required
- **Past date/time slots** not selectable
- **Automatic email notifications** on booking/cancellation
- **30-minute cancellation window** - cannot cancel within 30 minutes

### Doctor Availability
- **Flexible time slot management** (e.g., "09:00-17:00")
- **Real-time slot availability** based on existing bookings
- **Same-day booking restrictions** for past time slots

### System Logging
- **All user actions** logged with timestamps
- **Audit trail** for appointments, cancellations, completions
- **User identification** in all log entries

## 🛡️ Security Considerations

- **No password encryption** (⚠️ Consider implementing BCrypt)
- **Session-based authentication** using browser storage
- **Role-based UI restrictions**
- **Input validation** on both client and server side

## 📧 Email Notifications

The system sends automatic notifications for:
- **Appointment confirmations**
- **Appointment cancellations** 
- **Appointment reminders** (implemented via scheduled tasks)

## 🔍 Monitoring & Logging

- **File-based logging** in `/logs/pams-app.log`
- **System action tracking** in database
- **Real-time notification monitoring**
- **User activity audit trail**

## 🚀 Deployment

### Requirements
- Java 17 runtime environment
- MySQL 8.0+ database server
- SMTP server access for email notifications

### Environment Variables
Consider setting these for production:
```bash
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/pams_prod
SPRING_DATASOURCE_USERNAME=${DB_USERNAME}
SPRING_DATASOURCE_PASSWORD=${DB_PASSWORD}
SPRING_MAIL_USERNAME=${EMAIL_USERNAME}
SPRING_MAIL_PASSWORD=${EMAIL_PASSWORD}
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit changes (`git commit -am 'Add new feature'`)
4. Push to branch (`git push origin feature/new-feature`)
5. Create Pull Request

## 📄 License

This project is developed for educational/demonstration purposes.

## 🆘 Support

For support and questions:
- Check the API documentation at `/swagger-ui.html`
- Review system logs in `/logs/` directory
- Examine database records for troubleshooting

## 📚 Documentation

### Complete Technical Reference
- **[TECHNICAL_DOCUMENTATION.md](TECHNICAL_DOCUMENTATION.md)** - Comprehensive technical guide covering:
  - System Architecture & Database Schema
  - Complete REST API Reference  
  - Frontend Architecture & JavaScript
  - Deployment & Configuration Guide

### Detailed Module Documentation
- **[ADMIN_MODULE_DOCUMENTATION.md](ADMIN_MODULE_DOCUMENTATION.md)** - Deep dive into Admin Module:
  - Line-by-line code analysis with detailed explanations
  - Complete flow diagrams and data flow analysis
  - Security implementation and authorization matrix
  - Performance optimization and testing strategies

### Additional Resources
- **[Documentation Index](docs/INDEX.md)** - Navigation hub for all documentation

## 🔮 Future Enhancements

- Password encryption with BCrypt
- JWT-based authentication
- Mobile responsive improvements
- Advanced reporting dashboard
- Integration with external calendar systems
- Multi-language support
- Payment gateway integration 