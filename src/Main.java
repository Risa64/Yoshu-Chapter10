public class Main {
    public static void main(String[] args) {
        Hero h = new Hero();
        Matango m = new Matango();
        h.attack(m);
        h.run();

        SuperHero sh = new SuperHero();
        sh.fly();
        sh.land();
        sh.run();

    }

    //  以下は、本来は別ファイルに作ることが望ましい！

    public static class Hero {
       String name = "Greg";
       int hp = 100;
    
        public void attack(Matango m) {
            System.out.println(m.name + " is comming!");
        }
        public void run() {
            System.out.println(this.name + " is running away.");
        }
    }
    // 継承
    public static class SuperHero extends Hero {
        boolean flying;
        
        public void fly() {
            this.flying = true;
            System.out.println(this.flying + " in the sky.");
        }
        public void land() {
            this.flying = false;
            System.out.println(this.flying + " is landing");
        }

       
    }


    public static class Matango {
        String name = "Matan";
    }
    
}