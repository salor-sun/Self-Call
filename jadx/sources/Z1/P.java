package Z1;

import G1.AbstractC0879a;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class P extends AbstractC1598h {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final D1.A f19138M = new D1.A.c().c("MergingMediaSource").a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f19139A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f19140B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final D[] f19141C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final List f19142D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final D1.V[] f19143E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final ArrayList f19144F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final InterfaceC1600j f19145G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Map f19146H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final p023b8.D f19147I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f19148J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long[][] f19149K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private c f19150L;

    private static final class b extends AbstractC1612w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long[] f19151f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long[] f19152g;

        public b(D1.V v10, Map map) {
            super(v10);
            int iT = v10.t();
            this.f19152g = new long[v10.t()];
            D1.V.d dVar = new D1.V.d();
            for (int i10 = 0; i10 < iT; i10++) {
                this.f19152g[i10] = v10.r(i10, dVar).f3031m;
            }
            int iM = v10.m();
            this.f19151f = new long[iM];
            D1.V.b bVar = new D1.V.b();
            for (int i11 = 0; i11 < iM; i11++) {
                v10.k(i11, bVar, true);
                long jLongValue = ((Long) AbstractC0879a.e((Long) map.get(bVar.f2993b))).longValue();
                long[] jArr = this.f19151f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f2995d : jLongValue;
                jArr[i11] = jLongValue;
                long j10 = bVar.f2995d;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.f19152g;
                    int i12 = bVar.f2994c;
                    jArr2[i12] = jArr2[i12] - (j10 - jLongValue);
                }
            }
        }

        @Override // Z1.AbstractC1612w, D1.V
        public D1.V.b k(int i10, D1.V.b bVar, boolean z10) {
            super.k(i10, bVar, z10);
            bVar.f2995d = this.f19151f[i10];
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // Z1.AbstractC1612w, D1.V
        public D1.V.d s(int i10, D1.V.d dVar, long j10) {
            long jMin;
            super.s(i10, dVar, j10);
            long j11 = this.f19152g[i10];
            dVar.f3031m = j11;
            if (j11 != -9223372036854775807L) {
                long j12 = dVar.f3030l;
                if (j12 == -9223372036854775807L) {
                    jMin = dVar.f3030l;
                } else {
                    jMin = Math.min(j12, j11);
                }
            } else {
                jMin = dVar.f3030l;
            }
            dVar.f3030l = jMin;
            return dVar;
        }
    }

    public static final class c extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f19153q;

        public c(int i10) {
            this.f19153q = i10;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D.b f19154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C f19155b;

        private d(D.b bVar, C c10) {
            this.f19154a = bVar;
            this.f19155b = c10;
        }
    }

    public P(D... dArr) {
        this(false, dArr);
    }

    private void N() {
        D1.V.b bVar = new D1.V.b();
        for (int i10 = 0; i10 < this.f19148J; i10++) {
            long j10 = -this.f19143E[0].j(i10, bVar).o();
            int i11 = 1;
            while (true) {
                D1.V[] vArr = this.f19143E;
                if (i11 < vArr.length) {
                    this.f19149K[i10][i11] = j10 - (-vArr[i11].j(i10, bVar).o());
                    i11++;
                }
            }
        }
    }

    private void Q() {
        D1.V[] vArr;
        D1.V.b bVar = new D1.V.b();
        for (int i10 = 0; i10 < this.f19148J; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                vArr = this.f19143E;
                if (i11 >= vArr.length) {
                    break;
                }
                long jK = vArr[i11].j(i10, bVar).k();
                if (jK != -9223372036854775807L) {
                    long j11 = jK + this.f19149K[i10][i11];
                    if (j10 == Long.MIN_VALUE || j11 < j10) {
                        j10 = j11;
                    }
                }
                i11++;
            }
            Object objQ = vArr[0].q(i10);
            this.f19146H.put(objQ, Long.valueOf(j10));
            Iterator it = this.f19147I.get(objQ).iterator();
            while (it.hasNext()) {
                ((C1595e) it.next()).x(0L, j10);
            }
        }
    }

    @Override // Z1.AbstractC1598h, Z1.AbstractC1591a
    protected void E(I1.B b10) {
        super.E(b10);
        for (int i10 = 0; i10 < this.f19141C.length; i10++) {
            M(Integer.valueOf(i10), this.f19141C[i10]);
        }
    }

    @Override // Z1.AbstractC1598h, Z1.AbstractC1591a
    protected void G() {
        super.G();
        Arrays.fill(this.f19143E, (Object) null);
        this.f19148J = -1;
        this.f19150L = null;
        this.f19144F.clear();
        Collections.addAll(this.f19144F, this.f19141C);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Z1.AbstractC1598h
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public D.b I(Integer num, D.b bVar) {
        List list = (List) this.f19142D.get(num.intValue());
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((d) list.get(i10)).f19154a.equals(bVar)) {
                return ((d) ((List) this.f19142D.get(0)).get(i10)).f19154a;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Z1.AbstractC1598h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void L(Integer num, D d10, D1.V v10) {
        if (this.f19150L != null) {
            return;
        }
        if (this.f19148J == -1) {
            this.f19148J = v10.m();
        } else if (v10.m() != this.f19148J) {
            this.f19150L = new c(0);
            return;
        }
        if (this.f19149K.length == 0) {
            this.f19149K = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f19148J, this.f19143E.length);
        }
        this.f19144F.remove(d10);
        this.f19143E[num.intValue()] = v10;
        if (this.f19144F.isEmpty()) {
            if (this.f19139A) {
                N();
            }
            D1.V bVar = this.f19143E[0];
            if (this.f19140B) {
                Q();
                bVar = new b(bVar, this.f19146H);
            }
            F(bVar);
        }
    }

    @Override // Z1.D
    public void b(D1.A a10) {
        this.f19141C[0].b(a10);
    }

    @Override // Z1.D
    public boolean c(D1.A a10) {
        D[] dArr = this.f19141C;
        return dArr.length > 0 && dArr[0].c(a10);
    }

    @Override // Z1.D
    public D1.A f() {
        D[] dArr = this.f19141C;
        return dArr.length > 0 ? dArr[0].f() : f19138M;
    }

    @Override // Z1.D
    public void g(C c10) {
        if (this.f19140B) {
            C1595e c1595e = (C1595e) c10;
            for (Map.Entry entry : this.f19147I.a()) {
                if (((C1595e) entry.getValue()).equals(c1595e)) {
                    this.f19147I.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            c10 = c1595e.f19312q;
        }
        O o10 = (O) c10;
        for (int i10 = 0; i10 < this.f19141C.length; i10++) {
            List list = (List) this.f19142D.get(i10);
            C cP = o10.p(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (((d) list.get(i11)).f19155b.equals(cP)) {
                    list.remove(i11);
                    break;
                }
            }
            this.f19141C[i10].g(o10.p(i10));
        }
    }

    @Override // Z1.AbstractC1598h, Z1.D
    public void k() throws c {
        c cVar = this.f19150L;
        if (cVar != null) {
            throw cVar;
        }
        super.k();
    }

    @Override // Z1.D
    public C u(D.b bVar, p046d2.b bVar2, long j10) {
        int length = this.f19141C.length;
        C[] cArr = new C[length];
        int iF = this.f19143E[0].f(bVar.f19094a);
        for (int i10 = 0; i10 < length; i10++) {
            D.b bVarA = bVar.a(this.f19143E[i10].q(iF));
            cArr[i10] = this.f19141C[i10].u(bVarA, bVar2, j10 - this.f19149K[iF][i10]);
            ((List) this.f19142D.get(i10)).add(new d(bVarA, cArr[i10]));
        }
        O o10 = new O(this.f19145G, this.f19149K[iF], cArr);
        if (!this.f19140B) {
            return o10;
        }
        C1595e c1595e = new C1595e(o10, false, 0L, ((Long) AbstractC0879a.e((Long) this.f19146H.get(bVar.f19094a))).longValue());
        this.f19147I.put(bVar.f19094a, c1595e);
        return c1595e;
    }

    public P(boolean z10, D... dArr) {
        this(z10, false, dArr);
    }

    public P(boolean z10, boolean z11, D... dArr) {
        this(z10, z11, new C1601k(), dArr);
    }

    public P(boolean z10, boolean z11, InterfaceC1600j interfaceC1600j, D... dArr) {
        this.f19139A = z10;
        this.f19140B = z11;
        this.f19141C = dArr;
        this.f19145G = interfaceC1600j;
        this.f19144F = new ArrayList(Arrays.asList(dArr));
        this.f19148J = -1;
        this.f19142D = new ArrayList(dArr.length);
        for (int i10 = 0; i10 < dArr.length; i10++) {
            this.f19142D.add(new ArrayList());
        }
        this.f19143E = new D1.V[dArr.length];
        this.f19149K = new long[0][];
        this.f19146H = new HashMap();
        this.f19147I = p023b8.E.a().a().e();
    }
}
