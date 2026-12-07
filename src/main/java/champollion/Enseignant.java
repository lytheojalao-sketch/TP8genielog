package champollion;

import java.util.ArrayList;
import java.util.List;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    // TODO : rajouter les autres méthodes présentes dans le diagramme UML
    private final List<ServicePrevu> enseignements = new ArrayList<>();
    private final List<Intervention> interventionsPlanifiees = new ArrayList<>();
    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD" Pour le calcul : 1 heure
     * de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure de TP vaut 0,75h
     * "équivalent TD"
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevues() {
        // TODO: Implémenter cette méthode
        double total = 0;
        for (ServicePrevu sp : enseignements) {
            total += sp.getVolumeCM() * 1.5 + sp.getVolumeTD() + sp.getVolumeTP() * 0.75;
        }
        return (int) Math.round(total);
       
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue) {
       for (ServicePrevu sp : enseignements) {
            if (sp.getUe().equals(ue)) {
                return (int) Math.round(sp.getVolumeCM() * 1.5 + sp.getVolumeTD() + sp.getVolumeTP() * 0.75);
            }
        }
        return 0;
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant
     *
     * @param ue l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        for (ServicePrevu sp : enseignements) {
            if (sp.getUe().equals(ue)) {
                sp.setVolumeCM(sp.getVolumeCM() + volumeCM);
                sp.setVolumeTD(sp.getVolumeTD() + volumeTD);
                sp.setVolumeTP(sp.getVolumeTP() + volumeTP);
                return;
            }
        }
        enseignements.add(new ServicePrevu(volumeCM, volumeTD, volumeTP, ue));
    }
    public boolean enSousService() {
        return heuresPrevues() < 192;
    }
    public void ajouteIntervention(Intervention Intervention) {
        if (Intervention.getDuree() > resteAPlanifier(Intervention.getMatiere(), Intervention.getType())) {
            throw new IllegalStateException("Volume horaire dépassé");
        }
        interventionsPlanifiees.add(Intervention);
    }
    public int resteAPlanifier(UE ue, TypeIntervention type) {
    int prevu = 0;
    for (ServicePrevu sp : enseignements) {
        if (sp.getUe().equals(ue)) {
            if (type == TypeIntervention.CM) {
                prevu = sp.getVolumeCM();
            } else if (type == TypeIntervention.TD) {
                prevu = sp.getVolumeTD();
            } else if (type == TypeIntervention.TP) {
                prevu = sp.getVolumeTP();
            }
        }
    }

    int planifie = 0;
    for (Intervention inter : interventionsPlanifiees) {
        if (inter.getMatiere().equals(ue) && inter.getType() == type && !inter.isAnnulee()) {
            planifie += inter.getDuree();
        }
    }

    return prevu - planifie;
}
}


