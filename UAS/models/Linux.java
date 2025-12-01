package models;

public class Linux extends OperatingSystem {
    private String dekstopEnvironmentName;
    public Linux (String name, int version, String dekstopEnvironmentName) {
        super(name, version);
        this.dekstopEnvironmentName = dekstopEnvironmentName;
    }

    public String getDekstopEnvironmentName() {
        return this.dekstopEnvironmentName;
    }

    @Override
    public String getBootInfo() {
        return "Ini Linux";
    }
}

class Ubuntu extends Linux {
    public Ubuntu (String name, int version, String dekstopEnvironmentName) {
        super(name, version, dekstopEnvironmentName);
    }

    @Override 
    public String getBootInfo() {
        return "Ini Ubuntu";
    }
}

class Fedora extends Linux {
    public Fedora (String name, int version, String dekstopEnvironmentName) {
        super(name, version, dekstopEnvironmentName);
    }
}