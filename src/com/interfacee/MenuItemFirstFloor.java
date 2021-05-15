package com.interfacee;

public class MenuItemFirstFloor implements Hotel {
//	Factory desing pattern
	
	@Override
	public int menu(int mutton, int chicken) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void printhtlstatement() {
		// TODO Auto-generated method stub

	}

	@Override
	public void menu() {
		System.out.println("Menu Items 10");
		
	}
	public static void main(String[] args) {
		Hotel f=new MenuItemFirstFloor();
		f.menu();
	}
	
}
