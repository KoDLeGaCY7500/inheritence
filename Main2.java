class Animal{
    void eat(){
        System.out.println("Eating...Animal class...eat Method");
    }
}

class Lion extends Animal{
    void roar(){
        System.out.println("Roar...Lion class roar Method");
    }
}

class Babylion extends Lion{
    void weep(){
        System.out.println("Weep...Babylion class weep Method");
    }
}

class Main2{
    public static void main(String args[]){
        Babylion obj=new Babylion();
        obj.weep();
        obj.roar();
        obj.eat();
    }
}