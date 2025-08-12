---
geometry: margin=1in
---
# PROJECT Design Documentation

## Team Information
* Team name: Team 1a
* Team members
  * Kosmo Sarigiannis
  * Huy Le
  * Jason Ting
  * Toby Prescott

## Executive Summary

This is a summary of the project.

### Purpose
U-fund is made to help manage and support the variety of needs for a non-profit organization. Through the website, Managers can list what they need, and helpers can fund the needs they want to support.

### Glossary and Acronyms

| Term | Definition                        |
|------|-----------------------------------|
| SPA  | Single Page                       |
| MVP  | Minimum Viable Product            |
| UI   | User Interface                    |
| API  | Application Programming Interface |
| DAO  | Data Access Object                |

## Requirements

This section describes the features of the application.

### Definition of MVP
The MVP must include the ability for users to do the following:
- Create a new helper account
- Login to an account
- Managers to create, update, and delete needs.
- Helpers to add, remove, and checkout needs.

### MVP Features
***Epic**: As a helper I want to be able to fund needs I want to support.

**Stories**

Browse Needs
- As a helper I want to see and be able to search through a list of needs so I can choose needs to fund.

Adding Needs
- As a helper I want to be able to put needs into a funding basket so I can later check out and fund them.

Removing Needs
- As a helper I want to be able to remove needs from my funding basket when I no longer want to support them.

Check Out
- As a helper I want to be able to check out needs so I can support and fund them.

***Epic**: As a needs manager I want to be able to list my needs so they can be funded.

**Stories**

Create Needs
- As a needs manager I want to be able to create and post my needs to a needs list so helpers can find them.

Edit Needs
- As a needs manager I want to be able to edit my needs for when they have changed.

Delete Needs
- As a needs manager I want to be able to remove my needs so I don’t get funding for needs I no longer need.

### Enhancements
- Sort By button Helper (name,priority, quantity,cost): The Helper can make the list of needs appear in the increasing order based on each category they choose.

- Sort By button Manager (name,priority, quantity,cost): The Manager can make the list of needs appear in the increasing order based on each category they choose.

- Messages: Helpers can message the manager, and the manager can send messages back to specific helpers. Managers can also search through messages by username

- Password: User can set a password upon account creation so that no one else can access their account. Passwords are hashed so anyone accessing the database can't decipher them.

## Application Domain

This section describes the application domain.

![Domain Model](domain-model.png)

This diagram is all about how the "U-Fund" system works. Imagine it like a team project where everyone has their role:

**U-Fund**: This is the big boss of the system. It’s like the main club or organization that has a bunch of Needs and Users.

**Helper**: These are the go-to people who help make things happen. They can edit their Funding Basket, which is basically where all the needs they want to support are listed.

**Funding Basket**: This is where Helpers can add or remove the needs that they want to fund. It’s like a wishlist for the helper.

**Manager**: Think of them as the project leads. They keep the U-Fund running smoothly, respond to helper questions, and have the keys to the Cupboard to create, update, and delete Needs (like tasks or goals).

**Cupboard**: Managed by the Managers, this is where all the needs are kept. It’s like the storage room for completed and uncompleted tasks.

**Need**: These are the specific things the project needs, like supplies or tasks. They come with details like it's name, priority, and cost. Helpers can check these out and fund them.

**Message**: Created by both users and managers, this is how helpers and managers can communicate and ask each other questions. The message contains the helper which was involved in the message, and a string of user content. Helpers can send the manager messages, and recieve responses from the manager. The manager can recieve messages from all of the users, and can respond to individual users.

In a nutshell, this setup is all about teamwork and making sure everything runs smoothly, with Helpers and Managers playing their parts to keep the U-Fund rocking!

The U-Fund application is designed to manage and fulfill various needs through the collaboration of Helper and Manager entities.

Need represents an individual need that requires fulfillment. Each Need has attributes such as Type, Priority, Cost, fulfilment status, and Description. Need entities are stored in both the Funding Basket and the Cupboard.

