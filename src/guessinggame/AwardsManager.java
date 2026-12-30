package guessinggame;

public final class AwardsManager {

    private AwardsManager() {}

    public static String getAward(int guessNumber) {
        switch (guessNumber) {
            case 1:  return "Excellent !!";
            case 2:  return "Very Good !!";
            case 3:  return "Good !!";
            case 4:  return "Satisfactory";
            case 5:  return "Nice";
            case 6:  return "Fine";
            case 7:  return "OK";
            default: return "Lucky — you scraped through!";
        }
    }
}
