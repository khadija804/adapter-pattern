package ma.enset;

public class SuperVP implements Hdmi, Vga {
    @Override
    public void view(byte[] data) {
        String message = new String(data);
        System.out.println(".......super VP HDMI.......");
        System.out.println(message);
        System.out.println(".......super VP HDMI.......");
    }

    @Override
    public void print(String message) {
        System.out.println(".......... super VP vga .........");
        System.out.println(message);
        System.out.println(".......... super VP vga.........");
    }
}
