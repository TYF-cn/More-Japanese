package com.tyf.morejapanese;

import net.minecraft.locale.Language;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LanguageSupport {

    private LanguageSupport() {
    }

    public static Map<String, String> loadStorage(ResourceManager resourceManager,
                                                  String langId,
                                                  String[] fileCodes) {
        Map<String, String> storage = new HashMap<>();
        int start = storage.size();

        try {
            List<Resource> enUs = resourceManager.getResourceStack(
                    Identifier.fromNamespaceAndPath("minecraft", "lang/en_us.json"));
            if (!enUs.isEmpty()) {
                try (InputStream in = enUs.get(0).open()) {
                    Language.loadFromJson(in, storage::put);
                }
                MoreJapaneseClient.LOGGER.info("[more Japanese] 英文兜底词条：{} 条", storage.size());
            }
        } catch (Exception e) {
            MoreJapaneseClient.LOGGER.warn("[more Japanese] 英文兜底读取失败：{}", e.toString());
        }

        boolean loaded = false;
        for (String file : fileCodes) {
            String path = "/assets/" + langId + "/lang/" + file + ".json";
            try (InputStream in = MoreJapaneseClient.class.getResourceAsStream(path)) {
                if (in != null) {
                    Language.loadFromJson(in, storage::put);
                    MoreJapaneseClient.LOGGER.info("[more Japanese] jar 读取成功：{}（新增 {} 条）",
                            path, storage.size() - start);
                    loaded = true;
                    break;
                }
            } catch (Exception e) {
                MoreJapaneseClient.LOGGER.warn("[more Japanese] jar 读取异常 {}：{}", path, e.toString());
            }
        }
        if (!loaded) {

            for (String file : fileCodes) {
                try {
                    List<Resource> res = resourceManager.getResourceStack(
                            Identifier.fromNamespaceAndPath(langId, "lang/" + file + ".json"));
                    if (!res.isEmpty()) {
                        try (InputStream in = res.get(0).open()) {
                            Language.loadFromJson(in, storage::put);
                            MoreJapaneseClient.LOGGER.info("[more Japanese] 资源管理器读取成功：{}.json（新增 {} 条）",
                                    file, storage.size() - start);
                            loaded = true;
                            break;
                        }
                    }
                } catch (Exception e) {
                    MoreJapaneseClient.LOGGER.warn("[more Japanese] 资源管理器读取异常 {}.json：{}",
                            file, e.toString());
                }
            }
        }
        if (!loaded) {
            MoreJapaneseClient.LOGGER.warn("[more Japanese] 所有词条路径均未找到，仅有英文兜底");
        }
        return storage;
    }
}
