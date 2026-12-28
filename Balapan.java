import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;
import java.util.*;
public class Balapan extends MIDlet {
public void startApp(){Display.getDisplay(this).setCurrent(new Game());}
public void pauseApp(){}
public void destroyApp(boolean b){}
class Game extends Canvas implements Runnable {
int x=100,y=-60,ex=60,skor=0;
Random r=new Random();
Game(){new Thread(this).start();}
public void run(){while(true){y+=4;
if(y>190&&y<300&&Math.abs(x-ex)<40){skor=0;y=-60;}
if(y>320){y=-60;ex=40+r.nextInt(120);skor++;}
repaint();try{Thread.sleep(50);}catch(Exception e){}}}
protected void keyPressed(int k){int a=getGameAction(k);
if(a==LEFT&&x>40)x-=20;
if(a==RIGHT&&x<160)x+=20;}
protected void paint(Graphics g){
g.setColor(0,150,0);g.fillRect(0,0,240,320);
g.setColor(80,80,80);g.fillRect(40,0,160,320);
g.setColor(255,255,255);g.fillRect(118,0,4,320);
g.setColor(255,0,0);g.fillRect(ex,y,30,50);
g.setColor(0,0,255);g.fillRect(x,240,30,50);
g.setColor(255,255,255);g.drawString("Skor:"+skor,5,5,0);
}}}import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;
import java.util.*;
public class Balapan extends MIDlet {
public void startApp(){Display.getDisplay(this).setCurrent(new Game());}
public void pauseApp(){}
public void destroyApp(boolean b){}
class Game extends Canvas implements Runnable {
int x=100,y=-60,ex=60,skor=0;
Random r=new Random();
Game(){new Thread(this).start();}
public void run(){while(true){y+=4;
if(y>190&&y<300&&Math.abs(x-ex)<40){skor=0;y=-60;}
if(y>320){y=-60;ex=40+r.nextInt(120);skor++;}
repaint();try{Thread.sleep(50);}catch(Exception e){}}}
protected void keyPressed(int k){int a=getGameAction(k);
if(a==LEFT&&x>40)x-=20;
if(a==RIGHT&&x<160)x+=20;}
protected void paint(Graphics g){
g.setColor(0,150,0);g.fillRect(0,0,240,320);
g.setColor(80,80,80);g.fillRect(40,0,160,320);
g.setColor(255,255,255);g.fillRect(118,0,4,320);
g.setColor(255,0,0);g.fillRect(ex,y,30,50);
g.setColor(0,0,255);g.fillRect(x,240,30,50);
g.setColor(255,255,255);g.drawString("Skor:"+skor,5,5,0);
}}}
