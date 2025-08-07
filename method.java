class animal{
    void sound();
}
class dog extends animal{
    void sound(){
        System.out.println("This is dog bark");
    }
}
class cat extends animal{
    void sound(){
        System.out.println("This is cat meow");
    }
}
class method{
    public static void main(String[] args){
        dog d=new dog();
        cat c=new cat();
        d.sound();
        c.sound();

    }
}