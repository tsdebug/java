class Test{
    static int x = 10;
    static void display(){
        System.out.println(x);
    }
}
class Static_D{
    public static void main(String args[]){
        Test obj1 = new Test();
        Test obj2 = new Test();
        ++obj1.x;
        System.out.println("x in obj 1");
        obj1.display();
        System.out.println("x in obj 2");
        obj2.display();
    }
}