package p130j2;

import G1.AbstractC0899v;
import G1.H;
import G1.Y;

/* JADX INFO: loaded from: classes.dex */
final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f38002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f38003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f38005g;

    private d(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f37999a = i10;
        this.f38000b = i11;
        this.f38001c = i12;
        this.f38002d = i13;
        this.f38003e = i14;
        this.f38004f = i15;
        this.f38005g = i16;
    }

    public static d c(H h10) {
        int iZ = h10.z();
        h10.c0(12);
        int iZ2 = h10.z();
        int iZ3 = h10.z();
        int iZ4 = h10.z();
        h10.c0(4);
        int iZ5 = h10.z();
        int iZ6 = h10.z();
        h10.c0(4);
        return new d(iZ, iZ2, iZ3, iZ4, iZ5, iZ6, h10.z());
    }

    public long a() {
        return Y.l1(this.f38003e, ((long) this.f38001c) * 1000000, this.f38002d);
    }

    public int b() {
        int i10 = this.f37999a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        AbstractC0899v.i("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f37999a));
        return -1;
    }

    @Override // p130j2.a
    public int getType() {
        return 1752331379;
    }
}
