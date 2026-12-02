# Spring Boot RequestParam Example

## Project Overview

This project demonstrates how to use the `@RequestParam` annotation in Spring Boot with Spring MVC.

It explains how to receive query parameters sent by a client through an HTTP GET request, process the information in a Controller, and display a dynamic response on a JSP page.

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- JSP (JavaServer Pages)
- HTML
- Maven

## Features

- Handling HTTP GET requests.
- Receiving client information using `@RequestParam`.
- Processing request parameters in the Controller.
- Passing data from Controller to JSP using the `Model` interface.
- Displaying dynamic messages using JSP Expression Language (EL).

## Example URL

```text
http://localhost:8484/SubbuTechTalkApp/getInfo?name=Vishal&course=JavaFullStack
```

## Expected Output

```text
Hello Vishal I hope you are learning this JavaFullStack course
```

## Project Structure

```text
src/main/java/com/naresh/
    └── controller/
        └── QueryController.java

src/main/webapp/view/
    └── home.jsp

src/main/resources/
    └── application.properties
```

## Concepts Learned

1. Spring MVC architecture.
2. `@Controller` annotation.
3. `@GetMapping` annotation.
4. `@RequestParam` annotation.
5. HTTP GET requests.
6. Model interface.
7. Passing data from Controller to JSP.
8. JSP Expression Language.

## Author

**Naresh Yelamoni**

GitHub: [nareshyelamoni](https://github.com/nareshyelamoni)