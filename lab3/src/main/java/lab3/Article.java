package lab3;

public class Article implements DocumentPrototype {

    private String Title;
    private String Layout;

    public Article(String title, String layout){
        this.Title = title;
        this.Layout = layout;
    }

    @Override
    public DocumentPrototype clone(){
        return new Article(Title, Layout);
    }

    @Override
    public void showInfo() {
        System.out.println("Atricle title: " + Title + "\narticle layout: "+ Layout);
    }
    
}
