package screenview2;

import java.awt.BasicStroke;
import java.awt.Graphics;
import java.awt.Graphics2D;



public class ConnectionPanel extends javax.swing.JPanel
{

    public ConnectionPanel(String ip,String name)
    {
        initComponents();
        setOpaque(false);
        ipLabel.setText(ip);
        nameLabel.setText(name);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        nameLabel = new javax.swing.JLabel();
        ipLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(0, 102, 204));
        setForeground(new java.awt.Color(0, 0, 102));
        setPreferredSize(new java.awt.Dimension(100, 100));
        setLayout(null);

        nameLabel.setForeground(new java.awt.Color(255, 255, 255));
        nameLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nameLabel.setText("Desktop");
        add(nameLabel);
        nameLabel.setBounds(0, 30, 100, 14);

        ipLabel.setForeground(new java.awt.Color(255, 255, 255));
        ipLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ipLabel.setText("000.000.000.000");
        add(ipLabel);
        ipLabel.setBounds(0, 80, 100, 20);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-computer-90 (3).png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 100, 90);
    }// </editor-fold>//GEN-END:initComponents

   
public void paint(Graphics g)
{
    Graphics2D g2 = (Graphics2D)g;
    g2.setStroke(new BasicStroke(2));
    g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 20, 20);
    super.paint(g);
}
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ipLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel nameLabel;
    // End of variables declaration//GEN-END:variables
}
