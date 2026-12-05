package com.tyf.morejapanese;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MoreJapaneseClient implements ClientModInitializer {

    public static final String MOD_ID = "more_japanese";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final String NCH_CODE = "nch";

    public static final String NCH_FILE = "nch_jp";
    public static final String NCH_NAME = "偽中国語";

    public static final String KNE_CODE = "kne";

    public static final String KNE_FILE = "kne_jp";
    public static final String KNE_NAME = "カタカナエイゴ";

    public static final String KJN_CODE = "kjn";

    public static final String KJN_FILE = "kjn_jp";
    public static final String KJN_NAME = "純仮名日本語";

    public static final String ROMAJI_CODE = "romaji";

    public static final String ROMAJI_FILE = "rji_jp";
    public static final String ROMAJI_NAME = "ローマ字";

    public static final String LANGUAGE_REGION = "日本";

    @Override
    public void onInitializeClient() {
        LOGGER.info("[more Japanese] Loaded on Quilt! Pick 偽中国語 / カタカナエイゴ / 純仮名日本語 / ローマ字 in Options → Language.");
    }
}
