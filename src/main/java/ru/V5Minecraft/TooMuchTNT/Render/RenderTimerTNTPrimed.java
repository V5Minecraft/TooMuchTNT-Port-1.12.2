package ru.V5Minecraft.TooMuchTNT.Render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Primed.EntityTimerTNTPrimed;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterBlocks;

import javax.annotation.Nullable;

@SideOnly(Side.CLIENT)
public class RenderTimerTNTPrimed extends Render<EntityTimerTNTPrimed> {
    public RenderTimerTNTPrimed(RenderManager renderManager) {
        super(renderManager);
        super.shadowSize = 0.5F;
    }

    public void doRender(EntityTimerTNTPrimed entity, double x, double y, double z, float p_76986_8_, float partialTicks) {
        BlockRendererDispatcher blockrendererdispatcher = Minecraft.getMinecraft().getBlockRendererDispatcher();
        GlStateManager.pushMatrix();
        GlStateManager.translate((float) x, (float) y + 0.5F, (float) z);
        float f2;
        if ((float) entity.fuse - partialTicks + 1.0F < 10.0F) {
            f2 = 1.0F - ((float) entity.fuse - partialTicks + 1.0F) / 10.0F;
            f2 = MathHelper.clamp(f2, 0.0F, 1.0F);
            f2 *= f2;
            f2 *= f2;
            float f3 = 1.0F + f2 * 0.3F;
            GlStateManager.scale(f3, f3, f3);
        }

        f2 = (1.0F - ((float) entity.fuse - partialTicks + 1.0F) / 100.0F) * 0.8F;
        this.bindEntityTexture(entity);
        GlStateManager.translate(-0.5F, -0.5F, 0.5F);
        if (entity.fuse >= 350 || entity.fuse < 340 && entity.fuse >= 330 || entity.fuse < 320 && entity.fuse >= 310 || entity.fuse < 300 && entity.fuse >= 290 || entity.fuse < 280 && entity.fuse >= 270 || entity.fuse < 260 && entity.fuse >= 250 || entity.fuse < 240 && entity.fuse >= 230 || entity.fuse < 220 && entity.fuse >= 210 || entity.fuse < 200 && entity.fuse >= 190 || entity.fuse < 180 && entity.fuse >= 170 || entity.fuse < 160 && entity.fuse >= 150 || entity.fuse < 140 && entity.fuse >= 130 || entity.fuse < 120 && entity.fuse >= 110 || entity.fuse < 100 && entity.fuse >= 90 || entity.fuse < 80 && entity.fuse >= 70 || entity.fuse < 60 && entity.fuse >= 50 || entity.fuse < 40 && entity.fuse >= 30 || entity.fuse < 20 && entity.fuse >= 10) {
            blockrendererdispatcher.renderBlockBrightness(RegisterBlocks.TimerTNTBlock.getDefaultState(), entity.getBrightness());
        }

        if (entity.fuse < 350 && entity.fuse >= 340 || entity.fuse < 330 && entity.fuse >= 320 || entity.fuse < 310 && entity.fuse >= 300 || entity.fuse < 290 && entity.fuse >= 280 || entity.fuse < 270 && entity.fuse >= 260 || entity.fuse < 250 && entity.fuse >= 240 || entity.fuse < 230 && entity.fuse >= 220 || entity.fuse < 210 && entity.fuse >= 200 || entity.fuse < 190 && entity.fuse >= 180) {
            blockrendererdispatcher.renderBlockBrightness(RegisterBlocks.TNTx20Block.getDefaultState(), entity.getBrightness());
        }

        if (entity.fuse < 170 && entity.fuse >= 160 || entity.fuse < 150 && entity.fuse >= 140 || entity.fuse < 130 && entity.fuse >= 120 || entity.fuse < 110 && entity.fuse >= 100 || entity.fuse < 90 && entity.fuse >= 80 || entity.fuse < 70 && entity.fuse >= 60) {
            blockrendererdispatcher.renderBlockBrightness(RegisterBlocks.MultiplyTNTBlock.getDefaultState(), entity.getBrightness());
        }

        if (entity.fuse < 50 && entity.fuse >= 40 || entity.fuse < 30 && entity.fuse >= 20 || entity.fuse < 10 && entity.fuse >= 0) {
            blockrendererdispatcher.renderBlockBrightness(Blocks.TNT.getDefaultState(), entity.getBrightness());
        }

        GlStateManager.translate(0.0F, 0.0F, 1.0F);
        GlStateManager.popMatrix();
        super.doRender(entity, x, y, z, p_76986_8_, partialTicks);
    }

    @Nullable
    @Override
    protected ResourceLocation getEntityTexture(EntityTimerTNTPrimed entityTimerTNTPrimed) {
        return TextureMap.LOCATION_BLOCKS_TEXTURE;
    }
}
