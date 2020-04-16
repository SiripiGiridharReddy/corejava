package com.encaptulation;

public class Room {

	int roomMembers;
	String names;
	public int getRoomMembers() {
		return roomMembers;
	}
	public void setRoomMembers(int roomMembers) {
		if(roomMembers<=6)
		{
			this.roomMembers=roomMembers;
		}
		else
			System.out.println("members exceed in room");		
		this.roomMembers=roomMembers;
	}
	public String getNames() {
		return names;
	}
	public void setNames(String names) {
		this.names = names;
	}
	
	public static void main(String[] args) {
		Room room=new Room();
		room.setRoomMembers(9);
		System.out.println("roomMembers:"+room.getRoomMembers());
	}
	
	
}