U-Fund is the central entity representing the application. It has multiple Helper and Manager entities.

Helper represents a user who helps fulfill needs. Each Helper has a username. A Helper can view and choose Need entities and edit their Funding Basket.

Manager represents a user who manages the needs.
Each Manager has a username. A Manager controls the cupboard and can create and edit Need entities.

Funding Basket represents a collection of Need entities that a Helper is interested in fulfilling. Each Helper has one Funding Basket that can store multiple Needs.

Needs Cupboard Represents a collection of all unfulfilled Need entities in the application. The Cupboard stores multiple Need entities and can be edited by a Manager.

## Architecture and Design

This section describes the application architecture.

### Summary

The following Tiers/Layers model shows a high-level view of the webapp's architecture. 
**NOTE**: detailed diagrams are required in later sections of this document.

![The Tiers & Layers of the Architecture](architecture-tiers-and-layers.png)

The web application, is built using the Model–View–ViewModel (MVVM) architecture pattern. 

The Model stores the application data objects including any functionality to provide persistance. 

The View is the client-side SPA built with Angular utilizing HTML, CSS and TypeScript. The ViewModel provides RESTful APIs to the client (View) as well as any logic required to manipulate the data objects from the Model.

Both the ViewModel and Model are built using Java and Spring Framework. Details of the components within these tiers are supplied below.


### Overview of User Interface

This section describes the web interface flow; this is how the user views and interacts with the web application.

Our current web interface flows as follows: 
- You start at a log in page where you put in a username and password to log in.

 ![Login Page](UI-Login.png)

- New helpers can also create an account by going to the  "Create Account" page and typing their desired username and password and clicking the create account button. 

 ![Create Account Page](UI-CreateAccount.png)

When you log in there are two possible pages you will see whether you are a manager or helper: 
- **Managers** will be met with a page listing all existing needs with a place to create new needs and buttons next to the existing needs to edit and delete them. When going to create a new need they must simply fill out the name, priority, and cost fields and click the "Add need" button. To update a need manager must click the "Update Need" button below the need which will show a dropdown with the current properties which you can then edit. To save the changes they click the "Update" button in the dropdown. To delete the need, managers need to click on the "Delete" button below the need and confirm their deletion, and the need will be deleted from the list of needs. 

 ![Manager Page](UI-Manager.png)

- **Helpers** will be met with a similar list of needs when clicking "Browse Needs". By clicking the "Add" button next to a need, they can add one of that need to their funding basket. They can also put words in a search bar to look for specific need names. Helpers can see the needs they have added by clicking on the "Funding Basket" button. In the funding basket page they can remove needs from their funding basket by clicking the "Remove" button or edit the quantity they want to fund by clicking the +/- buttons next to each need. In their funding basket, helpers can also clear the whole basket by clicking the button "Clear Basket". By clicking the checkout button, they will see a popup to confirm that they want to checkout, and then their basket will be checked out and cleared.
 ![Helper Browser Page](UI-Helper.png)
 
 ![Helper Funding Basket Page](UI-HelperFunding.png)

 - **Messaging** is done using the messages tab for both manager and helpers. Helpers may only send messages to the manager and only view messages from the manager or themselves. Managers can send messages to specific helpers, and also search through their messages by helper name to separate conversations.

 ![Helper Browser Page](UI-HelperMessage.png)
 ![Manager Page](UI-ManagerMessage.png)


### View Tier
- app.component.ts : Contains the logic for the title and the style
- app.module.ts : Imports the essential Angular modules 
- message.service.ts : Interacts with the backend API to manage the messages
- need.service.ts : Interacts with the backend API to manage the needs
- Need.ts : An interface for the needs
- User.ts : An interface for the users
- Message.ts : An interface for the messages
- main.ts : The entry point of the application
- basket.components.ts : Managers the helper's funding basket by interacting with NeedService
- browser.component.ts : Provides search functionality to get filtered results from the needs
- helper.component.ts : Linked to the HTML template and CSS file
- manager.component.ts : Linked to the HTML template and CSS file
- create.component.ts : Handles user creation
- create.service.ts : Handles user creation
- login.component.ts : Handles user authentication
- login.service.ts : Handles user login process and managers the current user's session
- messages.component.ts : Diplays all messages for Manager and allows them to be created.
- needs.component.ts : Allows user to view, add, update, edit, and delete needs

