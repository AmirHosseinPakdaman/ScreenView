package com.example.amirhossein.screenview;

import android.content.Intent;
import android.os.AsyncTask;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class MainActivity extends AppCompatActivity
{

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        getSupportActionBar().hide();
        //new Counter().start();
    }

    /*private class Counter extends Thread{
        EditText t = (EditText)findViewById(R.id.deviceNameText);
        int i;
        @Override
        public void run()
        {

            for(i = 0;i < 100;i++)
            {
                runOnUiThread(new Runnable(){
                    @Override
                    public void run()
                    {
                        t.setText(Integer.toString(i));
                    }
                });
                try
                {
                    Thread.sleep(1000);

                }
                catch(InterruptedException e)
                {

                }
            }
        }
    }*/

    public void startViewer(View v)
    {
        String ipString = "";
        EditText ipText1 = (EditText)findViewById(R.id.ipText1);
        EditText ipText2 = (EditText)findViewById(R.id.ipText2);
        EditText ipText3 = (EditText)findViewById(R.id.ipText3);
        EditText ipText4 = (EditText)findViewById(R.id.ipText4);
        ipString = ipText1.getText().toString() + "." + ipText2.getText().toString() + "." + ipText3.getText().toString() + "." + ipText4.getText().toString();

        EditText deviceNameText = (EditText)findViewById(R.id.deviceNameText);
        String deviceName = deviceNameText.getText().toString();

        Intent intent = new Intent(this,ViewerActivity.class);
        intent.putExtra("ipString",ipString);
        intent.putExtra("deviceName",deviceName);
        startActivity(intent);
    }
}
