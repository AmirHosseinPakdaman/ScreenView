package com.example.amirhossein.screenview;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;

public class ViewerActivity extends AppCompatActivity
{
    private String ipString;
    private String deviceName;
    private int timeInterval = 0;
    private VideoFrameQueue queue;

    @Override
    public void onCreate(Bundle savedInstanceState)
    {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewer);
        getSupportActionBar().hide();
        ipString = getIntent().getExtras().getString("ipString");
        deviceName = getIntent().getExtras().getString("deviceName");
        new Starter().start();
    }

    private class DisplayThread extends Thread{
        @Override
        public void run()
        {
            final ImageView view = (ImageView)findViewById(R.id.imageView2);
            while(true)
            {
                runOnUiThread(new Runnable()
                {
                    @Override
                    public void run()
                    {
                        if(queue.peek() != null)
                            view.setImageBitmap(queue.poll());
                    }
                });
                try
                {
                    Thread.sleep(timeInterval);
                }
                catch(InterruptedException e)
                {

                }
            }
        }
    }

    private class Starter extends Thread
    {
        private Socket socket;

        private int width;
        private int height;
        private int timeInterval;
        @Override
        public void run()
        {
            try
            {

                InetAddress ip = InetAddress.getByName(ipString);
                socket = new Socket(ip,10000);

                DataOutputStream outputStream = new DataOutputStream(socket.getOutputStream());
                outputStream.writeUTF(deviceName);

                DataInputStream inputStream = new DataInputStream(socket.getInputStream());

                timeInterval = inputStream.readInt();
                width = inputStream.readInt();
                height = inputStream.readInt();

                ViewerActivity.this.timeInterval = timeInterval;

                ReceiveTCPVideoAdapter adapter = new ReceiveTCPVideoAdapter(socket);

                try
                {
                    adapter.start();
                }
                catch(SocketException e)
                {

                }

                queue = adapter.getVideoPort();

                new DisplayThread().start();

                runOnUiThread(new Runnable()
                {
                    @Override
                    public void run()
                    {
                        Toast.makeText(ViewerActivity.this,"Frame Rate:" + Integer.toString(1000/timeInterval),Toast.LENGTH_SHORT).show();
                        Toast.makeText(ViewerActivity.this,"Width:" + Integer.toString(width),Toast.LENGTH_SHORT).show();
                        Toast.makeText(ViewerActivity.this,"Height:" + Integer.toString(height),Toast.LENGTH_SHORT).show();
                    }
                });

            }
            catch(UnknownHostException e)
            {
                runOnUiThread(new Runnable()
                {
                    @Override
                    public void run()
                    {
                        Toast.makeText(ViewerActivity.this,"Invalid IP Address",Toast.LENGTH_SHORT).show();
                        ViewerActivity.this.finish();
                    }

                });
            }
            catch(IOException e)
            {
                runOnUiThread(new Runnable()
                {
                    @Override
                    public void run()
                    {
                        Toast.makeText(ViewerActivity.this,"Network Problem",Toast.LENGTH_SHORT).show();
                        ViewerActivity.this.finish();
                    }

                });
            }
        }
    }
}
