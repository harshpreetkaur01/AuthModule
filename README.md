# Authmodule Readme

### AuthModule
AuthModule is a simple Java-based authentication module that handles user registration, login, and logout. It provides basic validation for email, username, and password, and supports role-based access with admin checking.

### Features

- Register new users with email, username, and password.
- Login existing users.
- Logout functionality.
- Role-based access check (Admin vs regular user).
- Input validation for email, password, and username.
- Console-based interaction.

### Prerequisites

- Java 8 or higher
- Maven or Gradle (optional, if building as a project)
- A BufferedReader for reading user input
- User DAO classes (UserLoginDao, UserRegisterDao) and User model class.

### Classes Overview

- AuthModule: Handles authentication and user interactions

  - registerUser(): Registers a new user

  - loginUser(): Logs in a user and returns a LoginResult

  - logout(): Logs out the current user

  - isLoggedIn(): Checks login status

  - isAdmin(): Checks if the logged-in user is an admin

- UserLoginDao & UserRegisterDao: Handles database operations for login and registration (you need to implement these according to your data storage).

- User: Model class representing a user with attributes like email, username, and password.

- InputValidator: Handles validation for email, password, and username.


### Validation Rules

- Email: Must follow standard email format (e.g., user@example.com)

- Password: Minimum 8 characters, at least one letter and one number

- Username: Cannot be empty
