package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import L1.AbstractC0964a;
import M1.InterfaceC0978a;
import M1.K1;
import Z1.C1614y;
import Z1.C1615z;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K1 f24388a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f24392e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC0978a f24395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final G1.r f24396i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f24398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private I1.B f24399l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Z1.e0 f24397j = new Z1.e0.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap f24390c = new IdentityHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f24391d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f24389b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f24393f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f24394g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements Z1.L, Q1.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f24400a;

        public a(c cVar) {
            this.f24400a = cVar;
        }

        private Pair I(int i10, Z1.D.b bVar) {
            Z1.D.b bVar2 = null;
            if (bVar != null) {
                Z1.D.b bVarN = J0.n(this.f24400a, bVar);
                if (bVarN == null) {
                    return null;
                }
                bVar2 = bVarN;
            }
            return Pair.create(Integer.valueOf(J0.s(this.f24400a, i10)), bVar2);
        }

        @Override // Z1.L
        public void G(int i10, Z1.D.b bVar, final Z1.B b10) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.C0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f24316q;
                        Pair pair = pairI;
                        J0.this.f24395h.G(((Integer) pair.first).intValue(), (Z1.D.b) pair.second, b10);
                    }
                });
            }
        }

        @Override // Q1.t
        public void N(int i10, Z1.D.b bVar) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f25315q;
                        Pair pair = pairI;
                        J0.this.f24395h.N(((Integer) pair.first).intValue(), (Z1.D.b) pair.second);
                    }
                });
            }
        }

        @Override // Z1.L
        public void R(int i10, Z1.D.b bVar, final C1614y c1614y, final Z1.B b10, final IOException iOException, final boolean z10) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.H0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f24377q;
                        Pair pair = pairI;
                        J0.this.f24395h.R(((Integer) pair.first).intValue(), (Z1.D.b) pair.second, c1614y, b10, iOException, z10);
                    }
                });
            }
        }

        @Override // Q1.t
        public void U(int i10, Z1.D.b bVar) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.I0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f24385q;
                        Pair pair = pairI;
                        J0.this.f24395h.U(((Integer) pair.first).intValue(), (Z1.D.b) pair.second);
                    }
                });
            }
        }

        @Override // Z1.L
        public void h0(int i10, Z1.D.b bVar, final Z1.B b10) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f25311q;
                        Pair pair = pairI;
                        J0.this.f24395h.h0(((Integer) pair.first).intValue(), (Z1.D.b) AbstractC0879a.e((Z1.D.b) pair.second), b10);
                    }
                });
            }
        }

        @Override // Z1.L
        public void i0(int i10, Z1.D.b bVar, final C1614y c1614y, final Z1.B b10) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.A0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f24307q;
                        Pair pair = pairI;
                        J0.this.f24395h.i0(((Integer) pair.first).intValue(), (Z1.D.b) pair.second, c1614y, b10);
                    }
                });
            }
        }

        @Override // Z1.L
        public void j0(int i10, Z1.D.b bVar, final C1614y c1614y, final Z1.B b10) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.E0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f24323q;
                        Pair pair = pairI;
                        J0.this.f24395h.j0(((Integer) pair.first).intValue(), (Z1.D.b) pair.second, c1614y, b10);
                    }
                });
            }
        }

        @Override // Q1.t
        public void l0(int i10, Z1.D.b bVar) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f25317q;
                        Pair pair = pairI;
                        J0.this.f24395h.l0(((Integer) pair.first).intValue(), (Z1.D.b) pair.second);
                    }
                });
            }
        }

        @Override // Q1.t
        public void n0(int i10, Z1.D.b bVar, final Exception exc) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.B0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f24312q;
                        Pair pair = pairI;
                        J0.this.f24395h.n0(((Integer) pair.first).intValue(), (Z1.D.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // Z1.L
        public void r0(int i10, Z1.D.b bVar, final C1614y c1614y, final Z1.B b10, final int i11) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.G0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f24370q;
                        Pair pair = pairI;
                        J0.this.f24395h.r0(((Integer) pair.first).intValue(), (Z1.D.b) pair.second, c1614y, b10, i11);
                    }
                });
            }
        }

        @Override // Q1.t
        public void t0(int i10, Z1.D.b bVar) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.D0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f24320q;
                        Pair pair = pairI;
                        J0.this.f24395h.t0(((Integer) pair.first).intValue(), (Z1.D.b) pair.second);
                    }
                });
            }
        }

        @Override // Q1.t
        public void u0(int i10, Z1.D.b bVar, final int i11) {
            final Pair pairI = I(i10, bVar);
            if (pairI != null) {
                J0.this.f24396i.i(new Runnable() { // from class: androidx.media3.exoplayer.F0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.a aVar = this.f24366q;
                        Pair pair = pairI;
                        J0.this.f24395h.u0(((Integer) pair.first).intValue(), (Z1.D.b) pair.second, i11);
                    }
                });
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z1.D f24402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Z1.D.c f24403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f24404c;

        public b(Z1.D d10, Z1.D.c cVar, a aVar) {
            this.f24402a = d10;
            this.f24403b = cVar;
            this.f24404c = aVar;
        }
    }

    static final class c implements InterfaceC1858v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z1.A f24405a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f24408d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f24409e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f24407c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f24406b = new Object();

        public c(Z1.D d10, boolean z10) {
            this.f24405a = new Z1.A(d10, z10);
        }

        @Override // androidx.media3.exoplayer.InterfaceC1858v0
        public D1.V a() {
            return this.f24405a.a0();
        }

        @Override // androidx.media3.exoplayer.InterfaceC1858v0
        public Object b() {
            return this.f24406b;
        }

        public void c(int i10) {
            this.f24408d = i10;
            this.f24409e = false;
            this.f24407c.clear();
        }
    }

    public interface d {
        void c();
    }

    public J0(d dVar, InterfaceC0978a interfaceC0978a, G1.r rVar, K1 k10) {
        this.f24388a = k10;
        this.f24392e = dVar;
        this.f24395h = interfaceC0978a;
        this.f24396i = rVar;
    }

    private void B(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVar = (c) this.f24389b.remove(i12);
            this.f24391d.remove(cVar.f24406b);
            g(i12, -cVar.f24405a.a0().t());
            cVar.f24409e = true;
            if (this.f24398k) {
                u(cVar);
            }
        }
    }

    private void g(int i10, int i11) {
        while (i10 < this.f24389b.size()) {
            ((c) this.f24389b.get(i10)).f24408d += i11;
            i10++;
        }
    }

    private void j(c cVar) {
        b bVar = (b) this.f24393f.get(cVar);
        if (bVar != null) {
            bVar.f24402a.d(bVar.f24403b);
        }
    }

    private void k() {
        Iterator it = this.f24394g.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f24407c.isEmpty()) {
                j(cVar);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.f24394g.add(cVar);
        b bVar = (b) this.f24393f.get(cVar);
        if (bVar != null) {
            bVar.f24402a.h(bVar.f24403b);
        }
    }

    private static Object m(Object obj) {
        return AbstractC0964a.A(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Z1.D.b n(c cVar, Z1.D.b bVar) {
        for (int i10 = 0; i10 < cVar.f24407c.size(); i10++) {
            if (((Z1.D.b) cVar.f24407c.get(i10)).f19097d == bVar.f19097d) {
                return bVar.a(p(cVar, bVar.f19094a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return AbstractC0964a.B(obj);
    }

    private static Object p(c cVar, Object obj) {
        return AbstractC0964a.D(cVar.f24406b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s(c cVar, int i10) {
        return i10 + cVar.f24408d;
    }

    private void u(c cVar) {
        if (cVar.f24409e && cVar.f24407c.isEmpty()) {
            b bVar = (b) AbstractC0879a.e((b) this.f24393f.remove(cVar));
            bVar.f24402a.e(bVar.f24403b);
            bVar.f24402a.s(bVar.f24404c);
            bVar.f24402a.q(bVar.f24404c);
            this.f24394g.remove(cVar);
        }
    }

    private void x(c cVar) {
        Z1.A a10 = cVar.f24405a;
        Z1.D.c cVar2 = new Z1.D.c() { // from class: androidx.media3.exoplayer.w0
            @Override // Z1.D.c
            public final void a(Z1.D d10, D1.V v10) {
                this.f25309a.f24392e.c();
            }
        };
        a aVar = new a(cVar);
        this.f24393f.put(cVar, new b(a10, cVar2, aVar));
        a10.j(G1.Y.E(), aVar);
        a10.l(G1.Y.E(), aVar);
        a10.r(cVar2, this.f24399l, this.f24388a);
    }

    public D1.V A(int i10, int i11, Z1.e0 e0Var) {
        AbstractC0879a.a(i10 >= 0 && i10 <= i11 && i11 <= r());
        this.f24397j = e0Var;
        B(i10, i11);
        return i();
    }

    public D1.V C(List list, Z1.e0 e0Var) {
        B(0, this.f24389b.size());
        return f(this.f24389b.size(), list, e0Var);
    }

    public D1.V D(Z1.e0 e0Var) {
        int iR = r();
        if (e0Var.getLength() != iR) {
            e0Var = e0Var.e().g(0, iR);
        }
        this.f24397j = e0Var;
        return i();
    }

    public D1.V E(int i10, int i11, List list) {
        AbstractC0879a.a(i10 >= 0 && i10 <= i11 && i11 <= r());
        AbstractC0879a.a(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            ((c) this.f24389b.get(i12)).f24405a.b((D1.A) list.get(i12 - i10));
        }
        return i();
    }

    public D1.V f(int i10, List list, Z1.e0 e0Var) {
        if (!list.isEmpty()) {
            this.f24397j = e0Var;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = (c) list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = (c) this.f24389b.get(i11 - 1);
                    cVar.c(cVar2.f24408d + cVar2.f24405a.a0().t());
                } else {
                    cVar.c(0);
                }
                g(i11, cVar.f24405a.a0().t());
                this.f24389b.add(i11, cVar);
                this.f24391d.put(cVar.f24406b, cVar);
                if (this.f24398k) {
                    x(cVar);
                    if (this.f24390c.isEmpty()) {
                        this.f24394g.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public Z1.C h(Z1.D.b bVar, p046d2.b bVar2, long j10) {
        Object objO = o(bVar.f19094a);
        Z1.D.b bVarA = bVar.a(m(bVar.f19094a));
        c cVar = (c) AbstractC0879a.e((c) this.f24391d.get(objO));
        l(cVar);
        cVar.f24407c.add(bVarA);
        C1615z c1615zU = cVar.f24405a.u(bVarA, bVar2, j10);
        this.f24390c.put(c1615zU, cVar);
        k();
        return c1615zU;
    }

    public D1.V i() {
        if (this.f24389b.isEmpty()) {
            return D1.V.f2983a;
        }
        int iT = 0;
        for (int i10 = 0; i10 < this.f24389b.size(); i10++) {
            c cVar = (c) this.f24389b.get(i10);
            cVar.f24408d = iT;
            iT += cVar.f24405a.a0().t();
        }
        return new M0(this.f24389b, this.f24397j);
    }

    public Z1.e0 q() {
        return this.f24397j;
    }

    public int r() {
        return this.f24389b.size();
    }

    public boolean t() {
        return this.f24398k;
    }

    public D1.V v(int i10, int i11, int i12, Z1.e0 e0Var) {
        AbstractC0879a.a(i10 >= 0 && i10 <= i11 && i11 <= r() && i12 >= 0);
        this.f24397j = e0Var;
        if (i10 == i11 || i10 == i12) {
            return i();
        }
        int iMin = Math.min(i10, i12);
        int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
        int iT = ((c) this.f24389b.get(iMin)).f24408d;
        G1.Y.T0(this.f24389b, i10, i11, i12);
        while (iMin <= iMax) {
            c cVar = (c) this.f24389b.get(iMin);
            cVar.f24408d = iT;
            iT += cVar.f24405a.a0().t();
            iMin++;
        }
        return i();
    }

    public void w(I1.B b10) {
        AbstractC0879a.g(!this.f24398k);
        this.f24399l = b10;
        for (int i10 = 0; i10 < this.f24389b.size(); i10++) {
            c cVar = (c) this.f24389b.get(i10);
            x(cVar);
            this.f24394g.add(cVar);
        }
        this.f24398k = true;
    }

    public void y() {
        for (b bVar : this.f24393f.values()) {
            try {
                bVar.f24402a.e(bVar.f24403b);
            } catch (RuntimeException e10) {
                AbstractC0899v.e("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f24402a.s(bVar.f24404c);
            bVar.f24402a.q(bVar.f24404c);
        }
        this.f24393f.clear();
        this.f24394g.clear();
        this.f24398k = false;
    }

    public void z(Z1.C c10) {
        c cVar = (c) AbstractC0879a.e((c) this.f24390c.remove(c10));
        cVar.f24405a.g(c10);
        cVar.f24407c.remove(((C1615z) c10).f19495q);
        if (!this.f24390c.isEmpty()) {
            k();
        }
        u(cVar);
    }
}
