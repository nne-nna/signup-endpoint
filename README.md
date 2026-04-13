# Signup Endpoint

A simple Spring Boot REST API for user signup.

## Tech Stack

- Java 21
- Spring Boot 4
- Maven
- Lombok

## Project Structure

```text
src/main/java/com/nnenna/signupendpoint
|-- controller
|   `-- SignupController.java
|-- exception
|   `-- SignupValidationException.java
|-- model
|   `-- Signup.java
|-- payload
|   |-- SignupRequest.java
|   `-- SignupResponse.java
|-- service
|   `-- SignupService.java
`-- SignupEndpointApplication.java
```

## Features

- Accepts `firstname`, `lastname`, and `email`
- Returns a signup success message
- Validates that `email` is not empty

## Run the Application

From the project root:

```powershell
.\mvnw.cmd spring-boot:run
```

The app starts on:

```text
http://localhost:8080
```

## API Endpoint

### `POST /signup`

Request body:

```json
{
  "firstname": "Joy",
  "lastname": "Usman",
  "email": "joyusman@gmail.com"
}
```

Successful response:

Status:

```text
200 OK
```

Body:

```json
{
  "message": "Dear Joy Usman, thank you for signing up with joyusman@gmail.com"
}
```

Validation error response when email is empty:

Request body:

```json
{
  "firstname": "Joy",
  "lastname": "Usman",
  "email": ""
}
```

Status:

```text
400 Bad Request
```

Body:

```json
{
  "message": "Email is required"
}
```

## Testing in Postman

Set up your Postman request like this:

- Method: `POST`
- URL: `http://localhost:8080/signup`
- Header: `Content-Type: application/json`
- Body: `raw` -> `JSON`

Use either of the request examples above.

## Run Tests

```powershell
.\mvnw.cmd test
```
