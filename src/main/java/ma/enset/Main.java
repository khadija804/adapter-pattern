package ma.enset;

import ma.enset.adapter.HdmiVgaAdapter;
import ma.enset.adapter.HdmiVgaAdapterH;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        UniteCentre uniteCentre = new UniteCentre();
        uniteCentre.setVga(new Ecran());
        uniteCentre.print("Bonjour");
        uniteCentre.setVga(new VideoProjecteur());
        uniteCentre.print("VP");

        HdmiVgaAdapter hdmiVgaAdapter= new HdmiVgaAdapter();
        hdmiVgaAdapter.setHdmi(new TV());
        uniteCentre.setVga(hdmiVgaAdapter);
        uniteCentre.print("Master 2");

        uniteCentre.setVga(new SuperVP());
        uniteCentre.print("hello");

        HdmiVgaAdapter hdmiVgaAdapter1= new HdmiVgaAdapter();
        hdmiVgaAdapter1.setHdmi(new SuperVP());
        uniteCentre.setVga(hdmiVgaAdapter1);
        uniteCentre.print("bonsoir");

        HdmiVgaAdapterH hdmiVgaAdapterH= new HdmiVgaAdapterH();
        uniteCentre.setVga(hdmiVgaAdapterH);
        uniteCentre.print("Test");
    }
}