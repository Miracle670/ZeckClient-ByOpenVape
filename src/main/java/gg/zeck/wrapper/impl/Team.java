package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MTeam;
import gg.zeck.wrapper.Wrapper;

public class Team
extends Wrapper {
    public boolean isSameTeam(Team team) {
        return MTeam.isSameTeam(Team.zeckInstance.getMappingsMapperCompat().qW, this.I, team.getObject());
    }

    public Team(Object wrappedObject) {
        super(wrappedObject);
    }
}
