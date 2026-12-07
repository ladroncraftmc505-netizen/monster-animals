package com.example.monsteranimals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.CreeperEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SpiderEntityModel;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

public class MonsterAnimalsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// بقرة -> زومبي
		EntityRendererRegistry.register(EntityType.COW, ctx -> new MonsterRenderer<BipedEntityModel<MobEntity>>(
				ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.ZOMBIE)),
				new Identifier("textures/entity/zombie/zombie.png"), 0.5f));

		// خنزير -> هيكل عظمي
		EntityRendererRegistry.register(EntityType.PIG, ctx -> new MonsterRenderer<BipedEntityModel<MobEntity>>(
				ctx, new BipedEntityModel<>(ctx.getPart(EntityModelLayers.SKELETON)),
				new Identifier("textures/entity/skeleton/skeleton.png"), 0.5f));

		// خروف -> كريبر
		EntityRendererRegistry.register(EntityType.SHEEP, ctx -> new MonsterRenderer<CreeperEntityModel<MobEntity>>(
				ctx, new CreeperEntityModel<>(ctx.getPart(EntityModelLayers.CREEPER)),
				new Identifier("textures/entity/creeper/creeper.png"), 0.5f));

		// دجاجة -> عنكبوت
		EntityRendererRegistry.register(EntityType.CHICKEN, ctx -> new MonsterRenderer<SpiderEntityModel<MobEntity>>(
				ctx, new SpiderEntityModel<>(ctx.getPart(EntityModelLayers.SPIDER)),
				new Identifier("textures/entity/spider/spider.png"), 0.8f));
	}
}
