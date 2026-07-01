package com.lgcns.mission.customer.biz;

import com.lgcns.mission.customer.Customer;

import java.util.ArrayList;
import java.util.HashMap;

public class CustomerBiz implements ICustomerBiz {

    private ArrayList<Customer> customerList;

    @Override
    public void initializeCustomer() {
        customerList = new ArrayList<>();

        HashMap<String, String> phone1 = new HashMap<>();
        phone1.put("HP", "010-5678-1234");
        phone1.put("OFFICE", "02-5678-1234");
        phone1.put("HP/OFFICE", "HP");
        customerList.add(new Customer("Lee", 28, phone1));

        HashMap<String, String> phone2 = new HashMap<>();
        phone2.put("HP", "010-4567-9876");
        phone2.put("OFFICE", "02-4567-9876");
        phone2.put("HP/OFFICE", "HP");
        customerList.add(new Customer("Park", 31, phone2));

        HashMap<String, String> phone3 = new HashMap<>();
        phone3.put("HP", "010-1111-2222");
        phone3.put("OFFICE", "010-1111-2222");
        phone3.put("HP/OFFICE", "OFFICE");
        customerList.add(new Customer("Choi", 25, phone3));
    }

    @Override
    public void printAllCustomer() {
        System.out.println("-------------------------- informasi pelanggan --------------------------");
        for (int i = 0; i < customerList.size(); i++) {
            Customer c = customerList.get(i);
            String repKey = c.getPhone().get("HP/OFFICE");
            String repPhone = c.getPhone().get(repKey);
            System.out.println((i + 1) + ". nama : " + c.getName()
                    + "\tusia : " + c.getAge()
                    + "\tNo telepon : [" + repKey + "] " + repPhone);
        }
        System.out.println("--------------------------------------------------");
    }

    @Override
    public void insertCustomer(String name, int age, HashMap<String, String> phone) {
        customerList.add(new Customer(name, age, phone));
    }

    @Override
    public void changeAge(int number, int age) {
        customerList.get(number - 1).setAge(age);
    }

    @Override
    public void changePhone(int number, HashMap<String, String> phone) {
        customerList.get(number - 1).setPhone(phone);
    }

    @Override
    public void deleteCustomer(int number) {
        customerList.remove(number - 1);
    }

    @Override
    public int getCustomerNumber() {
        return customerList.size();
    }
}
