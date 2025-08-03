# Parcel Management System

A full-stack web application for managing parcel deliveries with Spring Boot backend and Angular frontend.

## 🚀 Features

### Backend (Spring Boot)
- **User Management**: Registration, login with JWT authentication
- **Role-based Access Control**: Admin, Staff, and Customer roles
- **Parcel Management**: Book, track, and manage parcels
- **Real-time Tracking**: Complete parcel lifecycle tracking
- **Invoice Generation**: Automatic invoice creation with tax calculation
- **Email Notifications**: Status update notifications
- **Admin Dashboard**: Statistics and system overview
- **RESTful APIs**: Comprehensive API with Swagger documentation
- **Database**: MySQL with JPA/Hibernate

### Frontend (Angular 17+)
- **Modern UI**: Angular Material design components
- **Responsive Design**: Mobile-friendly interface
- **Authentication**: JWT-based login/logout
- **Role-based Navigation**: Different views for different user roles
- **Parcel Booking**: Intuitive form with validation
- **Tracking Interface**: Visual tracking with stepper component
- **Dashboard**: User statistics and quick actions
- **Admin Panel**: System statistics and management tools

## 🛠️ Technology Stack

### Backend
- **Framework**: Spring Boot 3.2.1
- **Security**: Spring Security with JWT
- **Database**: MySQL 8.0
- **ORM**: JPA/Hibernate
- **Documentation**: Swagger/OpenAPI 3
- **Email**: Spring Mail
- **Build Tool**: Maven

### Frontend
- **Framework**: Angular 17+
- **UI Library**: Angular Material
- **Styling**: SCSS
- **HTTP Client**: Angular HttpClient
- **Routing**: Angular Router
- **Forms**: Reactive Forms
- **Build Tool**: Angular CLI

## 📋 Prerequisites

- **Java 17+**
- **Node.js 18+**
- **MySQL 8.0+**
- **Maven 3.6+**
- **Angular CLI 17+**

## 🚀 Getting Started

### Backend Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd parcel-management-system
   ```

2. **Configure Database**
   - Create MySQL database: `parcel_management`
   - Update `backend/src/main/resources/application.yml`:
     ```yaml
     spring:
       datasource:
         url: jdbc:mysql://localhost:3306/parcel_management
         username: your_username
         password: your_password
     ```

3. **Configure Email (Optional)**
   - Update email settings in `application.yml`:
     ```yaml
     spring:
       mail:
         username: your-email@gmail.com
         password: your-app-password
     ```

4. **Run Backend**
   ```bash
   cd backend
   mvn spring-boot:run
   ```

   Backend will start on `http://localhost:8080`

### Frontend Setup

1. **Install Dependencies**
   ```bash
   cd frontend
   npm install
   ```

2. **Start Development Server**
   ```bash
   ng serve
   ```

   Frontend will start on `http://localhost:4200`

## 📚 API Documentation

Once the backend is running, access Swagger UI at:
`http://localhost:8080/swagger-ui/index.html`

### Key API Endpoints

#### Authentication
- `POST /api/auth/signin` - User login
- `POST /api/auth/signup` - User registration

#### Parcels
- `POST /api/parcels` - Create new parcel
- `GET /api/parcels/my-parcels` - Get user's parcels
- `GET /api/parcels/{trackingNumber}` - Get parcel details
- `PUT /api/parcels/staff/{trackingNumber}/status` - Update parcel status (Staff/Admin)

#### Tracking
- `GET /api/tracking/public/{trackingNumber}` - Public tracking (no auth required)
- `GET /api/tracking/{trackingNumber}` - Authenticated tracking

#### Admin
- `GET /api/admin/dashboard/stats` - Admin dashboard statistics
- `GET /api/parcels/admin/all` - All parcels (Admin only)

## 👥 User Roles

### Customer
- Register and login
- Book new parcels
- View own parcels
- Track parcels
- View invoices

### Staff
- All customer features
- Update parcel status
- View all parcels
- Manage tracking updates

### Admin
- All staff features
- View system statistics
- Manage users
- Access admin dashboard

## 🗄️ Database Schema

### Main Entities
- **Users**: User accounts with roles
- **Parcels**: Parcel information and status
- **Locations**: Pickup and delivery addresses
- **Tracking**: Parcel status history
- **Invoices**: Billing information

## 🔒 Security Features

- **JWT Authentication**: Secure token-based authentication
- **Password Encryption**: BCrypt password hashing
- **Role-based Authorization**: Method-level security
- **CORS Configuration**: Cross-origin request handling
- **Input Validation**: Comprehensive request validation

## 📱 Frontend Features

### Components
- **Authentication**: Login/Register forms
- **Dashboard**: User overview with statistics
- **Parcel Booking**: Multi-step form with validation
- **Tracking**: Visual tracking interface
- **Admin Dashboard**: System statistics and management

### Services
- **AuthService**: Authentication and user management
- **ParcelService**: Parcel operations and API calls
- **Guards**: Route protection based on authentication

## 🎨 UI/UX Features

- **Responsive Design**: Works on desktop, tablet, and mobile
- **Material Design**: Modern and intuitive interface
- **Loading States**: User feedback during operations
- **Error Handling**: Graceful error messages
- **Form Validation**: Real-time input validation
- **Status Colors**: Visual status indicators

## 📊 Admin Dashboard Features

- **System Statistics**: Total parcels, users, deliveries
- **Status Overview**: Parcels by status
- **Recent Activity**: Latest parcel activities
- **User Management**: View and manage users
- **Parcel Management**: Search and filter parcels

## 🚀 Deployment

### Backend Deployment
1. Build the application:
   ```bash
   mvn clean package
   ```

2. Run the JAR file:
   ```bash
   java -jar target/parcel-management-backend-0.0.1-SNAPSHOT.jar
   ```

### Frontend Deployment
1. Build for production:
   ```bash
   ng build --prod
   ```

2. Deploy the `dist/` folder to your web server

## 🔧 Configuration

### Environment Variables
- `JWT_SECRET`: JWT signing secret
- `MAIL_USERNAME`: Email username
- `MAIL_PASSWORD`: Email password
- `DB_URL`: Database URL
- `DB_USERNAME`: Database username
- `DB_PASSWORD`: Database password

## 🧪 Testing

### Backend Testing
```bash
cd backend
mvn test
```

### Frontend Testing
```bash
cd frontend
ng test
```

## 📝 Sample Data

### Default Admin User
- **Username**: admin
- **Password**: admin123
- **Email**: admin@parcelmanagement.com
- **Role**: ADMIN

### Sample Parcel Statuses
- **PENDING**: Parcel booked, awaiting pickup
- **PICKED_UP**: Parcel collected from sender
- **IN_TRANSIT**: Parcel in transit
- **OUT_FOR_DELIVERY**: Parcel out for delivery
- **DELIVERED**: Parcel delivered successfully
- **CANCELLED**: Parcel booking cancelled
- **RETURNED**: Parcel returned to sender

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 📞 Support

For support, email support@parcelmanagement.com or create an issue in the repository.

## 🔄 Version History

- **v1.0.0**: Initial release with core features
  - User authentication and authorization
  - Parcel booking and tracking
  - Admin dashboard
  - Email notifications
  - Responsive UI with Angular Material

---

**Built with ❤️ using Spring Boot and Angular**