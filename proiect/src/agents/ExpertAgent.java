package agents;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;
import jade.domain.DFService;
import jade.domain.FIPAAgentManagement.*;
import java.io.*;
import java.net.*;

public class ExpertAgent extends Agent {
    protected void setup() {
        // 1. Înregistrare în DF (Directory Facilitator) - Cerință Proiect (2 pct) 
        DFAgentDescription dfd = new DFAgentDescription();
        dfd.setName(getAID());
        ServiceDescription sd = new ServiceDescription();
        sd.setType("ai-expert");
        sd.setName("Audit-Helper-Service");
        dfd.addServices(sd);
        try {
            DFService.register(this, dfd);
            System.out.println("ExpertAgent s-a inregistrat in DF.");
        } catch (Exception e) { e.printStackTrace(); }

        // 2. Comportament pentru procesarea întrebărilor
        addBehaviour(new CyclicBehaviour() {
        	// În interiorul CyclicBehaviour din ExpertAgent:
        	public void action() {
        	    ACLMessage msg = receive();
        	    if (msg != null) {
        	        // Log: Vedem ce am primit de la Manager
        	        System.out.println("Expert primeste cerere: " + msg.getContent());
        	        
        	        String aiResponse = callPythonAI(msg.getContent());
        	        
        	        // Log: Vedem ce ne-a raspuns Python (Ollama)
        	        System.out.println("Raspuns primit de la Python: " + aiResponse);
        	        
        	        ACLMessage reply = msg.createReply();
        	        reply.setPerformative(ACLMessage.INFORM);
        	        reply.setContent(aiResponse);
        	        send(reply);
        	    } else {
        	        block();
        	    }
        	}
        });
    }

    // Metodă compatibilă Java 1.8 pentru apel POST
    private String callPythonAI(String input) {
        HttpURLConnection conn = null;
        try {
            URL url = new URL("http://localhost:8000/agent/solve");
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            // Construim JSON-ul manual (pentru a evita biblioteci externe noi)
            String jsonInput = "{\"instruction\":\"" + input + "\"}";
            
            OutputStream os = conn.getOutputStream();
            os.write(jsonInput.getBytes("UTF-8"));
            os.flush();
            os.close();

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line.trim());
            }
            return response.toString();
        } catch (Exception e) {
            return "Error (Java 8 Connection): " + e.getMessage();
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    protected void takeDown() {
        try { DFService.deregister(this); } catch (Exception e) {}
    }
}