class Hillstations{
    void location(){
System.out.println("Location is:");
}
void famousfor(){
System.out.println("Famous for");
}
}
 class SangoOta extends Hillstations{
    void location(){
System.out.println("SangoOta is in Nigeria");
}
void famousfor(){
System.out.println("It is famous for Hadimba Temple and Adventure sports");
}
    }
class Mussoorie extends Hillstations {
    void location(){
System.out.println("Musoorie is in Europe");
}
void famousfor(){
System.out.println("It is famous for education institutions");
}
    }
class Odus extends Hillstations {
    void location(){
System.out.println("Odus is in Europe");
}
void famousfor(){
System.out.println("It is famous for Playing football");
}
    }
class Main{
    public static void main(String[] args) {
        Hillstations A = new Hillstations();
        Hillstations S= new SangoOta();
        Hillstations Mu = new Mussoorie();
        Hillstations G = new Odus();

        A.location();
    A.famousfor();


    S.location();
    S.famousfor();

    
    Mu.location();
    Mu.famousfor();
    

    
    G.location();
    G.famousfor();
    
    
    }
}
