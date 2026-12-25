package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Arrays;
import java.util.Collections;
import p102h2.AbstractC2457a;
import p102h2.C2470n;

/* JADX INFO: renamed from: O2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1213i implements InterfaceC1217m {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final byte[] f11977x = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f11978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.G f11979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G1.H f11980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f11981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f11982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f11983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f11984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p102h2.O f11985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p102h2.O f11986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11991n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11992o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11993p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11995r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f11996s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11997t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f11998u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p102h2.O f11999v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f12000w;

    public C1213i(boolean z10, String str) {
        this(z10, null, 0, str);
    }

    private void a() {
        AbstractC0879a.e(this.f11985h);
        Y.l(this.f11999v);
        Y.l(this.f11986i);
    }

    private void g(G1.H h10) {
        if (h10.a() == 0) {
            return;
        }
        this.f11979b.f6104a[0] = h10.f()[h10.g()];
        this.f11979b.p(2);
        int iH = this.f11979b.h(4);
        int i10 = this.f11993p;
        if (i10 != -1 && iH != i10) {
            q();
            return;
        }
        if (!this.f11991n) {
            this.f11991n = true;
            this.f11992o = this.f11994q;
            this.f11993p = iH;
        }
        t();
    }

    private boolean h(G1.H h10, int i10) {
        h10.b0(i10 + 1);
        if (!w(h10, this.f11979b.f6104a, 1)) {
            return false;
        }
        this.f11979b.p(4);
        int iH = this.f11979b.h(1);
        int i11 = this.f11992o;
        if (i11 != -1 && iH != i11) {
            return false;
        }
        if (this.f11993p != -1) {
            if (!w(h10, this.f11979b.f6104a, 1)) {
                return true;
            }
            this.f11979b.p(2);
            if (this.f11979b.h(4) != this.f11993p) {
                return false;
            }
            h10.b0(i10 + 2);
        }
        if (!w(h10, this.f11979b.f6104a, 4)) {
            return true;
        }
        this.f11979b.p(14);
        int iH2 = this.f11979b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrF = h10.f();
        int iJ = h10.j();
        int i12 = i10 + iH2;
        if (i12 >= iJ) {
            return true;
        }
        byte b10 = bArrF[i12];
        if (b10 == -1) {
            int i13 = i12 + 1;
            if (i13 == iJ) {
                return true;
            }
            return l((byte) -1, bArrF[i13]) && ((bArrF[i13] & 8) >> 3) == iH;
        }
        if (b10 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iJ) {
            return true;
        }
        if (bArrF[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iJ || bArrF[i15] == 51;
    }

    private boolean i(G1.H h10, byte[] bArr, int i10) {
        int iMin = Math.min(h10.a(), i10 - this.f11988k);
        h10.q(bArr, this.f11988k, iMin);
        int i11 = this.f11988k + iMin;
        this.f11988k = i11;
        return i11 == i10;
    }

    private void j(G1.H h10) {
        byte[] bArrF = h10.f();
        int iG = h10.g();
        int iJ = h10.j();
        while (iG < iJ) {
            int i10 = iG + 1;
            byte b10 = bArrF[iG];
            int i11 = b10 & 255;
            if (this.f11989l == 512 && l((byte) -1, (byte) i11) && (this.f11991n || h(h10, iG - 1))) {
                this.f11994q = (b10 & 8) >> 3;
                this.f11990m = (b10 & 1) == 0;
                if (this.f11991n) {
                    t();
                } else {
                    r();
                }
                h10.b0(i10);
                return;
            }
            int i12 = this.f11989l;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f11989l = 768;
            } else if (i13 == 511) {
                this.f11989l = IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            } else if (i13 == 836) {
                this.f11989l = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            } else if (i13 == 1075) {
                u();
                h10.b0(i10);
                return;
            } else if (i12 != 256) {
                this.f11989l = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            }
            iG = i10;
        }
        h10.b0(iG);
    }

    private boolean l(byte b10, byte b11) {
        return m(((b10 & 255) << 8) | (b11 & 255));
    }

    public static boolean m(int i10) {
        return (i10 & 65526) == 65520;
    }

    private void n() {
        this.f11979b.p(0);
        if (this.f11995r) {
            this.f11979b.r(10);
        } else {
            int i10 = 2;
            int iH = this.f11979b.h(2) + 1;
            if (iH != 2) {
                AbstractC0899v.i("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
            } else {
                i10 = iH;
            }
            this.f11979b.r(5);
            byte[] bArrB = AbstractC2457a.b(i10, this.f11993p, this.f11979b.h(3));
            AbstractC2457a.b bVarF = AbstractC2457a.f(bArrB);
            C0739v c0739vP = new C0739v.b().j0(this.f11984g).W(this.f11983f).y0("audio/mp4a-latm").U(bVarF.f36917c).T(bVarF.f36916b).z0(bVarF.f36915a).k0(Collections.singletonList(bArrB)).n0(this.f11981d).w0(this.f11982e).P();
            this.f11996s = 1024000000 / ((long) c0739vP.f3333H);
            this.f11985h.e(c0739vP);
            this.f11995r = true;
        }
        this.f11979b.r(4);
        int iH2 = this.f11979b.h(13);
        int i11 = iH2 - 7;
        if (this.f11990m) {
            i11 = iH2 - 9;
        }
        v(this.f11985h, this.f11996s, 0, i11);
    }

    private void o() {
        this.f11986i.c(this.f11980c, 10);
        this.f11980c.b0(6);
        v(this.f11986i, 0L, 10, this.f11980c.L() + 10);
    }

    private void p(G1.H h10) {
        int iMin = Math.min(h10.a(), this.f11997t - this.f11988k);
        this.f11999v.c(h10, iMin);
        int i10 = this.f11988k + iMin;
        this.f11988k = i10;
        if (i10 == this.f11997t) {
            AbstractC0879a.g(this.f11998u != -9223372036854775807L);
            this.f11999v.a(this.f11998u, 1, this.f11997t, 0, null);
            this.f11998u += this.f12000w;
            s();
        }
    }

    private void q() {
        this.f11991n = false;
        s();
    }

    private void r() {
        this.f11987j = 1;
        this.f11988k = 0;
    }

    private void s() {
        this.f11987j = 0;
        this.f11988k = 0;
        this.f11989l = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
    }

    private void t() {
        this.f11987j = 3;
        this.f11988k = 0;
    }

    private void u() {
        this.f11987j = 2;
        this.f11988k = f11977x.length;
        this.f11997t = 0;
        this.f11980c.b0(0);
    }

    private void v(p102h2.O o10, long j10, int i10, int i11) {
        this.f11987j = 4;
        this.f11988k = i10;
        this.f11999v = o10;
        this.f12000w = j10;
        this.f11997t = i11;
    }

    private boolean w(G1.H h10, byte[] bArr, int i10) {
        if (h10.a() < i10) {
            return false;
        }
        h10.q(bArr, 0, i10);
        return true;
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        a();
        while (h10.a() > 0) {
            int i10 = this.f11987j;
            if (i10 == 0) {
                j(h10);
            } else if (i10 == 1) {
                g(h10);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (i(h10, this.f11979b.f6104a, this.f11990m ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    p(h10);
                }
            } else if (i(h10, this.f11980c.f(), 10)) {
                o();
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f11998u = -9223372036854775807L;
        q();
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f11984g = dVar.b();
        p102h2.O oF = rVar.f(dVar.c(), 1);
        this.f11985h = oF;
        this.f11999v = oF;
        if (!this.f11978a) {
            this.f11986i = new C2470n();
            return;
        }
        dVar.a();
        p102h2.O oF2 = rVar.f(dVar.c(), 5);
        this.f11986i = oF2;
        oF2.e(new C0739v.b().j0(dVar.b()).W(this.f11983f).y0("application/id3").P());
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f11998u = j10;
    }

    public long k() {
        return this.f11996s;
    }

    public C1213i(boolean z10, String str, int i10, String str2) {
        this.f11979b = new G1.G(new byte[7]);
        this.f11980c = new G1.H(Arrays.copyOf(f11977x, 10));
        this.f11992o = -1;
        this.f11993p = -1;
        this.f11996s = -9223372036854775807L;
        this.f11998u = -9223372036854775807L;
        this.f11978a = z10;
        this.f11981d = str;
        this.f11982e = i10;
        this.f11983f = str2;
        s();
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
    }
}
