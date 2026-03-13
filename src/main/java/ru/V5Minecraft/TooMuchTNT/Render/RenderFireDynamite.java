package ru.V5Minecraft.TooMuchTNT.Render;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterItems;

import javax.annotation.Nullable;

@SideOnly(Side.CLIENT)
public class RenderFireDynamite extends Render<Entity> {
    private final RenderItem renderItem;

    public RenderFireDynamite(RenderManager renderManagerIn, RenderItem renderItemIn) {
        super(renderManagerIn);
        this.renderItem = renderItemIn;
    }

    @Override
    public void doRender(Entity entity, double x, double y, double z, float entityYaw, float partialTicks) {
        GlStateManager.pushMatrix();
        GlStateManager.translate(x, y, z);
        GlStateManager.enableRescaleNormal();
        GlStateManager.scale(0.5F, 0.5F, 0.5F);
        GlStateManager.rotate(-renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
        this.bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
        GlStateManager.pushAttrib();
        this.renderItem.renderItem(this.func_177082_d(entity), renderItem.getItemModelMesher().getItemModel(this.func_177082_d(entity)));
        GlStateManager.popAttrib();
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        super.doRender(entity, x, y, z, entityYaw, partialTicks);
    }

    public ItemStack func_177082_d(Entity entity) {
        return new ItemStack(RegisterItems.ItemFireDynamite, 1, 0);
    }

    @Override
    @Nullable
    protected ResourceLocation getEntityTexture(Entity entity) {
        return TextureMap.LOCATION_BLOCKS_TEXTURE;
    }
}
