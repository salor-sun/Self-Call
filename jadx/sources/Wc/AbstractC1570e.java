package Wc;

/* JADX INFO: renamed from: Wc.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1570e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C1573h.a f18337a = new C1573h.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f18338b = -1234567890;

    public static final boolean a(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        p026bb.n.g(bArr, "a");
        p026bb.n.g(bArr2, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (bArr[i13 + i10] != bArr2[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
        }
    }

    public static final int c() {
        return f18338b;
    }

    public static final C1573h.a d() {
        return f18337a;
    }

    public static final int e(C1576k c1576k, int i10) {
        p026bb.n.g(c1576k, "<this>");
        return i10 == f18338b ? c1576k.J() : i10;
    }

    public static final int f(byte[] bArr, int i10) {
        p026bb.n.g(bArr, "<this>");
        return i10 == f18338b ? bArr.length : i10;
    }

    public static final C1573h.a g(C1573h.a aVar) {
        p026bb.n.g(aVar, "unsafeCursor");
        return aVar == f18337a ? new C1573h.a() : aVar;
    }

    public static final int h(int i10) {
        return ((i10 & 255) << 24) | (((-16777216) & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    public static final long i(long j10) {
        return ((j10 & 255) << 56) | (((-72057594037927936L) & j10) >>> 56) | ((71776119061217280L & j10) >>> 40) | ((280375465082880L & j10) >>> 24) | ((1095216660480L & j10) >>> 8) | ((4278190080L & j10) << 8) | ((16711680 & j10) << 24) | ((65280 & j10) << 40);
    }

    public static final short j(short s10) {
        return (short) (((s10 & 255) << 8) | ((65280 & s10) >>> 8));
    }

    public static final String k(byte b10) {
        return p308vc.q.s(new char[]{Xc.b.f()[(b10 >> 4) & 15], Xc.b.f()[b10 & 15]});
    }

    public static final String l(int i10) {
        if (i10 == 0) {
            return "0";
        }
        int i11 = 0;
        char[] cArr = {Xc.b.f()[(i10 >> 28) & 15], Xc.b.f()[(i10 >> 24) & 15], Xc.b.f()[(i10 >> 20) & 15], Xc.b.f()[(i10 >> 16) & 15], Xc.b.f()[(i10 >> 12) & 15], Xc.b.f()[(i10 >> 8) & 15], Xc.b.f()[(i10 >> 4) & 15], Xc.b.f()[i10 & 15]};
        while (i11 < 8 && cArr[i11] == '0') {
            i11++;
        }
        return p308vc.q.t(cArr, i11, 8);
    }
}
