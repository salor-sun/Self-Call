package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p102h2.AbstractC2471o;

/* JADX INFO: renamed from: O2.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1215k implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G1.H f12003a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f12007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p102h2.O f12009g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12011i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f12013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C0739v f12014l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12015m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f12016n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12010h = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f12019q = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f12004b = new AtomicInteger();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12017o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12018p = -1;

    public C1215k(String str, int i10, int i11, String str2) {
        this.f12003a = new G1.H(new byte[i11]);
        this.f12005c = str;
        this.f12006d = i10;
        this.f12007e = str2;
    }

    private boolean a(G1.H h10, byte[] bArr, int i10) {
        int iMin = Math.min(h10.a(), i10 - this.f12011i);
        h10.q(bArr, this.f12011i, iMin);
        int i11 = this.f12011i + iMin;
        this.f12011i = i11;
        return i11 == i10;
    }

    private void g() {
        byte[] bArrF = this.f12003a.f();
        if (this.f12014l == null) {
            C0739v c0739vH = AbstractC2471o.h(bArrF, this.f12008f, this.f12005c, this.f12006d, this.f12007e, null);
            this.f12014l = c0739vH;
            this.f12009g.e(c0739vH);
        }
        this.f12015m = AbstractC2471o.b(bArrF);
        this.f12013k = p066e8.f.e(Y.k1(AbstractC2471o.g(bArrF), this.f12014l.f3333H));
    }

    private void h() throws D1.J {
        AbstractC2471o.b bVarI = AbstractC2471o.i(this.f12003a.f());
        k(bVarI);
        this.f12015m = bVarI.f37036d;
        long j10 = bVarI.f37037e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f12013k = j10;
    }

    private void i() throws D1.J {
        AbstractC2471o.b bVarK = AbstractC2471o.k(this.f12003a.f(), this.f12004b);
        if (this.f12016n == 3) {
            k(bVarK);
        }
        this.f12015m = bVarK.f37036d;
        long j10 = bVarK.f37037e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f12013k = j10;
    }

    private boolean j(G1.H h10) {
        while (h10.a() > 0) {
            int i10 = this.f12012j << 8;
            this.f12012j = i10;
            int iM = i10 | h10.M();
            this.f12012j = iM;
            int iC = AbstractC2471o.c(iM);
            this.f12016n = iC;
            if (iC != 0) {
                byte[] bArrF = this.f12003a.f();
                int i11 = this.f12012j;
                bArrF[0] = (byte) ((i11 >> 24) & 255);
                bArrF[1] = (byte) ((i11 >> 16) & 255);
                bArrF[2] = (byte) ((i11 >> 8) & 255);
                bArrF[3] = (byte) (i11 & 255);
                this.f12011i = 4;
                this.f12012j = 0;
                return true;
            }
        }
        return false;
    }

    private void k(AbstractC2471o.b bVar) {
        int i10;
        int i11 = bVar.f37034b;
        if (i11 == -2147483647 || (i10 = bVar.f37035c) == -1) {
            return;
        }
        C0739v c0739v = this.f12014l;
        if (c0739v != null && i10 == c0739v.f3332G && i11 == c0739v.f3333H && Objects.equals(bVar.f37033a, c0739v.f3357o)) {
            return;
        }
        C0739v c0739v2 = this.f12014l;
        C0739v c0739vP = (c0739v2 == null ? new C0739v.b() : c0739v2.b()).j0(this.f12008f).W(this.f12007e).y0(bVar.f37033a).T(bVar.f37035c).z0(bVar.f37034b).n0(this.f12005c).w0(this.f12006d).P();
        this.f12014l = c0739vP;
        this.f12009g.e(c0739vP);
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) throws D1.J {
        AbstractC0879a.i(this.f12009g);
        while (h10.a() > 0) {
            switch (this.f12010h) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    if (j(h10)) {
                        int i10 = this.f12016n;
                        if (i10 == 3 || i10 == 4) {
                            this.f12010h = 4;
                        } else if (i10 != 1) {
                            this.f12010h = 2;
                        } else {
                            this.f12010h = 1;
                        }
                    }
                    break;
                case 1:
                    if (a(h10, this.f12003a.f(), 18)) {
                        g();
                        this.f12003a.b0(0);
                        this.f12009g.c(this.f12003a, 18);
                        this.f12010h = 6;
                    }
                    break;
                case 2:
                    if (a(h10, this.f12003a.f(), 7)) {
                        this.f12017o = AbstractC2471o.j(this.f12003a.f());
                        this.f12010h = 3;
                    }
                    break;
                case 3:
                    if (a(h10, this.f12003a.f(), this.f12017o)) {
                        h();
                        this.f12003a.b0(0);
                        this.f12009g.c(this.f12003a, this.f12017o);
                        this.f12010h = 6;
                    }
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    if (a(h10, this.f12003a.f(), 6)) {
                        int iL = AbstractC2471o.l(this.f12003a.f());
                        this.f12018p = iL;
                        int i11 = this.f12011i;
                        if (i11 > iL) {
                            int i12 = i11 - iL;
                            this.f12011i = i11 - i12;
                            h10.b0(h10.g() - i12);
                        }
                        this.f12010h = 5;
                    }
                    break;
                case 5:
                    if (a(h10, this.f12003a.f(), this.f12018p)) {
                        i();
                        this.f12003a.b0(0);
                        this.f12009g.c(this.f12003a, this.f12018p);
                        this.f12010h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(h10.a(), this.f12015m - this.f12011i);
                    this.f12009g.c(h10, iMin);
                    int i13 = this.f12011i + iMin;
                    this.f12011i = i13;
                    if (i13 == this.f12015m) {
                        AbstractC0879a.g(this.f12019q != -9223372036854775807L);
                        this.f12009g.a(this.f12019q, this.f12016n == 4 ? 0 : 1, this.f12015m, 0, null);
                        this.f12019q += this.f12013k;
                        this.f12010h = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f12010h = 0;
        this.f12011i = 0;
        this.f12012j = 0;
        this.f12019q = -9223372036854775807L;
        this.f12004b.set(0);
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f12008f = dVar.b();
        this.f12009g = rVar.f(dVar.c(), 1);
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f12019q = j10;
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
    }
}
