package screenview2;

import java.awt.Color;
import java.awt.Container;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Transparency;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.net.SocketException;
import javax.swing.JFrame;
import javax.swing.JPanel;



public class Viewer 
{
    private JFrame frame;
    private DisplayPanel displayPanel;
    private int displayIntervalMilis;
    private VideoFrameQueue queue;
    private Thread displayThread;
    private DisplayPanelHandler displayPanelHandler;
    
    public Viewer(ReceiveTCPVideoAdapter adapter,int displayInterval,int width,int height)
    {
        frame = new JFrame();
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosed(WindowEvent e)
            {
                adapter.stop();
                System.exit(0);
            }
        });
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.BLACK);
        displayPanel = new DisplayPanel();
        frame.getContentPane().add(displayPanel);
        
        displayIntervalMilis = displayInterval;
        try
        {
            adapter.start();
        }
        catch(SocketException e)
        {
            
        }
        queue = adapter.getVideoPort();
        displayThread = new DisplayThread();
        
        while(queue.peek() == null);
        
        displayPanelHandler = new DisplayPanelHandler();
        displayPanelHandler.setVideoFrameWidth(width/*queue.peek().getWidth()*/);
        displayPanelHandler.setVideoFrameHeigth(height/*queue.peek().getHeight()*/);

        displayThread.start();
        
        frame.addComponentListener(displayPanelHandler);
        frame.setVisible(true);
    }
    
    public static BufferedImage getScaledImage(BufferedImage img,int width,int height)
        {
            return getScaledInstance(img,width,height,RenderingHints.VALUE_INTERPOLATION_BILINEAR,true);
        }
        
        private static BufferedImage getScaledInstance(BufferedImage img, int targetWidth, int targetHeight, Object hint, boolean higherQuality)
        {
            int type = (img.getTransparency() == Transparency.OPAQUE) ? BufferedImage.TYPE_INT_RGB : BufferedImage.TYPE_INT_ARGB;
            BufferedImage ret = (BufferedImage)img;
            int w, h;
            if (higherQuality)
            {
                // Use multi-step technique: start with original size, then
                // scale down in multiple passes with drawImage()
                // until the target size is reached
                w = img.getWidth();
                h = img.getHeight();
            }
            else    
            {
                // Use one-step technique: scale directly from original
                // size to target size with a single drawImage() call
                w = targetWidth;
                h = targetHeight;
            }
            do
            {
                if (higherQuality && w > targetWidth) 
                {
                    w /= 2;
                    if (w < targetWidth)
                    {
                        w = targetWidth;
                    }
                }
                if (higherQuality && h > targetHeight) 
                {
                    h /= 2;
                    if (h < targetHeight) 
                    {
                        h = targetHeight;
                    }
                }
                BufferedImage tmp = new BufferedImage(w, h, type);
                Graphics2D g2 = tmp.createGraphics();
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, hint);
                g2.drawImage(ret, 0, 0, w, h, null);
                g2.dispose();
                ret = tmp;
            } 
            while (w != targetWidth || h != targetHeight);
                return ret;
        }
    
    private class DisplayPanel extends JPanel
    {
        
        BufferedImage videoFrame = null;
        @Override
        public void paint(Graphics g)
        {
            if(videoFrame != null)
                g.drawImage(getScaledImage(videoFrame,this.getWidth(),this.getHeight()), 0, 0,this);
        }
        public void setImage(BufferedImage img)
        {
            videoFrame = img;
        }
    }
    
    private class DisplayThread extends Thread
    {
        @Override
        public void run()
        {
            while(true)
            {
                displayPanel.setImage(queue.poll());
                displayPanel.repaint();
                try
                {
                    Thread.sleep(displayIntervalMilis);
                }
                catch(InterruptedException e)
                {
                
                }
           }
        }
    }
    
    private class DisplayPanelHandler extends ComponentAdapter
    {
        
        private double originalVideoWidth = 0;
        private double originalVideoHeight = 0;
        
        public void setVideoFrameWidth(double width)
        {
            originalVideoWidth = width;
        }
        
        public void setVideoFrameHeigth(double height)
        {
            originalVideoHeight = height;
        }
        
        @Override
        public void componentResized(ComponentEvent e)
        {
            
            double ratio = originalVideoWidth / originalVideoHeight;
            
            double resizedVideoWidth;
            double resizedVideoHeight;
            
            Container component = frame.getContentPane();
            
            if(component.getHeight() >= originalVideoHeight)
                resizedVideoHeight = originalVideoHeight;
            else
                resizedVideoHeight = component.getHeight();
            
            resizedVideoWidth = resizedVideoHeight * ratio;
            
            if(resizedVideoWidth > component.getWidth())
            {
                resizedVideoWidth = component.getWidth();
                resizedVideoHeight = resizedVideoWidth / ratio;    
            }
            
            displayPanel.setSize((int)resizedVideoWidth,(int)resizedVideoHeight);
            displayPanel.setLocation((frame.getContentPane().getWidth() - (int)resizedVideoWidth) / 2,(frame.getContentPane().getHeight() - (int)resizedVideoHeight) / 2);
        }
    }
}