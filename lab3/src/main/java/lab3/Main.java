package lab3;

public class Main {
    public static void main(String[] args) {
    
        DocumentPrototype atricleTemplate = new Article("this is a demo", "two columns");
        DocumentPrototype clonedAtricle = (Article)atricleTemplate.clone();

        atricleTemplate.showInfo();
        clonedAtricle.showInfo();
        
    }
}