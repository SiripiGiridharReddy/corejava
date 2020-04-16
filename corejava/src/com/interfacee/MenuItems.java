package com.interfacee;

public class MenuItems implements Hotel {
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
		Hotel hotel = new MenuItems();
		hotel.menu(20, 200);
		hotel.printhtlstatement();
		
	}

}
