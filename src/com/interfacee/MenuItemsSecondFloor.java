package com.interfacee;

public class MenuItemsSecondFloor implements Hotel {
	int mutton=988;
	int chicken;
	@Override
	public int menu(int mutton, int chicken) {
//		System.out.println(mutton + chicken);
		return chicken + chicken;
	}

	public void printhtlstatement() {
		System.out.println("===========printhtlstatement========="+mutton);
	}
	
	public static void main(String[] args) {
		Hotel hotel = new MenuItemsSecondFloor();
		hotel.menu(20, 200);
		hotel.printhtlstatement();
		hotel.menu();
		
	}

	@Override
	public void menu() {
	System.out.println("Menu items 20");
		
	}

}
