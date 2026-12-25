package R2;

import D1.BinderC0727i;
import D1.C0720b;
import G1.AbstractC0879a;
import G1.AbstractC0886h;
import G1.AbstractC0899v;
import G1.InterfaceC0891m;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
final class D6 extends r.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f14196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1309g f14197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f14198d = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p023b8.r f14199e = p023b8.r.q();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14200f;

    static final class a implements C1281c3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC1389q f14201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14202b;

        public a(InterfaceC1389q interfaceC1389q, int i10) {
            this.f14201a = interfaceC1389q;
            this.f14202b = i10;
        }

        public IBinder H() {
            return this.f14201a.asBinder();
        }

        @Override // R2.C1281c3.f
        public void d(int i10, O6 o10, Bundle bundle) {
            this.f14201a.F1(i10, o10.b(), bundle);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            return Objects.equals(H(), ((a) obj).H());
        }

        @Override // R2.C1281c3.f
        public void f(int i10) {
            V6.a(this.f14201a);
        }

        @Override // R2.C1281c3.f
        public void h(int i10, H6 h10, D1.N.b bVar, boolean z10, boolean z11) {
            AbstractC0879a.g(this.f14202b != 0);
            boolean z12 = z10 || !bVar.c(17);
            boolean z13 = z11 || !bVar.c(30);
            if (this.f14202b < 2) {
                this.f14201a.l2(i10, h10.A(bVar, z10, true).E(this.f14202b), z12);
            } else {
                H6 h6A = h10.A(bVar, z10, z11);
                this.f14201a.I1(i10, this.f14201a instanceof S2 ? h6A.F() : h6A.E(this.f14202b), new H6.c(z12, z13).b());
            }
        }

        public int hashCode() {
            return p073f1.c.b(H());
        }

        @Override // R2.C1281c3.f
        public void i(int i10, S6 s10) {
            this.f14201a.a1(i10, s10.b());
        }

        @Override // R2.C1281c3.f
        public void k(int i10, List list) {
            this.f14201a.C(i10, AbstractC0886h.i(list, new C1325i()));
        }

        @Override // R2.C1281c3.f
        public void q(int i10, C1436w c1436w) {
            this.f14201a.x0(i10, c1436w.e());
        }

        @Override // R2.C1281c3.f
        public void r(int i10, D1.N.b bVar) {
            this.f14201a.u1(i10, bVar.h());
        }

        @Override // R2.C1281c3.f
        public void u(int i10) {
            this.f14201a.u(i10);
        }

        @Override // R2.C1281c3.f
        public void v(int i10, R6 r10, boolean z10, boolean z11, int i11) {
            this.f14201a.C1(i10, r10.a(z10, z11).c(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface b {
        void a(I6 i10, C1281c3.g gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface c {
        void a(I6 i10, C1281c3.g gVar, List list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface d {
        void a(I6 i10, C1281c3.i iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface e {
        Object a(D3 d10, C1281c3.g gVar, int i10);
    }

    public D6(D3 d10) {
        this.f14196b = new WeakReference(d10);
        this.f14197c = new C1309g(d10);
    }

    public static /* synthetic */ com.google.common.util.concurrent.o B3(b bVar, D3 d10, C1281c3.g gVar, int i10) {
        if (d10.t0()) {
            return com.google.common.util.concurrent.i.e();
        }
        bVar.a(d10.j0(), gVar);
        d4(d10, gVar, i10, new S6(0));
        return com.google.common.util.concurrent.i.e();
    }

    public static /* synthetic */ void C3(D6 d10, C1281c3.g gVar, I6 i10) {
        D3 d11 = (D3) d10.f14196b.get();
        if (d11 == null || d11.t0()) {
            return;
        }
        d11.p0(gVar, false);
    }

    public static /* synthetic */ com.google.common.util.concurrent.o D2(e eVar, final d dVar, final D3 d10, final C1281c3.g gVar, int i10) {
        return d10.t0() ? com.google.common.util.concurrent.i.d(new S6(-100)) : G1.Y.A1((com.google.common.util.concurrent.o) eVar.a(d10, gVar, i10), new com.google.common.util.concurrent.c() { // from class: R2.r6
            @Override // com.google.common.util.concurrent.c
            public final com.google.common.util.concurrent.o apply(Object obj) {
                D3 d11 = d10;
                return G1.Y.g1(d11.X(), d11.L(gVar, new Runnable() { // from class: R2.z6
                    @Override // java.lang.Runnable
                    public final void run() {
                        D6.y2(d11, dVar, iVar);
                    }
                }), new S6(0));
            }
        });
    }

    public static /* synthetic */ void F3(D3 d10, c cVar, C1281c3.g gVar, List list) {
        if (d10.t0()) {
            return;
        }
        cVar.a(d10.j0(), gVar, list);
    }

    public static /* synthetic */ void G3(D3 d10, com.google.common.util.concurrent.v vVar, InterfaceC0891m interfaceC0891m, com.google.common.util.concurrent.o oVar) {
        if (d10.t0()) {
            vVar.E(null);
            return;
        }
        try {
            interfaceC0891m.accept(oVar);
            vVar.E(null);
        } catch (Throwable th) {
            vVar.F(th);
        }
    }

    private void I3(InterfaceC1389q interfaceC1389q, int i10, int i11, e eVar) {
        J3(interfaceC1389q, i10, null, i11, eVar);
    }

    private void J3(InterfaceC1389q interfaceC1389q, final int i10, final O6 o10, final int i11, final e eVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final D3 d10 = (D3) this.f14196b.get();
            if (d10 != null && !d10.t0()) {
                final C1281c3.g gVarK = this.f14197c.k(interfaceC1389q.asBinder());
                if (gVarK == null) {
                    return;
                }
                G1.Y.f1(d10.X(), new Runnable() { // from class: R2.i6
                    @Override // java.lang.Runnable
                    public final void run() {
                        D6.x(this.f15082q, gVarK, o10, d10, i10, i11, eVar);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private void K3(InterfaceC1389q interfaceC1389q, int i10, O6 o10, e eVar) {
        J3(interfaceC1389q, i10, o10, 0, eVar);
    }

    public static /* synthetic */ void L2(D6 d10, int i10, I6 i11, C1281c3.g gVar, List list) {
        d10.getClass();
        if (list.size() == 1) {
            i11.z(d10.R3(gVar, i11, i10), (D1.A) list.get(0));
        } else {
            i11.B(d10.R3(gVar, i11, i10), d10.R3(gVar, i11, i10 + 1), list);
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.o M2(e eVar, final c cVar, final D3 d10, final C1281c3.g gVar, int i10) {
        return d10.t0() ? com.google.common.util.concurrent.i.d(new S6(-100)) : G1.Y.A1((com.google.common.util.concurrent.o) eVar.a(d10, gVar, i10), new com.google.common.util.concurrent.c() { // from class: R2.w6
            @Override // com.google.common.util.concurrent.c
            public final com.google.common.util.concurrent.o apply(Object obj) {
                D3 d11 = d10;
                C1281c3.g gVar2 = gVar;
                return G1.Y.g1(d11.X(), d11.L(gVar2, new Runnable() { // from class: R2.A6
                    @Override // java.lang.Runnable
                    public final void run() {
                        D6.F3(d11, cVar, gVar2, list);
                    }
                }), new S6(0));
            }
        });
    }

    private String M3(D1.X x10) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f14200f;
        this.f14200f = i10 + 1;
        sb2.append(G1.Y.G0(i10));
        sb2.append("-");
        sb2.append(x10.f3038b);
        return sb2.toString();
    }

    private static e O3(final e eVar, final c cVar) {
        return new e() { // from class: R2.p6
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i10) {
                return D6.M2(eVar, cVar, d10, gVar, i10);
            }
        };
    }

    private static e P3(final e eVar, final d dVar) {
        return new e() { // from class: R2.l6
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i10) {
                return D6.D2(eVar, dVar, d10, gVar, i10);
            }
        };
    }

    public static /* synthetic */ com.google.common.util.concurrent.o Q2(e eVar, D3 d10, C1281c3.g gVar, int i10) {
        return (com.google.common.util.concurrent.o) eVar.a(d10, gVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.common.util.concurrent.o Q3(final D3 d10, C1281c3.g gVar, int i10, e eVar, final InterfaceC0891m interfaceC0891m) {
        if (d10.t0()) {
            return com.google.common.util.concurrent.i.e();
        }
        final com.google.common.util.concurrent.o oVar = (com.google.common.util.concurrent.o) eVar.a(d10, gVar, i10);
        final com.google.common.util.concurrent.v vVarI = com.google.common.util.concurrent.v.I();
        oVar.l(new Runnable() { // from class: R2.y6
            @Override // java.lang.Runnable
            public final void run() {
                D6.G3(d10, vVarI, interfaceC0891m, oVar);
            }
        }, com.google.common.util.concurrent.r.a());
        return vVarI;
    }

    private int R3(C1281c3.g gVar, I6 i10, int i11) {
        return (i10.M0(17) && !this.f14197c.q(gVar, 17) && this.f14197c.q(gVar, 16)) ? i11 + i10.w0() : i11;
    }

    public static /* synthetic */ com.google.common.util.concurrent.o S2(String str, U2 u10, C1281c3.g gVar, int i10) {
        throw null;
    }

    private void U3(InterfaceC1389q interfaceC1389q, int i10, int i11, e eVar) {
        C1281c3.g gVarK = this.f14197c.k(interfaceC1389q.asBinder());
        if (gVarK != null) {
            V3(gVarK, i10, i11, eVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    public static /* synthetic */ void V2(D3 d10, C1281c3.g gVar, int i10, com.google.common.util.concurrent.o oVar) {
        S6 s10;
        int i11;
        try {
            s10 = (S6) AbstractC0879a.f((S6) oVar.get(), "SessionResult must not be null");
        } catch (InterruptedException e10) {
            e = e10;
            AbstractC0899v.j("MediaSessionStub", "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i11 = -6;
            } else {
                i11 = -1;
            }
            s10 = new S6(i11);
        } catch (CancellationException e11) {
            AbstractC0899v.j("MediaSessionStub", "Session operation cancelled", e11);
            s10 = new S6(1);
        } catch (ExecutionException e12) {
            e = e12;
            AbstractC0899v.j("MediaSessionStub", "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i11 = -6;
            } else {
                i11 = -1;
            }
            s10 = new S6(i11);
        }
        d4(d10, gVar, i10, s10);
    }

    private void V3(final C1281c3.g gVar, final int i10, final int i11, final e eVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final D3 d10 = (D3) this.f14196b.get();
            if (d10 != null && !d10.t0()) {
                G1.Y.f1(d10.X(), new Runnable() { // from class: R2.j6
                    @Override // java.lang.Runnable
                    public final void run() {
                        D6.g3(this.f15101q, gVar, i11, d10, i10, eVar);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private static void b4(C1281c3.g gVar, int i10, C1436w c1436w) {
        try {
            ((C1281c3.f) AbstractC0879a.i(gVar.c())).q(i10, c1436w);
        } catch (RemoteException e10) {
            AbstractC0899v.j("MediaSessionStub", "Failed to send result to browser " + gVar, e10);
        }
    }

    private static e c4(final e eVar) {
        return new e() { // from class: R2.n6
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i10) {
                D6.e eVar2 = eVar;
                android.support.v4.media.session.b.a(d10);
                return D6.Q3(null, gVar, i10, eVar2, new InterfaceC0891m() { // from class: R2.q6
                    @Override // G1.InterfaceC0891m
                    public final void accept(Object obj) {
                        D6.u2(gVar, i10, (com.google.common.util.concurrent.o) obj);
                    }
                });
            }
        };
    }

    public static /* synthetic */ com.google.common.util.concurrent.o d3(String str, T2 t10, U2 u10, C1281c3.g gVar, int i10) {
        throw null;
    }

    private static void d4(D3 d10, C1281c3.g gVar, int i10, S6 s10) {
        try {
            ((C1281c3.f) AbstractC0879a.i(gVar.c())).i(i10, s10);
            d10.T0();
        } catch (RemoteException e10) {
            AbstractC0899v.j("MediaSessionStub", "Failed to send result to controller " + gVar, e10);
        }
    }

    private static e e4(final InterfaceC0891m interfaceC0891m) {
        return f4(new b() { // from class: R2.m6
            @Override // R2.D6.b
            public final void a(I6 i10, C1281c3.g gVar) {
                interfaceC0891m.accept(i10);
            }
        });
    }

    public static /* synthetic */ com.google.common.util.concurrent.o f3(String str, int i10, int i11, T2 t10, U2 u10, C1281c3.g gVar, int i12) {
        throw null;
    }

    private static e f4(final b bVar) {
        return new e() { // from class: R2.h6
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i10) {
                return D6.B3(bVar, d10, gVar, i10);
            }
        };
    }

    public static /* synthetic */ void g3(D6 d10, final C1281c3.g gVar, int i10, final D3 d11, final int i11, final e eVar) {
        if (!d10.f14197c.q(gVar, i10)) {
            d4(d11, gVar, i11, new S6(-4));
            return;
        }
        int iE0 = d11.E0(gVar, i10);
        if (iE0 != 0) {
            d4(d11, gVar, i11, new S6(iE0));
        } else if (i10 != 27) {
            d10.f14197c.f(gVar, i10, new C1309g.a() { // from class: R2.u6
                @Override // R2.C1309g.a
                public final com.google.common.util.concurrent.o run() {
                    return D6.Q2(eVar, d11, gVar, i11);
                }
            });
        } else {
            d11.L(gVar, new Runnable() { // from class: R2.s6
                @Override // java.lang.Runnable
                public final void run() {
                    eVar.a(d11, gVar, i11);
                }
            }).run();
            d10.f14197c.f(gVar, i10, new C1309g.a() { // from class: R2.t6
                @Override // R2.C1309g.a
                public final com.google.common.util.concurrent.o run() {
                    return com.google.common.util.concurrent.i.e();
                }
            });
        }
    }

    private static e g4(final e eVar) {
        return new e() { // from class: R2.o6
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i10) {
                return D6.Q3(d10, gVar, i10, eVar, new InterfaceC0891m() { // from class: R2.x6
                    @Override // G1.InterfaceC0891m
                    public final void accept(Object obj) {
                        D6.V2(d10, gVar, i10, (com.google.common.util.concurrent.o) obj);
                    }
                });
            }
        };
    }

    private D1.a0 i4(D1.a0 a0Var) {
        if (a0Var.f3119D.isEmpty()) {
            return a0Var;
        }
        D1.a0.c cVarH = a0Var.I().H();
        p023b8.Y it = a0Var.f3119D.values().iterator();
        while (it.hasNext()) {
            D1.Y y10 = (D1.Y) it.next();
            D1.X x10 = (D1.X) this.f14199e.p().get(y10.f3044a.f3038b);
            if (x10 == null || y10.f3044a.f3037a != x10.f3037a) {
                cVarH.F(y10);
            } else {
                cVarH.F(new D1.Y(x10, y10.f3045b));
            }
        }
        return cVarH.G();
    }

    public static /* synthetic */ void j3(D6 d10, C1281c3.g gVar, D3 d11, InterfaceC1389q interfaceC1389q) throws Throwable {
        InterfaceC1389q interfaceC1389q2;
        D1.N.b bVar;
        d10.getClass();
        boolean z10 = false;
        try {
            d10.f14198d.remove(gVar);
            if (d11.t0()) {
                V6.a(interfaceC1389q);
                return;
            }
            IBinder iBinderH = ((a) AbstractC0879a.i((a) gVar.c())).H();
            C1281c3.e eVarX0 = d11.x0(gVar);
            if (!eVarX0.f14956a && !gVar.h()) {
                V6.a(interfaceC1389q);
                return;
            }
            if (!eVarX0.f14956a) {
                eVarX0 = C1281c3.e.a(P6.f14661b, D1.N.b.f2945b);
            }
            if (d10.f14197c.p(gVar)) {
                AbstractC0899v.i("MediaSessionStub", "Controller " + gVar + " has sent connection request multiple times");
            }
            d10.f14197c.e(iBinderH, gVar, eVarX0.f14957b, eVarX0.f14958c);
            N6 n6N = d10.f14197c.n(gVar);
            if (n6N == null) {
                AbstractC0899v.i("MediaSessionStub", "Ignoring connection request from unknown controller info");
                V6.a(interfaceC1389q);
                return;
            }
            I6 i6J0 = d11.j0();
            H6 h6I0 = d11.i0();
            D1.L lH0 = d11.h0();
            if (lH0 == null) {
                bVar = eVarX0.f14958c;
            } else {
                d10.f14197c.v(gVar, lH0, eVarX0.f14958c);
                h6I0 = D3.Q(h6I0, lH0);
                bVar = (D1.N.b) AbstractC0879a.e(D3.P(eVarX0.f14958c));
            }
            D1.N.b bVar2 = bVar;
            H6 h6L3 = d10.L3(h6I0);
            MediaSession.Token tokenG0 = d11.g0();
            PendingIntent pendingIntentK0 = eVarX0.f14962g;
            if (pendingIntentK0 == null) {
                pendingIntentK0 = d11.k0();
            }
            AbstractC1937u abstractC1937uB0 = eVarX0.f14959d;
            if (abstractC1937uB0 == null) {
                abstractC1937uB0 = d11.b0();
            }
            AbstractC1937u abstractC1937uE0 = eVarX0.f14960e;
            if (abstractC1937uE0 == null) {
                abstractC1937uE0 = d11.e0();
            }
            AbstractC1937u abstractC1937uZ = d11.Z();
            P6 p10 = eVarX0.f14957b;
            D1.N.b bVarZ = i6J0.Z();
            Bundle bundleC = d11.m0().c();
            Bundle bundleL0 = eVarX0.f14961f;
            if (bundleL0 == null) {
                bundleL0 = d11.l0();
            }
            interfaceC1389q2 = interfaceC1389q;
            try {
                C1357m c1357m = new C1357m(1008000300, 5, d10, pendingIntentK0, abstractC1937uB0, abstractC1937uE0, abstractC1937uZ, p10, bVar2, bVarZ, bundleC, bundleL0, h6L3, tokenG0);
                if (d11.t0()) {
                    V6.a(interfaceC1389q2);
                    return;
                }
                try {
                    interfaceC1389q2.V(n6N.c(), interfaceC1389q2 instanceof S2 ? c1357m.f() : c1357m.e(gVar.e()));
                    z10 = true;
                } catch (RemoteException unused) {
                }
                if (z10) {
                    d11.G0(gVar);
                }
                if (z10) {
                    return;
                }
                V6.a(interfaceC1389q2);
            } catch (Throwable th) {
                th = th;
                if (!z10) {
                    V6.a(interfaceC1389q2);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC1389q2 = interfaceC1389q;
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.o q3(List list, int i10, long j10, D3 d10, C1281c3.g gVar, int i11) {
        int iW0 = i10 == -1 ? d10.j0().w0() : i10;
        if (i10 == -1) {
            j10 = d10.j0().H0();
        }
        return d10.H0(gVar, list, iW0, j10);
    }

    public static /* synthetic */ com.google.common.util.concurrent.o r3(String str, U2 u10, C1281c3.g gVar, int i10) {
        throw null;
    }

    public static /* synthetic */ com.google.common.util.concurrent.o s2(String str, T2 t10, U2 u10, C1281c3.g gVar, int i10) {
        throw null;
    }

    public static /* synthetic */ com.google.common.util.concurrent.o s3(String str, int i10, int i11, T2 t10, U2 u10, C1281c3.g gVar, int i12) {
        throw null;
    }

    public static /* synthetic */ void u2(C1281c3.g gVar, int i10, com.google.common.util.concurrent.o oVar) {
        C1436w c1436wC;
        try {
            c1436wC = (C1436w) AbstractC0879a.f((C1436w) oVar.get(), "LibraryResult must not be null");
        } catch (InterruptedException e10) {
            e = e10;
            AbstractC0899v.j("MediaSessionStub", "Library operation failed", e);
            c1436wC = C1436w.c(-1);
        } catch (CancellationException e11) {
            AbstractC0899v.j("MediaSessionStub", "Library operation cancelled", e11);
            c1436wC = C1436w.c(1);
        } catch (ExecutionException e12) {
            e = e12;
            AbstractC0899v.j("MediaSessionStub", "Library operation failed", e);
            c1436wC = C1436w.c(-1);
        }
        b4(gVar, i10, c1436wC);
    }

    public static /* synthetic */ void x(D6 d10, C1281c3.g gVar, O6 o10, D3 d11, int i10, int i11, e eVar) {
        if (d10.f14197c.p(gVar)) {
            if (o10 != null) {
                if (!d10.f14197c.s(gVar, o10)) {
                    d4(d11, gVar, i10, new S6(-4));
                    return;
                }
            } else if (!d10.f14197c.r(gVar, i11)) {
                d4(d11, gVar, i10, new S6(-4));
                return;
            }
            eVar.a(d11, gVar, i10);
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.o x2(T2 t10, U2 u10, C1281c3.g gVar, int i10) {
        throw null;
    }

    public static /* synthetic */ void y2(D3 d10, d dVar, C1281c3.i iVar) {
        if (d10.t0()) {
            return;
        }
        dVar.a(d10.j0(), iVar);
    }

    @Override // R2.r
    public void A1(InterfaceC1389q interfaceC1389q, int i10, final Surface surface) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 27, e4(new InterfaceC0891m() { // from class: R2.U5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).n(surface);
            }
        }));
    }

    @Override // R2.r
    public void B0(InterfaceC1389q interfaceC1389q, int i10) {
        C1281c3.g gVarK;
        if (interfaceC1389q == null || (gVarK = this.f14197c.k(interfaceC1389q.asBinder())) == null) {
            return;
        }
        X3(gVarK, i10);
    }

    @Override // R2.r
    public void C0(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder) {
        if (interfaceC1389q == null || iBinder == null) {
            return;
        }
        try {
            final AbstractC1937u abstractC1937uD = AbstractC0886h.d(new C1420u(), BinderC0727i.a(iBinder));
            U3(interfaceC1389q, i10, 20, g4(O3(new e() { // from class: R2.L5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    return d10.w0(gVar, abstractC1937uD);
                }
            }, new c() { // from class: R2.M5
                @Override // R2.D6.c
                public final void a(I6 i11, C1281c3.g gVar, List list) {
                    i11.z0(list);
                }
            })));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // R2.r
    public void D1(InterfaceC1389q interfaceC1389q, int i10) {
        C1281c3.g gVarK;
        if (interfaceC1389q == null || (gVarK = this.f14197c.k(interfaceC1389q.asBinder())) == null) {
            return;
        }
        a4(gVarK, i10);
    }

    @Override // R2.r
    public void E(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            C1317h c1317hA = C1317h.a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = c1317hA.f15060d;
            }
            try {
                S2.q.b bVar = new S2.q.b(c1317hA.f15059c, callingPid, callingUid);
                D3 d10 = (D3) this.f14196b.get();
                boolean z10 = d10 != null && S2.q.a(d10.a0()).b(bVar);
                int i11 = c1317hA.f15057a;
                int i12 = c1317hA.f15058b;
                H3(interfaceC1389q, new C1281c3.g(bVar, i11, i12, z10, new a(interfaceC1389q, i12), c1317hA.f15061e, c1317hA.f15062f));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e10);
        }
    }

    @Override // R2.r
    public void E0(InterfaceC1389q interfaceC1389q, int i10, final int i11, final int i12, final int i13) {
        if (interfaceC1389q == null || i11 < 0 || i12 < i11 || i13 < 0) {
            return;
        }
        U3(interfaceC1389q, i10, 20, e4(new InterfaceC0891m() { // from class: R2.B5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).y0(i11, i12, i13);
            }
        }));
    }

    @Override // R2.r
    public void E1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            final D1.G gB = D1.G.b(bundle);
            U3(interfaceC1389q, i10, 19, e4(new InterfaceC0891m() { // from class: R2.Y5
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((I6) obj).p(gB);
                }
            }));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e10);
        }
    }

    @Override // R2.r
    public void G0(InterfaceC1389q interfaceC1389q, int i10, final String str, final int i11, final int i12, Bundle bundle) {
        final T2 t2A;
        if (interfaceC1389q == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AbstractC0899v.i("MediaSessionStub", "getSearchResult(): Ignoring empty query");
            return;
        }
        if (i11 < 0) {
            AbstractC0899v.i("MediaSessionStub", "getSearchResult(): Ignoring negative page");
            return;
        }
        if (i12 < 1) {
            AbstractC0899v.i("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
            return;
        }
        if (bundle == null) {
            t2A = null;
        } else {
            try {
                t2A = T2.a(bundle);
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        I3(interfaceC1389q, i10, 50006, c4(new e() { // from class: R2.Q5
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i13) {
                String str2 = str;
                int i14 = i11;
                int i15 = i12;
                T2 t10 = t2A;
                android.support.v4.media.session.b.a(d10);
                return D6.s3(str2, i14, i15, t10, null, gVar, i13);
            }
        }));
    }

    @Override // R2.r
    public void G1(InterfaceC1389q interfaceC1389q, int i10, final String str) {
        if (interfaceC1389q == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AbstractC0899v.i("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
        } else {
            I3(interfaceC1389q, i10, 50002, c4(new e() { // from class: R2.X4
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    String str2 = str;
                    android.support.v4.media.session.b.a(d10);
                    return D6.S2(str2, null, gVar, i11);
                }
            }));
        }
    }

    @Override // R2.r
    public void H1(InterfaceC1389q interfaceC1389q, int i10) {
        C1281c3.g gVarK;
        if (interfaceC1389q == null || (gVarK = this.f14197c.k(interfaceC1389q.asBinder())) == null) {
            return;
        }
        h4(gVarK, i10);
    }

    public void H3(final InterfaceC1389q interfaceC1389q, final C1281c3.g gVar) {
        if (interfaceC1389q == null || gVar == null) {
            V6.a(interfaceC1389q);
            return;
        }
        final D3 d10 = (D3) this.f14196b.get();
        if (d10 == null || d10.t0()) {
            V6.a(interfaceC1389q);
        } else {
            this.f14198d.add(gVar);
            G1.Y.f1(d10.X(), new Runnable() { // from class: R2.D5
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    D6.j3(this.f14192q, gVar, d10, interfaceC1389q);
                }
            });
        }
    }

    @Override // R2.r
    public void I(InterfaceC1389q interfaceC1389q, int i10, final float f10) {
        if (interfaceC1389q == null || f10 <= 0.0f) {
            return;
        }
        U3(interfaceC1389q, i10, 13, e4(new InterfaceC0891m() { // from class: R2.e5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).h(f10);
            }
        }));
    }

    @Override // R2.r
    public void I0(InterfaceC1389q interfaceC1389q, int i10, final int i11, IBinder iBinder) {
        if (interfaceC1389q == null || iBinder == null || i11 < 0) {
            return;
        }
        try {
            final AbstractC1937u abstractC1937uD = AbstractC0886h.d(new C1420u(), BinderC0727i.a(iBinder));
            U3(interfaceC1389q, i10, 20, g4(O3(new e() { // from class: R2.v5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i12) {
                    return d10.w0(gVar, abstractC1937uD);
                }
            }, new c() { // from class: R2.w5
                @Override // R2.D6.c
                public final void a(I6 i12, C1281c3.g gVar, List list) {
                    i12.r0(this.f15349a.R3(gVar, i12, i11), list);
                }
            })));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // R2.r
    public void J(InterfaceC1389q interfaceC1389q, int i10, final String str, Bundle bundle) {
        final T2 t2A;
        if (interfaceC1389q == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AbstractC0899v.i("MediaSessionStub", "search(): Ignoring empty query");
            return;
        }
        if (bundle == null) {
            t2A = null;
        } else {
            try {
                t2A = T2.a(bundle);
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        I3(interfaceC1389q, i10, 50005, c4(new e() { // from class: R2.g6
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                String str2 = str;
                T2 t10 = t2A;
                android.support.v4.media.session.b.a(d10);
                return D6.s2(str2, t10, null, gVar, i11);
            }
        }));
    }

    @Override // R2.r
    public void J0(InterfaceC1389q interfaceC1389q, int i10, final long j10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 5, e4(new InterfaceC0891m() { // from class: R2.e6
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).l(j10);
            }
        }));
    }

    @Override // R2.r
    public void J1(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder, final boolean z10) {
        if (interfaceC1389q == null || iBinder == null) {
            return;
        }
        try {
            final AbstractC1937u abstractC1937uD = AbstractC0886h.d(new C1420u(), BinderC0727i.a(iBinder));
            U3(interfaceC1389q, i10, 20, g4(P3(new e() { // from class: R2.v6
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    List list = abstractC1937uD;
                    boolean z11 = z10;
                    return d10.H0(gVar, list, z11 ? -1 : d10.j0().w0(), z11 ? -9223372036854775807L : d10.j0().H0());
                }
            }, new B6())));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // R2.r
    public void K(InterfaceC1389q interfaceC1389q, int i10, final String str, Bundle bundle) {
        if (interfaceC1389q == null || str == null || bundle == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AbstractC0899v.i("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
            return;
        }
        try {
            final D1.O oA = D1.O.a(bundle);
            I3(interfaceC1389q, i10, 40010, g4(new e() { // from class: R2.H5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    return d10.J0(gVar, str, oA);
                }
            }));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for Rating", e10);
        }
    }

    @Override // R2.r
    public void K0(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            final D1.O oA = D1.O.a(bundle);
            I3(interfaceC1389q, i10, 40010, g4(new e() { // from class: R2.C6
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    return d10.I0(gVar, oA);
                }
            }));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for Rating", e10);
        }
    }

    @Override // R2.r
    public void L(InterfaceC1389q interfaceC1389q, int i10, final String str, final int i11, final int i12, Bundle bundle) {
        final T2 t2A;
        if (interfaceC1389q == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AbstractC0899v.i("MediaSessionStub", "getChildren(): Ignoring empty parentId");
            return;
        }
        if (i11 < 0) {
            AbstractC0899v.i("MediaSessionStub", "getChildren(): Ignoring negative page");
            return;
        }
        if (i12 < 1) {
            AbstractC0899v.i("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
            return;
        }
        if (bundle == null) {
            t2A = null;
        } else {
            try {
                t2A = T2.a(bundle);
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        I3(interfaceC1389q, i10, 50003, c4(new e() { // from class: R2.Y4
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i13) {
                String str2 = str;
                int i14 = i11;
                int i15 = i12;
                T2 t10 = t2A;
                android.support.v4.media.session.b.a(d10);
                return D6.f3(str2, i14, i15, t10, null, gVar, i13);
            }
        }));
    }

    H6 L3(H6 h10) {
        AbstractC1937u abstractC1937uB = h10.f14337D.b();
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        b8.r.a aVarN = p023b8.r.n();
        for (int i10 = 0; i10 < abstractC1937uB.size(); i10++) {
            D1.e0.a aVar = (D1.e0.a) abstractC1937uB.get(i10);
            D1.X xC = aVar.c();
            String strM3 = (String) this.f14199e.get(xC);
            if (strM3 == null) {
                strM3 = M3(xC);
            }
            aVarN.f(xC, strM3);
            aVarS.a(aVar.a(strM3));
        }
        this.f14199e = aVarN.c();
        H6 h6B = h10.b(new D1.e0(aVarS.k()));
        if (h6B.f14338E.f3119D.isEmpty()) {
            return h6B;
        }
        D1.a0.c cVarH = h6B.f14338E.I().H();
        p023b8.Y it = h6B.f14338E.f3119D.values().iterator();
        while (it.hasNext()) {
            D1.Y y10 = (D1.Y) it.next();
            D1.X x10 = y10.f3044a;
            String str = (String) this.f14199e.get(x10);
            if (str != null) {
                cVarH.F(new D1.Y(x10.a(str), y10.f3045b));
            } else {
                cVarH.F(y10);
            }
        }
        return h6B.x(cVarH.G());
    }

    @Override // R2.r
    public void M0(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            S6 s6A = S6.a(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                N6 n6O = this.f14197c.o(interfaceC1389q.asBinder());
                if (n6O == null) {
                    return;
                }
                n6O.e(i10, s6A);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e10);
        }
    }

    public C1309g N3() {
        return this.f14197c;
    }

    @Override // R2.r
    public void O(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder, final int i11, final long j10) {
        if (interfaceC1389q == null || iBinder == null) {
            return;
        }
        if (i11 == -1 || i11 >= 0) {
            try {
                final AbstractC1937u abstractC1937uD = AbstractC0886h.d(new C1420u(), BinderC0727i.a(iBinder));
                U3(interfaceC1389q, i10, 20, g4(P3(new e() { // from class: R2.C5
                    @Override // R2.D6.e
                    public final Object a(D3 d10, C1281c3.g gVar, int i12) {
                        return D6.q3(abstractC1937uD, i11, j10, d10, gVar, i12);
                    }
                }, new B6())));
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
            }
        }
    }

    @Override // R2.r
    public void P0(InterfaceC1389q interfaceC1389q, int i10, final float f10) {
        if (interfaceC1389q == null || f10 < 0.0f || f10 > 1.0f) {
            return;
        }
        U3(interfaceC1389q, i10, 24, e4(new InterfaceC0891m() { // from class: R2.R5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).m(f10);
            }
        }));
    }

    @Override // R2.r
    public void Q0(InterfaceC1389q interfaceC1389q, int i10, final int i11, Bundle bundle) {
        if (interfaceC1389q == null || bundle == null || i11 < 0) {
            return;
        }
        try {
            final D1.A aB = D1.A.b(bundle);
            U3(interfaceC1389q, i10, 20, g4(O3(new e() { // from class: R2.m5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i12) {
                    return d10.w0(gVar, AbstractC1937u.G(aB));
                }
            }, new c() { // from class: R2.n5
                @Override // R2.D6.c
                public final void a(I6 i12, C1281c3.g gVar, List list) {
                    D6.L2(this.f15186a, i11, i12, gVar, list);
                }
            })));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // R2.r
    public void Q1(InterfaceC1389q interfaceC1389q, int i10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 4, e4(new InterfaceC0891m() { // from class: R2.Z5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).v();
            }
        }));
    }

    @Override // R2.r
    public void R0(InterfaceC1389q interfaceC1389q, int i10, final String str, Bundle bundle) {
        final T2 t2A;
        if (interfaceC1389q == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AbstractC0899v.i("MediaSessionStub", "subscribe(): Ignoring empty parentId");
            return;
        }
        if (bundle == null) {
            t2A = null;
        } else {
            try {
                t2A = T2.a(bundle);
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        I3(interfaceC1389q, i10, 50001, c4(new e() { // from class: R2.b6
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                String str2 = str;
                T2 t10 = t2A;
                android.support.v4.media.session.b.a(d10);
                return D6.d3(str2, t10, null, gVar, i11);
            }
        }));
    }

    @Override // R2.r
    public void S0(InterfaceC1389q interfaceC1389q, int i10, final int i11, final int i12) {
        if (interfaceC1389q == null || i11 < 0 || i12 < 0) {
            return;
        }
        U3(interfaceC1389q, i10, 20, e4(new InterfaceC0891m() { // from class: R2.c6
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).x0(i11, i12);
            }
        }));
    }

    @Override // R2.r
    public void S1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            final D1.M mA = D1.M.a(bundle);
            U3(interfaceC1389q, i10, 13, e4(new InterfaceC0891m() { // from class: R2.r5
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((I6) obj).f(mA);
                }
            }));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e10);
        }
    }

    public void S3(C1281c3.g gVar, int i10) {
        V3(gVar, i10, 1, e4(new InterfaceC0891m() { // from class: R2.g5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).pause();
            }
        }));
    }

    @Override // R2.r
    public void T0(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            final D1.A aB = D1.A.b(bundle);
            U3(interfaceC1389q, i10, 20, g4(O3(new e() { // from class: R2.N5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    return d10.w0(gVar, AbstractC1937u.G(aB));
                }
            }, new c() { // from class: R2.P5
                @Override // R2.D6.c
                public final void a(I6 i11, C1281c3.g gVar, List list) {
                    i11.z0(list);
                }
            })));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    public void T3(final C1281c3.g gVar, int i10) {
        V3(gVar, i10, 1, e4(new InterfaceC0891m() { // from class: R2.x5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                D6.C3(this.f15364a, gVar, (I6) obj);
            }
        }));
    }

    @Override // R2.r
    public void U0(InterfaceC1389q interfaceC1389q, int i10, final int i11, final long j10) {
        if (interfaceC1389q == null || i11 < 0) {
            return;
        }
        U3(interfaceC1389q, i10, 10, f4(new b() { // from class: R2.f5
            @Override // R2.D6.b
            public final void a(I6 i12, C1281c3.g gVar) {
                i12.Y(this.f15025a.R3(gVar, i12, i11), j10);
            }
        }));
    }

    @Override // R2.r
    public void W(InterfaceC1389q interfaceC1389q, int i10) {
        C1281c3.g gVarK;
        if (interfaceC1389q == null || (gVarK = this.f14197c.k(interfaceC1389q.asBinder())) == null) {
            return;
        }
        S3(gVarK, i10);
    }

    public void W3() {
        for (C1281c3.g gVar : this.f14197c.j()) {
            this.f14197c.t(gVar);
            C1281c3.f fVarC = gVar.c();
            if (fVarC != null) {
                fVarC.f(0);
            }
        }
        Iterator it = this.f14198d.iterator();
        while (it.hasNext()) {
            C1281c3.f fVarC2 = ((C1281c3.g) it.next()).c();
            if (fVarC2 != null) {
                fVarC2.f(0);
            }
        }
        this.f14198d.clear();
        this.f14196b.clear();
    }

    @Override // R2.r
    public void X0(InterfaceC1389q interfaceC1389q, int i10, final int i11) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 34, e4(new InterfaceC0891m() { // from class: R2.s5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).K(i11);
            }
        }));
    }

    @Override // R2.r
    public void X1(InterfaceC1389q interfaceC1389q, int i10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 2, e4(new InterfaceC0891m() { // from class: R2.W5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).g();
            }
        }));
    }

    public void X3(C1281c3.g gVar, int i10) {
        V3(gVar, i10, 11, e4(new InterfaceC0891m() { // from class: R2.o5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).F0();
            }
        }));
    }

    @Override // R2.r
    public void Y0(InterfaceC1389q interfaceC1389q, int i10) {
        C1281c3.g gVarK;
        if (interfaceC1389q == null || (gVarK = this.f14197c.k(interfaceC1389q.asBinder())) == null) {
            return;
        }
        Y3(gVarK, i10);
    }

    @Override // R2.r
    public void Y1(InterfaceC1389q interfaceC1389q, int i10, final int i11) {
        if (interfaceC1389q == null || i11 < 0) {
            return;
        }
        U3(interfaceC1389q, i10, 10, f4(new b() { // from class: R2.c5
            @Override // R2.D6.b
            public final void a(I6 i12, C1281c3.g gVar) {
                i12.n0(this.f14980a.R3(gVar, i12, i11));
            }
        }));
    }

    public void Y3(C1281c3.g gVar, int i10) {
        V3(gVar, i10, 12, e4(new InterfaceC0891m() { // from class: R2.F5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).E0();
            }
        }));
    }

    @Override // R2.r
    public void Z1(InterfaceC1389q interfaceC1389q) {
        if (interfaceC1389q == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            D3 d10 = (D3) this.f14196b.get();
            if (d10 != null && !d10.t0()) {
                final C1281c3.g gVarK = this.f14197c.k(interfaceC1389q.asBinder());
                if (gVarK != null) {
                    G1.Y.f1(d10.X(), new Runnable() { // from class: R2.z5
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15392q.f14197c.h(gVarK);
                        }
                    });
                }
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public void Z3(C1281c3.g gVar, int i10) {
        V3(gVar, i10, 9, e4(new InterfaceC0891m() { // from class: R2.G5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).V();
            }
        }));
    }

    @Override // R2.r
    public void a2(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, final boolean z10) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            final D1.A aB = D1.A.b(bundle);
            U3(interfaceC1389q, i10, 31, g4(P3(new e() { // from class: R2.t5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    D1.A a10 = aB;
                    boolean z11 = z10;
                    return d10.H0(gVar, AbstractC1937u.G(a10), z11 ? -1 : d10.j0().w0(), z11 ? -9223372036854775807L : d10.j0().H0());
                }
            }, new B6())));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    public void a4(C1281c3.g gVar, int i10) {
        V3(gVar, i10, 7, e4(new InterfaceC0891m() { // from class: R2.u5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).F();
            }
        }));
    }

    @Override // R2.r
    public void b2(InterfaceC1389q interfaceC1389q, int i10) {
        C1281c3.g gVarK;
        if (interfaceC1389q == null || (gVarK = this.f14197c.k(interfaceC1389q.asBinder())) == null) {
            return;
        }
        Z3(gVarK, i10);
    }

    @Override // R2.r
    public void c0(InterfaceC1389q interfaceC1389q, int i10, final int i11, final int i12) {
        if (interfaceC1389q == null || i11 < 0) {
            return;
        }
        U3(interfaceC1389q, i10, 33, e4(new InterfaceC0891m() { // from class: R2.I5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).j0(i11, i12);
            }
        }));
    }

    @Override // R2.r
    public void c1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, final boolean z10) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            final C0720b c0720bA = C0720b.a(bundle);
            U3(interfaceC1389q, i10, 35, e4(new InterfaceC0891m() { // from class: R2.K5
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((I6) obj).J(c0720bA, z10);
                }
            }));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e10);
        }
    }

    @Override // R2.r
    public void d1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, final long j10) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            final D1.A aB = D1.A.b(bundle);
            U3(interfaceC1389q, i10, 31, g4(P3(new e() { // from class: R2.a6
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    return d10.H0(gVar, AbstractC1937u.G(aB), 0, j10);
                }
            }, new B6())));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // R2.r
    public void d2(InterfaceC1389q interfaceC1389q, int i10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 26, e4(new InterfaceC0891m() { // from class: R2.l5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).T();
            }
        }));
    }

    @Override // R2.r
    public void e0(InterfaceC1389q interfaceC1389q, int i10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 20, e4(new InterfaceC0891m() { // from class: R2.f6
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).s();
            }
        }));
    }

    @Override // R2.r
    public void e2(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
        if (interfaceC1389q == null || bundle == null) {
            return;
        }
        try {
            final D1.a0 a0VarJ = D1.a0.J(bundle);
            U3(interfaceC1389q, i10, 29, e4(new InterfaceC0891m() { // from class: R2.h5
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((I6) obj).x(this.f15070a.i4(a0VarJ));
                }
            }));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e10);
        }
    }

    @Override // R2.r
    public void f0(InterfaceC1389q interfaceC1389q, int i10, final int i11, Bundle bundle) {
        if (interfaceC1389q == null || bundle == null || i11 < 0) {
            return;
        }
        try {
            final D1.A aB = D1.A.b(bundle);
            U3(interfaceC1389q, i10, 20, g4(O3(new e() { // from class: R2.i5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i12) {
                    return d10.w0(gVar, AbstractC1937u.G(aB));
                }
            }, new c() { // from class: R2.j5
                @Override // R2.D6.c
                public final void a(I6 i12, C1281c3.g gVar, List list) {
                    i12.r0(this.f15099a.R3(gVar, i12, i11), list);
                }
            })));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // R2.r
    public void f1(InterfaceC1389q interfaceC1389q, int i10, final int i11) {
        if (interfaceC1389q == null || i11 < 0) {
            return;
        }
        U3(interfaceC1389q, i10, 25, e4(new InterfaceC0891m() { // from class: R2.d6
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).D0(i11);
            }
        }));
    }

    @Override // R2.r
    public void h0(InterfaceC1389q interfaceC1389q, int i10, final boolean z10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 26, e4(new InterfaceC0891m() { // from class: R2.p5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).Q(z10);
            }
        }));
    }

    public void h4(C1281c3.g gVar, int i10) {
        V3(gVar, i10, 3, e4(new InterfaceC0891m() { // from class: R2.T5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).stop();
            }
        }));
    }

    @Override // R2.r
    public void i0(InterfaceC1389q interfaceC1389q, int i10, final String str) {
        if (interfaceC1389q == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AbstractC0899v.i("MediaSessionStub", "getItem(): Ignoring empty mediaId");
        } else {
            I3(interfaceC1389q, i10, 50004, c4(new e() { // from class: R2.E5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    String str2 = str;
                    android.support.v4.media.session.b.a(d10);
                    return D6.r3(str2, null, gVar, i11);
                }
            }));
        }
    }

    @Override // R2.r
    public void i1(InterfaceC1389q interfaceC1389q, int i10, final boolean z10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 1, e4(new InterfaceC0891m() { // from class: R2.d5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).H(z10);
            }
        }));
    }

    @Override // R2.r
    public void i2(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, final Bundle bundle2) {
        if (interfaceC1389q == null || bundle == null || bundle2 == null) {
            return;
        }
        try {
            final O6 o6A = O6.a(bundle);
            K3(interfaceC1389q, i10, o6A, g4(new e() { // from class: R2.q5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                    return d10.y0(gVar, o6A, bundle2);
                }
            }));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e10);
        }
    }

    @Override // R2.r
    public void j1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
        a2(interfaceC1389q, i10, bundle, true);
    }

    @Override // R2.r
    public void j2(InterfaceC1389q interfaceC1389q, int i10, final boolean z10, final int i11) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 34, e4(new InterfaceC0891m() { // from class: R2.X5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).r(z10, i11);
            }
        }));
    }

    @Override // R2.r
    public void k0(InterfaceC1389q interfaceC1389q, int i10, final int i11, final int i12) {
        if (interfaceC1389q == null || i11 < 0 || i12 < i11) {
            return;
        }
        U3(interfaceC1389q, i10, 20, f4(new b() { // from class: R2.W4
            @Override // R2.D6.b
            public final void a(I6 i13, C1281c3.g gVar) {
                D6 d10 = this.f14806a;
                i13.E(d10.R3(gVar, i13, i11), d10.R3(gVar, i13, i12));
            }
        }));
    }

    @Override // R2.r
    public void k2(InterfaceC1389q interfaceC1389q, int i10, final int i11) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 34, e4(new InterfaceC0891m() { // from class: R2.y5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).A(i11);
            }
        }));
    }

    @Override // R2.r
    public void l0(InterfaceC1389q interfaceC1389q, int i10, final boolean z10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 14, e4(new InterfaceC0891m() { // from class: R2.S5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).b0(z10);
            }
        }));
    }

    @Override // R2.r
    public void l1(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder) {
        J1(interfaceC1389q, i10, iBinder, true);
    }

    @Override // R2.r
    public void m1(InterfaceC1389q interfaceC1389q, int i10) {
        C1281c3.g gVarK;
        if (interfaceC1389q == null || (gVarK = this.f14197c.k(interfaceC1389q.asBinder())) == null) {
            return;
        }
        T3(gVarK, i10);
    }

    @Override // R2.r
    public void n0(InterfaceC1389q interfaceC1389q, int i10, final int i11) {
        if (interfaceC1389q == null) {
            return;
        }
        if (i11 == 2 || i11 == 0 || i11 == 1) {
            U3(interfaceC1389q, i10, 15, e4(new InterfaceC0891m() { // from class: R2.J5
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((I6) obj).j(i11);
                }
            }));
        }
    }

    @Override // R2.r
    public void o1(InterfaceC1389q interfaceC1389q, int i10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 8, e4(new InterfaceC0891m() { // from class: R2.k5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).I();
            }
        }));
    }

    @Override // R2.r
    public void s1(InterfaceC1389q interfaceC1389q, int i10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 26, e4(new InterfaceC0891m() { // from class: R2.O5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).y();
            }
        }));
    }

    @Override // R2.r
    public void u0(InterfaceC1389q interfaceC1389q, int i10, final int i11) {
        if (interfaceC1389q == null || i11 < 0) {
            return;
        }
        U3(interfaceC1389q, i10, 20, f4(new b() { // from class: R2.k6
            @Override // R2.D6.b
            public final void a(I6 i12, C1281c3.g gVar) {
                i12.C(this.f15117a.R3(gVar, i12, i11));
            }
        }));
    }

    @Override // R2.r
    public void v0(InterfaceC1389q interfaceC1389q, int i10, final int i11, final int i12, IBinder iBinder) {
        if (interfaceC1389q == null || iBinder == null || i11 < 0 || i12 < i11) {
            return;
        }
        try {
            final AbstractC1937u abstractC1937uD = AbstractC0886h.d(new C1420u(), BinderC0727i.a(iBinder));
            U3(interfaceC1389q, i10, 20, g4(O3(new e() { // from class: R2.a5
                @Override // R2.D6.e
                public final Object a(D3 d10, C1281c3.g gVar, int i13) {
                    return d10.w0(gVar, abstractC1937uD);
                }
            }, new c() { // from class: R2.b5
                @Override // R2.D6.c
                public final void a(I6 i13, C1281c3.g gVar, List list) {
                    D6 d10 = this.f14923a;
                    i13.B(d10.R3(gVar, i13, i11), d10.R3(gVar, i13, i12), list);
                }
            })));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // R2.r
    public void w0(InterfaceC1389q interfaceC1389q, int i10) {
        if (interfaceC1389q == null) {
            return;
        }
        U3(interfaceC1389q, i10, 6, e4(new InterfaceC0891m() { // from class: R2.A5
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((I6) obj).u();
            }
        }));
    }

    @Override // R2.r
    public void z0(final InterfaceC1389q interfaceC1389q, int i10) {
        if (interfaceC1389q == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            D3 d10 = (D3) this.f14196b.get();
            if (d10 != null && !d10.t0()) {
                G1.Y.f1(d10.X(), new Runnable() { // from class: R2.Z4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14847q.f14197c.u(interfaceC1389q.asBinder());
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // R2.r
    public void z1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
        final T2 t2A;
        if (interfaceC1389q == null) {
            return;
        }
        if (bundle == null) {
            t2A = null;
        } else {
            try {
                t2A = T2.a(bundle);
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        I3(interfaceC1389q, i10, 50000, c4(new e() { // from class: R2.V5
            @Override // R2.D6.e
            public final Object a(D3 d10, C1281c3.g gVar, int i11) {
                T2 t10 = t2A;
                android.support.v4.media.session.b.a(d10);
                return D6.x2(t10, null, gVar, i11);
            }
        }));
    }
}
