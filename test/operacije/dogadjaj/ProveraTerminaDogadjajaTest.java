package operacije.dogadjaj;

import domen.Ansambl;
import domen.ApstraktniDomenskiObjekat;
import domen.Dogadjaj;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.assertTrue;
import repository.Repository;

public class ProveraTerminaDogadjajaTest {

    @Test(expected = Exception.class)
    public void odbijaZauzetTerminPriKreiranju() throws Exception {
        FakeRepository broker = new FakeRepository();
        broker.rezultati.add(new Dogadjaj());

        ProveraTerminaDogadjaja.proveri(broker, dogadjaj(0), false);
    }

    @Test
    public void izmenaIskljucujeTrenutniDogadjaj() throws Exception {
        FakeRepository broker = new FakeRepository();

        ProveraTerminaDogadjaja.proveri(broker, dogadjaj(42), true);

        assertTrue(broker.uslov.contains("dogadjaj.ansambl=5"));
        assertTrue(broker.uslov.contains("dogadjaj.datum='2026-08-11'"));
        assertTrue(broker.uslov.contains("dogadjaj.dogadjajID<>42"));
    }

    private Dogadjaj dogadjaj(int id) {
        Dogadjaj dogadjaj = new Dogadjaj();
        dogadjaj.setDogadjajID(id);
        dogadjaj.setDatum(LocalDate.of(2026, 8, 11));
        Ansambl ansambl = new Ansambl();
        ansambl.setAnsamblID(5);
        dogadjaj.setAnsambl(ansambl);
        return dogadjaj;
    }

    private static class FakeRepository implements Repository<ApstraktniDomenskiObjekat> {
        private final List<ApstraktniDomenskiObjekat> rezultati = new ArrayList<>();
        private String uslov;

        @Override
        public List<ApstraktniDomenskiObjekat> getAll(ApstraktniDomenskiObjekat param, String uslov) {
            this.uslov = uslov;
            return rezultati;
        }

        @Override
        public void add(ApstraktniDomenskiObjekat param) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void edit(ApstraktniDomenskiObjekat param) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void delete(ApstraktniDomenskiObjekat param) {
            throw new UnsupportedOperationException();
        }

        @Override
        public List<ApstraktniDomenskiObjekat> getAll() {
            return rezultati;
        }
    }
}