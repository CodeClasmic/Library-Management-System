import java.awt.Font;
import java.util.Enumeration;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try{
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if("Nimbus".equals(info.getName()))
                {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }

        }
        catch(Exception ignored){}
        setGlobalFont(new Font("SansSerif",Font.PLAIN,14));

        SwingUtilities.invokeLater( ()-> new LandingFrame().setVisible(true));
    }

    private static void setGlobalFont(Font font) {
        Enumeration<Object> keys=UIManager.getDefaults().keys();
        while (keys.hasMoreElements()) {
            Object key=keys.nextElement();
            Object value=UIManager.get(key);
            if (value instanceof Font) {
                UIManager.put(key, font);
            }
            
        }
    }
}