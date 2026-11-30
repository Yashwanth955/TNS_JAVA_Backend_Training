package com.tns.firstpackage;

public class Base {
 int varDefault =10;
public int varPublic = 20;
private int varPrivate = 30;
protected int varProtected = 40;
 
void methodDefault()
{
	System.out.println("This is a Default Method " + varDefault);
}
private void methodPrivate()
{
	System.out.println("This is a Private Method "+ varPrivate);
	
}
public void methodPublic() {
	System.out.println("This is Public Method "+ varPublic);
}
public void methodProtected() {
	System.out.println("This is Protected Method "+ varProtected);
}
}
