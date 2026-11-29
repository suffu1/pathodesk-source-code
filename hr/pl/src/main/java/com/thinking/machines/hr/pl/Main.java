package com.thinking.machines.hr.pl;
import com.thinking.machines.hr.pl.util.*; 
import com.thinking.machines.hr.pl.ui.*;
import com.thinking.machines.hr.bl.exceptions.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.event.*;
import java.awt.event.*;
import java.util.Locale;
import java.io.*;
import java.nio.file.*;
class Main
{
public static void main(String gg[])
{
    Thread.setDefaultUncaughtExceptionHandler((t, e) ->
        log("UNCAUGHT in thread [" + t.getName() + "]: " + stack(e)));

    log("=== START ===");
    log("user.dir=" + System.getProperty("user.dir"));
    log("user.home=" + System.getProperty("user.home"));
    log("appFolder=" + getAppFolder());
    boolean nativeImage = System.getProperty("org.graalvm.nativeimage.imagecode") != null;
    log("nativeImage=" + nativeImage);

    try
    {
        prepareDataFolders();
        System.setProperty("sun.java2d.uiScale","1.0");

        // Native exe me java.home exe ke asli folder par set hota hai (working directory par nahi)
        if (nativeImage) {
            System.setProperty("java.home", getAppFolder().toString());
            log("java.home set to " + System.getProperty("java.home"));
            log("fontconfig exists=" + Files.exists(getAppFolder().resolve("lib").resolve("fontconfig.bfc")));
        }

        javax.swing.JPopupMenu.setDefaultLightWeightPopupEnabled(false);
        javax.swing.ToolTipManager.sharedInstance().setLightWeightPopupEnabled(false);

        System.setProperty("sun.jnu.encoding", "UTF-8");
        System.setProperty("user.language", "en");
        System.setProperty("user.country", "US");
        System.setProperty("file.encoding", "UTF-8");

        try
        {
            UIManager.setLookAndFeel(
                UIManager.getCrossPlatformLookAndFeelClassName()
            );
            log("look and feel set");
        }catch(Exception e)
        {
            log("LookAndFeel error: " + stack(e));
        }

        new Thread(()->{
            try
            {
                log("deleteExpiredReports start");
                DriveReportService.deleteExpiredReports();
                log("deleteExpiredReports done");
            }catch(Throwable t)
            {
                log("deleteExpiredReports ERROR: " + stack(t));
            }
        }).start();

        log("creating LoginUI");
        LoginUI m=new LoginUI();
        log("LoginUI created");

        m.setVisible(true);
        m.setExtendedState(JFrame.MAXIMIZED_BOTH);
        log("LoginUI visible");
    }catch(Throwable t)
    {
        log("CRASH in main: " + stack(t));
        t.printStackTrace();
    }
}

private static void prepareDataFolders() {
    try {
        String home = System.getProperty("user.home");
        Path data = Paths.get(home, "Pathodesk_Data");
        Files.createDirectories(data);
        Files.createDirectories(data.resolve("tokens"));
        Files.createDirectories(Paths.get(home, "Patient Report"));

        Path db = data.resolve("pathodesk.db");
        log("db exists=" + Files.exists(db) + " path=" + db);

        if (!Files.exists(db)) {
            Path template = findTemplate();
            if (template != null) {
                Files.copy(template, db);
                log("DB created from " + template);
            } else {
                log("TEMPLATE DB NOT FOUND");
            }
        }
    } catch (Throwable e) {
        log("prepareDataFolders ERROR: " + stack(e));
    }
}

private static Path getAppFolder() {
    try {
        java.util.Optional<String> cmd = ProcessHandle.current().info().command();
        if (cmd.isPresent()) {
            Path parent = Paths.get(cmd.get()).getParent();
            if (parent != null) return parent;
        }
    } catch (Throwable ignored) {}
    return Paths.get(System.getProperty("user.dir"));
}

private static Path findTemplate() {
    java.util.List<Path> candidates = new java.util.ArrayList<>();
    candidates.add(getAppFolder().resolve("pathodesk.db"));
    candidates.add(Paths.get(System.getProperty("user.dir"), "pathodesk.db"));
    for (Path p : candidates) {
        log("template check: " + p + " exists=" + Files.exists(p));
        if (Files.exists(p)) return p;
    }
    return null;
}

private static String stack(Throwable t) {
    StringWriter sw = new StringWriter();
    t.printStackTrace(new PrintWriter(sw));
    return sw.toString();
}

private static void log(String msg) {
    try {
        Path dir = Paths.get(System.getProperty("user.home"), "Pathodesk_Data");
        Files.createDirectories(dir);
        String line = java.time.LocalDateTime.now() + " " + msg + System.lineSeparator();
        Files.write(dir.resolve("startup.log"),
                line.getBytes("UTF-8"),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    } catch (Throwable ignored) {}
}
}