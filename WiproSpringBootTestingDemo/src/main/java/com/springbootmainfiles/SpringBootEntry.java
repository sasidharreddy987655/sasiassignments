package com.springbootmainfiles;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication//starting point or entry point for your project
//@ComponentScan(basePackages= {"com.springbootbeanfiles","com.springbootcontrollerfiles","com.springbootdaofiles","com.daoservicelayer"})//valid--solution 1
@ComponentScan(basePackages= {"com"})//outerpackagename is also valid--solution 2


//Run as->Java Application

/*
* Spring Data Jpa provides EnableJpaRepositories annotation which is used to scan the packages for 
* configuration and repository class for Spring Data JPA.
*/
//SPRING DATA JPA+HIBERNATE
//@EnableJpaRepositories("com.myrepository")//scanning all the repositories under repository package
//@EntityScan("com.springbootbeanfiles")//scanning all the hibernate entities classes(@Table,@Entity)

public class SpringBootEntry {
	public static void main(String[] args) {

		SpringApplication.run(SpringBootEntry.class,args);
	}

}