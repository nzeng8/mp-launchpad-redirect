package multiplayerlandingpad;

import mindustry.type.Item;
import mindustry.type.Sector;

import static mindustry.Vars.state;

public final class LandingPadRedirect {

    private LandingPadRedirect() {
        // Utility class
    }

    public static int redirectToCurrentSector(Item item) {

        if (!state.isCampaign()) {
            return 0;
        }

        Sector destination = state.getSector();

        if (destination == null || item == null) {
            return 0;
        }

        int redirected = 0;

        for (Sector sector : state.getPlanet().sectors) {

            if (!canRedirect(sector, destination, item)) {
                continue;
            }

            sector.info.destination = destination;
            sector.saveInfo();

            redirected++;
        }

        destination.info.refreshImportRates(state.getPlanet());

        return redirected;
    }

    private static boolean canRedirect(
        Sector sector,
        Sector destination,
        Item item
    ) {
        return sector.hasBase()
            && sector != destination
            && sector.info.hasExport(item)
            && sector.info.destination != destination;
    }
}
