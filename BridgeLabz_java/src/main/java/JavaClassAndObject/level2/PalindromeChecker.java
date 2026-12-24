package main.java.JavaClassAndObject.level2;

import java.util.Scanner;

class Palindromecheck{
    String text;

    Palindromecheck(String text){
        this.text = text;
    }
    boolean isPalindrome() {
        if (text.length() <= 0) {
            return false;
        } else {
          int first =0;
          int last =text.length()-1;
          while(first < last){
              if(text.charAt(first) != text.charAt(last)){
                  return false;
              }
              first++;
              last--;
          }
        }
        return true;
    }

    void DisplayResults(){
        if(isPalindrome()){
            System.out.println("given text "+text+" is palindrome");
        }else{
            System.out.println("given text "+text+" is not palindrome");
        }
    }
}
public class PalindromeChecker {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("enter the word");
        String word = input.nextLine();
       Palindromecheck word1 = new Palindromecheck(word);
       word1.DisplayResults();
    }
}
