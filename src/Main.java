import java.security.spec.RSAOtherPrimeInfo;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


  Scanner lector = new Scanner(System.in);
  double a= 0;
  double b=0;
  double c=0;

        System.out.println( "cual es su peso ");
        a =lector.nextDouble();

        System.out.println(" cual es  su estatura ");
        b = lector.nextDouble();

        c = a/(b*b) ;

        System.out.println( " el indice de su masa corporal es : " + c);

        if ( c < 18.5)
        {
            System.out.println(" usted tiene un peso bajo ");
        }
        if ( c>= 18.5 && c<=24.9)
        {
            System.out.println(" su peso es normal");
        }
        if ( c  >= 25 && c<= 26.9) {
            System.out.println(" usted tiene sobrepeso de gardo 1");
        }
        if (c>= 27 && c<= 29.9 ) {
            System.out.println( " usted tiene sobre peso grado 2 ");
        }
         if ( c >= 30 && c <=34.9){
            System.out.println( " usted tiene obecidad de grado 1");
        }
        if ( c>=35 && c <= 39.9){
            System.out.println(" usted tiene obecidad de grado 2 ");
        }
         if ( c >=40 && c <=49.9){
            System.out.println( " usted tiene obecidad morbida ");
        }
         if ( c>50){
            System.out.println(" usted tiene obecidad extrema");
        }
}}
