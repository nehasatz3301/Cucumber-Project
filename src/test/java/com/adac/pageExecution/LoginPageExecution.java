package com.adac.pageExecution;

import com.adac.locators.BookAHotel;
import com.adac.locators.LoginPageLocator;

import BaseClass.BaseClass;

public class LoginPageExecution extends BookAHotel{

		
	public static void username(String username) {
	    BaseClass.sendkeys(new LoginPageLocator().getUsername(), username);
	}

	public static void password(String pwd) {
	    BaseClass.sendkeys(new LoginPageLocator().getPassword(), pwd);
	}
	
	
		public static void login() {
			BaseClass.click(new LoginPageLocator().getLogin());
		}

	}
