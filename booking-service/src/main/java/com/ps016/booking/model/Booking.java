package com.ps016.booking.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="bookings") public class Booking {

 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; Long userId; String userName; String userEmail; Long hotelId; String hotelName; Long roomId; String roomNumber; String roomType; double amount; LocalDate checkIn; LocalDate checkOut; String status; String guestName; String guestEmail; String phone; String idProofType; String idProofNumber; @Column(length=1000) String requirements; String idProofFileName; String paymentStatus;

 public Booking(){}

 public Booking(Long id,Long userId,String userName,String userEmail,Long hotelId,String hotelName,Long roomId,String roomNumber,String roomType,double amount,LocalDate checkIn,LocalDate checkOut,String status,String guestName,String guestEmail,String phone,String idProofType,String idProofNumber,String requirements,String idProofFileName,String paymentStatus){this.id=id;this.userId=userId;this.userName=userName;this.userEmail=userEmail;this.hotelId=hotelId;this.hotelName=hotelName;this.roomId=roomId;this.roomNumber=roomNumber;this.roomType=roomType;this.amount=amount;this.checkIn=checkIn;this.checkOut=checkOut;this.status=status;this.guestName=guestName;this.guestEmail=guestEmail;this.phone=phone;this.idProofType=idProofType;this.idProofNumber=idProofNumber;this.requirements=requirements;this.idProofFileName=idProofFileName;this.paymentStatus=paymentStatus;}

 public Long getId(){return id;} public Long getUserId(){return userId;} public String getUserName(){return userName;} public String getUserEmail(){return userEmail;} public Long getHotelId(){return hotelId;} public String getHotelName(){return hotelName;} public Long getRoomId(){return roomId;} public String getRoomNumber(){return roomNumber;} public String getRoomType(){return roomType;} public double getAmount(){return amount;} public LocalDate getCheckIn(){return checkIn;} public LocalDate getCheckOut(){return checkOut;} public String getStatus(){return status;} public String getGuestName(){return guestName;} public String getGuestEmail(){return guestEmail;} public String getPhone(){return phone;} public String getIdProofType(){return idProofType;} public String getIdProofNumber(){return idProofNumber;} public String getRequirements(){return requirements;} public String getIdProofFileName(){return idProofFileName;} public String getPaymentStatus(){return paymentStatus;}

 public void setStatus(String v){status=v;} public void setPaymentStatus(String v){paymentStatus=v;}

}