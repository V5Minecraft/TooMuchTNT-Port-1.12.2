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
public class RenderAnimalDynamite extends Render<Entity> {
   private final RenderItem field_177083_e;

   public RenderAnimalDynamite(RenderManager p_i46137_1_, RenderItem p_i46137_3_) {
      super(p_i46137_1_);
      this.field_177083_e = p_i46137_3_;
   }

   public void doRender(Entity entity, double x, double y, double z, float p_76986_8_, float partialTicks) {
      GlStateManager.pushMatrix();
      GlStateManager.translate((float)x, (float)y, (float)z);
      GlStateManager.enableRescaleNormal();
      GlStateManager.scale(0.5F, 0.5F, 0.5F);
      GlStateManager.rotate(-super.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(super.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
      this.bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
      this.field_177083_e.renderItem(this.func_177082_d(entity), field_177083_e.getItemModelMesher().getItemModel(this.func_177082_d(entity)));
      GlStateManager.disableRescaleNormal();
      GlStateManager.popMatrix();
      super.doRender(entity, x, y, z, p_76986_8_, partialTicks);
   }

   public ItemStack func_177082_d(Entity p_177082_1_) {
      return new ItemStack(RegisterItems.ItemAnimalDynamite, 1, 0);
   }

   @Override
   @Nullable
   protected ResourceLocation getEntityTexture(Entity entity) {
      return TextureMap.LOCATION_BLOCKS_TEXTURE;
   }
}
