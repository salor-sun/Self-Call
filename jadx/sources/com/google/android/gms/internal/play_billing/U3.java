package com.google.android.gms.internal.play_billing;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
final class U3 implements InterfaceC2188f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final InterfaceC2188f2 f31584a = new U3();

    private U3() {
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2188f2
    public final boolean y(int i10) {
        switch (i10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            case 1:
            case 2:
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return true;
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            default:
                return false;
        }
    }
}
