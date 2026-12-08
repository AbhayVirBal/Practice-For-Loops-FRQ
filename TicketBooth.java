/*public class TicketBooth{
    private String saleLog;
    private int goalAmount;

    public TicketBooth(String saleLog, int goalAmount){
        this.saleLog = saleLog;
        this.goalAmount = goalAmount;
    }

    public int calculateRevenue(){
        int revenue = 0;
        for(int i = 0; i < saleLog.length(); i++){
            if(saleLog.substring(i, i+1).equals("A")){
                revenue += 12;
            } else if(saleLog.substring(i, i+1).equals("C")){
                revenue += 8;
            } else if(saleLog.substring(i, i+1).equals("S")){
                revenue += 9;
            } else if(saleLog.substring(i, i+1).equals("X")){
                revenue += 0;
            }
        }
        return revenue;
    }

    public int longestValidStreak(){
        int streak = 0;
        int longestStreak = 0;
        for(int i = 0; i < saleLog.length(); i++){
            if((saleLog.substring(i, i+1).equals("A")  || saleLog.substring(i , i+1).equals("C") || saleLog.substring(i, i+1).equals("S"))){
                streak++;
                if(streak > longestStreak){
                    longestStreak = streak;
                }
            } else {
                streak = 0;
            }
        }

        return longestStreak;
    }

    public static boolean isLuckyVoucher(int voucherNum){
        int digitSum = 0;
        boolean isSeven = false;
        for(int i = voucherNum; i > 0; i /= 10){
            int currentDigit = i%10;
            digitSum += currentDigit;
            if(currentDigit == 7){
                isSeven = true;
            } else if(isSeven != true){
                isSeven = false;
            }
        }

        if((digitSum % 7 == 0) && isSeven == true){
            return true;
        } else {
            return false;
        }
    }
}

class Main{
    public static void main(String[] args){
        TicketBooth booth = new TicketBooth("AAXACCSXA", 100);
        System.out.println("Part (a) Revenue (expect 70): " + booth.calculateRevenue());
        System.out.println("Part (b) Longest Streak (expect 4): " + booth.longestValidStreak());

        System.out.println("Part (c) 77 (expect true): " + booth.isLuckyVoucher(77));
        System.out.println("Part (c) 16 (expect false): " + booth.isLuckyVoucher(16));
        System.out.println("Part (c) 72 (expect false): " + booth.isLuckyVoucher(72));
    }
}*/