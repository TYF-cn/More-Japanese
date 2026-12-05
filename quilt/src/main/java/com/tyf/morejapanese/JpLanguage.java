package com.tyf.morejapanese;

import net.minecraft.client.resources.language.FormattedBidiReorder;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;

import java.util.Map;

public final class JpLanguage extends Language {

    private final Map<String, String> storage;

    public JpLanguage(Map<String, String> storage) {
        this.storage = storage;
    }

    @Override
    public String getOrDefault(String key, String fallback) {
        return storage.getOrDefault(key, fallback);
    }

    @Override
    public boolean has(String key) {
        return storage.containsKey(key);
    }

    @Override
    public boolean isDefaultRightToLeft() {
        return false;
    }

    @Override
    public FormattedCharSequence getVisualOrder(FormattedText text) {

        return FormattedBidiReorder.reorder(text, false);
    }
}