The view tier contains a variety of services and components to display the website. The app component and module are there to bring all the components together and are the base of the website. The Need, User and Message typescript files are simply interfaces for it to function.

The first components you interact with is the login component which allows you to login to u-fund. The login service is the part which checks your password and username and keeps track of who you are for other components to use. There is also the create component and service responsible for making new helper accounts.

The needs service is responsible for sending http requests to get, add, change, and delete needs and users; Helpers use this service to manage their funding basket through the the browser or basket components, while managers use it to update, create, and delete needs through the needs component.

 ![Sequence diagram: Get Needs](SD3.png)
 ![Sequence diagram: Add need to Funding](SD2.png)

The message service and component are all about sending and recieving messages, and look different from Manager to Helper. They can both send messages using these, although the manager can view and send messages from and to specific helpers.

### ViewModel Tier
- CupboardController.java : Handles REST API requests from user in regards to the cupboard.
- UserController.java : Handles REST API requests from user in regards to the user class.
- MessageController.java : Handles REST API requests from user in regards to the messages.

The view model tier takes HTML requests and gives the data to the model tier to do those requests.
- Needs: Can be created, destroyed, and updated. The only field that can't be changed manually is the ID of the need.
- Users: Only helper users can be created, but only updated in a field called the funding basket. 
- Messages: Can be created, that is all.
Note that every single object listed can also be gotten and searched for, with needs searching by name, users
searching by username, and messages searched by its helper user.

![ViewModel Tier class diagram 1](ViewModelSprint4.png)

### Model Tier
- Need : Stores all the properties of a need, json compatible.
- CupboardFileDAO : Handles the storage and getting of needs to and from a json file.
- User : Stores all the properties of a User, json compatible.
- UserFileDAO : Handles the storage and getting of users to and from a json file.
- Message : Stores all the properties of a Message, json compatible.
- MessageFileDAO : Handles the storage and getting of messages to and from a json file.

The model tier stores and changes all of the need, user, and message data. Using the objects and their respective
FileDAO's, each piece of data can be used as follows:
- Needs: Has an ID, name, priority, cost, quantity, and fulfilled. A need is fulfilled when it's fully funded.
- Users: Has a username, password, is manager, and funding basket. Is manager tracks if the user is a manager or not, and the funding basket stores the ID's of all the needs it contains.
- Messages: Has an ID, user, content, and a flag that keeps track of whether it was sent by a manager or not. The user of a message is always the helper who sent or was sent the message.
Note that every single object listed can also be gotten and searched for, with needs searching by name, users
searching by username, and messages searched by its helper user.

![Model Tier class diagram 1](Sprint3-Model.png)

## OO Design Principles

We follow OO design principles as closely as we can across all tiers of our program:

**Single Responsibility Principle (SRP)**
1. How is the principle applied in our design?

The domain objects—Need, User, and Message—are responsible solely for encapsulating the respective data (all JSON compatible) and any closely related behavior.

The DAO classes—CupboardFileDAO for managing need persistence, UserFileDAO for user data, and MessageFileDAO for message information—handle file I/O and JSON serialization/deserialization exclusively. This clear separation ensures that no class performs more than one function, which simplifies maintenance and testing.

2. Suggested improvements for better adherence:

Continuously audit methods within each class to confirm no hidden responsibilities have crept in; if any method handles more than one concern, refactor it into helper classes or functions.

Consider breaking down any large or complex methods in the DAOs into smaller sub-methods that focus on a single task (e.g., error handling, data validation, serialization) to further reinforce SRP.

**Pure Fabrication**
1. How is the principle applied in our design?

