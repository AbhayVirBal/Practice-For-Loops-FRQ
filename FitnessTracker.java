public class FitnessTracker{
    private String activityLog;
    private int dailyStepGoal;
    
    public FitnessTracker(String activityLog, int dailyStepGoal){
        this.activityLog = activityLog;
        this.dailyStepGoal = dailyStepGoal;
    }

    public int calculatePoints(){
        int points = 0;
        for(int i = 0; i<activityLog.length(); i++){
            String currentLetter = activityLog.substring(i, i+1);
            if(currentLetter.equals("R")){
                points += 15;
            } else if(currentLetter.equals("C")){
                points += 10;
            } else if(currentLetter.equals("W")){
                points += 5;
            }
        }

        return points;
    }

    public int longestActiveStreak(){
        int currentStreak = 0;
        int longestStreak = 0;
        for(int i = 0; i < activityLog.length(); i++){
            String currentLetter = activityLog.substring(i, i+1);
            if(currentLetter.equals("R") || currentLetter.equals("C") || currentLetter.equals("W")){
                currentStreak++;
                if(currentStreak > longestStreak){
                    longestStreak = currentStreak;
                }
            } else {
                currentStreak = 0;
            }
        }

        return longestStreak;
    }

    public static boolean isPowerBadge(int badgeId){
        int product = 1;
        boolean hasNoZero = true;
        boolean greaterThan20 = false;
        
        for(int i = badgeId; i > 0; i /= 10){
            int currentDigit = i % 10;
            product *= currentDigit;

            if(currentDigit == 0){
                hasNoZero = false;
            }
        }
        
        if(product > 20){
            greaterThan20 = true;
        }

        if(greaterThan20 && hasNoZero){
            return true;
        } else {
            return false;
        }
    }
}

class Main{
    public static void main(String[] args){
        FitnessTracker tracker = new FitnessTracker("RRBWCCWRB", 10000);
        System.out.println("Part (a) Points (expect 75): " + tracker.calculatePoints());
        System.out.println("Part (b) Longest Streak (expect 5): " + tracker.longestActiveStreak());

        System.out.println("Part (c) 342 (expect true): " + FitnessTracker.isPowerBadge(342));
        System.out.println("Part (c) 309 (expect false): " + FitnessTracker.isPowerBadge(309));
        System.out.println("Part (c) 223 (expect false): " + FitnessTracker.isPowerBadge(223));
    }
}