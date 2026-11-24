package com.example.DTO;
//this class is a Data Transer Object 
//it work to transfer account info to Controller and then to the view
public record AccountInfo(
String accountID,
String fullName,
String email,
String phoneNumber,
double balance,
boolean active

){}

