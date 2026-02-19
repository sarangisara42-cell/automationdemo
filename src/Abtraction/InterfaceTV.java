package Abtraction;

// Parent Interface
interface TVRemote {
    void powerOn();
    void powerOff();
}

//Child Interface inheriting TVRemote
interface SmartTvRemote extends TVRemote {
 void browseInternet();
 void openApps();
}

//Class implementing SmartTvRemote interface
class TV implements SmartTvRemote {

 @Override
 public void powerOn() {
     System.out.println("TV is powered ON");
 }

 @Override
 public void powerOff() {
     System.out.println("TV is powered OFF");
 }

 @Override
 public void browseInternet() {
     System.out.println("Browsing internet on Smart TV");
 }

 @Override
 public void openApps() {
     System.out.println("Opening apps on Smart TV");
 }
}

public class InterfaceTV {
	
	   public static void main(String[] args) {

	        TV tv = new TV();

	        tv.powerOn();
	        tv.openApps();
	        tv.browseInternet();
	        tv.powerOff();
	    }
	}
	