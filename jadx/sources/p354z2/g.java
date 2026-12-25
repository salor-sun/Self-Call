package p354z2;

import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f45998d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f45999a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f46000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f46001c;

    public static long a(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f45998d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    public static int c(int i10) {
        int i11 = 0;
        while (true) {
            long[] jArr = f45998d;
            if (i11 >= jArr.length) {
                return -1;
            }
            if ((jArr[i11] & ((long) i10)) != 0) {
                return i11 + 1;
            }
            i11++;
        }
    }

    public int b() {
        return this.f46001c;
    }

    public long d(InterfaceC2473q interfaceC2473q, boolean z10, boolean z11, int i10) {
        if (this.f46000b == 0) {
            if (!interfaceC2473q.e(this.f45999a, 0, 1, z10)) {
                return -1L;
            }
            int iC = c(this.f45999a[0] & 255);
            this.f46001c = iC;
            if (iC == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f46000b = 1;
        }
        int i11 = this.f46001c;
        if (i11 > i10) {
            this.f46000b = 0;
            return -2L;
        }
        if (i11 != 1) {
            interfaceC2473q.readFully(this.f45999a, 1, i11 - 1);
        }
        this.f46000b = 0;
        return a(this.f45999a, this.f46001c, z11);
    }

    public void e() {
        this.f46000b = 0;
        this.f46001c = 0;
    }
}
