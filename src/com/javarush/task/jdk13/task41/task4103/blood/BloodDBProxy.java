package com.javarush.task.jdk13.task41.task4103.blood;

import com.javarush.task.jdk13.task41.task4103.security.SecuritySystem;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class BloodDBProxy implements DB{
    private final SecuritySystem security;
    private BloodDB db;
    private final BloodSample denied = new BloodSample(0, "access", "denied", null, null, null);

    private final Map<Integer, BloodSample> CACHE = new HashMap<>();

    public BloodDBProxy() {
        security = new SecuritySystem();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        security.authorize(login, password);
        if(security.isAuthorized()){
            db = new BloodDB();
        }
    }

    @Override
    public BloodSample getById(int id) {
        if(security.isAuthorized()){
            return checkCache(id);
        }
        else {
            return denied;
        }
    }

    @Override
    public List<BloodSample> find(String request) {
        if(security.isAuthorized()){
            return db.find(request);
        }
        else {
            return List.of(denied);
        }
    }

    public BloodSample checkCache(int id){
        if(CACHE.containsKey(id)){
            return CACHE.get(id);
        }
        else{
            BloodSample newSample = db.getById(id);
            CACHE.put(id, newSample);
            return newSample;
        }
    }
}
