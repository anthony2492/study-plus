package comp3350.studyplus.data;

import comp3350.studyplus.objects.Profile;
import java.util.*;

public interface IProfilePersistence {

    List<Profile> getProfileList();

    Profile getProfileByID(int PID);

    boolean deleteProfileByID(int PID);

    Profile addProfile(Profile newProfile);

    boolean updateFirstName(int PID, String newFirstName);

    boolean updateLastName(int PID, String newLastName);

}
