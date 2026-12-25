package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2206i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f31698a;

    static {
        byte[] bArr = new byte[0];
        f31698a = bArr;
        ByteBuffer.wrap(bArr);
        int i10 = J1.f31527a;
        try {
            new H1(bArr, 0, 0, false, null).c(0);
        } catch (C2226m2 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int a(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    static int b(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
