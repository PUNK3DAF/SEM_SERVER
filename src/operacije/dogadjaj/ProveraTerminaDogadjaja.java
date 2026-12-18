package operacije.dogadjaj;

import domen.Dogadjaj;
import java.util.List;

final class ProveraTerminaDogadjaja {

    private ProveraTerminaDogadjaja() {
    }

    @SuppressWarnings("unchecked")
    static void proveri(repository.Repository broker, Dogadjaj dogadjaj) throws Exception {
        List<Dogadjaj> dogadjaji = (List<Dogadjaj>) broker.getAll(new Dogadjaj(), null);
        if (dogadjaji == null) {
            return;
        }

        for (Dogadjaj postojeci : dogadjaji) {
            if (postojeci == null || postojeci.getAnsambl() == null || postojeci.getDatum() == null) {
                continue;
            }
            if (postojeci.getDogadjajID() == dogadjaj.getDogadjajID()
                    && dogadjaj.getDogadjajID() > 0) {
                continue;
            }
            if (postojeci.getAnsambl().getAnsamblID() == dogadjaj.getAnsambl().getAnsamblID()
                    && postojeci.getDatum().equals(dogadjaj.getDatum())) {
                throw new Exception("Ansambl već ima nastup zakazan za izabrani datum.");
            }
        }
    }
}