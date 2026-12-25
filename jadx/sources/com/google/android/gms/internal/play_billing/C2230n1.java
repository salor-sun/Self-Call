package com.google.android.gms.internal.play_billing;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2230n1 implements InterfaceC2188f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final InterfaceC2188f2 f31720a = new C2230n1();

    private C2230n1() {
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
                return true;
            default:
                return false;
        }
    }
}