CupboardFileDAO, UserFileDAO, and MessageFileDAO are technical classes created solely to manage file persistence. They don’t represent any real-world entity; rather, they provide an infrastructural service by isolating JSON file operations from domain logic.

Meanwhile, the domain classes (Need, User, Message) are pure representations of business data, free from concerns about how data is stored or retrieved.

2. Suggested improvements for better adherence:

Introduce a shared base or generic interface for file-based persistence to avoid redundancy across CupboardFileDAO, UserFileDAO, and MessageFileDAO.

Enhance these DAOs with features like centralized logging, error handling, and caching within a common utility module, further isolating technical details from business logic.

**Dependency Inversion Principle**
1. How is the principle applied in our design?

High-level modules like controllers or service layers interact with persistence through abstract contracts. For example, rather than directly instantiating a specific file DAO, the system depends on an abstraction that can be implemented by CupboardFileDAO, UserFileDAO, or MessageFileDAO.

This decoupling allows the domain logic (represented by Need, User, and Message) to remain independent of the specific file-handling mechanisms.

2. Suggested improvements for better adherence:

Adopt a dedicated dependency injection framework to manage the instantiation and injection of these DAOs, making it easier to swap out file-based implementations with other persistence mechanisms if needed.

Explicitly define and use DAO interfaces for Need, User, and Message that all file-based DAOs implement so that high-level components rely strictly on abstractions.

**Open/Closed Principle**
1. How is the principle applied in our design?

The design is structured so that while domain classes (Need, User, Message) and their associated persistence classes are stable, new persistence mechanisms can be added by creating new classes that implement the same DAO interfaces.

The controllers or service layers remain untouched when new implementations (say, switching from JSON file handling to database persistence) are introduced, as they depend only on the abstract interfaces.

2. Suggested improvements for better adherence:

Introduce design patterns like Factory or Strategy to manage the creation and selection of DAO implementations more dynamically.

Clearly document extension points and create interfaces that allow for additional behaviors without modifying existing code, thus reinforcing that the system is open for extension but closed for modification.

**Information Expert (Encapsulation of Domain Knowledge)**
1. How is the principle applied in our design?

Each domain model (Need, User, Message) encapsulates the data relevant to itself along with any intrinsic logic (such as validation or computed properties) that acts upon that data.

This makes each model the expert of its own information, ensuring that when domain-level changes are necessary, they are localized to their own class, not spread across various controllers or utilities.

2. Suggested improvements for better adherence:

Enrich domain models by integrating more domain-specific behaviors within them wherever it enhances clarity and encapsulation.

Consider making these objects immutable where possible to prevent accidental state changes, which can improve predictability in a multi-threaded or complex environment.


## Static Code Analysis/Future Design Improvements

1. For the message type, the equals method does not check type. This could result in a nullPointerException that is not handled. This is not good practice, and although it is unlikely to effect us in a smaller project such as this one, in larger codebases, methods need to be able to handle things such as invalid parameters correctly. Our solution to this issue would be to add a o.getClass() == this.getClass() check into the equals method. If the check fails, the method immediately returns false. 
![Issue 1](StaticAnalysis1.jpeg)

2. Across multiple classes, we return response entities of a specific type. (Ex. new ResponseEntity<Need>(newNeed,HttpStatus.CREATED)) We do not need to specify the type inside of the <> operator because it can inherit the type from the first parameter. Again, this is a minor issue, and it does not affect the function of the code, but unnecessary text can make code less readable, and establish bad coding habits. The fix would be to go through each of the controller classes and remove the types from the <> operators.
![Issue 2](StaticAnalysis2.jpeg)

3. In the equals method for the Message type, there is an unnecessary boolean statement that will always evaluate to true. In the statement we check to see if o, the object passed into the function is null. The method can not be called with a null variable, so the statement will never evaluate to be true. This issue hurts the readability of the code, and performs an unnecessary operation. In the future we will not include null checks in situations like this one.
![Issue 3](StaticAnalysis3.jpeg)

