package gg.zeck.tutorial.page.profile;

import gg.zeck.tutorial.TutorialTargetSelector;
import gg.zeck.tutorial.page.ProfilesTutorialPage;
import gg.zeck.ui.click.frame.impl.profile.ProfileListEntryComponent;

public class SecondActiveProfileListEntrySelector
extends TutorialTargetSelector<ProfileListEntryComponent> {
    private final ProfilesTutorialPage tutorialPage;

    private boolean matchesActiveProfile(ProfileListEntryComponent profileListEntryComponent) {
        return profileListEntryComponent.isActiveProfile();
    }

    @Override
    public boolean matches(ProfileListEntryComponent profileListEntryComponent) {
        return this.matchesActiveProfile(profileListEntryComponent);
    }

    public SecondActiveProfileListEntrySelector(ProfilesTutorialPage profilesTutorialPage, Class clazz) {
        super(clazz);
        this.tutorialPage = profilesTutorialPage;
    }

}
