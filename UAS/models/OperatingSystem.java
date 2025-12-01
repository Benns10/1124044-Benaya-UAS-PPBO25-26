package models;

abstract class OperatingSystem {
    String name;
    int version;

    public OperatingSystem(String name, int version) {
       this.name = name;
       this.version = version;
    }

    public String getName() {
        return this.name;
    }

    public int getVersion() {
        return this.version;
    }

    public abstract String getBootInfo();
}