package com.bankapplication.sayali.seviceimpl;

import java.util.Scanner;

import com.Validate.Validate;

import com.bankapplication.sayali.model.User;
import com.bankapplication.sayali.service.UserService;

public class UserImpl implements UserService {
	Scanner sc = new Scanner(System.in);
	User[] users = new User[5];
	User u = new User();

	@Override
	public void createUserAccount() {
		// TODO Auto-generated method stub
		System.out.println("Enter how many User you want to enter");
		int n = sc.nextInt();

		if (n < users.length) {
			for (int i = 0; i < n; i++) {
				User u = new User();
				System.out.println("Enter User Id:");
				u.setUserId(sc.nextInt());
				//to clear buffer
				sc.nextLine();
				u.setUserName(Validate.validateUserName());
				System.out.println("Enter Password:");
				u.setPassword(sc.nextLine());
				
				System.out.println("Enter Address");
				u.setAddress(sc.nextLine());
				
				u.setMobileNo(Validate.ValidMobNo());
				
				u.setEmailId(Validate.validateEmail());
				u.setPanNo(Validate.validatePANcardNo());
				u.setAdhaarCard(Validate.validateAdhaarcardNo());
				users[1] = u;
				System.out.println("User created successsfully for:" + i + "th index of" + u.getUserName());
			}

		} else {
			System.out.println("Limit exceed" + "");
		}
		System.out.println("User Registered succesfully ");
	}

	@Override
	public void showUserDetails() {
		// TODO Auto-generated method stub
		System.out.println("User Details:");
		for (User u : users) {
			if (u != null) {
				System.out.println(u);
			} else {
				continue;
			}
		}
	}

	@Override
	public void deleteUserDetails() {
		// TODO Auto-generated method stub
		System.out.println("Enter UserId to be deleted:");
		int userID = sc.nextInt();
		for (int i = 0; i < users.length; i++) {
			if (users[i] != null && userID == users[i].getUserId()) {
				users[i] = null;
				System.out.println("User Deleted Successfully");
				break;
			} else {
				continue;
			}

		}

	}

	@Override
	public void updateUser() {
		// TODO Auto-generated method stub
		Scanner sc1 = new Scanner(System.in);
		boolean flag = true;
		while (flag) {
			System.out.println("1:update name            |");
			System.out.println("2:Update Mobile no       |");
			System.out.println("3:Update EmailId         |");
			System.out.println("4:Update Adhaar card     |");
			System.out.println("5:Update  PAN            |");
			System.out.println("6:Exit                   |");

			System.out.println("Enter your choice in betwwen 1 to 6 fpr updation");
			int ch = sc1.nextInt();

			switch (ch) {
			case 1:

				System.out.println("Enter the UserId:");
				int ac = sc1.nextInt();

				System.out.println("Enter Name to update ");
				String updateNm = sc1.next();

				for (int i = 0; i < users.length; i++) {
					if (users[i] != null && ac == users[i].getUserId()) {
						users[i].setUserName(updateNm);
						System.out.println("Name updated successfully");

						break;
					}
				}

			case 2:
				System.out.println("Enter Mobile No to update");
				long updateMob = sc1.nextLong();
				for (int i = 0; i < users.length; i++) {
					if (users[i] != null) {
						users[i].setMobileNo(updateMob);
						System.out.println("mobile updated successfully");
						break;
					}
				}

			case 3:
				System.out.println("Enter EmailId to update");
				String updateEmail = sc1.next();
				for (int i = 0; i < users.length; i++) {
					if (users[i] != null) {
						users[i].setEmailId(updateEmail);
						System.out.println("Email updated successfully");
						// ac.setEmailId(updateEmail);}}
						break;
					}
				}

			case 4:
				System.out.println("Enter AdhaarNo update ");
				String updateAdhaar = sc1.next();
				for (int i = 0; i < users.length; i++) {
					if (users[i] != null) {
						users[i].setAdhaarCard(updateAdhaar);
						System.out.println("Adhar updated successfully");
						// ac.setAdhaarCard(updateAdhaar);
						break;
					}
				}

			case 5:
				System.out.println("Enter PAN to update");
				String updatePAN = sc.next();
				for (int i = 0; i < users.length; i++) {
					if (users[i] != null) {
						users[i].setPanNo(updatePAN);
						System.out.println("Pan updated successfully");
						// ac.setPanCard(updatePAN);
						break;
					}
				}

			case 6:

				System.out.println("Thank you Exiting...");
				flag = false;
				break;

			default:
				System.out.println("Invalid choice please enter choice to continue:");

			}
		}

	}
}
