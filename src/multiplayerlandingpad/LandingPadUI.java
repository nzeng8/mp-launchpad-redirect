package multiplayerlandingpad;

import arc.scene.ui.layout.Table;
import arc.util.Log;

import mindustry.content.Blocks;
import mindustry.gen.Icon;
import mindustry.type.Item;
import mindustry.world.blocks.ItemSelection;
import mindustry.ui.Styles;
import mindustry.world.blocks.campaign.LandingPad;

import static mindustry.Vars.*;

public final class LandingPadUI {

    private LandingPadUI() {
    }

    public static void install() {
        LandingPad landingPad = (LandingPad) Blocks.landingPad;

        landingPad.buildType = () -> landingPad.new LandingPadBuild() {

            @Override
            public void buildConfiguration(Table table) {

                Log.info(
                    "[Multiplayer Landing Pad] CUSTOM buildConfiguration called! client=@",
                    net.client()
                );

                // Reproduce vanilla's item selection UI.
                ItemSelection.buildTable(
                    landingPad,
                    table,
                    content.items(),
                    () -> config,
                    this::configure,
                    landingPad.selectionRows,
                    landingPad.selectionColumns
                );

                // Don't show redirect controls for fake Landing Pads.
                if (isFake()) {
                    Log.info(
                        "[Multiplayer Landing Pad] Landing Pad is fake; skipping redirect UI."
                    );
                    return;
                }

                table.row();

                table.table(t -> {
                    t.background(Styles.black6);

                    t.button(
                        Icon.downOpen,
                        Styles.clearNonei,
                        40f,
                        () -> {
                            Log.info(
                                "[Multiplayer Landing Pad] BUTTON CALLBACK ENTERED. client=@ config=@",
                                net.client(),
                                config
                            );

                            Item selected = config;

                            if (selected == null) {
                                Log.warn(
                                    "[Multiplayer Landing Pad] Button clicked but config is null."
                                );
                                return;
                            }

                            Log.info(
                                "[Multiplayer Landing Pad] Redirect button clicked. client=@ item=@",
                                net.client(),
                                selected.name
                            );

                            RedirectNetwork.requestRedirect(selected);
                        }
                    )
                    .tooltip("@sectors.redirect");

                }).fillX().left();
            }
        };

        Log.info(
            "[Multiplayer Landing Pad] buildType replaced: @",
            landingPad.buildType
        );

        Log.info(
            "[Multiplayer Landing Pad] Installed Landing Pad UI."
        );
    }
}
