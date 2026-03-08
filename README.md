# Java Github Access Assignment API
---

# Prerequisites

Make sure the following are installed:

* Java 17 or later
* Maven
* Git
* Postman or curl (optional for API testing)

---

# How to Clone the Repository
Use the following command:

```
git clone https://github.com/PRYNSHU/Github-access-api-assignment.git
```

---

# How to Generate GitHub Personal Access Token

Steps:

1. Login to GitHub
2. Click your **profile icon**
3. Go to **Settings**
4. Open **Developer Settings**
5. Click **Personal Access Tokens**
6. Select **Tokens (classic)**
7. Click **Generate new token**
8. Select required permissions (for example `repo`)
9. Click **Generate Token**
10. Copy the generated token and save it securely.

⚠️ Note: GitHub will only show the token **once**.

---

# How to Run the Project

### Step 1: Navigate to Project Directory

```
cd java-assign
```

### Step 2: Build the Project

```
mvn clean install
```

### Step 3: Run the Application

```
mvn spring-boot:run
```

OR run the main class:

```
JavaAssignApplication.java
```

---

# Application URL

Once started, the application will run at:

```
http://localhost:8080
```

---

# How to Call the API Endpoint

### Endpoint

```
GET /api/github/access-report
```

### Full URL

```
GET : http://localhost:8080/api/github/access-report
---
```
### Token and org add
## Add the token and org name inside the src/main/resources/application.yml file.
---


# Project Structure

```
javaassign
│
├── pom.xml
│
└── src
    └── main
        ├── java
        │   └── org
        │       └── example
        │           └── javaassign
        │
        │               ├── JavaassignApplication.java
        │               │
        │               ├── controller
        │               │     GithubController.java
        │               │
        │               ├── service
        │               │     GithubService.java
        │               │
        │               └── model
        │                     RepositoryDTO.java
        │
        └── resources
            └── application.yml```

---
