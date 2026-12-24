package com.example.amirhossein.screenview;

import java.util.LinkedList;

import android.graphics.Bitmap;

public class VideoFrameQueue
{

    private LinkedList<Bitmap> LIST;

    public VideoFrameQueue()
    {
        LIST = new LinkedList<Bitmap>();
    }

    public Bitmap peek()
    {
        return LIST.peek();
    }

    public Bitmap poll()
    {
        return LIST.poll();
    }

    public void add(Bitmap item)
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
