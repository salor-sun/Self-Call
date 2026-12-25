package com.facebook.yoga;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public enum j {
    LEFT(0),
    TOP(1),
    RIGHT(2),
    BOTTOM(3),
    START(4),
    END(5),
    HORIZONTAL(6),
    VERTICAL(7),
    ALL(8);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f31144q;

    j(int i10) {
        this.f31144q = i10;
    }

    public static j f(int i10) {
        switch (i10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return LEFT;
            case 1:
                return TOP;
            case 2:
                return RIGHT;
            case 3:
                return BOTTOM;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return START;
            case 5:
                return END;
            case 6:
                return HORIZONTAL;
            case 7:
                return VERTICAL;
            case 8:
                return ALL;
            default:
                throw new IllegalArgumentException("Unknown enum value: " + i10);
        }
    }

    public int g() {
        return this.f31144q;
    }
}
