class Mainproject{
    int x;
    public void operator(){
        System.out.println("i operates");
    }
    Mainproject(int x){
        this.x=x;
    }
}


public class oopsproject extends Mainproject {
    oopsproject() 
        {
            super(10);  // calling parent constructor
        }

    public static void main(String args[]){

        oopsproject obj=new oopsproject();
        obj.operator();


    }
    
}
