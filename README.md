# Thread - Social Media Platform

A full-stack social media application built with React and Spring Boot, featuring user authentication, posts, connections, likes, and comments.

🌐 **Live Demo:** [https://thread-social.netlify.app/](https://thread-social.netlify.app/)

## 📸 Screenshots

### Login Page

<img src="screenshots/login.png" alt="Login Page" width="800"/>

### Home Page

<img src="screenshots/home_page.png" alt="Home Page" width="800"/>

### Create New Post

<img src="screenshots/new_post.png" alt="Create New Post" width="800"/>

### User Connections

<img src="screenshots/connections.png" alt="User Connections" width="800"/>

### Admin Panel - Manage Posts

<img src="screenshots/admin_manage_post.png" alt="Admin Panel" width="800"/>

## ✨ Features

### User Management

- **User Registration & Login** - Secure JWT-based authentication
- **Profile Management** - Update profile information, upload profile pictures
- **Password Reset** - Forgot password functionality with email verification
- **Role-Based Access** - Admin and User roles with different permissions

### Social Features

- **Create Posts** - Share text and images with your network
- **Connect with Users** - Follow other users to see their posts in your feed
- **Like Posts** - Show appreciation for posts you enjoy
- **Comment on Posts** - Engage in conversations with other users
- **User Feed** - Personalized feed showing posts from your connections
- **Gallery View** - Browse all posts in a visual gallery layout

### Admin Panel

- **User Management** - View and manage all users
- **Query Management** - Handle contact form submissions
- **About Us Management** - Manage team member information

## 🛠️ Tech Stack

### Frontend

- **React 18** - UI library
- **React Router** - Client-side routing
- **Tailwind CSS** - Utility-first CSS framework
- **Axios** - HTTP client
- **JWT Decode** - Token handling

### Backend

- **Spring Boot 2.4.5** - Java framework
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Database ORM
- **MySQL 8** - Relational database
- **Cloudinary** - Image storage and delivery
- **JWT** - Token-based authentication

### Deployment

- **Frontend:** Netlify
- **Backend:** Render
- **Database:** Aiven MySQL (Free Tier)
- **Images:** Cloudinary

## 🚀 Getting Started

### Prerequisites

- **Node.js** (v14 or higher)
- **Java 11** or higher
- **Maven** (for backend)
- **MySQL** (for local development)

### Backend Setup

1. **Clone the repository**

   ```bash
   git clone https://github.com/mohit07raghav19/thread-social.git
   cd thread-social/Thread_backend/Thread_backend
   ```

2. **Configure environment variables**

   ```bash
   cp .env.example .env
   ```

   Edit `.env` and add your credentials:

3. **Backend will start at:** `http://localhost:8080`

### Frontend Setup

1. **Navigate to frontend directory**

   ```bash
   cd Thread_frontend/frontend
   ```

2. **Install dependencies**

   ```bash
   npm install
   ```

3. **Configure environment variables**
   Create `.env` file:

   ```env
   REACT_APP_API_BASE_URL=http://localhost:8080
   ```

4. **Start development server**

   ```bash
   npm start
   ```

5. **Frontend will start at:** `http://localhost:3000`

## 🌐 Deployment

### Deploy Backend to Render

1. Create a new Web Service on [Render](https://render.com)
2. Connect your GitHub repository
3. Configure:
   - **Build Command:** `cd Thread_backend/Thread_backend && mvn clean install`
   - **Start Command:** `cd Thread_backend/Thread_backend && java -jar target/thread-0.0.1-SNAPSHOT.jar`
4. Add environment variables in Render dashboard
5. Deploy!

### Deploy Frontend to Netlify

1. Create a new site on [Netlify](https://netlify.com)
2. Connect your GitHub repository
3. Configure:
   - **Base directory:** `Thread_frontend/frontend`
   - **Build command:** `npm run build`
   - **Publish directory:** `build`
4. Add environment variable:
   - `REACT_APP_API_BASE_URL`: Your Render backend URL
5. Deploy!

### Database Setup (Aiven)

1. Create free MySQL database at [Aiven](https://aiven.io)
2. Note the connection details
3. Add to backend environment variables
4. Database tables will be created automatically on first run

## 📝 Default Users

After first deployment, the following test users are created:

### Admin Users

- **Username:** `admin` | **Password:** `Admin@1234`
- **Username:** `Mohit_dev` | **Password:** `Mohit@1234`
- **Username:** `Yash_dev` | **Password:** `Yash@1234`

### Regular Users

- **Username:** `Manish_Rawat` | **Password:** `Manish@1234`
- **Username:** `karthik_bannu` | **Password:** `Karthik@1234`
- **Username:** `Slumber_420` | **Password:** `Praveen@1234`

## 🗂️ Project Structure

```
thread-social/
├── Thread_backend/
│   └── Thread_backend/
│       ├── src/main/java/com/example/thread/
│       │   ├── Auth/              # Authentication & JWT
│       │   ├── User/              # User management
│       │   ├── Post/              # Post functionality
│       │   ├── Comments/          # Comment system
│       │   ├── Likes/             # Like functionality
│       │   ├── Connections/       # User connections
│       │   ├── ContactUs/         # Contact form
│       │   └── TeamAboutUs/       # About us section
│       ├── pom.xml
│       └── .env.example
│
└── Thread_frontend/
    └── frontend/
        ├── src/
        │   ├── components/        # Reusable components
        │   ├── pages/             # Page components
        │   └── Utils/             # Utilities
        ├── package.json
        └── .env.example
```

## 🔒 Security

- JWT-based authentication
- Password encryption using BCrypt
- SQL injection protection via JPA
- CORS configuration for cross-origin requests
- Environment variables for sensitive data
- SSL/TLS encryption for database connections

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is licensed under the MIT License.

## 👥 Team

**Developed by:**

- Mohit Raghav
- Manjeet Kumar
- Sunil Tirwal
- Yash Aggarwal
- Umesh Singh Verma
- Harshit Chordiya

## 📧 Contact

For any queries, please reach out through the contact form on the website.

---

**⭐ Star this repository if you found it helpful!**
