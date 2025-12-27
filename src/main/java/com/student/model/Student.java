package com.student.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Student4")
public class Student {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(name="nmae")
private String name;

@Column(name="email")
private String email;

@Column(name="address")
private String address;

@Column(name="mobileno")
private  String mobileno;

@Column(name="rollnumber")
private String rollnumber;

public Long getId() {
return id;
}
public void setId(Long id) {
this.id=id;	
}

public String getName() {
	return name;
}
public void setName(String name) {
this.name=name;
}
public String getEmail() {
return email;
}
public void setEmail(String email) {
this.email=email;
}

public String getAddress() {
return address;
}
public void setAddress(String address) {
this.address=address;
}

public String getMobileno() {
return mobileno;
}
public void setMobileno(String mobileno) {
this.mobileno=mobileno;
}

public String getRollnumber() {
return rollnumber;
}
public void setRollnumber(String rollnumber) {
this.rollnumber=rollnumber;
}
}
