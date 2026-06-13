package ma.enset.adapter;

import ma.enset.Hdmi;
import ma.enset.TV;
import ma.enset.Vga;

public class HdmiVgaAdapterH extends TV implements Vga {

    @Override
    public void print(String message) {
        System.out.println(" ------ Adapter --------- ");
        byte[] data = message.getBytes();
        super.view(data);
        System.out.println(" ------ Adapter --------- ");
    }

}
