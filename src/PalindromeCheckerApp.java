public class PalindromeCheckerApp
{
    //UC1
    public static void main(String[] args){
      System.out.println("Welome to the Palinrome Checker Management System ");
      System.out.println("Version:1.0");
      System.out.println("System initialized sucessfully ");

      //UC2
        String s = "madam";
        boolean isPalindrome = true;
        for(int i = 0; i < s.length()/2; i++){
            if(s.charAt(i)!=s.charAt(s.length()-i-1))
                isPalindrome = false;
        }
        System.out.println("Input text: "+s);
        System.out.println("Is it a palindrome? "+isPalindrome);

    }
}
