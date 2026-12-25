package p066e8;

import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static byte a(long j10) {
        l.g((j10 >> 8) == 0, "out of range: %s", j10);
        return (byte) j10;
    }

    public static int b(byte b10) {
        return b10 & 255;
    }
}
