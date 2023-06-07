package comp3350.studyplus.data;

import comp3350.studyplus.objects.Profile;
import java.util.*;

public interface ProfilePersistence {

    public List<Profile> getProfileList();

    public Profile getProfileByID(int PID);

    public boolean deleteProfileByID(int PID);

    public Profile addProfile(Profile newProfile);

    public boolean updateFirstName(int PID, String newFirstName);

    public boolean updateLastName(int PID, String newLastName);

}
