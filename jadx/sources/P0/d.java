package P0;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f12569q = 1000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f12570r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static long f12571s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static long f12572t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f12575c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    P0.b[] f12578f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final c f12585m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f12588p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12573a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f12574b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12576d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12577e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12579g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12580h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean[] f12581i = new boolean[32];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f12582j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f12583k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12584l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i[] f12586n = new i[f12569q];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12587o = 0;

    interface a {
        void a(i iVar);

        i b(d dVar, boolean[] zArr);

        void c(a aVar);

        void clear();

        i getKey();
    }

    class b extends P0.b {
        public b(c cVar) {
            this.f12563e = new j(this, cVar);
        }
    }

    public d() {
        this.f12578f = null;
        this.f12578f = new P0.b[32];
        C();
        c cVar = new c();
        this.f12585m = cVar;
        this.f12575c = new h(cVar);
        if (f12570r) {
            this.f12588p = new b(cVar);
        } else {
            this.f12588p = new P0.b(cVar);
        }
    }

    private final int B(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f12582j; i10++) {
            this.f12581i[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 < this.f12582j * 2) {
                if (aVar.getKey() != null) {
                    this.f12581i[aVar.getKey().f12605c] = true;
                }
                i iVarB = aVar.b(this, this.f12581i);
                if (iVarB != null) {
                    boolean[] zArr = this.f12581i;
                    int i12 = iVarB.f12605c;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (iVarB != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f12583k; i14++) {
                        P0.b bVar = this.f12578f[i14];
                        if (bVar.f12559a.f12612j != i.a.UNRESTRICTED && !bVar.f12564f && bVar.t(iVarB)) {
                            float fG = bVar.f12563e.g(iVarB);
                            if (fG < 0.0f) {
                                float f11 = (-bVar.f12560b) / fG;
                                if (f11 < f10) {
                                    i13 = i14;
                                    f10 = f11;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        P0.b bVar2 = this.f12578f[i13];
                        bVar2.f12559a.f12606d = -1;
                        bVar2.y(iVarB);
                        i iVar = bVar2.f12559a;
                        iVar.f12606d = i13;
                        iVar.g(bVar2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    private void C() {
        int i10 = 0;
        if (f12570r) {
            while (true) {
                P0.b[] bVarArr = this.f12578f;
                if (i10 >= bVarArr.length) {
                    return;
                }
                P0.b bVar = bVarArr[i10];
                if (bVar != null) {
                    this.f12585m.f12565a.a(bVar);
                }
                this.f12578f[i10] = null;
                i10++;
            }
        } else {
            while (true) {
                P0.b[] bVarArr2 = this.f12578f;
                if (i10 >= bVarArr2.length) {
                    return;
                }
                P0.b bVar2 = bVarArr2[i10];
                if (bVar2 != null) {
                    this.f12585m.f12566b.a(bVar2);
                }
                this.f12578f[i10] = null;
                i10++;
            }
        }
    }

    private i a(i.a aVar, String str) {
        i iVar = (i) this.f12585m.f12567c.b();
        if (iVar == null) {
            iVar = new i(aVar, str);
            iVar.f(aVar, str);
        } else {
            iVar.d();
            iVar.f(aVar, str);
        }
        int i10 = this.f12587o;
        int i11 = f12569q;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f12569q = i12;
            this.f12586n = (i[]) Arrays.copyOf(this.f12586n, i12);
        }
        i[] iVarArr = this.f12586n;
        int i13 = this.f12587o;
        this.f12587o = i13 + 1;
        iVarArr[i13] = iVar;
        return iVar;
    }

    private final void l(P0.b bVar) {
        if (f12570r) {
            P0.b bVar2 = this.f12578f[this.f12583k];
            if (bVar2 != null) {
                this.f12585m.f12565a.a(bVar2);
            }
        } else {
            P0.b bVar3 = this.f12578f[this.f12583k];
            if (bVar3 != null) {
                this.f12585m.f12566b.a(bVar3);
            }
        }
        P0.b[] bVarArr = this.f12578f;
        int i10 = this.f12583k;
        bVarArr[i10] = bVar;
        i iVar = bVar.f12559a;
        iVar.f12606d = i10;
        this.f12583k = i10 + 1;
        iVar.g(bVar);
    }

    private void n() {
        for (int i10 = 0; i10 < this.f12583k; i10++) {
            P0.b bVar = this.f12578f[i10];
            bVar.f12559a.f12608f = bVar.f12560b;
        }
    }

    public static P0.b s(d dVar, i iVar, i iVar2, float f10) {
        return dVar.r().j(iVar, iVar2, f10);
    }

    private int u(a aVar) {
        for (int i10 = 0; i10 < this.f12583k; i10++) {
            P0.b bVar = this.f12578f[i10];
            if (bVar.f12559a.f12612j != i.a.UNRESTRICTED && bVar.f12560b < 0.0f) {
                boolean z10 = false;
                int i11 = 0;
                while (!z10) {
                    i11++;
                    float f10 = Float.MAX_VALUE;
                    int i12 = -1;
                    int i13 = -1;
                    int i14 = 0;
                    int i15 = 0;
                    while (true) {
                        if (i14 >= this.f12583k) {
                            break;
                        }
                        P0.b bVar2 = this.f12578f[i14];
                        if (bVar2.f12559a.f12612j != i.a.UNRESTRICTED && !bVar2.f12564f && bVar2.f12560b < 0.0f) {
                            for (int i16 = 1; i16 < this.f12582j; i16++) {
                                i iVar = this.f12585m.f12568d[i16];
                                float fG = bVar2.f12563e.g(iVar);
                                if (fG > 0.0f) {
                                    for (int i17 = 0; i17 < 9; i17++) {
                                        float f11 = iVar.f12610h[i17] / fG;
                                        if ((f11 < f10 && i17 == i15) || i17 > i15) {
                                            f10 = f11;
                                            i12 = i14;
                                            i13 = i16;
                                            i15 = i17;
                                        }
                                    }
                                }
                            }
                        }
                        i14++;
                    }
                    if (i12 != -1) {
                        P0.b bVar3 = this.f12578f[i12];
                        bVar3.f12559a.f12606d = -1;
                        bVar3.y(this.f12585m.f12568d[i13]);
                        i iVar2 = bVar3.f12559a;
                        iVar2.f12606d = i12;
                        iVar2.g(bVar3);
                    } else {
                        z10 = true;
                    }
                    if (i11 > this.f12582j / 2) {
                        z10 = true;
                    }
                }
                return i11;
            }
        }
        return 0;
    }

    public static e w() {
        return null;
    }

    private void y() {
        int i10 = this.f12576d * 2;
        this.f12576d = i10;
        this.f12578f = (P0.b[]) Arrays.copyOf(this.f12578f, i10);
        c cVar = this.f12585m;
        cVar.f12568d = (i[]) Arrays.copyOf(cVar.f12568d, this.f12576d);
        int i11 = this.f12576d;
        this.f12581i = new boolean[i11];
        this.f12577e = i11;
        this.f12584l = i11;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f12585m;
            i[] iVarArr = cVar.f12568d;
            if (i10 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i10];
            if (iVar != null) {
                iVar.d();
            }
            i10++;
        }
        cVar.f12567c.c(this.f12586n, this.f12587o);
        this.f12587o = 0;
        Arrays.fill(this.f12585m.f12568d, (Object) null);
        HashMap map = this.f12574b;
        if (map != null) {
            map.clear();
        }
        this.f12573a = 0;
        this.f12575c.clear();
        this.f12582j = 1;
        for (int i11 = 0; i11 < this.f12583k; i11++) {
            this.f12578f[i11].f12561c = false;
        }
        C();
        this.f12583k = 0;
        if (f12570r) {
            this.f12588p = new b(this.f12585m);
        } else {
            this.f12588p = new P0.b(this.f12585m);
        }
    }

    public void b(Q0.e eVar, Q0.e eVar2, float f10, int i10) {
        Q0.d.b bVar = Q0.d.b.LEFT;
        i iVarQ = q(eVar.m(bVar));
        Q0.d.b bVar2 = Q0.d.b.TOP;
        i iVarQ2 = q(eVar.m(bVar2));
        Q0.d.b bVar3 = Q0.d.b.RIGHT;
        i iVarQ3 = q(eVar.m(bVar3));
        Q0.d.b bVar4 = Q0.d.b.BOTTOM;
        i iVarQ4 = q(eVar.m(bVar4));
        i iVarQ5 = q(eVar2.m(bVar));
        i iVarQ6 = q(eVar2.m(bVar2));
        i iVarQ7 = q(eVar2.m(bVar3));
        i iVarQ8 = q(eVar2.m(bVar4));
        P0.b bVarR = r();
        double d10 = f10;
        double d11 = i10;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d10) * d11));
        d(bVarR);
        P0.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d10) * d11));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11, int i12) {
        P0.b bVarR = r();
        bVarR.h(iVar, iVar2, i10, f10, iVar3, iVar4, i11);
        if (i12 != 8) {
            bVarR.d(this, i12);
        }
        d(bVarR);
    }

    public void d(P0.b bVar) {
        i iVarW;
        if (bVar == null) {
            return;
        }
        boolean z10 = true;
        if (this.f12583k + 1 >= this.f12584l || this.f12582j + 1 >= this.f12577e) {
            y();
        }
        boolean z11 = false;
        if (!bVar.f12564f) {
            bVar.D(this);
            if (bVar.u()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f12559a = iVarP;
                l(bVar);
                this.f12588p.c(bVar);
                B(this.f12588p, true);
                if (iVarP.f12606d == -1) {
                    if (bVar.f12559a == iVarP && (iVarW = bVar.w(iVarP)) != null) {
                        bVar.y(iVarW);
                    }
                    if (!bVar.f12564f) {
                        bVar.f12559a.g(bVar);
                    }
                    this.f12583k--;
                }
            } else {
                z10 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        l(bVar);
    }

    public P0.b e(i iVar, i iVar2, int i10, int i11) {
        if (i11 == 8 && iVar2.f12609g && iVar.f12606d == -1) {
            iVar.e(this, iVar2.f12608f + i10);
            return null;
        }
        P0.b bVarR = r();
        bVarR.n(iVar, iVar2, i10);
        if (i11 != 8) {
            bVarR.d(this, i11);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i10) {
        int i11 = iVar.f12606d;
        if (i11 == -1) {
            iVar.e(this, i10);
            return;
        }
        if (i11 == -1) {
            P0.b bVarR = r();
            bVarR.i(iVar, i10);
            d(bVarR);
            return;
        }
        P0.b bVar = this.f12578f[i11];
        if (bVar.f12564f) {
            bVar.f12560b = i10;
            return;
        }
        if (bVar.f12563e.h() == 0) {
            bVar.f12564f = true;
            bVar.f12560b = i10;
        } else {
            P0.b bVarR2 = r();
            bVarR2.m(iVar, i10);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i10, boolean z10) {
        P0.b bVarR = r();
        i iVarT = t();
        iVarT.f12607e = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i10, int i11) {
        P0.b bVarR = r();
        i iVarT = t();
        iVarT.f12607e = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f12563e.g(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i10, boolean z10) {
        P0.b bVarR = r();
        i iVarT = t();
        iVarT.f12607e = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i10, int i11) {
        P0.b bVarR = r();
        i iVarT = t();
        iVarT.f12607e = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f12563e.g(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f10, int i10) {
        P0.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f10);
        if (i10 != 8) {
            bVarR.d(this, i10);
        }
        d(bVarR);
    }

    void m(P0.b bVar, int i10, int i11) {
        bVar.e(o(i11, null), i10);
    }

    public i o(int i10, String str) {
        if (this.f12582j + 1 >= this.f12577e) {
            y();
        }
        i iVarA = a(i.a.ERROR, str);
        int i11 = this.f12573a + 1;
        this.f12573a = i11;
        this.f12582j++;
        iVarA.f12605c = i11;
        iVarA.f12607e = i10;
        this.f12585m.f12568d[i11] = iVarA;
        this.f12575c.a(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f12582j + 1 >= this.f12577e) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f12573a + 1;
        this.f12573a = i10;
        this.f12582j++;
        iVarA.f12605c = i10;
        this.f12585m.f12568d[i10] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarF = null;
        if (obj == null) {
            return null;
        }
        if (this.f12582j + 1 >= this.f12577e) {
            y();
        }
        if (obj instanceof Q0.d) {
            Q0.d dVar = (Q0.d) obj;
            iVarF = dVar.f();
            if (iVarF == null) {
                dVar.m(this.f12585m);
                iVarF = dVar.f();
            }
            int i10 = iVarF.f12605c;
            if (i10 != -1 && i10 <= this.f12573a && this.f12585m.f12568d[i10] != null) {
                return iVarF;
            }
            if (i10 != -1) {
                iVarF.d();
            }
            int i11 = this.f12573a + 1;
            this.f12573a = i11;
            this.f12582j++;
            iVarF.f12605c = i11;
            iVarF.f12612j = i.a.UNRESTRICTED;
            this.f12585m.f12568d[i11] = iVarF;
        }
        return iVarF;
    }

    public P0.b r() {
        P0.b bVar;
        if (f12570r) {
            bVar = (P0.b) this.f12585m.f12565a.b();
            if (bVar == null) {
                bVar = new b(this.f12585m);
                f12572t++;
            } else {
                bVar.z();
            }
        } else {
            bVar = (P0.b) this.f12585m.f12566b.b();
            if (bVar == null) {
                bVar = new P0.b(this.f12585m);
                f12571s++;
            } else {
                bVar.z();
            }
        }
        i.b();
        return bVar;
    }

    public i t() {
        if (this.f12582j + 1 >= this.f12577e) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f12573a + 1;
        this.f12573a = i10;
        this.f12582j++;
        iVarA.f12605c = i10;
        this.f12585m.f12568d[i10] = iVarA;
        return iVarA;
    }

    public c v() {
        return this.f12585m;
    }

    public int x(Object obj) {
        i iVarF = ((Q0.d) obj).f();
        if (iVarF != null) {
            return (int) (iVarF.f12608f + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (!this.f12579g && !this.f12580h) {
            A(this.f12575c);
            return;
        }
        for (int i10 = 0; i10 < this.f12583k; i10++) {
            if (!this.f12578f[i10].f12564f) {
                A(this.f12575c);
                return;
            }
        }
        n();
    }
}
