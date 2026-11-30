package com.besson.manors_bounty.compat.jade;

import com.besson.manors_bounty.BerryBushBlock;
import com.besson.manors_bounty.entity.BresseChickenEntity;
import com.besson.manors_bounty.entity.MallardDuckEntity;
import com.besson.manors_bounty.entity.TurkeyEntity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class JadePlugin implements IWailaPlugin {
    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerEntityDataProvider(ChickenEggComponentProvider.INSTANCE, BresseChickenEntity.class);
        registration.registerEntityDataProvider(ChickenEggComponentProvider.INSTANCE, MallardDuckEntity.class);
        registration.registerEntityDataProvider(ChickenEggComponentProvider.INSTANCE, TurkeyEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(TrimmedBushComponentProvider.INSTANCE, BerryBushBlock.class);
        registration.registerEntityComponent(ChickenEggComponentProvider.INSTANCE, BresseChickenEntity.class);
        registration.registerEntityComponent(ChickenEggComponentProvider.INSTANCE, MallardDuckEntity.class);
        registration.registerEntityComponent(ChickenEggComponentProvider.INSTANCE, TurkeyEntity.class);
    }
}
