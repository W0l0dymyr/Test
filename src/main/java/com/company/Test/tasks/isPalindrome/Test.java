package com.company.Test.tasks.isPalindrome;

public class Test {
    public static void main(String[] args) {
    String str = "asdsa";
    String str1 = "a2ds6a";
        System.out.println(isPalindrome(str1));
    }


  private static boolean isPalindrome(String str){
      for(int i =0; i<str.length()/2;i++){
        if(str.charAt(i)!=str.charAt(str.length()-1-i)){
          return false;
        }
      }
      return true;
  }
}
