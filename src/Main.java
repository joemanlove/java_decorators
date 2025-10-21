// key to various ANSI parameters: https://en.wikipedia.org/wiki/ANSI_escape_code#Select_Graphic_Rendition_parameters

public class Main {
    public static void main(String[] args) {
        System.out.println("Decorator Designs!");

        // make a plain text object (which implements the text interface)
        Text plain = new PlainText("This is plain text.");
        System.out.println(plain.render());

        // make a plaintext object and wrap it with a bold decorator
        Text bold = new BoldDecorator(new PlainText("This is bold text."));
        System.out.println(bold.render());

        // wrap an existing object with the italic decorator
        Text italic = new ItalicDecorator(bold);
        System.out.println(italic.render());
    }
}

// provides the base interface on which all of our different kinds of text are built
interface Text {
    String render();
}

// PlainText is the basis of all of our text objects
class PlainText implements Text{
    private String text;

    public PlainText(String text){
        this.text = text;
    }

    public String render(){
        return text;
    }
}

// the bold decorator takes an existing text object and adds bolding to its render method
class BoldDecorator implements Text{
    private Text contents;

    public BoldDecorator(Text contents){
        this.contents = contents;
    }

    public String render(){
        return "\033[1m" + contents.render() + "\033[0m";
    }
}

// the italic decorator takes an existing text object and adds italicizing to its render method
class ItalicDecorator implements Text{
    private Text contents;

    public ItalicDecorator(Text contents){
        this.contents = contents;
    }

    public String render(){
        return "\033[3m" + contents.render() + "\033[0m";
    }
}