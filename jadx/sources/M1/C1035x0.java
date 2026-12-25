package M1;

import D1.C0720b;
import D1.C0733o;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.C0898u;
import G1.InterfaceC0887i;
import L1.C0965b;
import L1.C0966c;
import N1.InterfaceC1179z;
import Z1.C1614y;
import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.exoplayer.C1851s;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1938v;
import p023b8.AbstractC1940x;

/* JADX INFO: renamed from: M1.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1035x0 implements InterfaceC0978a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0887i f9485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D1.V.b f9486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D1.V.d f9487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f9488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray f9489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0898u f9490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private D1.N f9491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private G1.r f9492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9493i;

    /* JADX INFO: renamed from: M1.x0$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D1.V.b f9494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AbstractC1937u f9495b = AbstractC1937u.F();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AbstractC1938v f9496c = AbstractC1938v.l();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Z1.D.b f9497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Z1.D.b f9498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Z1.D.b f9499f;

        public a(D1.V.b bVar) {
            this.f9494a = bVar;
        }

        private void b(AbstractC1938v.a aVar, Z1.D.b bVar, D1.V v10) {
            if (bVar == null) {
                return;
            }
            if (v10.f(bVar.f19094a) != -1) {
                aVar.f(bVar, v10);
                return;
            }
            D1.V v11 = (D1.V) this.f9496c.get(bVar);
            if (v11 != null) {
                aVar.f(bVar, v11);
            }
        }

        private static Z1.D.b c(D1.N n10, AbstractC1937u abstractC1937u, Z1.D.b bVar, D1.V.b bVar2) {
            D1.V vS = n10.S();
            int iE0 = n10.e0();
            Object objQ = vS.u() ? null : vS.q(iE0);
            int iE = (n10.o() || vS.u()) ? -1 : vS.j(iE0, bVar2).e(G1.Y.U0(n10.H0()) - bVar2.o());
            for (int i10 = 0; i10 < abstractC1937u.size(); i10++) {
                Z1.D.b bVar3 = (Z1.D.b) abstractC1937u.get(i10);
                if (i(bVar3, objQ, n10.o(), n10.P(), n10.l0(), iE)) {
                    return bVar3;
                }
            }
            if (abstractC1937u.isEmpty() && bVar != null && i(bVar, objQ, n10.o(), n10.P(), n10.l0(), iE)) {
                return bVar;
            }
            return null;
        }

        private static boolean i(Z1.D.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (!bVar.f19094a.equals(obj)) {
                return false;
            }
            if (z10 && bVar.f19095b == i10 && bVar.f19096c == i11) {
                return true;
            }
            return !z10 && bVar.f19095b == -1 && bVar.f19098e == i12;
        }

        private void m(D1.V v10) {
            AbstractC1938v.a aVarA = AbstractC1938v.a();
            if (this.f9495b.isEmpty()) {
                b(aVarA, this.f9498e, v10);
                if (!Objects.equals(this.f9499f, this.f9498e)) {
                    b(aVarA, this.f9499f, v10);
                }
                if (!Objects.equals(this.f9497d, this.f9498e) && !Objects.equals(this.f9497d, this.f9499f)) {
                    b(aVarA, this.f9497d, v10);
                }
            } else {
                for (int i10 = 0; i10 < this.f9495b.size(); i10++) {
                    b(aVarA, (Z1.D.b) this.f9495b.get(i10), v10);
                }
                if (!this.f9495b.contains(this.f9497d)) {
                    b(aVarA, this.f9497d, v10);
                }
            }
            this.f9496c = aVarA.c();
        }

        public Z1.D.b d() {
            return this.f9497d;
        }

        public Z1.D.b e() {
            if (this.f9495b.isEmpty()) {
                return null;
            }
            return (Z1.D.b) AbstractC1940x.d(this.f9495b);
        }

        public D1.V f(Z1.D.b bVar) {
            return (D1.V) this.f9496c.get(bVar);
        }

        public Z1.D.b g() {
            return this.f9498e;
        }

        public Z1.D.b h() {
            return this.f9499f;
        }

        public void j(D1.N n10) {
            this.f9497d = c(n10, this.f9495b, this.f9498e, this.f9494a);
        }

        public void k(List list, Z1.D.b bVar, D1.N n10) {
            this.f9495b = AbstractC1937u.z(list);
            if (!list.isEmpty()) {
                this.f9498e = (Z1.D.b) list.get(0);
                this.f9499f = (Z1.D.b) AbstractC0879a.e(bVar);
            }
            if (this.f9497d == null) {
                this.f9497d = c(n10, this.f9495b, this.f9498e, this.f9494a);
            }
            m(n10.S());
        }

        public void l(D1.N n10) {
            this.f9497d = c(n10, this.f9495b, this.f9498e, this.f9494a);
            m(n10.S());
        }
    }

    public C1035x0(InterfaceC0887i interfaceC0887i) {
        this.f9485a = (InterfaceC0887i) AbstractC0879a.e(interfaceC0887i);
        this.f9490f = new C0898u(G1.Y.b0(), interfaceC0887i, new C0898u.b() { // from class: M1.s
            @Override // G1.C0898u.b
            public final void a(Object obj, D1.r rVar) {
                C1035x0.N1((InterfaceC0981b) obj, rVar);
            }
        });
        D1.V.b bVar = new D1.V.b();
        this.f9486b = bVar;
        this.f9487c = new D1.V.d();
        this.f9488d = new a(bVar);
        this.f9489e = new SparseArray();
    }

    public static /* synthetic */ void B0(InterfaceC0981b.a aVar, int i10, InterfaceC0981b interfaceC0981b) {
        interfaceC0981b.U(aVar);
        interfaceC0981b.J(aVar, i10);
    }

    public static /* synthetic */ void D0(InterfaceC0981b.a aVar, String str, long j10, long j11, InterfaceC0981b interfaceC0981b) {
        interfaceC0981b.x0(aVar, str, j10);
        interfaceC0981b.O(aVar, str, j11, j10);
    }

    public static /* synthetic */ void M0(InterfaceC0981b.a aVar, D1.i0 i0Var, InterfaceC0981b interfaceC0981b) {
        interfaceC0981b.h0(aVar, i0Var);
        interfaceC0981b.I(aVar, i0Var.f3232a, i0Var.f3233b, 0, i0Var.f3235d);
    }

    public static /* synthetic */ void N0(InterfaceC0981b.a aVar, C1614y c1614y, Z1.B b10, int i10, InterfaceC0981b interfaceC0981b) {
        interfaceC0981b.d(aVar, c1614y, b10);
        interfaceC0981b.z0(aVar, c1614y, b10, i10);
    }

    public static /* synthetic */ void N1(InterfaceC0981b interfaceC0981b, D1.r rVar) {
    }

    private InterfaceC0981b.a U1(Z1.D.b bVar) {
        AbstractC0879a.e(this.f9491g);
        D1.V vF = bVar == null ? null : this.f9488d.f(bVar);
        if (bVar != null && vF != null) {
            return T1(vF, vF.l(bVar.f19094a, this.f9486b).f2994c, bVar);
        }
        int iW0 = this.f9491g.w0();
        D1.V vS = this.f9491g.S();
        if (iW0 >= vS.t()) {
            vS = D1.V.f2983a;
        }
        return T1(vS, iW0, null);
    }

    private InterfaceC0981b.a V1() {
        return U1(this.f9488d.e());
    }

    private InterfaceC0981b.a W1(int i10, Z1.D.b bVar) {
        AbstractC0879a.e(this.f9491g);
        if (bVar != null) {
            return this.f9488d.f(bVar) != null ? U1(bVar) : T1(D1.V.f2983a, i10, bVar);
        }
        D1.V vS = this.f9491g.S();
        if (i10 >= vS.t()) {
            vS = D1.V.f2983a;
        }
        return T1(vS, i10, null);
    }

    public static /* synthetic */ void X0(InterfaceC0981b.a aVar, String str, long j10, long j11, InterfaceC0981b interfaceC0981b) {
        interfaceC0981b.e(aVar, str, j10);
        interfaceC0981b.f0(aVar, str, j11, j10);
    }

    private InterfaceC0981b.a X1() {
        return U1(this.f9488d.g());
    }

    private InterfaceC0981b.a Y1() {
        return U1(this.f9488d.h());
    }

    private InterfaceC0981b.a Z1(D1.L l10) {
        Z1.D.b bVar;
        return (!(l10 instanceof C1851s) || (bVar = ((C1851s) l10).f25215E) == null) ? S1() : U1(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a2() {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 1028, new C0898u.a() { // from class: M1.N
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).c(aVarS1);
            }
        });
        this.f9490f.i();
    }

    public static /* synthetic */ void e1(InterfaceC0981b.a aVar, boolean z10, InterfaceC0981b interfaceC0981b) {
        interfaceC0981b.z(aVar, z10);
        interfaceC0981b.E(aVar, z10);
    }

    public static /* synthetic */ void n1(InterfaceC0981b.a aVar, int i10, D1.N.e eVar, D1.N.e eVar2, InterfaceC0981b interfaceC0981b) {
        interfaceC0981b.q0(aVar, i10);
        interfaceC0981b.X(aVar, eVar, eVar2, i10);
    }

    @Override // M1.InterfaceC0978a
    public final void A(final int i10, final long j10, final long j11) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1011, new C0898u.a() { // from class: M1.m0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).g0(aVarY1, i10, j10, j11);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void B(final C0965b c0965b) {
        final InterfaceC0981b.a aVarX1 = X1();
        b2(aVarX1, 1013, new C0898u.a() { // from class: M1.X
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).i0(aVarX1, c0965b);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void C(final long j10, final int i10) {
        final InterfaceC0981b.a aVarX1 = X1();
        b2(aVarX1, 1021, new C0898u.a() { // from class: M1.U
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).m0(aVarX1, j10, i10);
            }
        });
    }

    @Override // D1.N.d
    public final void D(final int i10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 6, new C0898u.a() { // from class: M1.k
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).M(aVarS1, i10);
            }
        });
    }

    @Override // D1.N.d
    public final void F(final D1.N.e eVar, final D1.N.e eVar2, final int i10) {
        if (i10 == 1) {
            this.f9493i = false;
        }
        this.f9488d.j((D1.N) AbstractC0879a.e(this.f9491g));
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 11, new C0898u.a() { // from class: M1.z
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                C1035x0.n1(aVarS1, i10, eVar, eVar2, (InterfaceC0981b) obj);
            }
        });
    }

    @Override // Z1.L
    public final void G(int i10, Z1.D.b bVar, final Z1.B b10) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1004, new C0898u.a() { // from class: M1.G
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).y(aVarW1, b10);
            }
        });
    }

    @Override // D1.N.d
    public final void H(final int i10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 4, new C0898u.a() { // from class: M1.u
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).Y(aVarS1, i10);
            }
        });
    }

    @Override // D1.N.d
    public void I(final D1.N.b bVar) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 13, new C0898u.a() { // from class: M1.r0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).u0(aVarS1, bVar);
            }
        });
    }

    @Override // d2.d.a
    public final void J(final int i10, final long j10, final long j11) {
        final InterfaceC0981b.a aVarV1 = V1();
        b2(aVarV1, 1006, new C0898u.a() { // from class: M1.l0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).v0(aVarV1, i10, j10, j11);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void K() {
        if (this.f9493i) {
            return;
        }
        final InterfaceC0981b.a aVarS1 = S1();
        this.f9493i = true;
        b2(aVarS1, -1, new C0898u.a() { // from class: M1.x
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).R(aVarS1);
            }
        });
    }

    @Override // D1.N.d
    public final void L(final boolean z10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 9, new C0898u.a() { // from class: M1.E
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).Z(aVarS1, z10);
            }
        });
    }

    @Override // D1.N.d
    public final void M(D1.V v10, final int i10) {
        this.f9488d.l((D1.N) AbstractC0879a.e(this.f9491g));
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 0, new C0898u.a() { // from class: M1.u0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).k0(aVarS1, i10);
            }
        });
    }

    @Override // Q1.t
    public final void N(int i10, Z1.D.b bVar) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1025, new C0898u.a() { // from class: M1.o0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).d0(aVarW1);
            }
        });
    }

    @Override // D1.N.d
    public void O(final int i10, final boolean z10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 30, new C0898u.a() { // from class: M1.o
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).o0(aVarS1, i10, z10);
            }
        });
    }

    @Override // D1.N.d
    public final void P(final D1.L l10) {
        final InterfaceC0981b.a aVarZ1 = Z1(l10);
        b2(aVarZ1, 10, new C0898u.a() { // from class: M1.t
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).L(aVarZ1, l10);
            }
        });
    }

    @Override // D1.N.d
    public void Q(final long j10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 16, new C0898u.a() { // from class: M1.I
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).f(aVarS1, j10);
            }
        });
    }

    @Override // Z1.L
    public final void R(int i10, Z1.D.b bVar, final C1614y c1614y, final Z1.B b10, final IOException iOException, final boolean z10) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1003, new C0898u.a() { // from class: M1.Q
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).c0(aVarW1, c1614y, b10, iOException, z10);
            }
        });
    }

    protected final InterfaceC0981b.a S1() {
        return U1(this.f9488d.d());
    }

    @Override // M1.InterfaceC0978a
    public void T(InterfaceC0981b interfaceC0981b) {
        AbstractC0879a.e(interfaceC0981b);
        this.f9490f.c(interfaceC0981b);
    }

    protected final InterfaceC0981b.a T1(D1.V v10, int i10, Z1.D.b bVar) {
        Z1.D.b bVar2 = v10.u() ? null : bVar;
        long jE = this.f9485a.e();
        boolean z10 = v10.equals(this.f9491g.S()) && i10 == this.f9491g.w0();
        long jC = 0;
        if (bVar2 == null || !bVar2.b()) {
            if (z10) {
                jC = this.f9491g.q0();
            } else if (!v10.u()) {
                jC = v10.r(i10, this.f9487c).c();
            }
        } else if (z10 && this.f9491g.P() == bVar2.f19095b && this.f9491g.l0() == bVar2.f19096c) {
            jC = this.f9491g.H0();
        }
        return new InterfaceC0981b.a(jE, v10, i10, bVar2, jC, this.f9491g.S(), this.f9491g.w0(), this.f9488d.d(), this.f9491g.H0(), this.f9491g.q());
    }

    @Override // Q1.t
    public final void U(int i10, Z1.D.b bVar) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1026, new C0898u.a() { // from class: M1.n0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).a0(aVarW1);
            }
        });
    }

    @Override // D1.N.d
    public final void V(final D1.A a10, final int i10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 1, new C0898u.a() { // from class: M1.v0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).g(aVarS1, a10, i10);
            }
        });
    }

    @Override // D1.N.d
    public final void W(final int i10, final int i11) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 24, new C0898u.a() { // from class: M1.F
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).j0(aVarY1, i10, i11);
            }
        });
    }

    @Override // D1.N.d
    public final void X(final C0720b c0720b) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 20, new C0898u.a() { // from class: M1.g
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).s(aVarY1, c0720b);
            }
        });
    }

    @Override // D1.N.d
    public void Y(final D1.G g10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 14, new C0898u.a() { // from class: M1.J
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).l0(aVarS1, g10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void Z(List list, Z1.D.b bVar) {
        this.f9488d.k(list, bVar, (D1.N) AbstractC0879a.e(this.f9491g));
    }

    @Override // M1.InterfaceC0978a
    public void a() {
        ((G1.r) AbstractC0879a.i(this.f9492h)).i(new Runnable() { // from class: M1.A
            @Override // java.lang.Runnable
            public final void run() {
                this.f9267q.a2();
            }
        });
    }

    @Override // D1.N.d
    public void a0(final C0733o c0733o) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 29, new C0898u.a() { // from class: M1.v
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).x(aVarS1, c0733o);
            }
        });
    }

    @Override // D1.N.d
    public final void b(final D1.i0 i0Var) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 25, new C0898u.a() { // from class: M1.d0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                C1035x0.M0(aVarY1, i0Var, (InterfaceC0981b) obj);
            }
        });
    }

    @Override // D1.N.d
    public void b0(final D1.a0 a0Var) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 19, new C0898u.a() { // from class: M1.M
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).t(aVarS1, a0Var);
            }
        });
    }

    protected final void b2(InterfaceC0981b.a aVar, int i10, C0898u.a aVar2) {
        this.f9489e.put(i10, aVar);
        this.f9490f.k(i10, aVar2);
    }

    @Override // D1.N.d
    public final void c(final int i10) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 21, new C0898u.a() { // from class: M1.c0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).B(aVarY1, i10);
            }
        });
    }

    @Override // D1.N.d
    public void c0(final D1.e0 e0Var) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 2, new C0898u.a() { // from class: M1.n
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).A(aVarS1, e0Var);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public void d(final InterfaceC1179z.a aVar) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1032, new C0898u.a() { // from class: M1.q0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).G(aVarY1, aVar);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public void e(final InterfaceC1179z.a aVar) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1031, new C0898u.a() { // from class: M1.t0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).b(aVarY1, aVar);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public void e0(final D1.N n10, Looper looper) {
        AbstractC0879a.g(this.f9491g == null || this.f9488d.f9495b.isEmpty());
        this.f9491g = (D1.N) AbstractC0879a.e(n10);
        this.f9492h = this.f9485a.d(looper, null);
        this.f9490f = this.f9490f.e(looper, new C0898u.b() { // from class: M1.e
            @Override // G1.C0898u.b
            public final void a(Object obj, D1.r rVar) {
                InterfaceC0981b interfaceC0981b = (InterfaceC0981b) obj;
                interfaceC0981b.i(n10, new InterfaceC0981b.C0146b(rVar, this.f9400a.f9489e));
            }
        });
    }

    @Override // D1.N.d
    public final void f(final boolean z10) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 23, new C0898u.a() { // from class: M1.s0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).m(aVarY1, z10);
            }
        });
    }

    @Override // D1.N.d
    public final void f0(final boolean z10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 3, new C0898u.a() { // from class: M1.V
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                C1035x0.e1(aVarS1, z10, (InterfaceC0981b) obj);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void g(final Exception exc) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1014, new C0898u.a() { // from class: M1.k0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).o(aVarY1, exc);
            }
        });
    }

    @Override // D1.N.d
    public void g0(final D1.G g10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 15, new C0898u.a() { // from class: M1.w
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).w0(aVarS1, g10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void h(final String str) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1019, new C0898u.a() { // from class: M1.l
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).N(aVarY1, str);
            }
        });
    }

    @Override // Z1.L
    public final void h0(int i10, Z1.D.b bVar, final Z1.B b10) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1005, new C0898u.a() { // from class: M1.i0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).w(aVarW1, b10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void i(final C0965b c0965b) {
        final InterfaceC0981b.a aVarX1 = X1();
        b2(aVarX1, 1020, new C0898u.a() { // from class: M1.H
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).r0(aVarX1, c0965b);
            }
        });
    }

    @Override // Z1.L
    public final void i0(int i10, Z1.D.b bVar, final C1614y c1614y, final Z1.B b10) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1002, new C0898u.a() { // from class: M1.W
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).F(aVarW1, c1614y, b10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void j(final String str, final long j10, final long j11) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1016, new C0898u.a() { // from class: M1.D
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                C1035x0.X0(aVarY1, str, j11, j10, (InterfaceC0981b) obj);
            }
        });
    }

    @Override // Z1.L
    public final void j0(int i10, Z1.D.b bVar, final C1614y c1614y, final Z1.B b10) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1001, new C0898u.a() { // from class: M1.a0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).D(aVarW1, c1614y, b10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void k(final String str) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1012, new C0898u.a() { // from class: M1.g0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).H(aVarY1, str);
            }
        });
    }

    @Override // D1.N.d
    public final void k0(final float f10) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 22, new C0898u.a() { // from class: M1.w0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).C(aVarY1, f10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void l(final String str, final long j10, final long j11) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1008, new C0898u.a() { // from class: M1.j
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                C1035x0.D0(aVarY1, str, j11, j10, (InterfaceC0981b) obj);
            }
        });
    }

    @Override // Q1.t
    public final void l0(int i10, Z1.D.b bVar) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1023, new C0898u.a() { // from class: M1.p0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).p(aVarW1);
            }
        });
    }

    @Override // D1.N.d
    public void m(final F1.e eVar) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 27, new C0898u.a() { // from class: M1.y
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).C0(aVarS1, eVar);
            }
        });
    }

    @Override // D1.N.d
    public void m0(final D1.L l10) {
        final InterfaceC0981b.a aVarZ1 = Z1(l10);
        b2(aVarZ1, 10, new C0898u.a() { // from class: M1.m
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).A0(aVarZ1, l10);
            }
        });
    }

    @Override // D1.N.d
    public void n(final List list) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 27, new C0898u.a() { // from class: M1.r
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).l(aVarS1, list);
            }
        });
    }

    @Override // Q1.t
    public final void n0(int i10, Z1.D.b bVar, final Exception exc) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, new C0898u.a() { // from class: M1.Z
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).K(aVarW1, exc);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void o(final long j10) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1010, new C0898u.a() { // from class: M1.S
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).h(aVarY1, j10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public void o0(final int i10, final int i11, final boolean z10) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1033, new C0898u.a() { // from class: M1.q
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).n(aVarY1, i10, i11, z10);
            }
        });
    }

    @Override // D1.N.d
    public final void p(final D1.M m10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 12, new C0898u.a() { // from class: M1.c
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).k(aVarS1, m10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void q(final Exception exc) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1030, new C0898u.a() { // from class: M1.d
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).V(aVarY1, exc);
            }
        });
    }

    @Override // D1.N.d
    public final void q0(final boolean z10, final int i10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, -1, new C0898u.a() { // from class: M1.f
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).y0(aVarS1, z10, i10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void r(final C0965b c0965b) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1007, new C0898u.a() { // from class: M1.O
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).t0(aVarY1, c0965b);
            }
        });
    }

    @Override // Z1.L
    public final void r0(int i10, Z1.D.b bVar, final C1614y c1614y, final Z1.B b10, final int i11) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1000, new C0898u.a() { // from class: M1.K
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                C1035x0.N0(aVarW1, c1614y, b10, i11, (InterfaceC0981b) obj);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void s(final C0739v c0739v, final C0966c c0966c) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1017, new C0898u.a() { // from class: M1.b0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).T(aVarY1, c0739v, c0966c);
            }
        });
    }

    @Override // D1.N.d
    public void s0(final long j10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 17, new C0898u.a() { // from class: M1.P
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).B0(aVarS1, j10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void t(final int i10, final long j10) {
        final InterfaceC0981b.a aVarX1 = X1();
        b2(aVarX1, 1018, new C0898u.a() { // from class: M1.T
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).j(aVarX1, i10, j10);
            }
        });
    }

    @Override // Q1.t
    public final void t0(int i10, Z1.D.b bVar) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1027, new C0898u.a() { // from class: M1.j0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).r(aVarW1);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void u(final C0739v c0739v, final C0966c c0966c) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1009, new C0898u.a() { // from class: M1.e0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).b0(aVarY1, c0739v, c0966c);
            }
        });
    }

    @Override // Q1.t
    public final void u0(int i10, Z1.D.b bVar, final int i11) {
        final InterfaceC0981b.a aVarW1 = W1(i10, bVar);
        b2(aVarW1, 1022, new C0898u.a() { // from class: M1.Y
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                C1035x0.B0(aVarW1, i11, (InterfaceC0981b) obj);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void v(final Object obj, final long j10) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 26, new C0898u.a() { // from class: M1.h0
            @Override // G1.C0898u.a
            public final void c(Object obj2) {
                ((InterfaceC0981b) obj2).e0(aVarY1, obj, j10);
            }
        });
    }

    @Override // D1.N.d
    public void v0(final long j10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 18, new C0898u.a() { // from class: M1.L
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).q(aVarS1, j10);
            }
        });
    }

    @Override // D1.N.d
    public final void w(final int i10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 8, new C0898u.a() { // from class: M1.B
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).W(aVarS1, i10);
            }
        });
    }

    @Override // D1.N.d
    public final void w0(final boolean z10, final int i10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 5, new C0898u.a() { // from class: M1.p
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).S(aVarS1, z10, i10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void x(final Exception exc) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1029, new C0898u.a() { // from class: M1.C
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).a(aVarY1, exc);
            }
        });
    }

    @Override // D1.N.d
    public void x0(final boolean z10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 7, new C0898u.a() { // from class: M1.i
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).u(aVarS1, z10);
            }
        });
    }

    @Override // M1.InterfaceC0978a
    public final void y(final C0965b c0965b) {
        final InterfaceC0981b.a aVarY1 = Y1();
        b2(aVarY1, 1015, new C0898u.a() { // from class: M1.f0
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).n0(aVarY1, c0965b);
            }
        });
    }

    @Override // D1.N.d
    public final void z(final D1.H h10) {
        final InterfaceC0981b.a aVarS1 = S1();
        b2(aVarS1, 28, new C0898u.a() { // from class: M1.h
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((InterfaceC0981b) obj).v(aVarS1, h10);
            }
        });
    }

    @Override // D1.N.d
    public void S() {
    }

    @Override // D1.N.d
    public void E(boolean z10) {
    }

    @Override // D1.N.d
    public void d0(int i10) {
    }

    @Override // D1.N.d
    public void p0(D1.N n10, D1.N.c cVar) {
    }
}
