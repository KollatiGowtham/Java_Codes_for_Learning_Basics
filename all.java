interface Student{
    void Stdname();
    void Stdadd();
    void Stdemail();
    void Stdreg();
}
abstract class Std implements Student{
   public void Stdemail(){
    System.out.println("gowthamaha@gmail.com");
    }
}
class My extends Std{
    public void Stdname(){
        System.out.println("Gowtham");
    }
    public void Stdadd(){
    System.out.println("Yanam");
    }
    public void Stdreg(){
        System.out.println("23UCC026");
    }
}
class all{
    public static void main(String[] args) {
        Std a12=new My();
        a12.Stdname();
        a12.Stdadd();
        a12.Stdemail();
        a12.Stdreg();
        
    }
}
