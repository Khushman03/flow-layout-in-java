import java.awt.*;
import javax.swing.*;
public class flowlayout extends JFrame {
    flowlayout()
    {
   
        FlowLayout fl=new FlowLayout();
        JButton b1=new JButton("File");
        JButton b2=new JButton("Edit");
        JButton b3=new JButton("View");
        JButton b4=new JButton("Help");
        setLayout(fl);
        add(b1);add(b2);add(b3);add(b4);
        setSize(300,400);
        setVisible(true);
    }
    public static void main(String[] args){
        new flowlayout();
    }
}