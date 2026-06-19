package Servicios.HelpClases;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;
import java.util.HashMap;
import java.util.Map;


public class FormHelper {
    
    private static final Map<Class<? extends JFrame>, JFrame> frames = new HashMap<>();

    public static <T extends JFrame> void ShowOrActivate(Class<T> frameClass,Runnable onClose) {
        JFrame frame = frames.get(frameClass);

        if (frame == null || !frame.isDisplayable()) {
            try {
                frame = frameClass.getDeclaredConstructor().newInstance();
                
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {

                    frames.remove(frameClass);

                    if(onClose != null)
                        onClose.run();
                }
            });
                
                frames.put(frameClass, frame);

                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            if (!frame.isVisible()) {
                frame.setVisible(true);
            }
            
            if (frame.getState() == JFrame.ICONIFIED) {
                frame.setState(JFrame.NORMAL);
            }

            frame.toFront();
            frame.requestFocus();
        }
    }
}
