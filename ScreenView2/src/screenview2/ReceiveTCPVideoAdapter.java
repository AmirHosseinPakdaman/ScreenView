package screenview2;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import javax.imageio.ImageIO;

public class ReceiveTCPVideoAdapter
{
    
    private Socket socket;
    private boolean started = false;
    private VideoFrameQueue videoFrameQueue;
    private ReceiveThread receiveThread;
    
    public ReceiveTCPVideoAdapter(Socket socket)
    {
        this.socket = socket;
        videoFrameQueue = new VideoFrameQueue();
        receiveThread  = new ReceiveThread();
    }
    public void start() throws SocketException
    {
        if(!started)
        {
            started = true;
            if(socket.isClosed())
            {
                SocketException e = new SocketException();
                throw e;
            }
            receiveThread.start();
        }
        
    }
    
    public void stop()
    {
        if(started)
        {
            started = false;
            try
            {
                socket.close();
            }
            catch(IOException e)
            {
                
            }
            receiveThread = null;
        }
    }
    
    public VideoFrameQueue getVideoPort()
    {
        return videoFrameQueue;
    }
    
    private class ReceiveThread extends Thread
    {
        @Override
        public void run()
        {
            
            DataInputStream dataInputStream;
            byte[] videoFrameArray;
            int videoFrameSize;
            ByteArrayInputStream byteArrayInputStream;
            BufferedImage videoFrame;
            
            try
            {
                dataInputStream = new DataInputStream(socket.getInputStream());
                while(started)
                {
                    videoFrameSize = dataInputStream.readInt();
                    videoFrameArray = new byte[videoFrameSize];
                    dataInputStream.readFully(videoFrameArray);
                    byteArrayInputStream = new ByteArrayInputStream(videoFrameArray);
                    videoFrame = ImageIO.read(byteArrayInputStream);
                    videoFrameQueue.add(videoFrame);
                }
            }
            catch(IOException e)
            {
                System.exit(0);
            }
            
        }
    }
    
}