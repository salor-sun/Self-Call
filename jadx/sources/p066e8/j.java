package p066e8;

import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static int a(long j10) {
        l.g((j10 >> 32) == 0, "out of range: %s", j10);
        return (int) j10;
    }
}
