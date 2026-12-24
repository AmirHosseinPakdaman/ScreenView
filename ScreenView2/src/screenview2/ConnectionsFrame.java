package screenview2;

import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;


public class ConnectionsFrame extends javax.swing.JFrame
{

    private ScreenGrabber grabber;
    
    public ConnectionsFrame(ScreenGrabber g)
    {
        grabber = g;
        initComponents();
        setSize(600,400);
        setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosed(WindowEvent e)
            {
                g.stop();
                System.exit(0);
            }
        });
        jPanel4.setLayout(new FlowLayout(FlowLayout.CENTER,20,20));
        URL ipFounderURL = null;
        BufferedReader in = null;
        String publicIP = "UnkownIP";
        try
        {
            ipFounderURL = new URL("http://checkip.amazonaws.com");
            in = new BufferedReader(new InputStreamReader(ipFounderURL.openStream()));
            publicIP = in.readLine();
            
        }
        catch(UnknownHostException e)
        {
            
        }
        catch(MalformedURLException e)
        {
            
        }
        catch(IOException e)
        {
            
        }
        try
        {
            shareIPLabel.setText("Local : " + InetAddress.getLocalHost().getHostAddress() + "    " + "Public : " + publicIP);
            
        }
        catch(UnknownHostException e)
        {
            
        }
        catch(IOException e)
        {
            
        }
        
    }

    public void updateConnections(HashMap<Socket,String> connectionsList)
    {
        Set<Socket> sockets = connectionsList.keySet();
        
        Iterator iterator = sockets.iterator();
        
        jPanel4.removeAll();
        jPanel4.repaint();
        
        while(iterator.hasNext())
        {
            Socket socket = (Socket)(iterator.next());
            ConnectionPanel connectionPanel = new ConnectionPanel(socket.getInetAddress().getHostAddress(),connectionsList.get(socket).toString());
            jPanel4.add(connectionPanel);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        shareIPLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(0, 51, 153));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(240, 240, 240));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-computer-40.png"))); // NOI18N
        jLabel1.setText("Screen View");
        jPanel2.add(jLabel1);

        getContentPane().add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel4.setBackground(new java.awt.Color(0, 102, 153));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 153, 51)));
        jPanel4.setLayout(null);
        getContentPane().add(jPanel4, java.awt.BorderLayout.CENTER);

        jPanel1.setBackground(new java.awt.Color(0, 51, 153));
        jPanel1.setPreferredSize(new java.awt.Dimension(480, 40));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(240, 240, 240));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Connected Devices");
        jPanel1.add(jLabel3, java.awt.BorderLayout.CENTER);

        shareIPLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        shareIPLabel.setForeground(new java.awt.Color(255, 255, 255));
        shareIPLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        shareIPLabel.setText("Local : Unknown    Public : Unknown");
        jPanel1.add(shareIPLabel, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public  static void main(String args[]) 
    {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ConnectionsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ConnectionsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ConnectionsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ConnectionsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ConnectionsFrame(null).setVisible(true);
            }
        });
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel shareIPLabel;
    // End of variables declaration//GEN-END:variables
}
