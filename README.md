# Mastermind
  
![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)

## Description
The Mastermind game was designed using an object-oriented approach that focuses on modeling real-world concepts from the game domain as software objects. Rather than beginning with code, the design process started by understanding how the game works, identifying the major entities involved, and defining the relationships between those entities. This approach follows the principles of Object-Oriented Analysis and Design (OOAD) and aligns with the ICONIX Process emphasis on understanding the problem domain before implementation.

The design centers around the concept of a Game, which manages the overall gameplay and coordinates interactions between the other objects. Players participate in the game through the specialized roles of Codemaker and Codebreaker, both of which inherit common characteristics from the Player class. The Codemaker creates a SecretCode, while the Codebreaker attempts to discover that code by making a series of Guess objects throughout multiple Round instances.

Composition relationships were used where an object's lifecycle depends on another object. For example, a Game contains multiple Round objects, a Round contains a Guess, and a Guess contains multiple guess pegs. Aggregation relationships were used where objects can logically exist independently but are associated with larger structures, such as the relationship between the Game, Board, and Player objects. Associations were used to model interactions between objects, such as comparing a Guess to a SecretCode to generate Feedback.

The design follows the principle of high cohesion by assigning each class a single primary responsibility. For example, the SecretCode class stores the hidden code, the Guess class represents a player's attempt, the Feedback class records comparison results, and the Board maintains the history of guesses and feedback. This separation of responsibilities helps reduce coupling between classes and makes the system easier to understand, test, and maintain.

By modeling the game through interacting objects rather than procedural logic, the final design closely reflects the real-world rules and structure of Mastermind. This results in a system that is easier to extend, modify, and reason about while demonstrating core object-oriented concepts such as encapsulation, inheritance, composition, aggregation, and association.

## Design Process
I used an object-oriented design approach by first understanding the Mastermind problem domain before writing code. I identified the main concepts in the game, such as Game, Board, Player, SecretCode, Guess, Round, and Feedback, and then modeled those concepts as Java classes.

The development process started with noun analysis and domain modeling. After identifying the core entities, I defined how they relate to each other using “is-a” and “has-a” relationships. For example, Codemaker and Codebreaker are specialized types of Player, while a Game has a Board, a SecretCode, and multiple Round objects.

Each class was designed with one main responsibility. The Game class manages the flow of play, the Board stores guesses and feedback, the SecretCode stores the hidden code, the Guess represents a player’s attempt, and the Feedback class evaluates the guess. This keeps the design organized, easier to understand, and easier to maintain.

Overall, the project moved from problem-domain analysis, to UML/domain modeling, to Java implementation. The goal was to make the code reflect the object-oriented model clearly while demonstrating encapsulation, inheritance, composition, aggregation, and association.
  
## Table of Contents 
  
