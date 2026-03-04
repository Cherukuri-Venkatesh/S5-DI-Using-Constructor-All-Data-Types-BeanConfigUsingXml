package com.klu;

import java.util.*;

public class Student
{

//non primitive
Course c1;
//primitive data
int sid;
String sname;
String gender;
double scgpa;
//wrapper class if want to represent data as obj then wrapper otherwise primitive
Integer sage;
Float smarks;
//array data
String[] sisubjects;
//collection(list,map,set)
List<String> cfriends; 
Set<String> fheroNames;
Map<String,Integer> semmarks;
public Student(Course c1, int sid, String sname, String gender, double scgpa, Integer sage, Float smarks,
		String[] sisubjects, List<String> cfriends, Set<String> fheroNames, Map<String, Integer> semmarks) 
{
	this.c1 = c1;
	this.sid = sid;
	this.sname = sname;
	this.gender = gender;
	this.scgpa = scgpa;
	this.sage = sage;
	this.smarks = smarks;
	this.sisubjects = sisubjects;
	this.cfriends = cfriends;
	this.fheroNames = fheroNames;
	this.semmarks = semmarks;
}
public void display()
{
	System.out.println("Student details are");
	System.out.println("id is:"+sid);
	System.out.println("name is:"+sname);
	System.out.println("gender is:"+gender);
	System.out.println("cgpa is:"+scgpa);
	System.out.println("age is :"+sage);
	System.out.println("marks:"+smarks);
	System.out.println("Student intersted sub are:");
	for(String s1:sisubjects)
	{
		System.out.println(s1);
	}
	System.out.println("Student close friends are:"+cfriends);
	System.out.println("Student faviourite heroes are:"+fheroNames);
	System.out.println("Student sem wise marks are:"+semmarks);
	System.out.println("Course Name:"+c1.getCourseName()+"duration to complete is :"+c1.getDuration()+"months");
	
}




}
