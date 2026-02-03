package com.bankapplication.sayali.controller;

import java.util.Scanner;


import com.bankapplication.sayali.service.UserService;

import com.bankapplication.sayali.seviceimpl.UserImpl;

public class AdminMainController {
	public static void main(String[] args) {
		System.out.println("-----Welcome To Bank------");
		Scanner sc=new  Scanner(System.in);
		boolean flag=true;
		UserService u=new UserImpl();//indirect object
		while(flag) {
			System.out.println("1:create User Account        |");
			System.out.println("2:show User Details          |");
			System.out.println("3:Delet Account Balance      |");
			System.out.println("4:Update User Detail         |");
			System.out.println("5:Exit                       |");
			
			
			System.out.println("Enter your choice in betwwen 1 to 5");
			int ch=sc.nextInt();
			
			switch (ch) {
			
			case 1:
				u.createUserAccount();
				break;
			case 2:
				u.showUserDetails();
				break;
			case 3:
				u.deleteUserDetails();
				break;
			case 4:
				u.updateUser();
				break;
			case 5:
				flag=false;
				break;

			default:
				System.out.println("Invalid choice please enter choice to continue:");
				break;
			}
		}
		sc.close();
	
	}

}
