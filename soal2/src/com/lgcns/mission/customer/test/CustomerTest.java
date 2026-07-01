package com.lgcns.mission.customer.test;

import com.lgcns.mission.customer.biz.CustomerBiz;
import com.lgcns.mission.customer.biz.ICustomerBiz;
import com.lgcns.mission.util.MissionUtil;

import java.util.HashMap;

public class CustomerTest {

    public static void printMenu() {
        System.out.println("=== << Program manajemen pelanggan >> ===");
        System.out.println(" 1. Mendapat informasi semua pelanggan");
        System.out.println(" 2. Tambahkan informasi pelanggan");
        System.out.println(" 3. Edit usia pelanggan");
        System.out.println(" 4. Edit nomor telepon pelanggan");
        System.out.println(" 5. Hapus informasi pelanggan");
        System.out.println(" 9. Keluar sistem");
        System.out.println("==========================");
        System.out.print("## input menu : ");
    }

    public static void main(String[] args) {
        ICustomerBiz customerBiz = new CustomerBiz();
        customerBiz.initializeCustomer();

        String menuInput;

        while (true) {
            printMenu();
            menuInput = MissionUtil.getUserInput();

            if (menuInput == null) break;
            menuInput = menuInput.trim();

            switch (menuInput) {
                case "1":
                    customerBiz.printAllCustomer();
                    break;

                case "2":
                    System.out.println("----------------------------------------");
                    System.out.println("tambahkan informasi pelanggan baru.");
                    System.out.println("masukkan informasi pelanggan baru");
                    System.out.println("----------------------------------------");

                    System.out.print("> nama : ");
                    String newName = MissionUtil.getUserInput();
                    if (newName == null) break;
                    newName = newName.trim();

                    System.out.print("> usia : ");
                    String ageStr = MissionUtil.getUserInput();
                    if (ageStr == null) break;
                    int newAge = Integer.parseInt(ageStr.trim());

                    if (newAge < 0) {
                        System.out.println("[error] usia tidak bisa di input negative.");
                        System.out.println("----------------------------------------");
                        break;
                    }

                    System.out.print("> No telepon [HP] : ");
                    String hp = MissionUtil.getUserInput();

                    System.out.print("> No telepon [OFFICE] : ");
                    String office = MissionUtil.getUserInput();

                    System.out.print("> No perwakilan (HP/OFFICE) : ");
                    String rep = MissionUtil.getUserInput();
                    if (rep != null) rep = rep.trim();

                    HashMap<String, String> newPhone = new HashMap<>();
                    newPhone.put("HP", hp != null ? hp.trim() : "");
                    newPhone.put("OFFICE", office != null ? office.trim() : "");
                    newPhone.put("HP/OFFICE", rep != null ? rep : "HP");

                    customerBiz.insertCustomer(newName, newAge, newPhone);
                    System.out.println("@ informasi pelanggan sudah ditambahkan");
                    System.out.println("----------------------------------------");
                    break;

                case "3":
                    System.out.println("----------------------------------------");
                    System.out.println(" edit usia pelanggan.");
                    System.out.println("----------------------------------------");

                    System.out.print("> nomor pelanggan yang akan di edit : ");
                    String numStr3 = MissionUtil.getUserInput();
                    if (numStr3 == null) break;
                    int changeAgeNum = Integer.parseInt(numStr3.trim());

                    if (changeAgeNum < 1 || changeAgeNum > customerBiz.getCustomerNumber()) {
                        System.out.println("[Error] tidak bisa menemukan nomor pelanggan yang sesuai.");
                        System.out.println("----------------------------------------");
                        break;
                    }

                    System.out.print("> informasi usia yang akan di edit : ");
                    String newAgeStr = MissionUtil.getUserInput();
                    if (newAgeStr == null) break;
                    int newAgeVal = Integer.parseInt(newAgeStr.trim());

                    if (newAgeVal < 0) {
                        System.out.println("[error] usia tidak bisa di input negative.");
                        System.out.println("----------------------------------------");
                        break;
                    }

                    customerBiz.changeAge(changeAgeNum, newAgeVal);
                    System.out.println("@ informasi pelanggan berhasil diubah.");
                    System.out.println("----------------------------------------");
                    break;

                case "4":
                    System.out.println("----------------------------------------");
                    System.out.println(" ubah No telepon pelanggan.");
                    System.out.println("----------------------------------------");

                    System.out.print("> Nomor pelanggan yang akan di edit : ");
                    String numStr4 = MissionUtil.getUserInput();
                    if (numStr4 == null) break;
                    int changePhoneNum = Integer.parseInt(numStr4.trim());

                    if (changePhoneNum < 1 || changePhoneNum > customerBiz.getCustomerNumber()) {
                        System.out.println("[Error] tidak bisa menemukan nomor pelanggan yang sesuai.");
                        System.out.println("----------------------------------------");
                        break;
                    }

                    System.out.print("> No telepon yang akan di edit (HP) : ");
                    String newHp = MissionUtil.getUserInput();

                    System.out.print("> No telepon yang akan di edit (OFFICE) : ");
                    String newOffice = MissionUtil.getUserInput();

                    System.out.print("> No perwakilan (HP/OFFICE) : ");
                    String newRep = MissionUtil.getUserInput();
                    if (newRep != null) newRep = newRep.trim();

                    HashMap<String, String> updatedPhone = new HashMap<>();
                    updatedPhone.put("HP", newHp != null ? newHp.trim() : "");
                    updatedPhone.put("OFFICE", newOffice != null ? newOffice.trim() : "");
                    updatedPhone.put("HP/OFFICE", newRep != null ? newRep : "HP");

                    customerBiz.changePhone(changePhoneNum, updatedPhone);
                    System.out.println("@ infomasi pelanggan telah diubah.");
                    System.out.println("----------------------------------------");
                    break;

                case "5":
                    System.out.println("----------------------------------------");
                    System.out.println(" Menghapus informasi pelanggan.");
                    System.out.println("----------------------------------------");

                    System.out.print("> Nomor pelanggan yang akan dihapus : ");
                    String numStr5 = MissionUtil.getUserInput();
                    if (numStr5 == null) break;
                    int deleteNum = Integer.parseInt(numStr5.trim());

                    if (deleteNum < 1 || deleteNum > customerBiz.getCustomerNumber()) {
                        System.out.println("[error] tidak bisa menemukan nomor pelanggan yang sesuai.");
                        System.out.println("----------------------------------------");
                        break;
                    }

                    customerBiz.deleteCustomer(deleteNum);
                    System.out.println("@ informasi pelanggan telah dihapus.");
                    System.out.println("----------------------------------------");
                    break;

                case "9":
                    System.out.println("----------------------------------------");
                    System.out.println("End. Bye~ Bye~");
                    System.out.println("----------------------------------------");
                    return;

                default:
                    System.out.println("[Error] nomor menu yang tidak valid.");
                    break;
            }
        }
    }
}
