import java.util.HashMap;
import java.util.Random;

public class GenerateData {

    private final static String[] COLORS = {"GREY", "BLACK"};

    public String getRandomDataSalt(){
        Random random = new Random();
        int threeDigitNumber = 1 + random.nextInt(900);

        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        random = new Random();
        char randomChar = alphabet.charAt(random.nextInt(alphabet.length()));

        return threeDigitNumber + "_" + randomChar;
    }
    public int getRandomRentTime(){
        return (int)  (Math.random() * 7);
    }

    public String[] getColors(){
        return COLORS;
    }

    public String getColor(){
        Random random = new Random();
        int index = random.nextInt(COLORS.length);
        return COLORS[index];
    }

    public HashMap<String, String> getCreatedCourier(){
        HashMap<String, String> mapLoginPassword = new HashMap<>();
        mapLoginPassword.put("login","kate_po_569_J");
        mapLoginPassword.put("password","katepo569_J");
        mapLoginPassword.put("firstName","Katerine");
        return mapLoginPassword;
    }
}
