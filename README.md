# Video Game Store

<!-- HOW TO USE THIS TEMPLATE
     Save it as README.md at the root of your project, next to pom.xml. Replace every comment like this one
     with your own text; comments do not show on GitHub, so what you leave untouched shows as an empty heading.
     Two sections are optional and say so: Class Diagram, and Data and configuration. When your project does not
     need one, delete the whole section, heading included. Every other section stays. -->

<!-- One sentence under the title: what the app is, for whom.
     Example: A console app that keeps a store's inventory in a csv file and lets a clerk search it. -->

## Description of the Project
A fullstack application containing a Spring Boot backend. Connects to a MySQL server as a database. Creates endpoints for the frontend to use.
<!-- Three to five sentences. What the application does, who uses it, what problem it solves.
     Write it for someone who has never seen the workbook: a recruiter, a classmate, you in six months. -->

## Features

<!-- One bullet per thing the app can do, in the order of your menu. Mark bonuses.
     For an API (Capstone 3), one line per endpoint instead: method, path, what it does.
     Be honest: list what works. If something is half done, say so under Future Work instead.
     Example:
     - Shows every product in the store
     - Searches products by name (bonus) -->
- `/login` - Allows users to login and gives them a JWT
- `/register` - Allows users to create a profile
- `/categories` - Get categories, products within a category, POST, PUT, and DELETE categories if they have admin
- `/orders` - Creates an order based on the user's cart
- `/products` - Search products through a RequestParam, get a product by an id, POST, PUT, and DELTE if they have admin
- `/profile` - Allows users to get and update their profile
- `/cart` - Allows users to create a cart, put products into their cart, update product in a cart, and delete their cart.

## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

- As A User, I want to be able to get categories and products from that category, so I know what I can buy.
- As an Admin, I want to be able to insert, update, and delete categories, so that I can keep the store up to date with any changes to categories.
- As A User, I want correct results to show up when using the products endpoint, so that I can get the products that I want.
- As an Admin, I want all updates to stick when updating Products, so the product accurately reflects any changes I make.
- As a User, I want a shopping cart to store the items I want to buy, so that I can keep track and come back to the cart whenever I want.
- As a User, I want to be able to view and update my profile, so that I can personalize my account.
- As a User, I want to be able to check out my cart, so that I can buy everything I stored in my cart.

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/ECommerceApplication.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'ECommerceApplication.main()'.

### Data and configuration

<!-- OPTIONAL. Anything the program needs that is not code: data files and where they must sit, files the
     program creates, a database script to run first, a settings file to edit (connection, port).
     If there is nothing, delete this subsection, heading included.
     Example:
     - `inventory.csv` sits at the project root, next to `pom.xml`. The program reads it at start.
     - `logs.txt` is created by the program at the project root on the first run. -->
- Run `create_database_videogamestore.sql` in a MySQL server

## Technologies Used

- Java 17
- IntelliJ IDEA
- Spring Boot
- MySQL
- Insomnia
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/menu.png)

![One feature in action](images/feature.png)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java
@Test
@WithMockUser(username = "A")
void postOrder_UserLoggedIn_ReturnsCreated() throws Exception {
    User user = mock(User.class);
    when(user.getId()).thenReturn(200);
    when(userService.getByUserName("A")).thenReturn(user);
    when(orderService.postOrder(200)).thenReturn(new Order());

    mockMvc.perform(post("/orders")).andExpect(status().isCreated());

    verify(orderService, times(1)).postOrder(200);
}
```
Tests if a given user is logged in and can post an order. Makes sure that the order is posted, only once, when userid 200 posts a cart.

## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

- Custom frontend
- Unit tests for every controller, service, and repository
- Validation on entities

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Tony Zhang**

## Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you to Raymond for his guidance throughout LTCA.