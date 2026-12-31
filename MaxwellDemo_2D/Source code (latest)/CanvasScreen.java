
//Maxwell the Cat_2D
//Maxwell the Cat Canvas
//Tanvir Islam
//Windows2000MC

import javax.microedition.lcdui.*;
import java.io.IOException;

public class CanvasScreen extends Canvas implements Runnable {

private MaxwellMIDlet midlet;
private boolean running = false;
private boolean FullScr=false;
private boolean Windowed=true;
private static final String boolTrue="true";
private static final String boolFalse="false";
private String text_white = "true";
private String text_grey = "false";
private String debug = "false";
private String fullscr = "false";
private int x=0,y=0,dx=2,dy=2;
private Image maxwell;
private long lastTime = System.currentTimeMillis();
private int fps = 0;
private int frameCount = 0;
private long fpsTimer = 0;

public CanvasScreen(MaxwellMIDlet midlet) {
this.midlet=midlet;
setFullScreenMode(true);
try {
maxwell=Image.createImage("/Resources/Sprites/dingus_128.png");
} catch (Exception e) {}
}

public void startDemo() {
running = true;
new Thread(this).start();
}

public void stopDemo() {
running=false;
}

public void run() {
long prev=System.currentTimeMillis();
while (running) {
long now=System.currentTimeMillis();
long dt=now - prev;
prev=now;
update(dt);
repaint();
serviceRepaints();
try {
Thread.sleep(Math.max(0,33-dt));
} catch(Exception e){}
}
}

private void update(long dt) {
int uiw=getWidth();
int uih=getHeight()-20;
int fullscrw=getWidth();
int fullscrh=getHeight();
int imgpixels=128;
x+=dx; y+=dy;
if (fullscr.equals(boolFalse)) {
if(x<0||x>uiw-imgpixels) {
dx=-dx;
text_white=boolFalse;
text_grey=boolTrue;
}
if(y<0||y>uih-imgpixels) {
dy=-dy;
text_white=boolTrue;
text_grey=boolFalse;
} 
}
if (fullscr.equals(boolTrue)) {
if(x<0||x>fullscrw-imgpixels) {
dx=-dx;
text_white=boolFalse;
text_grey=boolTrue;
}
if(y<0||y>fullscrh-imgpixels) {
dy=-dy;
text_white=boolTrue;
text_grey=boolFalse;
} 
}
}

public void EnableFullScr() {
EnableCanvasFullScreen();
}

public void DisableFullScr() {
DisableCanvasFullScreen();
}

private void EnableCanvasFullScreen() {
fullscr=boolTrue;
}

private void DisableCanvasFullScreen() {
fullscr=boolFalse;
}

protected void paint(Graphics g) {
long currentTime = System.currentTimeMillis();
long elapsedTime = currentTime - lastTime;
lastTime = currentTime;
fpsTimer += elapsedTime;
frameCount++;
if (fpsTimer >= 1000) {
fps = frameCount;
frameCount = 0;
fpsTimer = 0;
}
g.setColor(0x000000);
g.fillRect(0,0,getWidth(),getHeight());
g.drawImage(maxwell,x,y,Graphics.LEFT|Graphics.TOP);
if (text_white.equals(boolTrue)) {
g.setColor(0xffffff);
g.drawString("Maxwell the Cat",getWidth()/2,getHeight()-40,Graphics.HCENTER|Graphics.BASELINE);
}
if (text_grey.equals(boolTrue)) {
g.setColor(0x888888);
g.drawString("Maxwell the Cat",getWidth()/2,getHeight()-40,Graphics.HCENTER|Graphics.BASELINE);
}
if (debug.equals(boolTrue)) {
g.setColor(0x00ff00);
g.drawString("FPS: "+fps,10,10,Graphics.LEFT|Graphics.TOP);
}
if (fullscr.equals(boolFalse)) {
g.setColor(0xffffff);
g.fillRect(0,getHeight()-20,getWidth(),getHeight());
g.setColor(0x000000);
g.drawString("Exit",5,getHeight()-18,Graphics.TOP|Graphics.LEFT);
g.drawString("About",getWidth()-50,getHeight()-18,Graphics.TOP|Graphics.LEFT); 
}
}

//the key code adapts most java phones, as well as motorola ones

protected  void keyPressed(int k) {
if (k==-6 || k==-21) { //Left Soft Key
midlet.exit();
}
if (k==-7 || k==-22) { //Right Soft Key
midlet.about();
}
if (k==57) { //'9' Key
debug=boolTrue;
}
if (k==42) { //'*' Key
if (FullScr) {
Windowed=true;
FullScr=false;
DisableCanvasFullScreen();
}
if (Windowed) {
FullScr=true;
Windowed=false;
EnableCanvasFullScreen();
}
}
}

protected void keyReleased(int k) {
debug=boolFalse;
}
}



































