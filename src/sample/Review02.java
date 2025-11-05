package sample;

public class Review02 {

    public static void main(String[] args) {
        // TODO 自動生成されたメソッド・スタブ
               for(int num = 1; num < 101; num++) {
                   if(num % 15 == 0){
                          System.out.println("FizzBuzz");
                      }else if(num % 5 == 0){
                          System.out.println("Buzz");
                      }else if(num % 3 == 0){
                          System.out.println("Fizz");
                      }else {
                          System.out.println(num);
                      }
               }

    }
}
