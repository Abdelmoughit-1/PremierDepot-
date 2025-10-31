package HelloWorldServer;
import HelloWorldApp.*; 

import org.omg.CORBA.*;

public class HelloServant extends HelloPOA {
    private ORB orb;

    // Setter pour l'ORB
    public void setORB(ORB orb_val) {
        orb = orb_val;
    }

    // Implémentation de la méthode sayHello
    public String sayHello(String name) {
        if (name == null || name.isEmpty()) {
            return "Nom vide ou invalide!";
        }
        System.out.println("Requête reçue de : " + name);
        return "Hello, " + name + "!";
    }

    // Méthode pour arrêter le serveur
    public void shutdown() {
        orb.shutdown(false);
    }

	@Override
	public String HelloMessage() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void HelloMessage(String newHelloMessage) {
		// TODO Auto-generated method stub
		
	}
}