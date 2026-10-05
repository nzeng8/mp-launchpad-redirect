package multiplayerlandingpad;

import arc.util.Log;
import mindustry.gen.Call;
import mindustry.gen.Player;
import mindustry.type.Item;

import static mindustry.Vars.*;

public final class RedirectNetwork {

    private static final String packetType =
        "multiplayer-landing-pad-redirect";

    private RedirectNetwork() {
    }

    public static void register() {
        // This handler matters on the host/server.
        netServer.addPacketHandler(packetType, RedirectNetwork::handleRequest);

        Log.info("[Multiplayer Landing Pad] Registered redirect packet handler.");
    }

    /**
     * Called when a player presses our redirect button.
     */
    public static void requestRedirect(Item item) {
        if (item == null) return;

        Log.info(
            "[Multiplayer Landing Pad] requestRedirect called. client=@ item=@",
            net.client(),
            item.name
        );

        if (net.client()) {
            // We're a multiplayer client.
            // Ask the host to perform the redirect.
            Call.clientPacketReliable(
                packetType,
                Integer.toString(item.id)
            );
        } else {
            // We're the host/singleplayer.
            LandingPadRedirect.redirectToCurrentSector(item);
        }
    }

    /**
     * Runs on the host when a client sends the request.
     */
    private static void handleRequest(Player player, String contents) {
        if (player == null) {
            return;
        }

        Log.info(
            "[Multiplayer Landing Pad] Received redirect packet from @: @",
            player.name,
            contents
        );

        if (!state.isCampaign()) {
            Log.warn(
                "[Multiplayer Landing Pad] @ tried to redirect outside campaign.",
                player.name
            );
            return;
        }

        int itemId;

        try {
            itemId = Integer.parseInt(contents);
        } catch (NumberFormatException e) {
            Log.warn(
                "[Multiplayer Landing Pad] Invalid redirect packet from @: @",
                player.name,
                contents
            );
            return;
        }

        Item item = content.item(itemId);

        if (item == null) {
            Log.warn(
                "[Multiplayer Landing Pad] @ requested invalid item ID @.",
                player.name,
                itemId
            );
            return;
        }

        // Campaign multiplayer should normally have everyone on
        // the default team, but don't blindly trust the client.
        if (player.team() != state.rules.defaultTeam) {
            Log.warn(
                "[Multiplayer Landing Pad] @ attempted redirect from wrong team.",
                player.name
            );
            return;
        }

        int redirected =
            LandingPadRedirect.redirectToCurrentSector(item);

        Log.info(
            "[Multiplayer Landing Pad] @ redirected @ sector(s) exporting @.",
            player.name,
            redirected,
            item.localizedName
        );
    }
}
