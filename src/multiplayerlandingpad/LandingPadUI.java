package multiplayerlandingpad;

import arc.scene.ui.layout.Table;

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
                            Item selected = config;

                            if (selected == null) {
                                return;
                            }
                            RedirectNetwork.requestRedirect(selected);
                        }
                    )
                    .tooltip("@sectors.redirect");

                }).fillX().left();
            }
        };
    }
}