- [Mastermind](#mastermind)
  - [Description](#description)
  - [Design Process](#design-process)
  - [Table of Contents](#table-of-contents)
  - [Domain Modeling](#domain-modeling)
  - [Noun Analysis](#noun-analysis)
  - [Object Responsibilities](#object-responsibilities)
  - [Use Cases](#use-cases)
  - [UML Diagram](#uml-diagram)
  - [Use Case Diagram](#use-case-diagram)
  - [Class Diagram](#class-diagram)
  - [Sequence Diagram](#sequence-diagram)
  - [State Diagram](#state-diagram)
  - [Structural Mapping](#structural-mapping)
  - [Gameplay Sequence](#gameplay-sequence)
  - [Design Decisions](#design-decisions)
  - [Object-Oriented Design Principles](#object-oriented-design-principles)
  - [Installation](#installation)
  - [Usage](#usage)
  - [License](#license)
  - [Contributing](#contributing)
  - [Tests](#tests)
  - [Future Improvements](#future-improvements)
  - [AI Assistance Disclosure](#ai-assistance-disclosure)
  - [Questions](#questions)
  
## Domain Modeling


![alt text](image-1.png)


Entity Identification Through Noun Extraction and Entity Validation

To identify important entities in the Mastermind domain, I began by performing noun extraction on the game description. I carefully reviewed the rules and listed all significant nouns that appeared in the problem domain, including Game, Board, Player, Codemaker, Codebreaker, Secret Code, Guess, Feedback, Round, Row, Peg, Colored Peg, Key Peg, Color, Position, and Attempt.

After generating the initial list of candidate entities, I applied entity validation techniques to determine which nouns represented meaningful domain concepts and which were simply attributes, duplicates, or implementation details. For example, Color and Position were not modeled as separate entities because they describe characteristics of pegs rather than independent objects. Likewise, Attempt was removed because it represents the same concept as a Guess, and Result was represented by the Feedback entity.

The remaining entities were evaluated based on whether they had a clear purpose, responsibility, or relationship within the Mastermind domain. Game was identified as the central entity responsible for managing gameplay. Player, Codemaker, and Codebreaker represent the participants. SecretCode represents the hidden pattern that must be solved. Guess represents a player's attempt to discover the code, while Feedback represents the response generated after comparing a guess to the secret code. Round and Row were retained because they represent meaningful units of gameplay and board state.

I also refined the generic noun Peg into more specific domain concepts. GuessPeg represents the colored pegs used in guesses, while KeyPeg represents the feedback pegs used to communicate correctness. This refinement produced a more precise and understandable model.

By extracting nouns, eliminating duplicates and attributes, and validating each candidate against the problem domain, I was able to create a focused set of entities that accurately represent the core concepts of Mastermind while avoiding unnecessary implementation details. This process helped ensure that the domain model reflected the game itself rather than a particular software solution.

## Noun Analysis
To develop the Mastermind domain model, I performed noun analysis by carefully reviewing the game description and identifying all significant nouns that appeared in the problem domain. The purpose of this process was to discover the important concepts involved in the game and determine which concepts should become entities in the domain model.

The initial list of candidate nouns included terms such as Game, Board, Player, Codemaker, Codebreaker, Secret Code, Guess, Feedback, Round, Row, Peg, Colored Peg, Key Peg, Color, Position, Attempt, and Result.

Once the candidate nouns were identified, I evaluated each one to determine whether it represented a meaningful domain entity, an attribute, a duplicate concept, or an implementation detail. For example, Color and Position were treated as attributes because they describe characteristics of pegs rather than independent objects. Attempt was removed because it represented the same concept as a Guess, and Result was represented by the Feedback entity. The generic term Peg was refined into more specific concepts, such as GuessPeg and KeyPeg, to better reflect their distinct roles within the game.

After refinement, the final domain entities included Game, Board, Player, Codemaker, Codebreaker, SecretCode, Guess, Feedback, Round, Row, GuessPeg, and KeyPeg. These entities were retained because they represent important concepts that participate in the gameplay and interact with one another through meaningful relationships.

This noun analysis process helped ensure that the domain model was based on the actual Mastermind problem domain rather than implementation decisions. By systematically identifying, evaluating, and refining candidate nouns, I was able to create a consistent and focused set of entities that accurately represent the structure and behavior of the game.

## Object Responsibilities
Major Object Responsibilities

The Game class manages the overall flow of Mastermind. It starts the game, controls each round, tracks whether the game is still active, and determines whether the Codebreaker has won or lost.

The Board class stores the history of gameplay. It keeps track of each row, including the player’s guesses and the feedback received after each guess.

The Player class represents a general participant in the game. It provides the common base for the two player roles: Codemaker and Codebreaker.

The Codemaker class is responsible for creating or holding the SecretCode that the Codebreaker must solve.

The Codebreaker class is responsible for making guesses in an attempt to discover the secret code.

The SecretCode class stores the hidden pattern of colored pegs. It is the key object that guesses are compared against.

The Guess class represents one attempt by the Codebreaker. It stores the selected colored pegs for that round.

The Feedback class represents the response to a guess. It records how many pegs are correct in both color and position, and how many are correct in color but in the wrong position.

The Round class represents one turn of gameplay. It connects a Guess with the Feedback generated for that guess.

The Row class represents one visible row on the board. It records a guess and its feedback as part of the game history.

The GuessPeg class represents a colored peg used in a guess.

The KeyPeg class represents a feedback peg, such as black or white, used to show how accurate a guess was.

## Use Cases


![alt text](<image copy.png>)

![alt text](<image copy 2.png>)

![alt text](<image copy 3.png>)

![alt text](<image copy 4.png>)

![alt text](<image copy 5.png>)

![alt text](<image copy 6.png>)

![alt text](<image copy 7.png>)

![alt text](<image copy 8.png>)

![alt text](<image copy 9.png>)

![alt text](<image copy 10.png>)

![alt text](<image copy 11.png>)

![alt text](<image copy 12.png>)

![alt text](<image copy 13.png>)

![alt text](<image copy 14.png>)






Primary Use Cases and Gameplay Interactions

The primary use case is playing a game of Mastermind. The game begins when the Codemaker creates a hidden SecretCode. The Codebreaker then tries to solve that code by entering a Guess each round.

For each round, the Codebreaker selects a sequence of colored pegs. The system compares the Guess against the SecretCode and generates Feedback. The feedback tells the player how many pegs are the correct color in the correct position and how many pegs are the correct color but in the wrong position.

The Board records each Row, showing the guess and its feedback. This allows the Codebreaker to use previous feedback to make better guesses in later rounds.

The gameplay continues until either the Codebreaker guesses the full secret code correctly or the maximum number of rounds is reached. If the guess matches the SecretCode, the Codebreaker wins. If all rounds are used without solving the code, the Codemaker wins.

## UML Diagram



![alt text](image.png)



The UML class diagram represents the main objects in the Mastermind domain and how they relate to one another. The diagram focuses on the problem domain rather than implementation details, so it shows the important entities, their relationships, and basic multiplicities.

At the center of the model is the Game class. The Game controls the overall Mastermind session and is connected to the Board, Player, SecretCode, and Round objects. The Game depends on these objects to manage gameplay from start to finish.

The Player class is generalized into two specialized player roles: Codemaker and Codebreaker. This is an is-a relationship. A Codemaker is a type of Player who creates the secret code, and a Codebreaker is a type of Player who makes guesses.

The diagram also shows important has-a relationships. A Game has a Board, a Board has multiple Row objects, and each Row stores a Guess and its related Feedback. A Guess is made up of multiple GuessPeg objects, while Feedback is made up of multiple KeyPeg objects.

The SecretCode represents the hidden code that the Codebreaker is trying to solve. The Guess is associated with the SecretCode because each guess is compared against the secret code to produce feedback.

Overall, the diagram shows how the Mastermind system is organized into cohesive classes with clear responsibilities. It demonstrates inheritance through the player roles, composition through objects that belong strongly to other objects, and association through objects that interact during gameplay.

  

## Use Case Diagram

![alt text](image-3.png)


The use case diagram illustrates the interactions between the actors in the Mastermind system and the major functions the system provides. The diagram focuses on what users do with the system rather than how the system is implemented.

The primary actors in the system are the Codemaker and the Codebreaker, both of which are specialized types of Player. The Codemaker is responsible for creating the secret code, while the Codebreaker interacts with the system by making guesses and attempting to solve the code.

The main use case is Play Mastermind, which encompasses the overall gameplay process. Within this use case, the Codemaker performs the use case Create Secret Code, while the Codebreaker performs Enter Guess. After a guess is submitted, the system executes Generate Feedback by comparing the guess against the secret code.

Additional use cases include View Board History, which allows the Codebreaker to review previous guesses and feedback, and Check Win/Loss Condition, which determines whether the secret code has been solved or whether the maximum number of rounds has been reached. The game concludes with either Win Game or Lose Game, depending on the outcome of the final guess.

The use case diagram provides a high-level view of the system's functionality and clearly identifies the responsibilities of each actor. It shows how players interact with the Mastermind system and highlights the major gameplay interactions without exposing implementation details or class-level design decisions.

  
## Class Diagram 

![alt text](image-2.png)


## Sequence Diagram
The sequence diagram describes the order of interactions that occur during one round of the Mastermind game. It shows how the main objects communicate with each other over time as the Codebreaker makes a guess and receives feedback.

The interaction begins when the Game starts a new round. The Game prompts the Codebreaker to enter a Guess. The Codebreaker submits a sequence of colored pegs, which is stored inside the Guess object.

After the guess is created, the Game sends the Guess to be compared against the SecretCode. The SecretCode is the hidden code created by the Codemaker at the beginning of the game. The system compares each peg in the guess to the corresponding peg in the secret code to determine correct colors and correct positions.

Once the comparison is complete, a Feedback object is generated. The Feedback records the key peg results, such as correct color in the correct position and correct color in the wrong position. The Round then connects the Guess with its Feedback.

Finally, the Board records the completed Row, which contains both the guess and the feedback for that round. The Game then checks whether the guess matches the secret code. If it does, the Codebreaker wins. If not, the game either continues to the next round or ends when the maximum number of rounds has been reached.

  

  
## State Diagram
The state diagram represents the major states the Mastermind game moves through during gameplay. It shows how the game changes from one condition to another based on player actions and game results.

The game begins in the Start Game state. From there, the system moves into the Create Secret Code state, where the Codemaker creates the hidden code that the Codebreaker must solve.

After the secret code is created, the game enters the Waiting for Guess state. In this state, the Codebreaker is expected to enter a guess made up of colored pegs. Once the guess is submitted, the game transitions to the Evaluate Guess state.

During Evaluate Guess, the system compares the submitted guess against the secret code. The game then moves to the Generate Feedback state, where feedback is produced to show how close the guess was. This feedback may include correct color and correct position, or correct color in the wrong position.

After feedback is generated, the game checks the result. If the guess matches the secret code, the game transitions to the Codebreaker Wins state. If the guess is incorrect but rounds remain, the game returns to Waiting for Guess for another turn. If the guess is incorrect and no rounds remain, the game transitions to the Codemaker Wins state.

The state diagram helps show the lifecycle of a Mastermind game from start to finish. It emphasizes the repeated cycle of guessing, evaluating, and giving feedback until the game reaches one of its final states.

  
  

## Structural Mapping
The structural mapping shows how the major Mastermind objects are connected and how many of each object can participate in a relationship.

The Game is the main container for the system. One Game has one Board, one Codemaker, one Codebreaker, and one SecretCode. The Game also manages multiple Round objects because the Codebreaker can make several guesses before the game ends.

A Player is the general parent class for the two player roles. One Codemaker is a specialized Player, and one Codebreaker is also a specialized Player. This is a generalization relationship, meaning both roles are types of players.

The Codemaker creates or owns one SecretCode. The Codebreaker makes multiple Guess objects during the game, usually one per round.

The Board contains multiple Row objects. Each Row represents one round of play and stores exactly one Guess and one Feedback.

Each Guess contains multiple GuessPeg objects, usually four pegs in a standard Mastermind game. Each Feedback contains multiple KeyPeg objects, also usually up to four, depending on the number of correct pegs.

The SecretCode contains multiple colored pegs that form the hidden code. A Guess is associated with the SecretCode because each guess must be compared to the secret code to generate feedback.

In multiplicity terms, the main relationships are:

Game 1 ── 1 Board

Game 1 ── 1 Codemaker

Game 1 ── 1 Codebreaker

Game 1 ── 1 SecretCode

Game 1 ── 1..* Round

Board 1 ── 0..* Row

Row 1 ── 1 Guess

Row 1 ── 1 Feedback

Guess 1 ── * GuessPeg

SecretCode 1 ── * GuessPeg/ColoredPeg

Feedback 1 ── 0..* KeyPeg

Codebreaker 1 ── 0..* Guess

Codemaker 1 ── 1 SecretCode

This mapping helps show ownership, containment, and interaction between the objects while keeping the model consistent with the rules of Mastermind.

## Gameplay Sequence
Gameplay Sequence and Object Interaction Flow

The gameplay begins when the Game object starts the Mastermind session. The Game creates or connects the main objects needed for play, including the Board, Codemaker, Codebreaker, and SecretCode.

First, the Codemaker creates the SecretCode. The SecretCode stores the hidden sequence of colored pegs that the Codebreaker must solve.

Next, the game enters the round loop. For each round, the Game asks the Codebreaker to make a Guess. The Guess stores the selected GuessPeg objects entered by the player.

After the guess is submitted, the Game compares the Guess to the SecretCode. This comparison produces a Feedback object. The Feedback records how many pegs are correct in both color and position, and how many are correct in color but in the wrong position.

The Round object connects the Guess and its Feedback. Then the Board stores that completed round as a Row, so the player can review previous guesses and feedback.

After each round, the Game checks the win condition. If the guess matches the SecretCode, the game ends with the Codebreaker winning. If the guess is incorrect and rounds remain, the game repeats the same sequence. If no rounds remain, the game ends with the Codemaker winning.

## Design Decisions
Design Decisions

I designed the Mastermind project around the main domain objects from the game rather than starting with code first. The goal was to make the Java classes match the real Mastermind concepts as closely as possible.

I used a Game class as the main controller because the game needs one object responsible for managing the overall flow, starting rounds, checking win/loss conditions, and coordinating the other objects.

I separated Codemaker and Codebreaker as specialized player roles because they have different responsibilities. The Codemaker creates the SecretCode, while the Codebreaker makes guesses. Both still share the general idea of being a Player, so inheritance made sense.

I kept SecretCode, Guess, and Feedback as separate classes because each one represents a major concept in the game. The SecretCode is the hidden answer, the Guess is the player’s attempt, and the Feedback is the result of comparing the guess to the code.

I included a Board and Row so the game could track previous guesses and feedback. This reflects the physical Mastermind board, where each row shows one guess and its feedback.

I used composition where objects strongly belong together. For example, a Guess contains guess pegs, Feedback contains key pegs, and a Row contains one guess and one feedback result. These parts are not very meaningful outside the object that owns them.

I also avoided putting all behavior into one large class. Instead, each class has a clear responsibility. This supports high cohesion, low coupling, and makes the system easier to understand, maintain, and extend.

## Object-Oriented Design Principles
Several object-oriented design principles were used throughout the Mastermind project to create a model that is organized, maintainable, and closely aligned with the problem domain.

Encapsulation was used by grouping related data and behavior within individual classes. For example, the SecretCode class is responsible for storing the hidden code, while the Guess class manages the information associated with a player's guess. This prevents other objects from directly manipulating internal data and helps maintain the integrity of the game state.

Inheritance was used to model common behavior between players. The Player class serves as a general parent class, while Codemaker and Codebreaker are specialized subclasses. This allows shared player characteristics to be defined once while still supporting role-specific responsibilities.

Composition was used when objects have a strong ownership relationship. For example, a Guess is composed of multiple guess pegs, a Feedback is composed of multiple key pegs, and a Row contains both a guess and its feedback. These objects exist as part of a larger object and are not meaningful without it.

Association was used to model interactions between objects. For example, a Guess is associated with a SecretCode during the evaluation process, and the Game coordinates interactions among the board, players, rounds, and secret code.

The design also follows the principle of high cohesion, meaning each class has a focused responsibility. The Game manages gameplay, the Board stores game history, the SecretCode stores the hidden pattern, and the Feedback records evaluation results. Each class is responsible for a specific aspect of the system.

In addition, the project aims for low coupling by minimizing dependencies between classes. Objects interact through well-defined relationships and responsibilities rather than relying heavily on the internal details of other classes. This makes the design easier to understand, modify, and extend.

Overall, these object-oriented principles helped create a design that accurately models the Mastermind domain while promoting maintainability, reusability, and clarity.

## Installation 
Prerequisites

Before running the application, ensure that the following software is installed:

Java Development Kit (JDK) 17 or later
Command Prompt, PowerShell, Terminal, or another command-line interface
A Java-compatible IDE (optional), such as IntelliJ IDEA, Eclipse, or VS Code
Download the Project
Download or clone the project source code.
Extract the project files if they are provided in a ZIP archive.
Navigate to the project directory.
Compile the Application

Open a terminal in the project's src directory and compile all Java files:

javac *.java

This command will generate the corresponding .class files.

Run the Application

After compilation is complete, start the game using:

java Main
Running in an IDE

If using an IDE:

Create a new Java project.
Import all source files into the project.
Ensure the JDK is configured correctly.
Locate the Main class.
Run the Main class to start the game.
Gameplay
The Codemaker creates a secret code.
The Codebreaker enters guesses.
The system generates feedback after each guess.
The game continues until the secret code is solved or the maximum number of rounds is reached.
Troubleshooting

If the application does not compile:

Verify that Java is installed:
java -version
javac -version
Ensure all .java files are located in the same source directory.
Confirm that the filename containing the main method is named Main.java.
Recompile the project after making any code changes.
Example
cd MastermindJava/src
javac *.java
java Main

If compilation succeeds, the Mastermind game will launch in the console and be ready to play. 

## Usage 
The Mastermind application is a console-based game that allows a player to act as the Codebreaker and attempt to discover a hidden secret code within a limited number of rounds.

Starting the Game

After launching the application, the game initializes the board, creates the secret code, and displays instructions to the player. The player is then prompted to begin entering guesses.

Making a Guess

During each round, the player enters a sequence of colored pegs that represents their guess. The guess must contain the correct number of pegs required by the game rules.

Example:

Enter your guess:
RED BLUE GREEN YELLOW
Receiving Feedback

After a guess is submitted, the game compares it to the secret code and generates feedback. The feedback indicates:

Correct color in the correct position
Correct color in the wrong position

This information helps the player refine future guesses.

Example:

Feedback:
2 correct color and position
1 correct color but wrong position
Viewing Previous Rounds

The board displays previous guesses and their associated feedback so the player can track progress and make informed decisions in later rounds.

Example:

Round 1: RED BLUE GREEN YELLOW
Feedback: 1 correct position, 2 correct colors

Round 2: RED PURPLE GREEN ORANGE
Feedback: 3 correct positions, 0 correct colors
Winning the Game

The player wins when all pegs in the guess match the secret code exactly.

Example:

Congratulations!
You solved the secret code.
Losing the Game

If the player uses all available rounds without correctly guessing the secret code, the game ends and reveals the secret code.

Example:

Game Over
You have used all available guesses.

Secret Code:
RED BLUE GREEN YELLOW
Ending the Application

The application terminates automatically after a win or loss condition is reached. To play again, restart the program.

Overall gameplay follows this sequence:

Start the game.
Generate the secret code.
Enter a guess.
Receive feedback.
Review previous guesses.
Repeat until the code is solved or rounds are exhausted.
Display the final result and end the game.
  
## License
This application is covered under the following license: 
  
[MIT License](https://opensource.org/licenses/MIT)
  
## Contributing 
  
  
## Tests 
Test Instructions

The Mastermind application can be tested by running the game and verifying that all major gameplay features work as expected. Testing should focus on validating game flow, guess evaluation, feedback generation, win conditions, loss conditions, and board updates.

Compiling and Running the Application

Compile and run the application before testing:

javac *.java
java Main
Functional Test Cases
Test Case 1: Game Startup

Objective: Verify that the game initializes correctly.

Steps:

Launch the application.
Observe the startup messages.

Expected Result:

The game starts without errors.
A secret code is generated.
The player is prompted for a guess.
Test Case 2: Valid Guess Entry

Objective: Verify that valid guesses are accepted.

Steps:

Enter a guess using the correct number of colors.
Submit the guess.

Expected Result:

The guess is accepted.
Feedback is generated.
The board records the guess and feedback.
Test Case 3: Feedback Generation

Objective: Verify that feedback accurately reflects the guess.

Steps:

Enter several guesses.
Compare the feedback to the expected results.

Expected Result:

Correct colors in correct positions are reported accurately.
Correct colors in incorrect positions are reported accurately.
No duplicate feedback is generated incorrectly.
Test Case 4: Board History

Objective: Verify that previous rounds are stored correctly.

Steps:

Enter multiple guesses.
View the board after each round.

Expected Result:

Each row displays the guess and associated feedback.
Previous rounds remain visible.
Test Case 5: Winning Condition

Objective: Verify that the game recognizes a correct solution.

Steps:

Enter the correct secret code.
Submit the guess.

Expected Result:

The game announces a win.
No additional rounds are played.
The application terminates or reaches the end state.
Test Case 6: Losing Condition

Objective: Verify that the game ends after all rounds are used.

Steps:

Continue entering incorrect guesses.
Exhaust all available rounds.

Expected Result:

The game announces a loss.
The secret code is revealed.
The application terminates or reaches the end state.
Test Case 7: Boundary Testing

Objective: Verify handling of edge cases.

Steps:

Enter guesses at the minimum and maximum allowed size.
Test repeated colors if the game supports them.
Test completely incorrect guesses.

Expected Result:

The application handles all valid boundary conditions correctly.
Feedback remains accurate.
Regression Testing

After making any changes to the code, repeat the following tests:

Game startup
Guess submission
Feedback generation
Board updates
Win condition
Loss condition

This ensures that new changes do not break previously working functionality.

Success Criteria

The application passes testing when:

The game starts successfully.
Guesses are processed correctly.
Feedback is accurate.
The board records gameplay history correctly.
Win conditions are detected correctly.
Loss conditions are detected correctly.
No runtime errors or unexpected behavior occur during gameplay.

## Future Improvements
  

## AI Assistance Disclosure
  


## Questions
Githubname: theReal4m4d3u5
  
https://github.com/theReal4m4d3u5
  
averyajacobson@gmail.com
  
  