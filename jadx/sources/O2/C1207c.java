package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Objects;
import p102h2.AbstractC2458b;

/* JADX INFO: renamed from: O2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1207c implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G1.G f11931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.H f11932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p102h2.O f11937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C0739v f11942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11943m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f11944n;

    public C1207c(String str) {
        this(null, 0, str);
    }

    private boolean a(G1.H h10, byte[] bArr, int i10) {
        int iMin = Math.min(h10.a(), i10 - this.f11939i);
        h10.q(bArr, this.f11939i, iMin);
        int i11 = this.f11939i + iMin;
        this.f11939i = i11;
        return i11 == i10;
    }

    private void g() {
        this.f11931a.p(0);
        AbstractC2458b.C0479b c0479bF = AbstractC2458b.f(this.f11931a);
        C0739v c0739v = this.f11942l;
        if (c0739v == null || c0479bF.f36927d != c0739v.f3332G || c0479bF.f36926c != c0739v.f3333H || !Objects.equals(c0479bF.f36924a, c0739v.f3357o)) {
            C0739v.b bVarT0 = new C0739v.b().j0(this.f11936f).W(this.f11935e).y0(c0479bF.f36924a).T(c0479bF.f36927d).z0(c0479bF.f36926c).n0(this.f11933c).w0(this.f11934d).t0(c0479bF.f36930g);
            if ("audio/ac3".equals(c0479bF.f36924a)) {
                bVarT0.S(c0479bF.f36930g);
            }
            C0739v c0739vP = bVarT0.P();
            this.f11942l = c0739vP;
            this.f11937g.e(c0739vP);
        }
        this.f11943m = c0479bF.f36928e;
        this.f11941k = (((long) c0479bF.f36929f) * 1000000) / ((long) this.f11942l.f3333H);
    }

    private boolean h(G1.H h10) {
        while (true) {
            if (h10.a() <= 0) {
                return false;
            }
            if (this.f11940j) {
                int iM = h10.M();
                if (iM == 119) {
                    this.f11940j = false;
                    return true;
                }
                this.f11940j = iM == 11;
            } else {
                this.f11940j = h10.M() == 11;
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        AbstractC0879a.i(this.f11937g);
        while (h10.a() > 0) {
            int i10 = this.f11938h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(h10.a(), this.f11943m - this.f11939i);
                        this.f11937g.c(h10, iMin);
                        int i11 = this.f11939i + iMin;
                        this.f11939i = i11;
                        if (i11 == this.f11943m) {
                            AbstractC0879a.g(this.f11944n != -9223372036854775807L);
                            this.f11937g.a(this.f11944n, 1, this.f11943m, 0, null);
                            this.f11944n += this.f11941k;
                            this.f11938h = 0;
                        }
                    }
                } else if (a(h10, this.f11932b.f(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) {
                    g();
                    this.f11932b.b0(0);
                    this.f11937g.c(this.f11932b, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    this.f11938h = 2;
                }
            } else if (h(h10)) {
                this.f11938h = 1;
                this.f11932b.f()[0] = 11;
                this.f11932b.f()[1] = 119;
                this.f11939i = 2;
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f11938h = 0;
        this.f11939i = 0;
        this.f11940j = false;
        this.f11944n = -9223372036854775807L;
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f11936f = dVar.b();
        this.f11937g = rVar.f(dVar.c(), 1);
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f11944n = j10;
    }

    public C1207c(String str, int i10, String str2) {
        G1.G g10 = new G1.G(new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT]);
        this.f11931a = g10;
        this.f11932b = new G1.H(g10.f6104a);
        this.f11938h = 0;
        this.f11944n = -9223372036854775807L;
        this.f11933c = str;
        this.f11934d = i10;
        this.f11935e = str2;
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
    }
}
