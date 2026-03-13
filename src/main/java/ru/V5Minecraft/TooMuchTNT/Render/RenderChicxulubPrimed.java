package ru.V5Minecraft.TooMuchTNT.Render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Primed.EntityChicxulubPrimed;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterBlocks;

import javax.annotation.Nullable;

@SideOnly(Side.CLIENT)
public class RenderChicxulubPrimed extends Render<EntityChicxulubPrimed> {
    public RenderChicxulubPrimed(RenderManager renderManager) {
        super(renderManager);
        super.shadowSize = 0.5F;
    }

    public void doRender(EntityChicxulubPrimed entity, double x, double y, double z, float p_76986_8_, float partialTicks) {
        BlockRendererDispatcher blockrendererdispatcher = Minecraft.getMinecraft().getBlockRendererDispatcher();
        GlStateManager.pushMatrix();
        GlStateManager.translate((float) x, (float) y + 0.5F, (float) z);
        float f2;
        if ((float) entity.fuse >= 0.0F) {
            f2 = 1.0F - ((float) entity.fuse - partialTicks + 1.0F) / 10.0F;
            f2 = MathHelper.clamp(f2, 0.0F, 1.0F);
            f2 *= f2;
            f2 *= f2;
            float f3 = 8.0F;
            GlStateManager.scale(f3, f3, f3);
        }

        f2 = (1.0F - ((float) entity.fuse - partialTicks + 1.0F) / 100.0F) * 0.8F;
        this.bindEntityTexture(entity);
        GlStateManager.translate(-0.5F, -0.5F, 0.5F);
        blockrendererdispatcher.renderBlockBrightness(RegisterBlocks.MeteoriteBlock.getDefaultState(), entity.getBrightness());
        GlStateManager.translate(0.0F, 0.0F, 1.0F);
        if (entity.fuse == 0) {
            blockrendererdispatcher.renderBlockBrightness(RegisterBlocks.MeteoriteBlock.getDefaultState(), 1.0F);
        }

        GlStateManager.popMatrix();
        super.doRender(entity, x, y, z, p_76986_8_, partialTicks);
    }

    @Nullable
    @Override
    protected ResourceLocation getEntityTexture(EntityChicxulubPrimed entityChicxulubPrimed) {
        return TextureMap.LOCATION_BLOCKS_TEXTURE;
    }
}
