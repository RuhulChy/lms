# Library Management System

A small web app where a librarian logs in, manages books, and issues them to members and records their return.

I built this as a deliberate, time-boxed rehearsal of the classic Java web stack (servlets, JSP, JDBC) before moving on to Hibernate and Spring Boot. It is intentionally small.

## Features

- Librarian login and logout (session-based, passwords stored as bcrypt hashes)
- Authentication filter that protects every page except the login page
- Add, view, edit and delete books, with server-side input validation
- Friendly messages for a duplicate ISBN and for deleting a book that has issue records
- Issue a book to a member and record its return (each as a single database transaction)

## Tech stack

![Tech stack](https://skillicons.dev/icons?i=java,mysql,html)

Servlets, JSP + JSTL, JDBC, jBCrypt

## Dev tools

![Dev tools](https://skillicons.dev/icons?i=eclipse,git,github)

## How it works

```
Browser -> Servlet (controller) -> DAO -> MySQL
Browser <- JSP (view)           <- DTO <-
```

| Layer | Package / folder | Role |
|---|---|---|
| Controller | `controller` | Reads request parameters, validates, calls the DAO, forwards or redirects |
| DAO | `dao` | All SQL, using `PreparedStatement` and try-with-resources |
| DTO | `dto` | Plain objects for `Book`, `User`, `Member`, `Issue` |
| Connection | `connection` | `ConnectionFactory` hands out a new connection per call |
| Filter | `filter` | `AuthFilter` redirects anyone not logged in to `/login` |
| Views | `WEB-INF/views` | JSPs, reachable only through servlets |
| Database scripts | `db` | `schema.sql` and `data.sql` |

### URL map

| URL | Method | Action |
|---|---|---|
| `/login` | GET, POST | Show the login form, check credentials |
| `/logout` | GET | End the session |
| `/books` | GET | List books |
| `/books/new`, `/books/add` | GET, POST | Add a book |
| `/books/edit`, `/books/update` | GET, POST | Edit a book |
| `/books/delete` | POST | Delete a book |
| `/issue` | GET, POST | Issue a book to a member |
| `/return` | GET, POST | List books that are out, record a return |

### Notable details

- `issueBook` decrements `available_copies` and inserts the issue row in one transaction, with a guarded `UPDATE` so the last copy cannot be issued twice.
- `returnBook` sets the return date and restores the copy in one transaction.
- Passwords are checked with bcrypt, and a wrong username and a wrong password give the same message.
- The session id is changed at login, and the librarian recorded on an issue comes from the session, never from the form.

## Setup

**Requirements:** JDK 8 or later, Apache Tomcat 9 (not 10+, because the code uses `javax.servlet`), MySQL 8.0.16 or later (needed for `CHECK` constraints).

1. In MySQL, run `db/schema.sql`, then `db/data.sql`. Running the schema drops and recreates `library_db`.
2. Open `connection/ConnectionFactory.java` and set the MySQL username and password for your machine.
3. Import the project into Eclipse (Dynamic Web Project) and run it on Tomcat 9.
4. Open `http://localhost:8080/<project-name>/` and log in with the seeded librarian: username `shu`, password `<set in data.sql>`.

## Status

Book management and login are complete. The issue and return pages are implemented but have not yet been run end to end.

Not included on purpose: fines, reports, email, multiple roles, signup, member management, and styling.

## Screenshots

### Login
![Login Page](screenshots/login.png)

### Book List
![Book List](screenshots/book-list.png)

### Add Book
![Add Book](screenshots/add-book.png)

### Edit Book
![Edit Book](screenshots/edit-book.png)

### Issue Book
![Issue Book](screenshots/issue-book.png)

## What I learned

Layered design (controller, DAO, DTO), `PreparedStatement` and SQL injection, JDBC transactions, password hashing, sessions and filters, server-side validation, and forward versus redirect.
