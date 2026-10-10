package multiplayerlandingpad;

import arc.util.Log;
import arc.util.CommandHandler;
import mindustry.mod.Mod;
import mindustry.type.Item;
import mindustry.gen.Player;

import static mindustry.Vars.*;

public class MultiplayerLandingPad extends Mod {

    public MultiplayerLandingPad() {
        Log.info("Multiplayer Landing Pad loaded.");
    }

    @Override
    public void init() {
        RedirectNetwork.register();
        LandingPadUI.install();

        Log.info("Multiplayer Landing Pad initialized.");
    }

    @Override
    public void registerClientCommands(CommandHandler handler) {

        handler.<Player>register(
            "redirect-test",
            "<item>",
            "Tests multiplayer Landing Pad redirection.",
            (args, player) -> {

                Item item = content.items().find(
                    i -> i.name.equalsIgnoreCase(args[0])
                );

                if (item == null) {
                    player.sendMessage(
                        "[scarlet]Unknown item:[] " + args[0]
                    );
                    return;
                }

                RedirectNetwork.requestRedirect(item);

                player.sendMessage(
                    "[accent]Requested redirect for []"
                        + item.localizedName
                );
            }
        );
    }
}
