package com.riceliker.analysismagic.Entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.riceliker.analysismagic.Item.Fireball.FireballScriptItem;
import com.riceliker.analysismagic.Item.ItemRegister;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static net.minecraft.resources.ResourceLocation.fromNamespaceAndPath;

public class MagicFireBall extends Projectile {
    public FireballScriptItem script = (FireballScriptItem)ItemRegister.item_empty_script.get();
    public MagicFireBall(EntityType<MagicFireBall> type, Level level) {
        super(type, level);
    }
    public boolean is_destroyed_when_hit_entity = true;

    public MagicFireBall(Level level, LivingEntity owner, FireballScriptItem script, boolean is_destroyed_when_hit_entity) {
        this(EntityRegister.magic_fireball.get(), level);
        this.setOwner(owner);
        Vec3 spawn_position = owner.getEyePosition();
        this.setPos(spawn_position.x, spawn_position.y, spawn_position.z);
        this.script = script;
        this.is_destroyed_when_hit_entity = is_destroyed_when_hit_entity;
    }

    @Override
    protected void defineSynchedData() {

    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {

    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {

    }

    @Override
    public void tick() {
        Vec3 m = this.getDeltaMovement();
        this.setDeltaMovement(m);

        this.setPos(this.getX() + m.x, this.getY() + m.y, this.getZ() + m.z);
        AABB bb = this.getBoundingBox().inflate(4);

        BlockHitResult blockHit = level().clip(new ClipContext(
            this.position(), this.position().add(m),
            ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this
        ));
        if (blockHit.getType() != HitResult.Type.MISS) {
            this.onHit(blockHit);
            return;
        }

        List<Entity> entities = level().getEntities(this, bb, Entity::canBeHitByProjectile);
        if (!entities.isEmpty()) {
            this.onHitEntity(new EntityHitResult(entities.get(0)));
            return;
        }
        super.tick();
    }

    @Override
    protected void onHit(@NotNull HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            script.hitBlock(this);
            if (is_destroyed_when_hit_entity) {
                this.discard();
            }
        }
    }
    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide) {
            Entity entity = result.getEntity();
            Entity owner = this.getOwner();
            script.hitEntity(this, entity, owner);
        }
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    protected boolean canHitEntity(@NotNull Entity entity) {
        return true;
    }

    public static class MagicFireBallRenderer extends EntityRenderer<MagicFireBall> {
        public MagicFireBallRenderer(EntityRendererProvider.Context context) {
            super(context);
        }

        @Override
        public @NotNull ResourceLocation getTextureLocation(@NotNull MagicFireBall entity) {
            return fromNamespaceAndPath("analysismagic", "textures/entity/magic_fireball.png");
        }

        @Override
        public void render(@NotNull MagicFireBall entity, float yaw, float partialTick, @NotNull PoseStack pose, @NotNull MultiBufferSource buffer, int light) {
            super.render(entity, yaw, partialTick, pose, buffer, light);
            pose.pushPose();

            pose.mulPose(Axis.YP.rotationDegrees(-yaw));

            pose.scale(0.5F, 0.5F, 0.5F);

            ResourceLocation tex = getTextureLocation(entity);
            RenderType rt = RenderType.entityCutoutNoCull(tex);
            VertexConsumer vc = buffer.getBuffer(rt);

            float w = 0.5f;
            float r = 1, g = 1, b = 1, a = 1;
            float nx = 0, ny = 0, nz = 1;
            int overlay = OverlayTexture.NO_OVERLAY;

            vc.vertex(-w, -w, 0, r, g, b, a, 0, 0, overlay, light, nx, ny, nz);
            vc.vertex(w, -w, 0, r, g, b, a, 1, 0, overlay, light, nx, ny, nz);
            vc.vertex(w, w, 0, r, g, b, a, 1, 1, overlay, light, nx, ny, nz);
            vc.vertex(-w, w, 0, r, g, b, a, 0, 1, overlay, light, nx, ny, nz);
            pose.popPose();
        }
    }
}
