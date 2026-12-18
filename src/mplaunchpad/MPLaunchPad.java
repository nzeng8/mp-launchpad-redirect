package mplaunchpad;

import mindustry.mod.Mod;

public class MPLaunchPad extends Mod {

    @Override
    public void init() {
        RedirectNetwork.register();
        LandingPadUI.install();
    }
}
