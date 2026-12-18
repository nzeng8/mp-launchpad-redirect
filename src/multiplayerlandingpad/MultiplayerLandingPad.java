package multiplayerlandingpad;

import mindustry.mod.Mod;

public class MultiplayerLandingPad extends Mod {

    @Override
    public void init() {
        RedirectNetwork.register();
        LandingPadUI.install();
    }
}
