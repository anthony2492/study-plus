package comp3350.studyplus.objects;

public class Profile {
    private int PID;
    private String firstName;
    private String lastName;

    public Profile(int newPID, String firstName, String lastName) {
        this.PID = newPID;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public int getPID() { return this.PID; }

    public void setFirstName(String newFirstName) {
        this.firstName = newFirstName;
    }

    public void setLastName(String newLastName) {
        this.lastName = newLastName;
    }

}
