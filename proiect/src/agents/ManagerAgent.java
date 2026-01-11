package agents;

import jade.gui.GuiAgent;
import jade.gui.GuiEvent;
import jade.core.AID;
import jade.lang.acl.ACLMessage;
import javax.swing.*;
import java.awt.*;

public class ManagerAgent extends GuiAgent {
    private transient MyWindow window;

    protected void setup() {
        window = new MyWindow(this);
        window.setVisible(true);
    }

    protected void onGuiEvent(GuiEvent ev) {
        if (ev.getType() == 1) { // Trimite spre Expert
            ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
            msg.addReceiver(new AID("expert", AID.ISLOCALNAME));
            msg.setContent((String) ev.getParameter(0));
            send(msg);
        } else if (ev.getType() == 0) { // Închidere centralizată (Cerință design) 
            ACLMessage shutdown = new ACLMessage(ACLMessage.INFORM);
            shutdown.addReceiver(new AID("expert", AID.ISLOCALNAME));
            shutdown.addReceiver(new AID("auditor", AID.ISLOCALNAME));
            shutdown.setContent("TERMINATE_ALL");
            send(shutdown);
            doDelete();
            System.exit(0);
        }
    }
}

class MyWindow extends JFrame {
    public MyWindow(ManagerAgent a) {
        setTitle("Audit Manager Console");
        setLayout(new FlowLayout());
        JTextField in = new JTextField(20);
        JButton btn = new JButton("Ask Expert");
        JButton kill = new JButton("Shut Down System");
        btn.addActionListener(e -> {
            GuiEvent ge = new GuiEvent(this, 1);
            ge.addParameter(in.getText());
            a.postGuiEvent(ge);
        });
        kill.addActionListener(e -> a.postGuiEvent(new GuiEvent(this, 0)));
        add(in); add(btn); add(kill);
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}