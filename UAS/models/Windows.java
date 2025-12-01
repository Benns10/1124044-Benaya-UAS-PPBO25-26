package models; 

public class Windows extends OperatingSystem {
    public Windows (String name, int version) {
        super(name, version);
    }
    
    @Override
    public String getBootInfo() {
        return "Ini Windows";
    }
}