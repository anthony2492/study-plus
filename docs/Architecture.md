# Architecture

**Directory of Classes and their locations**

## Architecture Diagram

![architecture](Architecture.png)

## Application Layer
[MainActivity]
- The main file to load the navigation for the application.

[Services]
- Main class that deals with the persistence layers.

## Presentation (UI) Layer
[HomeFragment]
- This file is the landing screen when the app is loaded. It will hold the profile for the user.

[CueCardsFragment]
- This file is the view for viewing cue cards.

[AddQuestionFragment]
- This file is the view for a form to add questions.

## Logic Layer
[QuestionHandler]
- Handles how the Question object interacts between the layers.

[ProfileHandler]
- Handles how the Profile object interacts between the layers.

## Data (Persistence) Layer
[IQuestionPersistence]
- The interface for the Question Persistence

[IProfilePersistence]
- The interface for the Profile Persistence.
- 
### Stubs
[QuestionPersistenceStub]
- Stub. Temporary database for questions.

[ProfilePersistenceStub]
- Stub. Temporary database for profiles.

## Objects (Domain Specific Objects)
[Questions]
- The question object. Contains an question and answer.

[Profile]
- The object that contains details about the user.