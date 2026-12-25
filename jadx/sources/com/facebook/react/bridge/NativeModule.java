package com.facebook.react.bridge;

import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public interface NativeModule {
    @Deprecated
    default boolean canOverrideExistingModule() {
        return false;
    }

    String getName();

    void initialize();

    void invalidate();

    @Deprecated(forRemoval = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, since = "Use invalidate method instead")
    default void onCatalystInstanceDestroy() {
    }
}
