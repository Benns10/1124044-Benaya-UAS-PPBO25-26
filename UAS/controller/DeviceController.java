package controller;

import java.util.List;
import java.io.EOFException;
import java.util.ArrayList;

import models.OperatingSystem;
import models.Windows;
import models.Linux;


public class DeviceController implements DeviceController {
    List<OperatingSystem> operatingSystems;
    if (operatingSystems == null) {
        throw new Exception("List Kosong");
    }

    public deviceController(){
        this.operatingSystems = new ArrayList<>();
    }

    public void addOperatingSystem(String name, int version) throws Exception{
        this.operatingSystems.add(new Windows(name, version));
    }

    public void addOperatingSystem(String name, int version, String dekstopEnvironmentName) throws Exception{
        this.operatingSystems.add(new Linux(name, version, dekstopEnvironmentName));
    }

    public List<OperatingSystem> getAll() throws Exception{
        return this.operatingSystems;
    }
}