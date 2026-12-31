
//Maxwell the Cat_2D
//About
//Tanvir Islam
//Windows2000MC

import javax.microedition.lcdui.*;

public class AboutScreen implements CommandListener, ItemCommandListener {

private MaxwellMIDlet midlet;
private Form aboutForm;
private StringItem AppName, Credits, Sound, FullScr, SoundOFF, SoundON, Full, Windowed;
private Command cmdBack, buttonSoundON, buttonSoundOFF, buttonEnFullScr, buttonDisFullScr;

public AboutScreen(MaxwellMIDlet midlet) {
this.midlet=midlet;
aboutForm=new Form("About");
cmdBack=new Command("Back",Command.BACK,2);
buttonSoundON=new Command("On",Command.ITEM,2);
buttonSoundOFF=new Command("Off",Command.ITEM,2);
buttonEnFullScr=new Command("EnFullScr",Command.ITEM,2);
buttonDisFullScr=new Command("DisFullScr",Command.ITEM,2);
AppName=new StringItem("Maxwell the Cat_2D",null);
Credits=new StringItem("Honorable Credits",null);
Sound=new StringItem("Sound",null);
FullScr=new StringItem("Screen Mode",null);
SoundON=new StringItem(null,"Enable",Item.BUTTON);
SoundOFF=new StringItem(null,"Disable",Item.BUTTON);
Full=new StringItem(null,"Full Screen",Item.BUTTON);
Windowed=new StringItem(null,"Windowed",Item.BUTTON);
}

public void show() {
aboutForm.append(AppName);
aboutForm.append("\nVersion - 1.0\nBy Tanvir Islam");
aboutForm.append("\nA 2D port version of the original 'Maxwell the Cat' J2ME Tech Demo by Shinovon and rmn20");
aboutForm.append("\nWritten and Compiled on J2ME SDK Mobile on Symphony D54+ !\nMade in Bangladesh");
aboutForm.append(Sound);
aboutForm.append(SoundON);
aboutForm.append(SoundOFF);
aboutForm.append(FullScr);
aboutForm.append(Full);
aboutForm.append(Windowed);
aboutForm.append(Credits);
aboutForm.append("\nShinovon - Background Music (MIDI)\nDASH ANIMATION V2 - Bouncing block canvas sample from J2ME IDE\nOther assets are collected from the original jar file.");
aboutForm.addCommand(cmdBack);
aboutForm.setCommandListener(this);
SoundON.setDefaultCommand(buttonSoundON);
SoundOFF.setDefaultCommand(buttonSoundOFF);
SoundON.setItemCommandListener(this);
SoundOFF.setItemCommandListener(this);
Full.setDefaultCommand(buttonEnFullScr);
Windowed.setDefaultCommand(buttonDisFullScr);
Full.setItemCommandListener(this);
Windowed.setItemCommandListener(this);
Display.getDisplay(midlet).setCurrent(aboutForm);
}

public void commandAction(Command c, Displayable d) {
midlet.showDemo();
}

public void commandAction(Command c, Item i) {
if (c==buttonSoundON && i==SoundON) {
midlet.playPublicSample();
}
if (c==buttonSoundOFF && i==SoundOFF) {
midlet.stopPublicSample();
}
if (c==buttonEnFullScr && i==Full) {
midlet.setCanvasMode("true");
}
if (c==buttonDisFullScr && i==Windowed) {
midlet.setCanvasMode("false");
}
}
}

















