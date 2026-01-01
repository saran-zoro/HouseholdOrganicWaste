package com.compost.app;
import com.compost.service.CompostService;
import com.compost.bean.Subscriber;
import com.compost.util.*;
import java.sql.Date;
import java.util.Scanner;
public class CompostMain {
    public static void main(String[] args) {
        CompostService service = new CompostService();
        Scanner sc = new Scanner(System.in);
        System.out.println("---Compost Collection System ---");
        boolean registered = false;
        try {
            Subscriber s = new Subscriber();
            s.setSubscriberID("SB2091");
            s.setHouseOrFlatNo("C-404");
            s.setStreetOrBlockName("Green Residency");
            s.setResidentName("Meenakshi Rao");
            s.setContactNumber("9998887771");
            s.setEmail("meenakshi.rao@example.com");
            s.setCollectionPlanType("DAILY");
            s.setPreferredCollectionWindow("06:30-07:30");
            s.setPerKgRate(4.00);
            s.setMaxDailyKg(8.00);
            s.setSubscriptionStartDate(new Date(System.currentTimeMillis()));
            registered = service.registerNewSubscriber(s);
            System.out.println(registered ? "Registered" : "Failed");
        } catch (Exception e){
            System.out.println(e);
        }
        if(registered) {
            try {
                boolean ok = service.recordCollection(
                        "SB2091",
                        new Date(System.currentTimeMillis()),
                        "07:00-07:10",
                        5.5,
                        "SUCCESS",
                        "COL201",
                        "Good segregation"
                );
                System.out.println(ok?"Collection recorded":"failed");
            } catch(Exception e){
                System.out.println(e);
            }
        }
        else {
            System.out.println("registration failed");
        }
        sc.close();
    }
}