package com.thinking.machines.hr.pl.util;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;

public class DarkGlassPane extends JComponent {
    public DarkGlassPane() {
        // Yeh line background ke clicks ko block karegi (Taaki user peeche kuch click na kar sake)
        addMouseListener(new MouseAdapter() {});
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        
        // Black color with transparency (Alpha: 150)
        // 0 = Pura transparent, 255 = Pura solid black
        g2d.setColor(new Color(0, 0, 0, 150)); 
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        g2d.dispose();
    }
}