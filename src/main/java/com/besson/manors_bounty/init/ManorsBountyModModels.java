package com.besson.manors_bounty.init;

import com.besson.manors_bounty.client.model.Modelberruks_party_hat;
import com.besson.manors_bounty.client.model.Modelchef_hat;
import com.besson.manors_bounty.client.model.Modelchristmas_hat;
import com.besson.manors_bounty.client.model.Modelchristmas_muffler;
import com.besson.manors_bounty.client.model.Modeldancing_king_jacket;
import com.besson.manors_bounty.client.model.Modeldaoli_mask;
import com.besson.manors_bounty.client.model.Modelelectric_arrow_entity;
import com.besson.manors_bounty.client.model.Modelflippys_army_cap;
import com.besson.manors_bounty.client.model.Modelflower_ring;
import com.besson.manors_bounty.client.model.Modelghostface_mask;
import com.besson.manors_bounty.client.model.Modelgothic_parasol;
import com.besson.manors_bounty.client.model.Modelminer_hat;
import com.besson.manors_bounty.client.model.Modelpastry_chef_hat;
import com.besson.manors_bounty.client.model.Modelpipis;
import com.besson.manors_bounty.client.model.Modelpops;
import com.besson.manors_bounty.client.model.Modelsombrero;
import com.besson.manors_bounty.client.model.Modelspear_of_longinus_model;
import com.besson.manors_bounty.client.model.Modelspring_trap;
import com.besson.manors_bounty.client.model.Modelwitch_hat;
import com.besson.manors_bounty.client.model.Modelxmas_boots;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class ManorsBountyModModels {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(Modelchristmas_hat.LAYER_LOCATION, Modelchristmas_hat::createBodyLayer);
        event.registerLayerDefinition(Modelberruks_party_hat.LAYER_LOCATION, Modelberruks_party_hat::createBodyLayer);
        event.registerLayerDefinition(Modelminer_hat.LAYER_LOCATION, Modelminer_hat::createBodyLayer);
        event.registerLayerDefinition(Modeldancing_king_jacket.LAYER_LOCATION, Modeldancing_king_jacket::createBodyLayer);
        event.registerLayerDefinition(Modelwitch_hat.LAYER_LOCATION, Modelwitch_hat::createBodyLayer);
        event.registerLayerDefinition(Modelxmas_boots.LAYER_LOCATION, Modelxmas_boots::createBodyLayer);
        event.registerLayerDefinition(Modelelectric_arrow_entity.LAYER_LOCATION, Modelelectric_arrow_entity::createBodyLayer);
        event.registerLayerDefinition(Modelghostface_mask.LAYER_LOCATION, Modelghostface_mask::createBodyLayer);
        event.registerLayerDefinition(Modelchristmas_muffler.LAYER_LOCATION, Modelchristmas_muffler::createBodyLayer);
        event.registerLayerDefinition(Modelspear_of_longinus_model.LAYER_LOCATION, Modelspear_of_longinus_model::createBodyLayer);
        event.registerLayerDefinition(Modelflippys_army_cap.LAYER_LOCATION, Modelflippys_army_cap::createBodyLayer);
        event.registerLayerDefinition(Modelchef_hat.LAYER_LOCATION, Modelchef_hat::createBodyLayer);
        event.registerLayerDefinition(Modelspring_trap.LAYER_LOCATION, Modelspring_trap::createBodyLayer);
        event.registerLayerDefinition(Modelpastry_chef_hat.LAYER_LOCATION, Modelpastry_chef_hat::createBodyLayer);
        event.registerLayerDefinition(Modelgothic_parasol.LAYER_LOCATION, Modelgothic_parasol::createBodyLayer);
        event.registerLayerDefinition(Modelsombrero.LAYER_LOCATION, Modelsombrero::createBodyLayer);
        event.registerLayerDefinition(Modelpipis.LAYER_LOCATION, Modelpipis::createBodyLayer);
        event.registerLayerDefinition(Modelflower_ring.LAYER_LOCATION, Modelflower_ring::createBodyLayer);
        event.registerLayerDefinition(Modeldaoli_mask.LAYER_LOCATION, Modeldaoli_mask::createBodyLayer);
        event.registerLayerDefinition(Modelpops.LAYER_LOCATION, Modelpops::createBodyLayer);
    }
}

