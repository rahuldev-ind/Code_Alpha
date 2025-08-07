import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class PortfolioManager {
    private static final String DATA_FILE_NAME = "user_data.ser";

    public static void SaveUser_Data(Map<String, User> users){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE_NAME))){
            oos.writeObject(users);
            System.out.println("User data saved successfully." + DATA_FILE_NAME);
        } catch (IOException e){
            System.out.println("Error saving user data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, User> loadUser_Data(){
        File file = new File(DATA_FILE_NAME);
        if(!file.exists()){
            System.out.println("No existing user data found. Starting with empty user list.");
            return new HashMap<>();
        }
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE_NAME))){
            System.out.println("Loading user data from " + DATA_FILE_NAME);
            return (Map<String, User>) ois.readObject();
        } catch (IOException | ClassNotFoundException e){
            System.out.println("Error loading user data: " + e.getMessage());
            return new HashMap<>();
        }
    }
}
