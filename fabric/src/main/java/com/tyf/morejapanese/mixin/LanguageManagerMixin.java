package com.tyf.morejapanese.mixin;

import com.tyf.morejapanese.JpLanguage;
import com.tyf.morejapanese.LanguageSupport;
import com.tyf.morejapanese.MoreJapaneseClient;
import net.minecraft.client.resources.language.LanguageInfo;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.locale.Language;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.Map;

@Mixin(LanguageManager.class)
public abstract class LanguageManagerMixin {

    private static void ensureRegistered(LanguageManager self) {
        LanguageManagerAccessor accessor = (LanguageManagerAccessor) self;
        Map<String, LanguageInfo> languages = accessor.pseudoChinese$getLanguages();
        Map<String, LanguageInfo> mutable = null;

        if (!languages.containsKey(MoreJapaneseClient.NCH_CODE)) {
            if (mutable == null) {
                mutable = new HashMap<>(languages);
            }
            mutable.put(MoreJapaneseClient.NCH_CODE, new LanguageInfo(
                    MoreJapaneseClient.LANGUAGE_REGION,
                    MoreJapaneseClient.NCH_NAME,
                    false));
        }
        if (!languages.containsKey(MoreJapaneseClient.KNE_CODE)) {
            if (mutable == null) {
                mutable = new HashMap<>(languages);
            }
            mutable.put(MoreJapaneseClient.KNE_CODE, new LanguageInfo(
                    MoreJapaneseClient.LANGUAGE_REGION,
                    MoreJapaneseClient.KNE_NAME,
                    false));
        }
        if (!languages.containsKey(MoreJapaneseClient.KJN_CODE)) {
            if (mutable == null) {
                mutable = new HashMap<>(languages);
            }
            mutable.put(MoreJapaneseClient.KJN_CODE, new LanguageInfo(
                    MoreJapaneseClient.LANGUAGE_REGION,
                    MoreJapaneseClient.KJN_NAME,
                    false));
        }
        if (!languages.containsKey(MoreJapaneseClient.ROMAJI_CODE)) {
            if (mutable == null) {
                mutable = new HashMap<>(languages);
            }
            mutable.put(MoreJapaneseClient.ROMAJI_CODE, new LanguageInfo(
                    MoreJapaneseClient.LANGUAGE_REGION,
                    MoreJapaneseClient.ROMAJI_NAME,
                    false));
        }
        if (mutable != null) {
            accessor.pseudoChinese$setLanguages(mutable);
            MoreJapaneseClient.LOGGER.info("[more Japanese] 已补充注册语言：{} / {} / {} / {}",
                    MoreJapaneseClient.NCH_NAME, MoreJapaneseClient.KNE_NAME, MoreJapaneseClient.KJN_NAME,
                    MoreJapaneseClient.ROMAJI_NAME);
        }
    }

    @Inject(method = "onResourceManagerReload", at = @At("TAIL"))
    private void moreJapanese$ensureRegistered(ResourceManager resourceManager, CallbackInfo ci) {
        try {
            LanguageManager self = (LanguageManager) (Object) this;

            ensureRegistered(self);

            String selected = self.getSelected();
            String[] fileCodes;
            String code;
            if (MoreJapaneseClient.NCH_CODE.equals(selected)) {
                code = MoreJapaneseClient.NCH_CODE;
                fileCodes = new String[]{MoreJapaneseClient.NCH_FILE, "nch"};
            } else if (MoreJapaneseClient.KNE_CODE.equals(selected)) {
                code = MoreJapaneseClient.KNE_CODE;
                fileCodes = new String[]{MoreJapaneseClient.KNE_FILE};
            } else if (MoreJapaneseClient.KJN_CODE.equals(selected)) {
                code = MoreJapaneseClient.KJN_CODE;
                fileCodes = new String[]{MoreJapaneseClient.KJN_FILE};
            } else if (MoreJapaneseClient.ROMAJI_CODE.equals(selected)) {
                code = MoreJapaneseClient.ROMAJI_CODE;
                fileCodes = new String[]{MoreJapaneseClient.ROMAJI_FILE};
            } else {
                return;
            }

            Map<String, String> storage = LanguageSupport.loadStorage(
                    resourceManager, MoreJapaneseClient.MOD_ID, fileCodes);
            Language language = new JpLanguage(storage);
            I18nAccessor.pseudoChinese$setLanguage(language);
            Language.inject(language);
            MoreJapaneseClient.LOGGER.info("[more Japanese] 翻译已生效（语言 {}，共 {} 条词条）。",
                    code, storage.size());
        } catch (Exception e) {

            MoreJapaneseClient.LOGGER.error("[more Japanese] 语言注册兜底执行失败", e);
        }
    }
}
