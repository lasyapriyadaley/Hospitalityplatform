package com.ps016.booking;

import com.ps016.booking.model.*;
import com.ps016.booking.repo.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BookingServiceApplication {
    public static void main(String[] args){SpringApplication.run(BookingServiceApplication.class,args);}
    @Bean CommandLineRunner seed(HospitalityRepository r){
        return args->{
            if(r.countStaff()==0){
                r.saveStaff(new Staff(null,"Ananya Rao","Front Desk","+91 9000000011","ACTIVE"));
                r.saveStaff(new Staff(null,"Ravi Kumar","Housekeeping","+91 9000000022","ACTIVE"));
                r.saveStaff(new Staff(null,"Maya Singh","F&B","+91 9000000033","ACTIVE"));
            }
            if(r.countFnb()==0){
                r.saveFnb(new FnbItem(null,"Breakfast Buffet",450,"FOOD","AVAILABLE"));
                r.saveFnb(new FnbItem(null,"Room Service Dinner",650,"FOOD","AVAILABLE"));
                r.saveFnb(new FnbItem(null,"Welcome Mocktail",180,"BEVERAGE","AVAILABLE"));
            }
        };
    }
}