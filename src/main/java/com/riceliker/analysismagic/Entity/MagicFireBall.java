package com.riceliker.analysismagic.Entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.riceliker.analysismagic.Enum.MagicFireBallType;
import com.riceliker.analysismagic.Enum.MagicFireballDamage;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static net.minecraft.resources.ResourceLocation.fromNamespaceAndPath;

public class MagicFireBall extends Projectile {
    private static final EntityDataAccessor<Byte> _type = SynchedEntityData.defineId(MagicFireBall.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Byte> _damage =  SynchedEntityData.defineId(MagicFireBall.class, EntityDataSerializers.BYTE);

    public MagicFireBall(EntityType<MagicFireBall> type, Level level) {
        super(type, level);
    }

    public MagicFireBall(Level level, Vec3 pos, LivingEntity owner, MagicFireBallType type, MagicFireballDamage damage) {
        this(EntityRegister.magic_fireball.get(), level);
        this.setOwner(owner);
        this.setPos(pos);
        this.getEntityData().set(_type, (byte) type.ordinal());
        this.getEntityData().set(_damage, (byte) damage.ordinal());
    }

    @Override
    protected void defineSynchedData() {
        this.getEntityData().define(_type, (byte) 0);
        this.getEntityData().define(_damage, (byte) 0);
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
        AABB bb = this.getBoundingBox().inflate(0.15);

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
            switch (MagicFireBallType.values()[this.getEntityData().get(_type)]) {
                case None -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 0, true, Level.ExplosionInteraction.NONE);
                case Lance1 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 1, true, Level.ExplosionInteraction.TNT);
                case Lance2 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 2, true, Level.ExplosionInteraction.TNT);
                case Lance3 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 3, true, Level.ExplosionInteraction.TNT);
                case Blast1 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 1, false, Level.ExplosionInteraction.TNT);
                case Blast2 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 2, false, Level.ExplosionInteraction.TNT);
                case Blast3 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 3, false, Level.ExplosionInteraction.TNT);
                case Blast4 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 4, false, Level.ExplosionInteraction.TNT);
                case Lightning -> {
                    LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(level());
                    if (lightning != null) {
                        lightning.moveTo(this.getX(), this.getY(), this.getZ());
                        level().addFreshEntity(lightning);
                    }
                }
            }
            this.discard();
        }
    }
    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide) {
            Entity entity = result.getEntity();
            Entity entity1 = this.getOwner();
            entity.hurt(this.damageSources().magic(), MagicFireballDamage.values()[this.getEntityData().get(_damage)].damage);
            if (entity1 instanceof LivingEntity) {
                this.doEnchantDamageEffects((LivingEntity)entity1, entity);
            }
            if (entity1 != entity) {
                switch (MagicFireBallType.values()[this.getEntityData().get(_type)]) {
                    case Lance1 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 1, true, Level.ExplosionInteraction.TNT);
                    case Lance2 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 2, true, Level.ExplosionInteraction.TNT);
                    case Lance3 -> this.level().explode(this, this.getX(), this.getY(), this.getZ(), 3, true, Level.ExplosionInteraction.TNT);
                    default -> {
                        return;
                    }
                }
                this.discard();
            }
        }
    }

    public static void shoot(Player player, Level level, MagicFireBallType type, MagicFireballDamage damage) {
        Vec3 spawn_position = player.getEyePosition();
        MagicFireBall fireball = new MagicFireBall(level, spawn_position, player, type, damage);
        fireball.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, type.speed, 0.0F);
        if (!level.isClientSide) {
            level.addFreshEntity(fireball);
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
