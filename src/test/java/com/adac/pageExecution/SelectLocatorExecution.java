package com.adac.pageExecution;

import com.adac.locators.SelectLocator;

import BaseClass.BaseClass;

public class SelectLocatorExecution extends SearchLocatorExecution {
	
		public static void radio() {
			BaseClass.click(new SelectLocator().getradio());
		}
		
		public static void proceed() {
			BaseClass.click(new SelectLocator().getcontinue());
		}
	}
