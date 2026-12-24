package screenview2;

import java.awt.image.BufferedImage;
import java.util.LinkedList;

public class VideoFrameQueue
{
    private LinkedList<BufferedImage> LIST;
    
    public VideoFrameQueue()
    {
        LIST = new LinkedList<BufferedImage>();
    }
    
    public BufferedImage peek()
    {
        return LIST.peek();
    }
    
    public BufferedImage poll()
    {
        return LIST.poll();
    }
    
    public void add(BufferedImage item)
    {
        LIST.addLast(item);
    }
    
    public int size()
    {
        return LIST.size();
    }
    
    public Boolean isEmpty()
    {
        return (this.size() == 0);
    }
}