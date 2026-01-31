package com.kodnest.ProductManagementSystem1;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)	
int uid;
@Column
String username;
@Column
String password;
@Column
int age;
@Enumerated(EnumType.STRING)
@Column
Role role;

public User() {
	
}

public User(int uid, String username, String password, int age, Role role) {
	super();
	this.uid = uid;
	this.username = username;
	this.password = password;
	this.age = age;
	this.role = role;
}

public User(String username, String password, int age, Role role) {
	super();
	this.username = username;
	this.password = password;
	this.age = age;
	this.role = role;
}

public int getUid() {
	return uid;
}

public void setUid(int uid) {
	this.uid = uid;
}

public String getUsername() {
	return username;
}

public void setUsername(String username) {
	this.username = username;
}

public String getPassword() {
	return password;
}

public void setPassword(String password) {
	this.password = password;
}

public int getAge() {
	return age;
}

public void setAge(int age) {
	this.age = age;
}

public Role getRole() {
	return role;
}

public void setRole(Role role) {
	this.role = role;
}

@Override
public String toString() {
	return "User [uid=" + uid + ", username=" + username + ", password=" + password + ", age=" + age + ", role=" + role
			+ "]";
}

@Override
public int hashCode() {
	return Objects.hash(age, password, role, uid, username);
}

@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	User other = (User) obj;
	return age == other.age && Objects.equals(password, other.password) && role == other.role && uid == other.uid
			&& Objects.equals(username, other.username);
}



}
