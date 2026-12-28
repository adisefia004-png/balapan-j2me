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
  public void run(){while(true){y+=4;if(y>320){y=-60;ex=50+r.nextInt(110);skor++;}
   if(y>190&&y<300&&Math.abs(x-ex)<40){skor=0;y=-60;}
   repaint();try{Thread.sleep(50);}catch(Exception e){}}}
  protected void keyPressed(int k){int a=getGameAction(k);
   if(a==LEFT|import javax.microedition.midlet.*;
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
  public void run(){while(true){y+=4;if(y>320){y=-60;ex=50+r.nextInt(110);skor++;}
   if(y>190&&y<300&&Math.abs(x-ex)<40){skor=0;y=-60;}
   repaint();try{Thread.sleep(50);}catch(Exception e){}}}
  protected void keyPressed(int k){int a=getGameAction(k);
   if(a==LEFT|
