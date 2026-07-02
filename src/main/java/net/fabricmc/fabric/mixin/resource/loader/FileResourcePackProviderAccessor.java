package net.fabricmc.fabric.mixin.resource.loader;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.resource.FileResourcePackProvider;
import net.minecraft.resource.ResourcePackSource;

@Mixin(FileResourcePackProvider.class)
public interface FileResourcePackProviderAccessor {
	@Accessor("source")
	ResourcePackSource getSource();
}
