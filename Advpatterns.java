/*//butterfly
public class Advpatterns {
    public static void main(String[] args) {
        int n =4;
        //first upper part
        for(int i =1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            //for spaces
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            //2nd part
            for(int j=1; j <=i; j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
        //loweer part
        for(int i =n; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            //for spaces
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            //2nd part
            for(int j=1; j <=i; j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
    
}*/
/*//solid Rhombus
public class Advpatterns {
    public static void main(String[] args) {
        int n =5;
        for(int i =1; i<=n; i++){
            for(int j=1; j<= n-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=5; j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}*/
//Number pyramid
/*public class Advpatterns {
    public static void main(String[] args) {
        int n =5;
        for(int i =1; i<=n; i++){
            for(int j=1; j<= n-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print(i +" ");
            }
            System.out.println(" ");
        }
    }
}*/
/*//palindromia 
public class Advpatterns {
    public static void main(String[] args) {
        int n =5;
        for(int i =1; i<=n; i++){
            for(int j=1; j<= n-i; j++){
                System.out.print(" ");
            }
            //first half number
            for(int j=i; j>=1; j--){
                System.out.print(j);
            }
            //2nd  half
            for(int j=2; j<=i; j++){
                System.out.print(j);
            }
        
            System.out.println(" ");
        }
    }
    
}*/
//Diamond
public class Advpatterns {
    public static void main(String[] args) {
        int n =4;
        //Spaces
        for(int i =1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
                System.out.println(" ");
        }
        for(int i =n; i>=1; i--){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
                System.out.println(" ");
        }
    }
}