One major piece of code refactoring we would complete if we had time would concern the funding basket. We would fundamentally change how the funding basket is implemented in order to simplify its frontend use, and adhere more towards the object oriented design principles. Instead of storing the basket as an ArrayList of needs, it would store the basket as a hash map of ID's and Quantities. This would simplify the User type greatly, and would reduce the dependencies between User and Need. It would also allow us to avoid storing quantity selected as a unique variable in the frontend, which would make the overall tier structure easier to read and understand.

In terms of possible design improvements, we have discussed some different ways on how we could improve the User Experience and make the User Interface more intuitive and efficient. On the user experience side, we could provide a description for needs, or possibly an image associated with each need that can be set by the manager. In the messaging system, we could provide more information to the user about the messages, such as sent/received times. Our User Interface is fairly simple, which benefits usability at the cost of style. Almost all of the content in our application is on the left side of the screen, we can change the layout of different elements so we can more efficiently use the space available. An example of this would be for the needs browser. If the list of needs is extensive, it would take a while to scroll through all of them. By spacing out the list across the entire screen, we would be able to display the needs in a readable format that does not require as much scrolling.

## Testing
- For testing we are using unit tests.
- Our current code coverage tests cover the backend parts of the project.
- For frontend, we mainly test our code manually by running the application. 
- If some features we needed to test were not implemented in the front end yet, we would alternate between sending CURL requests through the terminal window, and viewing changes in the web page.
- Multiple team members manually test the code during the code review.
- Edge Cases, we tested our code to make sure that we create a new user with the same username
- Manual Testing, we tested that everything in our acceptace criteria was working

### Acceptance Testing

All 16 user stories for sprint 2 pass their acceptence criteria tests. During the sprint we would run into issues of certain stories not passing all of their acceptance tests. We resolved these issues during pull request code reviews, and rectified any issues in the code before merging it with main. As mentioned before, the majority of our acceptance testing was done manually by team members acting as users. There are no major concerns surrounding our testing of the primary MVP features at this point.
All the user stories for sprint 3 pass their acceptace criteria tests. The majority of the testing was done by the team member who completed the user story. The other team members would then look over the tests before the pull request was merged into the main branch. There are no major concers surrounding our primary MVP features. 

### Unit Testing and Code Coverage
We followed a unit testing strategy focused on core logic. The code coverage should cover all of the code. 

Most of our code is covered in all of the tiers for needs, users, and messages. The only things that are 
currently not covered is some simple setter and getter methods, rare edge cases for equals() functions, and hash functions. Our code coverage sits around 95%, and is sufficient for this sprint.

![Code Coverage Overall](code-coverage-overall-sprint4.png)
![Code Coverage for Controller Tier](code-coverage-controller-sprint4.png)
![Code Coverage for Model Tier](code-coverage-model-sprint4.png)
![Code Coverage for Persistence Tier](code-coverage-persistence-sprint4.png)
![Code Coverage for ufundapi](code-coverage-ufundapi-sprint4.png)

### Future Design Improvements
- Use dependency injection for DAOs, enabling easy swapping of persistence methods.
- Define interfaces (Need, User, Message) for all DAOs.
- Employ Factory/Strategy patterns for dynamic DAO creation/selection.
- Document extension points and use interfaces for extensibility without modification.
- Enrich domain models with behaviors, favoring immutability where suitable.
- Regularly review and refine DAO interfaces for conciseness and focus.

## Ongoing Rationale
- (2025/02/15): Sprint 1: We will use the HeroesAPI as a baseline for this projects
- (2025/03/06): Sprint 2: We have decided that funding baskets will be a part of the User class and hold need ID's, inaccessable to managers, but helpers can see it.
- (2025/03/18): Sprint 3: We have decided that one of our enhancements will be a messaging system, where helepers can send messages that go to the manager, and managers can send messages to specific helpers.
- (2025/03/22): Sprint 3: We have decided that another one of our enhancements will be a password system so it will be more secure.