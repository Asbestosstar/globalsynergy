package com.asbestosstar.globalsynergy;

import net.minecraft.client.model.HumanoidArmorModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ChineseRailroadBuilderRenderer extends HumanoidMobRenderer<ChineseRailroadBuilder, PlayerModel<ChineseRailroadBuilder>> {
	private static final ResourceLocation LOCATION = ResourceLocation
			.withDefaultNamespace("textures/entity/chinese_railroad_builder.png");

	public ChineseRailroadBuilderRenderer(EntityRendererProvider.Context p_174456_) {
		this(p_174456_, ModelLayers.PLAYER, ModelLayers.PLAYER_INNER_ARMOR, ModelLayers.PLAYER_OUTER_ARMOR);
	}

	public ChineseRailroadBuilderRenderer(EntityRendererProvider.Context context, ModelLayerLocation zombieLayer,
			ModelLayerLocation innerArmor, ModelLayerLocation outerArmor) {
		this(context, new PlayerModel<>(context.bakeLayer(zombieLayer), false),
	 new HumanoidArmorModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)),
	 new HumanoidArmorModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR))

				);
	}

	@SuppressWarnings("unchecked")
	protected ChineseRailroadBuilderRenderer(EntityRendererProvider.Context context,
			@SuppressWarnings("rawtypes") PlayerModel model, HumanoidArmorModel innerModel, HumanoidArmorModel outerModel) {
		super(context, model, 0.5F);
		this.addLayer(new HumanoidArmorLayer<>(this, innerModel, outerModel, context.getModelManager()));
	}



	@SuppressWarnings("unchecked")
	protected ChineseRailroadBuilderRenderer(EntityRendererProvider.Context context,
			@SuppressWarnings("rawtypes") PlayerModel model, PlayerModel innerModel, PlayerModel outerModel) {
		super(context, model, 0.5F);
		this.addLayer(new HumanoidArmorLayer<>(this, innerModel, outerModel, context.getModelManager()));
	}

	/**
	 * Returns the location of an entity's texture.
	 */
	public ResourceLocation getTextureLocation(ChineseRailroadBuilder entity) {
		return LOCATION;
	}
}
