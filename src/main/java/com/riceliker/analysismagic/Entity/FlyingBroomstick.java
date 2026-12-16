package com.riceliker.analysismagic.Entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.riceliker.analysismagic.Item.ItemRegister;
import com.riceliker.analysismagic.Item.PowerChargeableItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fluids.FluidType;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FlyingBroomstick extends LivingEntity {
	public Level level;

	private static final double damp = 0.98;
	private static final double float_accel = 0.08;
	private static final double flying_accel = 0.2f;
	private static final double float_speed_limit = 0.5;
	private static final double	flying_speed_limit = 2.0f;

	public double power = 0;

	public static final AttributeSupplier.Builder attributes = LivingEntity.createLivingAttributes()
		.add(Attributes.MAX_HEALTH, 4.0D)
		.add(Attributes.MOVEMENT_SPEED, 0.2D);

	public FlyingBroomstick(EntityType<? extends LivingEntity> type, Level level) {
		super(type, level);
		this.level = level;
	}

	@Override
	public void addAdditionalSaveData(@NotNull CompoundTag tag) {
		super.addAdditionalSaveData(tag);
		tag.putDouble("power", power);
	}

	@Override
	public void readAdditionalSaveData(@NotNull CompoundTag tag){
		super.readAdditionalSaveData(tag);
		this.power = tag.getDouble("power");
	}

	@Override
	protected void defineSynchedData() {
		super.defineSynchedData();
	}

	///////////////////////
	/// No Item and Arm ///
	///////////////////////

	@Override
	public @NotNull Iterable<ItemStack> getArmorSlots() {
		return List.of();
	}

	@Override
	public @NotNull ItemStack getItemBySlot(@NotNull EquipmentSlot slot) {
		return ItemStack.EMPTY;
	}

	@Override
	public @NotNull HumanoidArm getMainArm() {
		return HumanoidArm.RIGHT;
	}

	@Override
	public void setItemSlot(@NotNull EquipmentSlot slot, @NotNull ItemStack stack_) {

	}

	////////////////////
	/// Bounding Box ///
	////////////////////

	@Override
	public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
		return EntityDimensions.fixed(1.0F, 0.4F);
	}

	@Override
	public void tick() {
		super.tick();
		this.setBoundingBox(AABB.ofSize(this.position(), 1.0D, 0.4D, 1.0D));
	}

	@Override
	protected void checkFallDamage(double damage, boolean p_20991_, @NotNull BlockState state, @NotNull BlockPos pos) {

	}

	@Override
	public boolean hurt(DamageSource source, float amount)
	{
		boolean result = source.is(DamageTypeTags.IS_FALL)
		|| source.is(DamageTypeTags.IS_DROWNING)
		|| source.is(DamageTypeTags.IS_FIRE);

		if (result) {
			return false;
		}
		this.discard();
		if (!level.isClientSide) {
			ItemStack drop = new ItemStack(ItemRegister.item_flying_broomstick_spawn.get());
			this.spawnAtLocation(drop);
		}
		return true;
	}

	//////////////////
	///	Ride Logic ///
	//////////////////

	@Override
	public boolean isPickable() {
		return true;
	}

	@Override
	public boolean isVehicle() {
		return true;
	}

	@Override
	public @NotNull InteractionResult interact(@NotNull Player player, @NotNull InteractionHand hand) {
		if (!this.level.isClientSide && this.canAddPassenger(player)) {
			player.startRiding(this);
			return InteractionResult.SUCCESS;
		}
		return InteractionResult.PASS;
	}

	@Override
	public boolean canBeRiddenUnderFluidType(FluidType fluidType, Entity rider) {
		return true;
	}

	@Override
	protected boolean canAddPassenger(@NotNull Entity passenger) {
		return true;
	}

	@Override
	protected void positionRider(@NotNull Entity passenger, Entity.@NotNull MoveFunction moveFunc) {
		double x = this.getX();
		double y = this.getY() - 0.4;
		double z = this.getZ();
		moveFunc.accept(passenger, x, y, z);
	}

	@Override
	public LivingEntity getControllingPassenger() {
		/* only one player */
		return this.getPassengers().isEmpty() ? null : (LivingEntity) this.getPassengers().get(0);
	}

	@Override
	public void travel(@NotNull Vec3 movementInput)
	{
		Entity driver = getControllingPassenger();
		if (driver instanceof Player player)
		{
			this.setNoGravity(true);
			/* get Input */
			Minecraft mc = Minecraft.getInstance();
			if (mc.player == null) return;

			/* move power */
			ItemStack main_hand = player.getMainHandItem();
			if (power < 1600 && !main_hand.isEmpty() && main_hand.getItem() instanceof PowerChargeableItem battery) {
				int charge = battery.getCapacity(main_hand);
				if (0 < charge) {
					if (charge < 1600) {
						this.power += charge;
						battery.setCapacity(main_hand, 0);
					} else {
						this.power += 1600;
						battery.setCapacity(main_hand, charge - 1600);
					}
				}
			}

			boolean w = mc.options.keyUp.isDown();
			boolean s = mc.options.keyDown.isDown();
			boolean a = mc.options.keyLeft.isDown();
			boolean d = mc.options.keyRight.isDown();

			boolean jump = mc.options.keyJump.isDown();
			boolean sprint = mc.options.keySprint.isDown();

			float forward = 0, strafe = 0;
			if (w) forward += 1;
			if (s) forward -= 1;
			if (d) strafe += 1;
			if (a) strafe -= 1;

			/* calculate speed */
			Vec3 look = driver.getViewVector(1.0F);
			Vec3 side = look.cross(new Vec3(0, 1, 0));

			if (power < 0) {
				/* slow down */
				this.setNoGravity(false);

				Vec3 plane_look = new Vec3(look.x, 0, look.z);
				Vec3 thrust = plane_look.scale(forward * float_accel).add(side.scale(strafe * float_accel));

				Vec3 vel = getDeltaMovement().add(thrust).scale(damp);
				double len = vel.length();
				if (len > float_speed_limit) {
					vel = vel.scale(float_speed_limit / len);
				}
				this.setDeltaMovement(vel);
				Component msg = Component.translatable("actionbar.analysismagic.power_no_power", (int) power);
				player.displayClientMessage(msg, true);
			} else {
				/* normal */
				if (sprint) {
					/* flying type */
					Vec3 thrust = look.scale(forward * flying_accel).add(side.scale(strafe * flying_accel));

					Vec3 vel = getDeltaMovement().add(thrust).scale(damp);
					double len = vel.length();
					if (len > flying_speed_limit) {
						vel = vel.scale(flying_speed_limit / len);
					}
					this.setDeltaMovement(vel);
					/* remove power */
					power -= 0.2f * (len /  flying_speed_limit);

					Component msg = Component.translatable("actionbar.analysismagic.power_flying_patterns", (int) power);
					player.displayClientMessage(msg, true);
				} else {
					/* float type */
					Vec3 plane_look = new Vec3(look.x, 0, look.z);
					Vec3 thrust = plane_look.scale(forward * float_accel).add(side.scale(strafe * float_accel));
					if (jump) {
						if (look.y > 0)
							thrust = thrust.add(0, float_accel, 0);
						else
							thrust = thrust.add(0, -float_accel, 0);
					}
					Vec3 vel = getDeltaMovement().add(thrust).scale(damp);
					double len = vel.length();
					if (len > float_speed_limit) {
						vel = vel.scale(float_speed_limit / len);
					}
					this.setDeltaMovement(vel);

					Component msg = Component.translatable("actionbar.analysismagic.power_float_patterns", (int)power);
					player.displayClientMessage(msg, true);
				}
				power -= 0.02f;
			}
			this.setYRot(player.getYRot());
			this.setXRot(player.getXRot());
		}
		else
		{
			/* if no body set */
			this.setDeltaMovement(getDeltaMovement().scale(0.94));
			this.setNoGravity(false);
		}
		super.travel(movementInput);
	}

	public static class FlyingBroomstickModel extends EntityModel<FlyingBroomstick> {
		public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("analysismagic", "flying_broomstick"), "main");
		private final ModelPart main;

		public FlyingBroomstickModel(ModelPart root) {
			this.main = root.getChild("main");
		}

		public static LayerDefinition createBodyLayer() {
			MeshDefinition meshdefinition = new MeshDefinition();
			PartDefinition partdefinition = meshdefinition.getRoot();

			PartDefinition main = partdefinition.addOrReplaceChild("main", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
			PartDefinition broom = main.addOrReplaceChild("broom", CubeListBuilder.create().texOffs(0, 4).addBox(8.0F, -3.0F, -6.0F, 16.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
			PartDefinition stick = main.addOrReplaceChild("stick", CubeListBuilder.create().texOffs(0, 0).addBox(-28.0F, -2.0F, -1.0F, 32.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 1.5708F, 0.0F));

			return LayerDefinition.create(meshdefinition, 128, 128);
		}

		@Override
		public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
			main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		}

		@Override
		public void setupAnim(@NotNull FlyingBroomstick entity, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {

		}
	}

	public static class FlyingBroomstickRenderer extends EntityRenderer<FlyingBroomstick> {
		private final EntityModel<FlyingBroomstick> model;

		public FlyingBroomstickRenderer(EntityRendererProvider.Context ctx) {
			super(ctx);
			ModelPart root = ctx.bakeLayer(FlyingBroomstickModel.LAYER_LOCATION);
			model = new FlyingBroomstickModel(root);
		}

		@Override
		public void render(@NotNull FlyingBroomstick entity, float yaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int light) {
			poseStack.pushPose();
			poseStack.mulPose(Axis.YP.rotationDegrees(-yaw));
			ResourceLocation tex = ResourceLocation.fromNamespaceAndPath("analysismagic", "textures/entity/flying_broomstick.png");
			VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(tex));
			model.renderToBuffer(poseStack, vc, light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
			poseStack.popPose();
			super.render(entity, yaw, partialTick, poseStack, buffer, light);
		}

		@Override
		public @NotNull ResourceLocation getTextureLocation(@NotNull FlyingBroomstick entity) {
			return ResourceLocation.fromNamespaceAndPath("analysismagic", "textures/entity/flying_broomstick.png");
		}
	}

}