package comp3350.studyplus.data.stubs;

import java.util.*;

import comp3350.studyplus.data.ProfilePersistence;
import comp3350.studyplus.objects.Profile;

public class ProfilePersistenceStub implements ProfilePersistence {
    private List<Profile> profileList;

    public ProfilePersistenceStub() {
        this.profileList = new ArrayList<>();

        Profile testProfile = new Profile(1430, "Maria", "Smith");
        profileList.add(testProfile);
    }

    public List<Profile> getProfileList() { return this.profileList; }

    public Profile getProfileByID(int PID){

        for(int i = 0; i < profileList.size(); i++) {
            if(profileList.get(i).getPID() == PID) {
                return profileList.get(i);
            }
        }

        return null;
    }

    public boolean deleteProfileByID(int PID) {

        for(int i = 0; i < profileList.size(); i++) {
            if(profileList.get(i).getPID() == PID) {
                profileList.remove(i);
                return true;
            }
        }

        return false;
    }

    public Profile addProfile(Profile newProfile) {

        int prevSize = profileList.size();
        profileList.add(newProfile);

        if(prevSize >= profileList.size()){
            return null;
        }

        return newProfile;
    }

    public boolean updateFirstName(int PID, String newFirstName) {

        for(int i = 0; i < profileList.size(); i++) {
            if(profileList.get(i).getPID() == PID) {
                profileList.get(i).setFirstName(newFirstName);
                return true;
            }
        }

        return false;
    }

    public boolean updateLastName(int PID, String newLastName) {

        for(int i = 0; i < profileList.size(); i++) {
            if(profileList.get(i).getPID() == PID) {
                profileList.get(i).setLastName(newLastName);
                return true;
            }
        }

        return false;
    }
}
