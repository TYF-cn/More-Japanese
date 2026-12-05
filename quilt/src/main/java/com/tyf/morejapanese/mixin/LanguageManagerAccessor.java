package com.tyf.morejapanese.mixin;

import net.minecraft.client.resources.language.LanguageInfo;
import net.minecraft.client.resources.language.LanguageManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(LanguageManager.class)
public interface LanguageManagerAccessor {

    @Accessor("languages")
    Map<String, LanguageInfo> pseudoChinese$getLanguages();

    @Accessor("languages")
    void pseudoChinese$setLanguages(Map<String, LanguageInfo> languages);
}
