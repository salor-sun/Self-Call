package H;

import G.A1;
import G.AbstractC0862u0;
import G.AbstractC0867w;
import G.AbstractC0873y;
import G.C0804a1;
import G.C0805b;
import G.C0827i0;
import G.C0854r1;
import G.C0855s;
import G.C0865v0;
import G.C0878z1;
import G.InterfaceC0870x;
import G.b2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f6453m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f6454n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0855s f6455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private H.a f6456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6457c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6461g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6466l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0827i0 f6458d = new C0827i0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6459e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList f6462h = b2.c(null, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6463i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6464j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6465k = -1;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(C0855s c0855s, H.a aVar) {
        this.f6455a = c0855s;
        this.f6456b = aVar;
    }

    private final void B() {
        C();
    }

    private final void C() {
        int i10 = this.f6461g;
        if (i10 > 0) {
            this.f6456b.J(i10);
            this.f6461g = 0;
        }
        if (b2.f(this.f6462h)) {
            this.f6456b.k(b2.k(this.f6462h));
            b2.a(this.f6462h);
        }
    }

    private final void D() {
        J(this, false, 1, null);
        L();
    }

    private final void E(boolean z10) {
        I(z10);
    }

    static /* synthetic */ void F(b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        bVar.E(z10);
    }

    private final void G(int i10, int i11, int i12) {
        B();
        this.f6456b.v(i10, i11, i12);
    }

    private final void H() {
        int i10 = this.f6466l;
        if (i10 > 0) {
            int i11 = this.f6463i;
            if (i11 >= 0) {
                K(i11, i10);
                this.f6463i = -1;
            } else {
                G(this.f6465k, this.f6464j, i10);
                this.f6464j = -1;
                this.f6465k = -1;
            }
            this.f6466l = 0;
        }
    }

    private final void I(boolean z10) {
        int iU = z10 ? r().u() : r().k();
        int i10 = iU - this.f6460f;
        if (!(i10 >= 0)) {
            AbstractC0867w.t("Tried to seek backward");
        }
        if (i10 > 0) {
            this.f6456b.e(i10);
            this.f6460f = iU;
        }
    }

    static /* synthetic */ void J(b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        bVar.I(z10);
    }

    private final void K(int i10, int i11) {
        B();
        this.f6456b.z(i10, i11);
    }

    private final void l(C0805b c0805b) {
        F(this, false, 1, null);
        this.f6456b.p(c0805b);
        this.f6457c = true;
    }

    private final void m() {
        if (this.f6457c || !this.f6459e) {
            return;
        }
        F(this, false, 1, null);
        this.f6456b.q();
        this.f6457c = true;
    }

    private final C0878z1 r() {
        return this.f6455a.O0();
    }

    public final void A() {
        H();
        if (b2.f(this.f6462h)) {
            b2.i(this.f6462h);
        } else {
            this.f6461g++;
        }
    }

    public final void L() {
        C0878z1 c0878z1R;
        int iU;
        if (r().x() <= 0 || this.f6458d.f(-2) == (iU = (c0878z1R = r()).u())) {
            return;
        }
        m();
        if (iU > 0) {
            C0805b c0805bA = c0878z1R.a(iU);
            this.f6458d.h(iU);
            l(c0805bA);
        }
    }

    public final void M() {
        C();
        if (this.f6457c) {
            W();
            k();
        }
    }

    public final void N(C0854r1 c0854r1) {
        this.f6456b.w(c0854r1);
    }

    public final void O(C0804a1 c0804a1) {
        this.f6456b.x(c0804a1);
    }

    public final void P() {
        D();
        this.f6456b.y();
        this.f6460f += r().p();
    }

    public final void Q(int i10, int i11) {
        if (i11 > 0) {
            if (!(i10 >= 0)) {
                AbstractC0867w.t("Invalid remove index " + i10);
            }
            if (this.f6463i == i10) {
                this.f6466l += i11;
                return;
            }
            H();
            this.f6463i = i10;
            this.f6466l = i11;
        }
    }

    public final void R() {
        this.f6456b.A();
    }

    public final void S() {
        this.f6457c = false;
        this.f6458d.a();
        this.f6460f = 0;
        this.f6459e = true;
        this.f6461g = 0;
        b2.a(this.f6462h);
        this.f6463i = -1;
        this.f6464j = -1;
        this.f6465k = -1;
        this.f6466l = 0;
    }

    public final void T(H.a aVar) {
        this.f6456b = aVar;
    }

    public final void U(boolean z10) {
        this.f6459e = z10;
    }

    public final void V(p012ab.a aVar) {
        this.f6456b.B(aVar);
    }

    public final void W() {
        this.f6456b.C();
    }

    public final void X(C0804a1 c0804a1) {
        this.f6456b.D(c0804a1);
    }

    public final void Y(int i10) {
        if (i10 > 0) {
            D();
            this.f6456b.E(i10);
        }
    }

    public final void Z(Object obj, C0805b c0805b, int i10) {
        this.f6456b.F(obj, c0805b, i10);
    }

    public final void a(C0805b c0805b, Object obj) {
        this.f6456b.f(c0805b, obj);
    }

    public final void a0(Object obj) {
        F(this, false, 1, null);
        this.f6456b.G(obj);
    }

    public final void b(List list, O.i iVar) {
        this.f6456b.g(list, iVar);
    }

    public final void b0(Object obj, Function2 function2) {
        B();
        this.f6456b.H(obj, function2);
    }

    public final void c(AbstractC0862u0 abstractC0862u0, AbstractC0873y abstractC0873y, C0865v0 c0865v0, C0865v0 c0865v1) {
        this.f6456b.h(abstractC0862u0, abstractC0873y, c0865v0, c0865v1);
    }

    public final void c0(Object obj, int i10) {
        E(true);
        this.f6456b.I(obj, i10);
    }

    public final void d() {
        F(this, false, 1, null);
        this.f6456b.i();
    }

    public final void d0(Object obj) {
        B();
        this.f6456b.K(obj);
    }

    public final void e(O.i iVar, C0805b c0805b) {
        C();
        this.f6456b.j(iVar, c0805b);
    }

    public final void f(Function1 function1, InterfaceC0870x interfaceC0870x) {
        this.f6456b.l(function1, interfaceC0870x);
    }

    public final void g() {
        int iU = r().u();
        if (!(this.f6458d.f(-1) <= iU)) {
            AbstractC0867w.t("Missed recording an endGroup");
        }
        if (this.f6458d.f(-1) == iU) {
            F(this, false, 1, null);
            this.f6458d.g();
            this.f6456b.m();
        }
    }

    public final void h() {
        this.f6456b.n();
        this.f6460f = 0;
    }

    public final void i() {
        H();
    }

    public final void j(C0804a1 c0804a1) {
        this.f6456b.o(c0804a1);
    }

    public final void k() {
        if (this.f6457c) {
            F(this, false, 1, null);
            F(this, false, 1, null);
            this.f6456b.m();
            this.f6457c = false;
        }
    }

    public final void n() {
        C();
        if (this.f6458d.f5838b == 0) {
            return;
        }
        AbstractC0867w.t("Missed recording an endGroup()");
    }

    public final H.a o() {
        return this.f6456b;
    }

    public final boolean p() {
        return this.f6459e;
    }

    public final boolean q() {
        return r().u() - this.f6460f < 0;
    }

    public final void s(H.a aVar, O.i iVar) {
        this.f6456b.r(aVar, iVar);
    }

    public final void t(C0805b c0805b, A1 a10) {
        C();
        D();
        H();
        this.f6456b.s(c0805b, a10);
    }

    public final void u(C0805b c0805b, A1 a10, c cVar) {
        C();
        D();
        H();
        this.f6456b.t(c0805b, a10, cVar);
    }

    public final void v(int i10) {
        D();
        this.f6456b.u(i10);
    }

    public final void w(Object obj) {
        H();
        b2.j(this.f6462h, obj);
    }

    public final void x(int i10, int i11, int i12) {
        if (i12 > 0) {
            int i13 = this.f6466l;
            if (i13 > 0 && this.f6464j == i10 - i13 && this.f6465k == i11 - i13) {
                this.f6466l = i13 + i12;
                return;
            }
            H();
            this.f6464j = i10;
            this.f6465k = i11;
            this.f6466l = i12;
        }
    }

    public final void y(int i10) {
        this.f6460f += i10 - r().k();
    }

    public final void z(int i10) {
        this.f6460f = i10;
    }
}
