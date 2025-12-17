import java.util.Scanner;
class Book1{
  Scanner sc=new Scanner(System.in);
     double price=0;     

     public void payment(){   
       System.out.println("Are u sure you want to place the order(yes/no)");
      String input=sc.nextLine();
     if(input.equalsIgnoreCase("yes")){
       System.out.println("\nEnter your name"); 
       String name=sc.nextLine();
       System.out.println("\nEnter your Address"); 
        String name1=sc.nextLine(); 
        
        System.out.println("\nYour ordered is placed");
     }
      
      else
        System.out.println("Thanks for visiting");
      System.out.println("Pay the amount:="+price);
      int num=sc.nextInt();
      if(num==price){
        System.out.println("Your ordered is placed");

      }
      else
      System.out.println("The entered amount is incorrect.Enter the correct amount");
      int num1=sc.nextInt();
      System.out.println("Your ordered is placed");
    }

     public void Alchemist(){
        price=350;
        System.out.println("author: Paulo Coelho");
        System.out.println("Edition: 2001");
        System.out.println("The price of the book is:"+price);
        
         
     }  

     public void Mockingbird(){
        System.out.println("author: Harper Lee");
        System.out.println("Edition: 2009");
        System.out.println("Price: Rs.300");
     }  
}

public class Book {
  public static void main(String[] args) {  
    Book1 b1=new Book1();
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter genre u want:");             
    System.out.println("1.Fiction");
    System.out.println("2.Non-Fiction");                                                    
    System.out.println("3.Fantasy");
    System.out.println("4.Science Fiction");
    System.out.println("5.Mystery");    
       
    int num=sc.nextInt();
    String input=sc.nextLine();

    switch(num){
        case 1:
           System.out.println("\nEnter the book u love");
           System.out.println("1.The Alchemist");
           System.out.println("2.To Kill a Mockingbird");
           int choice=sc.nextInt();
           if(choice==1){
               b1.Alchemist();
               b1.payment();
            
            }else if(choice==2){
              b1.Mockingbird();
               if(input=="yes")
                    b1.payment();
            else
                  System.out.println("Thanks for visiting");
           }else{   
             System.out.println("You have entered the Wrong choice");
           }
    }

  }
}
