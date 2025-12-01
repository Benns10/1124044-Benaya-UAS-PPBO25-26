package view;

import java.util.*;

import util.CLIUtils;
import controller.DeviceController;
import models.OperatingSystem;

public class DeviceView {
    DeviceController deviceController;

    public DeviceView() {
        this.deviceController = new DeviceController();
    }

    public void render() {
        int menu = this.getMenuInput();
        while (menu != 0) {
            this.handleMenu(menu);
            menu = this.getMenuInput();
        }
    }

    private int getMenuInput() {
        System.out.println("Menu:");
        System.out.println("1. Tambah device");
        System.out.println("2. Tampilkan semua device");
        System.out.println("3. tampilkan semua device terurut berdasarkan OS");
        System.out.println("0. Keluar");
        System.out.print("Pilihanmu :");
        return CLIUtils.getInt();
    }

    private void handleMenu(int menu) {
        switch (menu) {
            case 1:
                int menuDevice = this.menuDevice
                this.handleMenuDevice(menuDevice);
                break;
            case 2:
                List<OperatingSystem> operatingSystems = this.operatingSystems.getAll();
                for (int i = 0; i < operatingSystems.size(); i++) {
                    OperatingSystem operatingSystems =  operatingSystems.get(i);
                    System.out.println((i + 1) + ". " + operatingSystems.getName() + operatingSystems.getVersion() + operatingSystems.getDekstopEnvironmentName());
                }
                break;
            case 3:
                break;
        }
    }
}