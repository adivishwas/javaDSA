public class palindrome{

    public static boolean ispalindrome(String str){
        for(int i=0; i<str.length()/2; i++){
            if(str.charAt(i) != str.charAt(str.length()-1-i)){
                return false;
            }
            
        }

        // int left = 0;
        // int right = str.length()-1;

        // while(left<right){
        //     if (str.charAt(left) != str.charAt(right)){
        //         return false;
        //     }else{
        //         left++;
        //         right--;
        // }

        //     }
            
        return true;
    }
    public static void main(String args[]){
        String str ="racecar";
        // palindrome p = new palindrome();
        if(ispalindrome(str)){
            System.out.println(str + " is palindrome");

        }else{
            System.out.println(str + " is not palindrome");
        }
        

    }
}