package screenview2;

import com.sun.awt.AWTUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class AreaBorder extends JDialog
{
    
    private JPanel centerPanel;
    private JPanel northPanel;
    private JPanel southPanel;
    private JPanel eastPanel;
    private JPanel westPanel;
    private JPanel northWestPanel;
    private JPanel northEastPanel;
    private JPanel southWestPanel;
    private JPanel southEastPanel;
    
    private JLabel xLabel;
    private JLabel yLabel;
    private JLabel widthLabel;
    private JLabel heightLabel;
    
    private Rectangle area = null;
    
    public AreaBorder()
    {
        setSize(500,400);
        setUndecorated(true);
        AWTUtilities.setWindowOpaque (this,false);
        setLocationRelativeTo(null);
        getRootPane().setBorder(BorderFactory.createMatteBorder(3, 3, 3, 3, new Color(0,102,153)));
        //getRootPane().setBorder(BorderFactory.createCompoundBorder());
        setAlwaysOnTop(true);
        //setOpacity(0.5f);
        //AWTUtilities.setWindowOpacity ( this, 0.5f );
        setModal(true);
        
        centerPanel = new JPanel();
        northPanel = new JPanel();
        southPanel = new JPanel();
        eastPanel = new JPanel();
        westPanel = new JPanel();
        northWestPanel = new JPanel();
        northEastPanel = new JPanel();
        southWestPanel = new JPanel();
        southEastPanel = new JPanel();
        
        xLabel = new JLabel();
        yLabel = new JLabel();
        widthLabel = new JLabel();
        heightLabel = new JLabel();
        
        /*centerPanel.setBackground(new Color(255,255,25550));
        northPanel.setBackground(new Color(255,255,255,50));
        southPanel.setBackground(new Color(255,255,255,50));
        eastPanel.setBackground(new Color(255,255,255,50));
        westPanel.setBackground(new Color(255,255,255,50));
        northWestPanel.setBackground(new Color(255,255,255,0));
        northEastPanel.setBackground(new Color(255,255,255,0));
        southWestPanel.setBackground(new Color(255,255,255,0));
        southEastPanel.setBackground(new Color(255,255,255,0));*/
        
        centerPanel.setBackground(new Color(255,255,255,100));
        northPanel.setBackground(new Color(255,255,255,100));
        southPanel.setBackground(new Color(255,255,255,100));
        eastPanel.setBackground(new Color(255,255,255,100));
        westPanel.setBackground(new Color(255,255,255,100));
        northWestPanel.setBackground(new Color(255,255,255,0));
        northEastPanel.setBackground(new Color(255,255,255,0));
        southWestPanel.setBackground(new Color(255,255,255,0));
        southEastPanel.setBackground(new Color(255,255,255,0));

        northPanel.setPreferredSize(new Dimension(0,10));
        southPanel.setPreferredSize(new Dimension(0,10));
        eastPanel.setPreferredSize(new Dimension(10,0));
        westPanel.setPreferredSize(new Dimension(10,0));
        
        northWestPanel.setPreferredSize(new Dimension(10,0));
        northEastPanel.setPreferredSize(new Dimension(10,0));
        southWestPanel.setPreferredSize(new Dimension(10,0));
        southEastPanel.setPreferredSize(new Dimension(10,0));
        
        centerPanel.setCursor(new Cursor(Cursor.MOVE_CURSOR));
        northPanel.setCursor(new Cursor(Cursor.N_RESIZE_CURSOR));
        southPanel.setCursor(new Cursor(Cursor.N_RESIZE_CURSOR));
        eastPanel.setCursor(new Cursor(Cursor.W_RESIZE_CURSOR));
        westPanel.setCursor(new Cursor(Cursor.W_RESIZE_CURSOR));
        northWestPanel.setCursor(new Cursor(Cursor.NW_RESIZE_CURSOR));
        northEastPanel.setCursor(new Cursor(Cursor.NE_RESIZE_CURSOR));
        southWestPanel.setCursor(new Cursor(Cursor.SW_RESIZE_CURSOR));
        southEastPanel.setCursor(new Cursor(Cursor.SE_RESIZE_CURSOR));
        
        //movePanel.setOpaque(false);
        //outerNorthPanel.setLayout(new FlowLayout());
        
        northPanel.setLayout(new BorderLayout());
        southPanel.setLayout(new BorderLayout());
        northPanel.add(northWestPanel,BorderLayout.WEST);
        northPanel.add(northEastPanel,BorderLayout.EAST);
        southPanel.add(southWestPanel,BorderLayout.WEST);
        southPanel.add(southEastPanel,BorderLayout.EAST);
        
        BorderMover borderMover = new BorderMover();
        centerPanel.addMouseListener(borderMover);
        centerPanel.addMouseMotionListener(borderMover);
        
        BorderResizer borderResizer = new BorderResizer();
        northWestPanel.addMouseListener(borderResizer);
        northWestPanel.addMouseMotionListener(borderResizer);
        westPanel.addMouseListener(borderResizer);
        westPanel.addMouseMotionListener(borderResizer);
        southWestPanel.addMouseListener(borderResizer);
        southWestPanel.addMouseMotionListener(borderResizer);
        southPanel.addMouseListener(borderResizer);
        southPanel.addMouseMotionListener(borderResizer);
        southEastPanel.addMouseListener(borderResizer);
        southEastPanel.addMouseMotionListener(borderResizer);
        eastPanel.addMouseListener(borderResizer);
        eastPanel.addMouseMotionListener(borderResizer);
        northEastPanel.addMouseListener(borderResizer);
        northEastPanel.addMouseMotionListener(borderResizer);
        northPanel.addMouseListener(borderResizer);
        northPanel.addMouseMotionListener(borderResizer);
        
        centerPanel.setLayout(null);
        
        JButton button = new JButton("Select Area");
        button.setSize(100,30);
        button.setLocation(0,0);
        //button.setBorderPainted(false);
        button.setBackground(new Color(153,204,255));
        //button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1, true));
        button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
        button.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                area = new Rectangle(AreaBorder.this.getX(),AreaBorder.this.getY(),AreaBorder.this.getWidth(),AreaBorder.this.getHeight());
                AreaBorder.this.dispose();
            }
        });
        centerPanel.add(button);
        
        xLabel.setText("x = " + getX());
        xLabel.setHorizontalAlignment(JLabel.CENTER);
        xLabel.setSize(50,15);
        xLabel.setLocation(button.getX(),button.getY() + button.getHeight() + 10);
        centerPanel.add(xLabel);
        
        yLabel.setText("y = " + getY());
        yLabel.setHorizontalAlignment(JLabel.CENTER);
        yLabel.setSize(50,15);
        yLabel.setLocation(xLabel.getX() + xLabel.getWidth(),xLabel.getY());
        centerPanel.add(yLabel);
        
        widthLabel.setText("width = " + getWidth());
        widthLabel.setHorizontalAlignment(JLabel.CENTER);
        widthLabel.setSize(100,15);
        widthLabel.setLocation((button.getWidth() - widthLabel.getWidth()) / 2,yLabel.getY()+ yLabel.getHeight() + 5);
        centerPanel.add(widthLabel);
        
        heightLabel.setText("height = " + getHeight());
        heightLabel.setHorizontalAlignment(JLabel.CENTER);
        heightLabel.setSize(100,15);
        heightLabel.setLocation(widthLabel.getX(),widthLabel.getY()+ widthLabel.getHeight() + 5);
        centerPanel.add(heightLabel);
        
        add(centerPanel,BorderLayout.CENTER);
        add(northPanel,BorderLayout.NORTH);
        add(southPanel,BorderLayout.SOUTH);
        add(eastPanel,BorderLayout.EAST);
        add(westPanel,BorderLayout.WEST);
    }
    
    private class BorderMover implements MouseListener,MouseMotionListener
    {
        
        private Toolkit toolkit = Toolkit.getDefaultToolkit();
        private Dimension screenSize = toolkit.getScreenSize();
        
        private Point borderLocation1;
        private Point mouseLocation1;
       
        @Override
        public void mouseDragged(MouseEvent e)
        {
            Point mouseLocation2 = e.getLocationOnScreen();
            double deltaWidth = mouseLocation2.getX() - mouseLocation1.getX();
            double deltaHeight = mouseLocation2.getY() - mouseLocation1.getY();
            
            Point borderLocation2 = new Point((int)(borderLocation1.getX() + deltaWidth),(int)(borderLocation1.getY() + deltaHeight));
            
            if(borderLocation2.getX() < 0)
                borderLocation2.x = 0;
            else if(borderLocation2.getX() + getWidth() > screenSize.width)
                borderLocation2.x = screenSize.width - getWidth();
            
            if(borderLocation2.getY() < 0)
                 borderLocation2.y = 0;
            else if(borderLocation2.getY() + getHeight() > screenSize.height)
                borderLocation2.y = screenSize.height - getHeight();
            
            setLocation(borderLocation2);
            
            xLabel.setText("x = " + getX());
            yLabel.setText("y = " + getY());
            repaint();
        }

        @Override
        public void mouseMoved(MouseEvent e) 
        {
            
        }

        @Override
        public void mouseClicked(MouseEvent e)
        {
            
        }

        @Override
        public void mousePressed(MouseEvent e) 
        {
            borderLocation1 = getLocation();
            mouseLocation1 = e.getLocationOnScreen();
        }

        @Override
        public void mouseReleased(MouseEvent e) 
        {
            
        }

        @Override
        public void mouseEntered(MouseEvent e) 
        {
            
        }

        @Override
        public void mouseExited(MouseEvent e)
        {
           
        }
     
    }
    
    private class BorderResizer implements MouseListener,MouseMotionListener
    {
        
        private Dimension borderSize1;
        private Point borderLocation1;
        private Point mouseLocation1;
        
        private double minSize = 126;

        @Override
        public void mouseClicked(MouseEvent e)
        {
            
        }

        @Override
        public void mousePressed(MouseEvent e)
        {
            borderLocation1 = getLocation();
            borderSize1 = getSize();
            mouseLocation1 = e.getLocationOnScreen();
        }

        @Override
        public void mouseReleased(MouseEvent e)
        {
            
        }

        @Override
        public void mouseEntered(MouseEvent e) 
        {
            
        }

        @Override
        public void mouseExited(MouseEvent e)
        {
            
        }

        @Override
        public void mouseDragged(MouseEvent e) 
        {
            Point mouseLocation2 = e.getLocationOnScreen();
            double deltaWidth = mouseLocation2.getX() - mouseLocation1.getX();
            double deltaHeight = mouseLocation2.getY() - mouseLocation1.getY();
            
            Point borderLocation2 = null;
            Dimension borderSize2 = null;
            
            double x = 0;
            double y = 0;
            
            double width = 0;
            double height = 0;
            
            if(e.getSource() == northWestPanel)
            {
                x = borderLocation1.getX() + deltaWidth;
                y = borderLocation1.getY() + deltaHeight;
                
                width = borderSize1.getWidth() - deltaWidth;
                height = borderSize1.getHeight() - deltaHeight;
                
                if(width < minSize)
                {
                    x = borderLocation1.getX() + borderSize1.getWidth() - minSize;
                    width = minSize;
                }
                if(height < minSize)
                {
                    y = borderLocation1.getY() + borderSize1.getHeight() - minSize;
                    height = minSize;
                }
                
                
            }
            
            else if(e.getSource() == westPanel)
            {
                x = borderLocation1.getX() + deltaWidth;
                y = borderLocation1.getY(); 
                
                width = borderSize1.getWidth() - deltaWidth;
                height = borderSize1.getHeight();
                
                if(width < minSize)
                {
                    x = borderLocation1.getX() + borderSize1.getWidth() - minSize;
                    width = minSize;
                }
            }
            
            else if(e.getSource() == southWestPanel)
            {
                x = borderLocation1.getX() + deltaWidth;
                y = borderLocation1.getY(); 
                
                width = borderSize1.getWidth() - deltaWidth;
                height = borderSize1.getHeight() + deltaHeight;
                
                if(width < minSize)
                {
                    x = borderLocation1.getX() + borderSize1.getWidth() - minSize;
                    width = minSize;
                }
                if(height < minSize)
                {
                    height = minSize;
                } 
            }
            
            else if(e.getSource() == southPanel)
            {
                x = borderLocation1.getX();
                y = borderLocation1.getY();
                
                width = borderSize1.getWidth();
                height = borderSize1.getHeight() + deltaHeight;
                
                if(height < minSize)
                {
                    height = minSize;
                }
                
            }
            
            else if(e.getSource() == southEastPanel)
            {
                x = borderLocation1.getX();
                y = borderLocation1.getY();
                
                width = borderSize1.getWidth() + deltaWidth;
                height = borderSize1.getHeight() + deltaHeight;
                
                if(width < minSize)
                {
                    width = minSize;
                }
                
                if(height < minSize)
                {
                    height = minSize;
                }
            }
            
            else if(e.getSource() == eastPanel)
            {
                x = borderLocation1.getX();
                y = borderLocation1.getY();
                
                width = borderSize1.getWidth() + deltaWidth;
                height = borderSize1.getHeight();
                
                if(width < minSize)
                {
                    width = minSize;
                }
            }
            
            else if(e.getSource() == northEastPanel)
            {
                x = borderLocation1.getX();
                y = borderLocation1.getY() + deltaHeight;
                
                width = borderSize1.getWidth() + deltaWidth;
                height = borderSize1.getHeight() - deltaHeight;
                
                if(width < minSize)
                {
                    width = minSize;
                }
                
                if(height < minSize)
                {
                    y = borderLocation1.getY() + borderSize1.getHeight() - minSize;
                    height = minSize;
                }
            }
            
            else if(e.getSource() == northPanel)
            {
                x = borderLocation1.getX();
                y = borderLocation1.getY() + deltaHeight;
                
                width = borderSize1.getWidth();
                height = borderSize1.getHeight() - deltaHeight;
                
                if(height < minSize)
                {
                   y = borderLocation1.getY() + borderSize1.getHeight() - minSize;
                    height = minSize; 
                }
            }
            
            borderLocation2 = new Point((int)x,(int)y);
            borderSize2 = new Dimension((int)width,(int)height);
            
            setLocation(borderLocation2);
            setSize(borderSize2);
            
            xLabel.setText("x = " + getX());
            yLabel.setText("y = " + getY());
            widthLabel.setText("width = " + getWidth());
            heightLabel.setText("height = " + getHeight());
        }

        @Override
        public void mouseMoved(MouseEvent e) 
        {
            
        }
        
    }
    
    public Rectangle getArea()
    {
        setVisible(true);
        return area;
    }
    
}