package screenview2;

import java.awt.AWTException;
import java.awt.Graphics;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class ScreenGrabber 
{
    private BufferedImage cursorIcon;
    
    private ServerSocket serverSocket = null;
    private CopyOnWriteArrayList<Socket> socketsList;
    private HashMap<Socket,String> connectionsList;
    
    private int captureX;
    private int captureY;
    private int captureWidth;
    private int captureHeight;
    
    private Thread connectionThread;
    private Thread captureThread;
    
    private int captureIntervalMilis;
    
    private boolean started = false;
    
    private ConnectionsFrame connectionsFrame;
    
    public ScreenGrabber(int frameRate,int x,int y,int width,int height)
    {
        captureIntervalMilis = 1000 / frameRate;
        captureX = x;
        captureY = y;
        captureWidth = width;
        captureHeight = height;
        /*try
        {
            cursorIcon = ImageIO.read(new File("C:\\Users\\Amir\\Desktop\\cursor_2.png"));
        }
        catch(IOException e)
        {
            cursorIcon = null;
        }*/
        
        ImageIcon cursorImageIcon = new ImageIcon(getClass().getResource("/Images/cursor_2.png"));
        cursorIcon = new BufferedImage(cursorImageIcon.getIconWidth(),cursorImageIcon.getIconHeight(),BufferedImage.TYPE_INT_ARGB);
        Graphics g = cursorIcon.getGraphics();
        cursorImageIcon.paintIcon(new JLabel(), g, 0, 0);
        g.dispose();

        socketsList = new CopyOnWriteArrayList<Socket>();
        connectionsList = new HashMap<Socket,String>();
        connectionsFrame = new ConnectionsFrame(this);
        connectionsFrame.setVisible(true);
    }
        
    private class ConnectionThread extends Thread
    {
        @Override
        public void run()
        {
            while(started)
            {
                try
                {
                    Socket socket = serverSocket.accept();
                    
                    DataInputStream inputStream = new DataInputStream(socket.getInputStream());
                    String systemName = inputStream.readUTF();
                    
                    DataOutputStream outputStream = new DataOutputStream(socket.getOutputStream());
                    outputStream.writeInt(captureIntervalMilis);
                    outputStream.writeInt(captureWidth);
                    outputStream.writeInt(captureHeight);
                    
                    connectionsList.put(socket,systemName);
                    socketsList.add(socket);
                    connectionsFrame.updateConnections(connectionsList);
                }
                catch(IOException e){}
            }
            
        }
    }
    
    private class CaptureThread extends Thread
    {
        @Override
        public void run()
        {
            while(started)
            {
                BufferedImage img = null;
                try
                {
                    img = new Robot().createScreenCapture(new Rectangle(captureX,captureY,captureWidth,captureHeight));
                }
                catch(AWTException e)
                {
                
                }
                if(cursorIcon != null)
                {
                    Point point = MouseInfo.getPointerInfo().getLocation();
                    
                    for(int i = 0;i < cursorIcon.getWidth();i++)
                        for(int j = 0;j < cursorIcon.getHeight();j++)
                        {
                            int pixel = cursorIcon.getRGB(i, j);
                            if((pixel >> 24) != 0x00)
                            {
                                try
                                {
                                    img.setRGB((int)point.getX() + i,(int)point.getY() + j, pixel);
                                }
                                catch(ArrayIndexOutOfBoundsException e)
                                {

                                }
                            }   
                        }
                }
                
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try
                {
                    ImageIO.write(img, "jpg", byteArrayOutputStream);
                }
                catch(Exception e){}
                
                Iterator iterator = socketsList.iterator();
                while(iterator.hasNext())
                {
                    Socket socket = (Socket)iterator.next();
                    try
                    {
                        DataOutputStream stream = new DataOutputStream(socket.getOutputStream());
                        stream.writeInt(byteArrayOutputStream.toByteArray().length);
                        stream.write(byteArrayOutputStream.toByteArray());
                    }
                    catch(IOException e)
                    {
                        try
                        {
                            socket.close();
                            socketsList.remove(socket);
                            connectionsList.remove(socket);
                            connectionsFrame.updateConnections(connectionsList);
                            
                        }        
                        catch(IOException ex)
                        {
                            
                        }
                    }     
                }            
                
                try
                {
                    Thread.sleep(captureIntervalMilis);
                }
                catch(InterruptedException e)
                {
                }
            }
        }
    }
    
    public String start()
    {
        if(!started)
        {
            started = true;
            
            try
            {
                serverSocket = new ServerSocket(10000);
            }
            catch(IOException e)
            {
                return "IO_ERROR";
            }

            connectionThread = new ConnectionThread();
            connectionThread.start();
            captureThread = new CaptureThread();
            captureThread.start();
        }
        return null;
    }
    
    public void stop()
    {
        if(started)
        {
            started = false;
            
            Iterator iterator = socketsList.iterator();
            try
            {
                while(iterator.hasNext())
                {
                    Socket s = (Socket)iterator.next();
                    s.close();
                }
                serverSocket.close();
            }
            catch(IOException e)
            {
                
            }
            
        }
    }
}
