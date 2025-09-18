public class DogTester{
    public static void main(String[] args){

        Dog choy = new Dog (dogName"Bark Choy", dogSpeech"Woof");
        System.out.println(choy);
        choy.speak();
        System.out.println(Dog.GEWS);
    }
}