interface family {  
    void blood();  
}  
interface friends {  
    void nonblood();  
}  
class fatherside implements family,friends{  
    public void blood() {  
        System.out.println("father's mother name is lakshmi");  
    }  
    public void nonblood() {  
        System.out.println("father's friend name is ramesh");  
    }  
}  
class motherside implements family,friends{  
    public void blood() {
        System.out.println(" "); 
        System.out.println("mother's father name is kumar");  
    }  
    public void nonblood() {  
        System.out.println("mother's friend name is riya");  
    }  
}   
public class Main {  
    public static void main(String[] args) {  
        fatherside f=new fatherside();
        f.blood();
        f.nonblood();
        motherside m=new motherside();
        m.blood();
        m.nonblood();
    }  
}  