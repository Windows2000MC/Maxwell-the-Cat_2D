
//Maxwell the Cat_2D
//A Fork project 'Maxwell the Cat' J2ME Tech Demo by Shinovon and rmn20
//Now ported to 2D version from running on java phone without JSR-184 (Mobile 3D Graphics) API
//MIDlet
//Tanvir Islam
//Windows2000MC

import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;
import com.tanvirJ2ME.micro.audio.*;

public class MaxwellMIDlet extends MIDlet {

private Display d;
private CanvasScreen MaxwellDemo;
private MIDIEngine MIDI;
private AboutScreen About;

private static final String m="/Resources/Sound/chugun.mid";

public MaxwellMIDlet() {
MaxwellDemo=new CanvasScreen(this);
MIDI=new MIDIEngine();
}

protected void startApp() throws MIDletStateChangeException {
d=Display.getDisplay(this);
playSample();
d.setCurrent(MaxwellDemo);
MaxwellDemo.startDemo();
}

public void pauseApp() {}
public void destroyApp(boolean unconditional) {}

public void showDemo() {
About=null;
d.setCurrent(MaxwellDemo);
}

public void playPublicSample() {
playSample();
}

public void stopPublicSample() {
stopSample();
}

private void playSample() {
MIDI.playPublicMIDI(m,-1);
}

private void stopSample() {
MIDI.stopPublicMIDI();
}

public void about() {
About=new AboutScreen(this);
About.show();
}

public void setCanvasMode(String bool) {
if (bool.equals("true")) {
MaxwellDemo.EnableFullScr();
}
if (bool.equals("false")) {
MaxwellDemo.DisableFullScr(); 
}
}

public void exit() {
MaxwellDemo.stopDemo();
stopSample();
About=null;
MaxwellDemo=null;
MIDI=null;
destroyApp(false);
notifyDestroyed();
}
}


















