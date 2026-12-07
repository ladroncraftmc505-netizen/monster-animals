package com.example.monsteranimals;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

public class MonsterRenderer<M extends EntityModel<MobEntity>> extends MobEntityRenderer<MobEntity, M> {
	private final Identifier texture;

	public MonsterRenderer(EntityRendererFactory.Context ctx, M model, Identifier texture, float shadow) {
		super(ctx, model, shadow);
		this.texture = texture;
	}

	@Override
	public Identifier getTexture(MobEntity entity) {
		return texture;
	}
}
