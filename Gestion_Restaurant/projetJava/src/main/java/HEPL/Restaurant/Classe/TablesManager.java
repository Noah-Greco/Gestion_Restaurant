package HEPL.Restaurant.Classe;

import java.util.ArrayList;
import java.util.List;

public class TablesManager {

    private static final List<TableReservation> TABLES;

    static {
        TABLES = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            TABLES.add(new TableReservation(i));
        }
    }

    public static List<TableReservation> getTables() {
        return TABLES;
    }

    public static boolean utilisateurEstDejaReservant(String utilisateur) {
        for (TableReservation t : TABLES) {
            if (t.isOccupee() && t.getOccupant().equals(utilisateur)) {
                return true;
            }
        }
        return false;
    }

    public static boolean reserverTable(int numeroTable, String utilisateur, int nbPersonnes) {
        if (utilisateurEstDejaReservant(utilisateur)) {
            return false;
        }
        if (numeroTable < 1 || numeroTable > 10) {
            return false;
        }
        TableReservation t = TABLES.get(numeroTable - 1);
        return t.reserver(utilisateur, nbPersonnes);
    }

    public static boolean libererTable(int numeroTable) {
        if (numeroTable < 1 || numeroTable > 10) {
            return false;
        }
        TableReservation t = TABLES.get(numeroTable - 1);
        return t.liberer();
    }

    public static TableReservation getTable(int numeroTable) {
        if (numeroTable < 1 || numeroTable > 10) return null;
        return TABLES.get(numeroTable - 1);
    }
}
