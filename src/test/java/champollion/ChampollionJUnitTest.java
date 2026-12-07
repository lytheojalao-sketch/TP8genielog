package champollion;

import org.junit.jupiter.api.*;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;
	Salle salle;
		
	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");		
	}
	

	@Test
	public void testNouvelEnseignantSansService() {
		assertEquals(0, untel.heuresPrevues(),
                        "Un nouvel enseignant doit avoir 0 heures prévues");
	}
	
	@Test
	public void testAjouteHeures() {
                // 10h TD pour UML
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml),
                        "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

		// 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);
                
		assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
                         "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");		
		
	}
	@Test
	public void testCalculEquivalentTDEtSousService() {
		// 10h CM (15) + 10h TD (10) + 10h TP (7.5) = 32.5 -> arrondi à 33h
		untel.ajouteEnseignement(uml, 10, 10, 10);
		assertEquals(33, untel.heuresPrevuesPourUE(uml));
		assertEquals(33, untel.heuresPrevues());
		assertTrue(untel.enSousService());

		// Ajout de 160h de TD en Java -> 32.5 + 160 = 192.5 -> arrondi à 193h (>= 192)
		untel.ajouteEnseignement(java, 0, 160, 0);
		assertEquals(193, untel.heuresPrevues());
		assertFalse(untel.enSousService(), "Avec 193h, l'enseignant n'est plus en sous-service");
	}

	@Test
	public void testPlanificationEtResteAPlanifier() {
		// UE non enseignée -> 0h à planifier
		assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.CM));

		untel.ajouteEnseignement(uml, 10, 20, 15);
		untel.ajouteEnseignement(java, 5, 0, 0);

		Intervention cmUml = new Intervention(salle, uml, untel, new Date(), 4, TypeIntervention.CM);
		Intervention tdUml = new Intervention(salle, uml, untel, new Date(), 6, TypeIntervention.TD);
		Intervention tpUml = new Intervention(salle, uml, untel, new Date(), 5, TypeIntervention.TP);
		Intervention cmJava = new Intervention(salle, java, untel, new Date(), 2, TypeIntervention.CM);

		untel.ajouteIntervention(cmUml);
		untel.ajouteIntervention(tdUml);
		untel.ajouteIntervention(tpUml);
		untel.ajouteIntervention(cmJava);

		assertEquals(6, untel.resteAPlanifier(uml, TypeIntervention.CM));
		assertEquals(14, untel.resteAPlanifier(uml, TypeIntervention.TD));
		assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.TP));
		assertEquals(3, untel.resteAPlanifier(java, TypeIntervention.CM));

		// Si une intervention est annulée, ses heures redeviennent disponibles
		cmUml.setAnnulee(true);
		assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM));
	}

	@Test
	public void testDepassementVolumeHoraire() {
		untel.ajouteEnseignement(uml, 4, 0, 0);

		Intervention tropLongue = new Intervention(salle, uml, untel, new Date(), 5, TypeIntervention.CM);
		assertThrows(IllegalStateException.class, () -> {
			untel.ajouteIntervention(tropLongue);
		}, "Doit lever une exception si le volume prévu est dépassé");
	}
}

