package O2;

import G1.AbstractC0879a;
import G1.AbstractC0899v;

/* JADX INFO: loaded from: classes.dex */
public final class y implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1217m f12237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.G f12238b = new G1.G(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12239c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private G1.M f12241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f12248l;

    public y(InterfaceC1217m interfaceC1217m) {
        this.f12237a = interfaceC1217m;
    }

    private boolean e(G1.H h10, byte[] bArr, int i10) {
        int iMin = Math.min(h10.a(), i10 - this.f12240d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            h10.c0(iMin);
        } else {
            h10.q(bArr, this.f12240d, iMin);
        }
        int i11 = this.f12240d + iMin;
        this.f12240d = i11;
        return i11 == i10;
    }

    private boolean f() {
        this.f12238b.p(0);
        int iH = this.f12238b.h(24);
        if (iH != 1) {
            AbstractC0899v.i("PesReader", "Unexpected start code prefix: " + iH);
            this.f12246j = -1;
            return false;
        }
        this.f12238b.r(8);
        int iH2 = this.f12238b.h(16);
        this.f12238b.r(5);
        this.f12247k = this.f12238b.g();
        this.f12238b.r(2);
        this.f12242f = this.f12238b.g();
        this.f12243g = this.f12238b.g();
        this.f12238b.r(6);
        int iH3 = this.f12238b.h(8);
        this.f12245i = iH3;
        if (iH2 == 0) {
            this.f12246j = -1;
        } else {
            int i10 = (iH2 - 3) - iH3;
            this.f12246j = i10;
            if (i10 < 0) {
                AbstractC0899v.i("PesReader", "Found negative packet payload size: " + this.f12246j);
                this.f12246j = -1;
            }
        }
        return true;
    }

    private void g() {
        this.f12238b.p(0);
        this.f12248l = -9223372036854775807L;
        if (this.f12242f) {
            this.f12238b.r(4);
            long jH = ((long) this.f12238b.h(3)) << 30;
            this.f12238b.r(1);
            long jH2 = jH | ((long) (this.f12238b.h(15) << 15));
            this.f12238b.r(1);
            long jH3 = jH2 | ((long) this.f12238b.h(15));
            this.f12238b.r(1);
            if (!this.f12244h && this.f12243g) {
                this.f12238b.r(4);
                long jH4 = ((long) this.f12238b.h(3)) << 30;
                this.f12238b.r(1);
                long jH5 = jH4 | ((long) (this.f12238b.h(15) << 15));
                this.f12238b.r(1);
                long jH6 = jH5 | ((long) this.f12238b.h(15));
                this.f12238b.r(1);
                this.f12241e.b(jH6);
                this.f12244h = true;
            }
            this.f12248l = this.f12241e.b(jH3);
        }
    }

    private void h(int i10) {
        this.f12239c = i10;
        this.f12240d = 0;
    }

    @Override // O2.L
    public void a(G1.M m10, p102h2.r rVar, L.d dVar) {
        this.f12241e = m10;
        this.f12237a.e(rVar, dVar);
    }

    @Override // O2.L
    public void b(G1.H h10, int i10) {
        AbstractC0879a.i(this.f12241e);
        if ((i10 & 1) != 0) {
            int i11 = this.f12239c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    AbstractC0899v.i("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f12246j != -1) {
                        AbstractC0899v.i("PesReader", "Unexpected start indicator: expected " + this.f12246j + " more bytes");
                    }
                    this.f12237a.d(h10.j() == 0);
                }
            }
            h(1);
        }
        while (h10.a() > 0) {
            int i12 = this.f12239c;
            if (i12 == 0) {
                h10.c0(h10.a());
            } else if (i12 != 1) {
                if (i12 == 2) {
                    if (e(h10, this.f12238b.f6104a, Math.min(10, this.f12245i)) && e(h10, null, this.f12245i)) {
                        g();
                        i10 |= this.f12247k ? 4 : 0;
                        this.f12237a.f(this.f12248l, i10);
                        h(3);
                    }
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException();
                    }
                    int iA = h10.a();
                    int i13 = this.f12246j;
                    int i14 = i13 == -1 ? 0 : iA - i13;
                    if (i14 > 0) {
                        iA -= i14;
                        h10.a0(h10.g() + iA);
                    }
                    this.f12237a.b(h10);
                    int i15 = this.f12246j;
                    if (i15 != -1) {
                        int i16 = i15 - iA;
                        this.f12246j = i16;
                        if (i16 == 0) {
                            this.f12237a.d(false);
                            h(1);
                        }
                    }
                }
            } else if (e(h10, this.f12238b.f6104a, 9)) {
                h(f() ? 2 : 0);
            }
        }
    }

    @Override // O2.L
    public void c() {
        this.f12239c = 0;
        this.f12240d = 0;
        this.f12244h = false;
        this.f12237a.c();
    }

    public boolean d(boolean z10) {
        return this.f12239c == 3 && this.f12246j == -1 && !(z10 && (this.f12237a instanceof C1218n)) && (!z10 || f());
    }
}
