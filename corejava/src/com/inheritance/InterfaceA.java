package com.inheritance;
//Interface to class not posible
interface InterfaceB {
	public void IB();
}
interface InterfaceC extends InterfaceB{
	public void IB();
}
public interface InterfaceA extends InterfaceC   {

}
