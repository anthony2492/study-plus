# Architecture

**Directory of Classes and their locations**

## Architecture Diagram

![architecture](Architecture.png)

## Application Layer
**MainActivity**
- The main file to load the navigation for the application.

**Services**
- Centralize class that connects the logic layer to the persistence layers.

## Presentation (UI) Layer
**HomeFragment**
- This file is the landing screen when the app is loaded. It will hold the profile for the user.

**CueCardFragment**
- This file is the view for viewing cue cards.

**AddQuestionFragment**
- This file is the view for a form to add questions.

## Logic Layer
**QuestionHandler**
- Handles how the Question object interacts between the layers.

**ProfileHandler**
- Handles how the Profile object interacts between the layers.

## Data (Persistence) Layer
**IQuestionPersistence**
- The interface for the Question Persistence

**IProfilePersistence**
- The interface for the Profile Persistence.

### Stubs
**QuestionPersistenceStub**
- Stub. Temporary database for questions.

**ProfilePersistenceStub**
- Stub. Temporary database for profiles.

## Objects (Domain Specific Objects)
**Questions**
- The object that contains a question and an answer.

**Profile**
- The object that contains details about the user.