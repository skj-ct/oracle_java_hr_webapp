# HR Web Application - Oracle Java Edition

A comprehensive HR Web Application built with Oracle Java 8, Oracle Database 12c Release 2, and Oracle JDBC technologies. This application demonstrates enterprise-grade Java development with Oracle's technology stack.

## 🚀 Technology Stack

- **Java**: Oracle JDK 8
- **Database**: Oracle Database 12c Release 2
- **JDBC**: Oracle JDBC Driver
- **Connection Pooling**: Oracle Universal Connection Pool (UCP)
- **Java in Database**: Oracle Java Virtual Machine (OJVM)
- **Build Tool**: Apache Maven
- **Application Server**: Apache Tomcat
- **Web Framework**: Java Servlets (Java EE)
- **Frontend**: HTML5, CSS3, JavaScript, jQuery
- **Architecture**: MVC (Model-View-Controller)

## 📋 Features

- **Employee Management**: Complete CRUD operations for employee records
- **Role-Based Access Control**: 
  - **HRStaff**: Read-only access to employee data
  - **HRAdmin**: Full administrative privileges
- **Advanced Search**: Search employees by ID and name
- **Salary Management**: Bulk salary increment/decrement with stored procedures
- **Oracle Integration**: Leverages Oracle Database features and OJVM
- **Secure Authentication**: Role-based security implementation
- **Responsive UI**: Modern web interface with jQuery and CSS

## 🏗️ Architecture

![Architecture of HR Web Application](HRWebApp_Architecture.jpg)

The application follows the MVC architecture pattern:
- **Model**: Java Beans with Oracle JDBC connectivity
- **View**: HTML pages with JavaScript/jQuery for dynamic content
- **Controller**: Java Servlets handling HTTP requests and responses

## 👥 User Roles & Permissions

### HRStaff (Read-Only Access)
- ✅ **List All Employees**: View complete employee directory
- ✅ **Search By Employee ID**: Find specific employee by ID
- ❌ No update/delete privileges

### HRAdmin (Full Access)
- ✅ All HRStaff functionalities
- ✅ **Update Employee Record**: Modify employee details
- ✅ **Delete Employee Record**: Remove employee records
- ✅ **Increment Salary**: Bulk salary adjustments via stored procedures

## 🛠️ Prerequisites

- **Oracle JDK 8+**
- **Oracle Database 12c Release 2+**
- **Apache Tomcat 8.5+**
- **Apache Maven 3.6+**
- **Oracle JDBC Driver**

## 🚀 Quick Start

### 1. Database Setup

```sql
-- Connect to Oracle Database as HR user
-- The application uses the HR schema and EMPLOYEES table
-- Ensure HR schema is unlocked and accessible
ALTER USER hr ACCOUNT UNLOCK;
ALTER USER hr IDENTIFIED BY hr_password;
```

### 2. Build Application

```bash
mvn clean package
```

### 3. Deploy to Tomcat

```bash
# Copy WAR file to Tomcat webapps directory
cp target/HRWebApp.war $CATALINA_HOME/webapps/
```

### 4. Configure Users

Update `$CATALINA_HOME/conf/tomcat-users.xml`:

```xml
<role rolename="HRAdmin"/>
<role rolename="HRStaff"/>
<user username="hradmin" password="admin123" roles="HRAdmin"/>
<user username="hrstaff" password="staff123" roles="HRStaff"/>
```

### 5. Access Application

- **URL**: http://localhost:8080/HRWebApp/
- **HRAdmin Login**: hradmin/admin123
- **HRStaff Login**: hrstaff/staff123

## 🔧 Configuration

### Database Connection

The application connects to Oracle Database using:
- **JDBC URL**: `jdbc:oracle:thin:@localhost:1521:XE`
- **Schema**: HR
- **Connection Pool**: Oracle UCP for high performance

### Maven Dependencies

Key dependencies include:
- Oracle JDBC Driver
- Oracle UCP
- Java Servlet API
- JSTL
- JUnit for testing

## 🧪 Testing

```bash
# Run unit tests
mvn test

# Run integration tests
mvn verify

# Generate test reports
mvn surefire-report:report
```

## 📊 Database Schema

The application uses the standard Oracle HR schema:

```sql
-- EMPLOYEES table structure
CREATE TABLE employees (
    employee_id    NUMBER(6) PRIMARY KEY,
    first_name     VARCHAR2(20),
    last_name      VARCHAR2(25) NOT NULL,
    email          VARCHAR2(25) NOT NULL UNIQUE,
    phone_number   VARCHAR2(20),
    hire_date      DATE NOT NULL,
    job_id         VARCHAR2(10) NOT NULL,
    salary         NUMBER(8,2),
    commission_pct NUMBER(2,2),
    manager_id     NUMBER(6),
    department_id  NUMBER(4)
);
```

## 🔐 Security Features

- **Role-based authentication** using Tomcat security realms
- **Session management** for user state
- **Input validation** and sanitization
- **SQL injection prevention** through prepared statements
- **Access control** based on user roles

## 🚀 Deployment

### Production Deployment

1. **Configure Oracle Database**:
   - Set up production database instance
   - Configure connection pooling
   - Set up monitoring and logging

2. **Application Server Setup**:
   - Deploy to production Tomcat
   - Configure SSL/TLS
   - Set up load balancing if needed

3. **Security Configuration**:
   - Configure production user accounts
   - Set up database security
   - Enable audit logging

## 📈 Performance Features

- **Oracle UCP**: Enterprise-grade connection pooling
- **Prepared Statements**: Optimized SQL execution
- **Database Indexing**: Leverages Oracle Database indexes
- **Caching**: Application-level caching strategies
- **OJVM Integration**: Java stored procedures for business logic

## 🔄 Oracle Technologies Used

- **Oracle JDBC**: High-performance database connectivity
- **Oracle UCP**: Universal Connection Pool for scalability
- **Oracle OJVM**: Java Virtual Machine in the database
- **Oracle Database**: Enterprise database features
- **PL/SQL Integration**: Stored procedures and functions

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📝 License

This project is licensed under the MIT License.

## 🆘 Support

For issues and questions:
1. Check Oracle Database connectivity
2. Review Tomcat logs for deployment issues
3. Verify JDBC driver compatibility
4. Check user permissions and roles
5. Create an issue in the GitHub repository

## 📚 Documentation

- [Oracle JDBC Documentation](https://docs.oracle.com/database/121/JJDBC/toc.htm)
- [Oracle UCP Documentation](https://docs.oracle.com/database/121/JJUCP/toc.htm)
- [Oracle Database Documentation](https://docs.oracle.com/database/121/index.htm)
- [Java EE Documentation](https://docs.oracle.com/javaee/)

---

**Note**: This is the original Oracle-based version of the HR Web Application. For the modernized OpenJDK + PostgreSQL version, see the [OpenJDK HR WebApp repository](https://github.com/skj-ct/openjdk_hr_webapp).
