/*public class CodeValidator{
    public static boolean hasAllUniqueDigits(int num){
        for(int i = num; i>0; i /= 10){
            int currentDigit =  n % 10;
            for(int remaining = n/10; remainig > 0; remainig /= 10){
                if(remaining % 10 == currentDigit){
                    return false;
                }
            }
        }
        return true;
    }

    public static int countValidCodes(String codeLog){
        int total = 0;
        String checkString = "";
        for(int i = 0; i < codeLog.length(); i++){
            while(codeLog.substring(i) != "-"){
                checkString += codeLog.substring(i, i+1);
            }
            if(codeLog.substring(i) == "-"){
                checkString = (int) checkString;
                
            }
        }
    }
}*/