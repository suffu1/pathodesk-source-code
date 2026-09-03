package com.thinking.machines.hr.pl.util;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;

public class UIResolutionFixer {
    // Yahan wo resolution dalo jis par tumne apne laptop/PC par design banaya hai (e.g., 1920x1080)
    private static final double DEVELOPER_SCREEN_WIDTH = 1920.0;
    private static final double DEVELOPER_SCREEN_HEIGHT = 1080.0;

    public static void setResponsiveBounds(Component comp, int x, int y, int width, int height) {
        Dimension currentScreen = Toolkit.getDefaultToolkit().getScreenSize();
        // Calculate scale ratios dynamically
        double scaleX = currentScreen.getWidth() / DEVELOPER_SCREEN_WIDTH;
        double scaleY = currentScreen.getHeight() / DEVELOPER_SCREEN_HEIGHT;

        // Apply calculated bounds
        comp.setBounds(
            (int)(x * scaleX),
            (int)(y * scaleY),
            (int)(width * scaleX),
            (int)(height * scaleY)
        );
    }
}