package OOPS;

class Encapsulation2 {
    private int id;
    private String name;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
public class Encapsulation{
    public static void main(String[] args) {
        Encapsulation2 cg=new Encapsulation2();
        cg.setId(1);
        cg.setName("Abhi");
        System.out.println("ID:"+cg.getId()+"\nName:"+cg.getName());
    }
}

