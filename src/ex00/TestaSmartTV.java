package ex00;

class TestaSmartTv {
    public static void main(String[] args){

        SmartTv obj1 = new SmartTv("Samsung", "32 polegadas", 0);
        System.out.println(obj1.toString());
        // altera o volume
        obj1.setVolume(30);
        System.out.println("Valor do volume " + obj1.getVolume());
        System.out.println("");
        System.out.println("");

        SmartTv obj2 = new SmartTv("LG", "48 polegadas", 90);
        System.out.println(obj2.toString());
        obj2.setVolume(30);
        obj2.entraryoutube();


    }
}