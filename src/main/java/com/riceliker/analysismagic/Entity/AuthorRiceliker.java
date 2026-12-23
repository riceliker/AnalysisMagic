package com.riceliker.analysismagic.Entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.riceliker.analysismagic.Item.ItemRegister;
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
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static com.riceliker.analysismagic.AnalysisMagic.MODID;

public class AuthorRiceliker extends LivingEntity {
	public Level level;
	protected AuthorRiceliker(EntityType<? extends LivingEntity> type, Level level) {
		super(type, level);
		this.level = level;
		this.refreshDimensions();
	}

	public static final AttributeSupplier.Builder attributes = LivingEntity.createLivingAttributes()
		.add(Attributes.MAX_HEALTH, 20.0D)
		.add(Attributes.MOVEMENT_SPEED, 1D);

	@Override
	public @NotNull Iterable<ItemStack> getArmorSlots() {
		return List.of();
	}

	@Override
	public @NotNull ItemStack getItemBySlot(@NotNull EquipmentSlot slot) {
		return ItemStack.EMPTY;
	}

	@Override
	public void setItemSlot(@NotNull EquipmentSlot slot, @NotNull ItemStack stack) {

	}

	@Override
	public @NotNull HumanoidArm getMainArm() {
		return HumanoidArm.RIGHT;
	}

	@Override
	public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
		return EntityDimensions.fixed(1.0F, 1.0F);
	}

	@Override
	public void tick() {
		super.tick();
//		Vec3 temp_position = new Vec3(this.position().x, this.position().y + 0.2, this.position().z);

//		this.setBoundingBox(AABB.ofSize(temp_position, 1.0D, 2.0D, 1.0D));
	}

	@Override
	protected void checkFallDamage(double damage, boolean p_20991_, @NotNull BlockState state, @NotNull BlockPos pos) {

	}

	@Override
	public boolean hurt(@NotNull DamageSource source, float amount)
	{
		return super.hurt(source, amount);
	}

	public static class Model<AuthorRiceliker extends Entity> extends EntityModel<AuthorRiceliker> {
		// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
		public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MODID, "author_riceliker"), "main");
		private final ModelPart main;
		private final ModelPart Head;
		private final ModelPart Body;
		private final ModelPart RightArm;
		private final ModelPart LeftArm;
		private final ModelPart RightLeg;
		private final ModelPart LeftLeg;

		public Model(ModelPart root) {
			this.main = root.getChild("main");
			this.Head = this.main.getChild("Head");
			this.Body = this.main.getChild("Body");
			this.RightArm = this.main.getChild("RightArm");
			this.LeftArm = this.main.getChild("LeftArm");
			this.RightLeg = this.main.getChild("RightLeg");
			this.LeftLeg = this.main.getChild("LeftLeg");
		}

		public static LayerDefinition createBodyLayer() {
			MeshDefinition meshdefinition = new MeshDefinition();
			PartDefinition partdefinition = meshdefinition.getRoot();

			PartDefinition main = partdefinition.addOrReplaceChild("main", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0f, 0.0F));

			PartDefinition Head = main.addOrReplaceChild("Head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, 22.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(32, 0).addBox(-4.0F, 22.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5F)),
				PartPose.offsetAndRotation(0.0F, 42.0F, 0.0F, (float) Math.PI, 0.0F, 0.0F));

			PartDefinition Body = main.addOrReplaceChild("Body", CubeListBuilder.create()
				.texOffs(16, 16).addBox(-4.0F, 18.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(16, 32).addBox(-4.0F, 18.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)),
				PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, (float) Math.PI, 0.0F, 0.0F));

			PartDefinition RightArm = main.addOrReplaceChild("RightArm", CubeListBuilder.create()
				.texOffs(40, 16).addBox(4.0F, 16.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(40, 32).addBox(4.0F, 16.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)),
				PartPose.offsetAndRotation(0.0F, 28.0F, 0.0F, (float) Math.PI, 0.0F, 0.0F));

			PartDefinition LeftArm = main.addOrReplaceChild("LeftArm", CubeListBuilder.create()
				.texOffs(32, 48).addBox(-8.0F, 16.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(48, 48).addBox(-8.0F, 16.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)),
				PartPose.offsetAndRotation(0.0F, 28.0F, 0.0F, (float) Math.PI, 0.0F, 0.0F));

			PartDefinition RightLeg = main.addOrReplaceChild("RightLeg", CubeListBuilder.create()
				.texOffs(0, 16).addBox(0.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 32).addBox(0.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, (float) Math.PI, 0, 0.0F));

			PartDefinition LeftLeg = main.addOrReplaceChild("LeftLeg", CubeListBuilder.create()
				.texOffs(16, 48).addBox(-4.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 48).addBox(-4.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, (float) Math.PI, 0, 0.0F));

			return LayerDefinition.create(meshdefinition, 64, 64);
		}

		@Override
		public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
			main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		}

		@Override
		public void setupAnim(AuthorRiceliker p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {

		}
	}

	public static class Renderer extends EntityRenderer<AuthorRiceliker> {
		private final EntityModel<AuthorRiceliker> model;

		public Renderer(EntityRendererProvider.Context ctx) {
			super(ctx);
			ModelPart root = ctx.bakeLayer(Model.LAYER_LOCATION);
			model = new Model<>(root);
		}

		@Override
		public @NotNull ResourceLocation getTextureLocation(@NotNull AuthorRiceliker entity) {
			return Model.LAYER_LOCATION.getModel();
		}

		@Override
		public void render(@NotNull AuthorRiceliker entity, float yaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int light) {
			poseStack.pushPose();
			poseStack.mulPose(Axis.YP.rotationDegrees(-yaw));
			ResourceLocation tex = ResourceLocation.fromNamespaceAndPath("analysismagic", "textures/entity/author_riceliker.png");
			VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(tex));
			model.renderToBuffer(poseStack, vc, light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
			poseStack.popPose();
			//super.render(entity, yaw, partialTick, poseStack, buffer, light);
		}
	}
}

