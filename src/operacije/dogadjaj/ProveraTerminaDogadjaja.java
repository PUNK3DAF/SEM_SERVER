package operacije.dogadjaj;

import domen.Dogadjaj;
import java.util.List;

final class ProveraTerminaDogadjaja {

    private ProveraTerminaDogadjaja() {
    }

    @SuppressWarnings("unchecked")
    static void proveri(repository.Repository broker, Dogadjaj dogadjaj, boolean izmena) throws Exception {
        String uslov = " WHERE dogadjaj.ansambl=" + dogadjaj.getAnsambl().getAnsamblID()
                + " AND dogadjaj.datum='" + dogadjaj.getDatum() + "'";
        if (izmena) {
            uslov += " AND dogadjaj.dogadjajID<>" + dogadjaj.getDogadjajID();
        }

        List<Dogadjaj> postojeci = (List<Dogadjaj>) (List<?>) broker.getAll(new Dogadjaj(), uslov);
        if (postojeci != null && !postojeci.isEmpty()) {
            throw new Exception("Ansambl već ima nastup zakazan za izabrani datum.");
        }
    }
}