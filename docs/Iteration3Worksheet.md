# Iteration 3 Worksheet

## What technical debt has been cleaned up?
Show links to a commit where you paid off technical debt. Write 2-5 sentences that explain what debt was paid, and what its classification is.

TODO:
QuestionViewer/CueCards on main menu.

We made the decision to have our cue cards a selectable menu option in both iteration 1 and 2. In iteration 2, we decided to change our UI and push forward with our courses feature. A distinct characteristic of courses would be the ability to have course tags on questions and make all the cue cards with a certain tag available in that tag.

We made a **prudent** and **deliberate** decision to continue to have our cue cards viewable on our iteration 2 release. Our intention was to make each question/cue card have courses tags and have categorized cards behind course selections. However, we did not have enough time to wire our cue cards questions with course tag for the release. We did not want to "hide" the cue cards feature from the user knowing that we will not be able to select it directly from the menu.

AddQuestion on the main menu.

We made a **prudent** and **deliberate** decision to have add question a selectable choice on the bottom navigation menu. We wanted the option to add question to be another choice on our cue cards but were not able to fit it into the iteration 2 release. Adding questions to our question bank is still an important feature in our application and we did not want to hide it from the user.

## What technical debt did you leave?
What one item would you like to fix, and can’t? Anything you write will not be marked negatively. Classify this debt.

The ability to add more tags to further categorize and organize the questions added. This will help users to separate their questions by terms, weeks, etc. We made the prudent and deliberate decision to leave this as debt due to time constraints and the complexity of adding tags while connecting the courses and questions feature. We wanted users to still be able to organize their questions by material at the very least.

## Discuss a Feature or User Story that was cut/re-prioritized
When did you change the priority of a Feature or User Story? Why was it re-prioritized? Provide a link to the Feature or User Story. This can be from any iteration.

A feature that we decided to cut was the [Profile](https://code.cs.umanitoba.ca/3350-summer2023/teameleven-11/-/issues/3) feature. We made this decision because the current application is for a single user. We still feel as if [Progress Reports](https://code.cs.umanitoba.ca/3350-summer2023/teameleven-11/-/issues/7) can be a valuable feature by itself and did not need to be directly linked to Profiles. We initially aimed to have this feature complete but did not have our quiz game ready for statistic tracking. We will still not able to get to this feature this iteration as there are still other work that needs to be done such as acceptance tests and completing tag feature.


## Acceptance test/end-to-end
Write a discussion about an end-to-end test that you wrote. What did you test, how did you set up the test so it was not flaky? Provide a link to that test.

## Acceptance test, untestable
What challenges did you face when creating acceptance tests? What was difficult or impossible to test?

## n+1 Acceptance test
From class, every team must post an acceptance test script to the forum. Look at team n+1’s acceptance test, and record yourself performing it (the android emulator can do screen recordings!). Post that recording to the forum, link to it here.




## Velocity/teamwork
Did your estimates get better or worse through the course? Show some evidence of the estimates/actual from tasks.

Our iteration 1 time estimates were a lot higher than the actual time spent. Compared to iteration 2, we found that we were able to better estimate how much time was spent on our development tasks. This was due to having a better idea of our architecture laid out.

![TeamVelocity](./TeamVelocity.png)
