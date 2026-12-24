/* Contributor 2020/05/12 Calulations 

Exercise ask the user to enter the (prices of 2 items purchased)I. Add VAT of 15%
and find the final total owed by the customer.Display this in the form of the 
till slip. this is to be setp up for Choose and Spend 123 pisieces RD,sundowner
011-789-4561 

 */
package calulations;
import javax.swing.*;


/**
 *
 * @author Contributor
 */
public class Calulations {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // rember that the method joption pane only works with storing string
       // variables this is the problem because we now want to do some calculations
       // eg we need to add the two items prices toghether and calculate the final total
       // with 15% vat this can not be done with string variables
       // how we get around this what we are going to do is the following
       // we are going to ask the user to enter the data into string variables
       // so that we use the showInputDialog method.
       /* then we will covert the string variable ( actually we are going to convert
       the data into the string variable into the number variable 
       we have 2 present int and double. the technical word for changing data type
       to another is Casting or Parseing
       
       
       
       */
        String itemdisc1 ="";
        String itemdisc2="";
        String price1="";
        String price2="";  
        double subtotal=0.0;
        double p1=0.0;
        double p2=0.0;
        double vat=0.0;
        double finaltot = 0.0;
        itemdisc1 =JOptionPane.showInputDialog("Please enter the discription for item 1");
        itemdisc2 =JOptionPane.showInputDialog("Please enter the discription for item 2");
        price1 =JOptionPane.showInputDialog("Please enter the price for item 1");
        price2 =JOptionPane.showInputDialog("Please enter the price for item 2");
        p1 =Double.parseDouble(price1);//if you want to cast/convert a String variable
        //to int use Integer.parseInt()
        p2 =Double.parseDouble(price2);
        subtotal = p1+p2;
        vat = 15/(100*subtotal);
        finaltot =subtotal + vat;
        //rounding of numbers 
        /*
        example 1 : rond off the number 12.5475
        1 decimal place = 12.5
        2 decmimal places = 12.55
        3 nearest whole number = 13
        For currency we round to 2 decimal places
         */
        
        
        System.out.println("Choose and Spend");
        System.out.println(" 123 pisese rd");
        System.out.println (" sundowner");
        System.out.println("000-000 0000");
        System.out.println ("");
        System.out.println(itemdisc1 + "\tR" + price1 );
        System.out.println(itemdisc2 + "\tR" + price2 );
        System.out.println("******************************" );
        System.out.println("SubTotal\tR" + subtotal );
        System.out.println("VAT (15%)\tR" +vat);
        System.out.println("Grand Total \tR" + finaltot);
      
     /* JOptionPane.showMessageDialog(null,"Choose and Spend" + "\n123 piseres rd" + 
        "\nSundowner" + "\n000 000 0000\n" + itemdisc1 + "\tR" + price1 +   itemdisc2 + "\tR" + price2
      +" \n*****************************" + "\nSubTotal\tR" + subtotal + "\nVAT (15%)\tR" +vat
      + "\nGrand Total \tR" + finaltot ); */
      
      
        
        
        
        
        
        
        
    }
    
}
