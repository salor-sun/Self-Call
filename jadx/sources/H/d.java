package H;

import G.A1;
import G.AbstractC0867w;
import G.AbstractC0873y;
import G.C0804a1;
import G.C0805b;
import G.C0854r1;
import G.C0865v0;
import G.D1;
import G.E0;
import G.InterfaceC0811d;
import G.InterfaceC0849p1;
import G.InterfaceC0870x;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6470b;

    public static final class A extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A f6471c = new A();

        /* JADX WARN: Illegal instructions before constructor call */
        private A() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            interfaceC0849p1.h((p012ab.a) eVar.a(t.a(0)));
        }
    }

    public static final class B extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final B f6472c = new B();

        /* JADX WARN: Illegal instructions before constructor call */
        private B() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            d10.U0();
        }
    }

    public static final class C extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C f6473c = new C();

        /* JADX WARN: Illegal instructions before constructor call */
        private C() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            interfaceC0849p1.f((C0804a1) eVar.a(t.a(0)));
        }
    }

    public static final class D extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final D f6474c = new D();

        private D() {
            super(1, 0, 2, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            int i10 = eVar.getInt(0);
            int iA0 = d10.a0();
            int iA1 = d10.a1(iA0);
            int iZ0 = d10.Z0(iA0);
            for (int iMax = Math.max(iA1, iZ0 - i10); iMax < iZ0; iMax++) {
                Object obj = d10.f5639c[d10.P(iMax)];
                if (obj instanceof C0854r1) {
                    interfaceC0849p1.b((C0854r1) obj);
                } else if (obj instanceof C0804a1) {
                    ((C0804a1) obj).A();
                }
            }
            d10.h1(i10);
        }
    }

    public static final class E extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final E f6475c = new E();

        private E() {
            super(1, 2, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            Object objA = eVar.a(t.a(0));
            C0805b c0805b = (C0805b) eVar.a(t.a(1));
            int i10 = eVar.getInt(0);
            if (objA instanceof C0854r1) {
                interfaceC0849p1.g((C0854r1) objA);
            }
            Object objQ0 = d10.Q0(d10.C(c0805b), i10, objA);
            if (objQ0 instanceof C0854r1) {
                interfaceC0849p1.b((C0854r1) objQ0);
            } else if (objQ0 instanceof C0804a1) {
                ((C0804a1) objQ0).A();
            }
        }
    }

    public static final class F extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final F f6476c = new F();

        /* JADX WARN: Illegal instructions before constructor call */
        private F() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            d10.l1(eVar.a(t.a(0)));
        }
    }

    public static final class G extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G f6477c = new G();

        private G() {
            super(0, 2, 1, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            interfaceC0811d.d((Function2) eVar.a(t.a(1)), eVar.a(t.a(0)));
        }
    }

    public static final class H extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final H f6478c = new H();

        /* JADX WARN: Illegal instructions before constructor call */
        private H() {
            int i10 = 1;
            super(i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            Object objA = eVar.a(t.a(0));
            int i10 = eVar.getInt(0);
            if (objA instanceof C0854r1) {
                interfaceC0849p1.g((C0854r1) objA);
            }
            Object objQ0 = d10.Q0(d10.Z(), i10, objA);
            if (objQ0 instanceof C0854r1) {
                interfaceC0849p1.b((C0854r1) objQ0);
            } else if (objQ0 instanceof C0804a1) {
                ((C0804a1) objQ0).A();
            }
        }
    }

    public static final class I extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final I f6479c = new I();

        private I() {
            super(1, 0, 2, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            int i10 = eVar.getInt(0);
            for (int i11 = 0; i11 < i10; i11++) {
                interfaceC0811d.k();
            }
        }
    }

    public static final class J extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final J f6480c = new J();

        /* JADX WARN: Illegal instructions before constructor call */
        private J() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            interfaceC0811d.i();
        }
    }

    /* JADX INFO: renamed from: H.d$a, reason: case insensitive filesystem */
    public static final class C0904a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0904a f6481c = new C0904a();

        private C0904a() {
            super(1, 0, 2, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            d10.A(eVar.getInt(0));
        }
    }

    /* JADX INFO: renamed from: H.d$b, reason: case insensitive filesystem */
    public static final class C0905b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0905b f6482c = new C0905b();

        private C0905b() {
            super(0, 2, 1, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            C0805b c0805b = (C0805b) eVar.a(t.a(0));
            Object objA = eVar.a(t.a(1));
            if (objA instanceof C0854r1) {
                interfaceC0849p1.g((C0854r1) objA);
            }
            d10.D(c0805b, objA);
        }
    }

    /* JADX INFO: renamed from: H.d$c, reason: case insensitive filesystem */
    public static final class C0906c extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0906c f6483c = new C0906c();

        private C0906c() {
            super(0, 2, 1, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            O.i iVar = (O.i) eVar.a(t.a(1));
            int iA = iVar != null ? iVar.a() : 0;
            a aVar = (a) eVar.a(t.a(0));
            if (iA > 0) {
                interfaceC0811d = new E0(interfaceC0811d, iA);
            }
            aVar.b(interfaceC0811d, d10, interfaceC0849p1, fVar != null ? h.k(fVar, d10) : null);
        }
    }

    /* JADX INFO: renamed from: H.d$d, reason: collision with other inner class name */
    public static final class C0083d extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0083d f6484c = new C0083d();

        private C0083d() {
            super(0, 2, 1, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            int iA = ((O.i) eVar.a(t.a(0))).a();
            List list = (List) eVar.a(t.a(1));
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = list.get(i10);
                p026bb.n.e(interfaceC0811d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int i11 = iA + i10;
                interfaceC0811d.g(i11, obj);
                interfaceC0811d.e(i11, obj);
            }
        }
    }

    /* JADX INFO: renamed from: H.d$e, reason: case insensitive filesystem */
    public static final class C0907e extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0907e f6485c = new C0907e();

        private C0907e() {
            super(0, 4, 1, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            C0865v0 c0865v0 = (C0865v0) eVar.a(t.a(2));
            AbstractC0873y abstractC0873y = (AbstractC0873y) eVar.a(t.a(1));
            abstractC0873y.n(c0865v0);
            AbstractC0867w.u("Could not resolve state for movable content");
            throw new Ma.g();
        }
    }

    /* JADX INFO: renamed from: H.d$f, reason: case insensitive filesystem */
    public static final class C0908f extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0908f f6486c = new C0908f();

        /* JADX WARN: Illegal instructions before constructor call */
        private C0908f() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            AbstractC0867w.v(d10, interfaceC0849p1);
        }
    }

    /* JADX INFO: renamed from: H.d$g, reason: case insensitive filesystem */
    public static final class C0909g extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0909g f6487c = new C0909g();

        private C0909g() {
            super(0, 2, 1, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            O.i iVar = (O.i) eVar.a(t.a(0));
            C0805b c0805b = (C0805b) eVar.a(t.a(1));
            p026bb.n.e(interfaceC0811d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            iVar.b(h.i(d10, c0805b, interfaceC0811d));
        }
    }

    /* JADX INFO: renamed from: H.d$h, reason: case insensitive filesystem */
    public static final class C0910h extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0910h f6488c = new C0910h();

        /* JADX WARN: Illegal instructions before constructor call */
        private C0910h() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            p026bb.n.e(interfaceC0811d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) eVar.a(t.a(0))) {
                interfaceC0811d.h(obj);
            }
        }
    }

    /* JADX INFO: renamed from: H.d$i, reason: case insensitive filesystem */
    public static final class C0911i extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0911i f6489c = new C0911i();

        private C0911i() {
            super(0, 2, 1, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            ((Function1) eVar.a(t.a(0))).c((InterfaceC0870x) eVar.a(t.a(1)));
        }
    }

    /* JADX INFO: renamed from: H.d$j, reason: case insensitive filesystem */
    public static final class C0912j extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0912j f6490c = new C0912j();

        /* JADX WARN: Illegal instructions before constructor call */
        private C0912j() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            d10.R();
        }
    }

    public static final class k extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final k f6491c = new k();

        /* JADX WARN: Illegal instructions before constructor call */
        private k() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            p026bb.n.e(interfaceC0811d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            h.j(d10, interfaceC0811d, 0);
            d10.R();
        }
    }

    public static final class l extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final l f6492c = new l();

        /* JADX WARN: Illegal instructions before constructor call */
        private l() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            interfaceC0849p1.c((C0804a1) eVar.a(t.a(0)));
        }
    }

    public static final class m extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final m f6493c = new m();

        /* JADX WARN: Illegal instructions before constructor call */
        private m() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            d10.U((C0805b) eVar.a(t.a(0)));
        }
    }

    public static final class n extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final n f6494c = new n();

        /* JADX WARN: Illegal instructions before constructor call */
        private n() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            d10.T(0);
        }
    }

    public static final class o extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final o f6495c = new o();

        private o() {
            super(1, 2, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            Object objInvoke = ((p012ab.a) eVar.a(t.a(0))).invoke();
            C0805b c0805b = (C0805b) eVar.a(t.a(1));
            int i10 = eVar.getInt(0);
            p026bb.n.e(interfaceC0811d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            d10.p1(c0805b, objInvoke);
            interfaceC0811d.e(i10, objInvoke);
            interfaceC0811d.h(objInvoke);
        }

        @Override // H.d
        protected C0805b c(e eVar, D1 d10) {
            return (C0805b) eVar.a(t.a(1));
        }
    }

    public static final class p extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final p f6496c = new p();

        private p() {
            super(0, 2, 1, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            A1 a10 = (A1) eVar.a(t.a(1));
            C0805b c0805b = (C0805b) eVar.a(t.a(0));
            d10.F();
            d10.t0(a10, c0805b.d(a10), false);
            d10.S();
        }
    }

    public static final class q extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final q f6497c = new q();

        private q() {
            super(0, 3, 1, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            f fVarK;
            A1 a10 = (A1) eVar.a(t.a(1));
            C0805b c0805b = (C0805b) eVar.a(t.a(0));
            c cVar = (c) eVar.a(t.a(2));
            D1 d1L = a10.L();
            if (fVar != null) {
                try {
                    fVarK = h.k(fVar, d10);
                } catch (Throwable th) {
                    d1L.J(false);
                    throw th;
                }
            } else {
                fVarK = null;
            }
            cVar.d(interfaceC0811d, d1L, interfaceC0849p1, fVarK);
            Ma.D d11 = Ma.D.f10906a;
            d1L.J(true);
            d10.F();
            d10.t0(a10, c0805b.d(a10), false);
            d10.S();
        }
    }

    public static final class r extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final r f6498c = new r();

        private r() {
            super(1, 0, 2, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            d10.u0(eVar.getInt(0));
        }
    }

    public static final class s extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final s f6499c = new s();

        private s() {
            super(3, 0, 2, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            interfaceC0811d.c(eVar.getInt(0), eVar.getInt(1), eVar.getInt(2));
        }
    }

    public static final class u extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final u f6500c = new u();

        /* JADX WARN: Illegal instructions before constructor call */
        private u() {
            int i10 = 1;
            super(i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            C0805b c0805b = (C0805b) eVar.a(t.a(0));
            int i10 = eVar.getInt(0);
            interfaceC0811d.k();
            p026bb.n.e(interfaceC0811d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            interfaceC0811d.g(i10, d10.z0(c0805b));
        }

        @Override // H.d
        protected C0805b c(e eVar, D1 d10) {
            return (C0805b) eVar.a(t.a(0));
        }
    }

    public static final class v extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final v f6501c = new v();

        /* JADX WARN: Illegal instructions before constructor call */
        private v() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            interfaceC0849p1.g((C0854r1) eVar.a(t.a(0)));
        }
    }

    public static final class w extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final w f6502c = new w();

        /* JADX WARN: Illegal instructions before constructor call */
        private w() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            interfaceC0849p1.d((C0804a1) eVar.a(t.a(0)));
        }
    }

    public static final class x extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final x f6503c = new x();

        /* JADX WARN: Illegal instructions before constructor call */
        private x() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            AbstractC0867w.O(d10, interfaceC0849p1);
        }
    }

    public static final class y extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final y f6504c = new y();

        /* JADX WARN: Illegal instructions before constructor call */
        private y() {
            int i10 = 2;
            super(i10, 0, i10, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            interfaceC0811d.b(eVar.getInt(0), eVar.getInt(1));
        }
    }

    public static final class z extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final z f6505c = new z();

        /* JADX WARN: Illegal instructions before constructor call */
        private z() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // H.d
        protected void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) {
            d10.M0();
        }
    }

    public /* synthetic */ d(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11);
    }

    protected abstract void a(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar);

    public final void b(e eVar, InterfaceC0811d interfaceC0811d, D1 d10, InterfaceC0849p1 interfaceC0849p1, f fVar) throws Throwable {
        C0805b c0805bC = c(eVar, d10);
        try {
            a(eVar, interfaceC0811d, d10, interfaceC0849p1, fVar);
        } catch (Throwable th) {
            throw h.f(th, fVar, d10, c0805bC);
        }
    }

    protected C0805b c(e eVar, D1 d10) {
        return null;
    }

    public final int d() {
        return this.f6469a;
    }

    public final String e() {
        String strA = p026bb.E.b(getClass()).A();
        return strA == null ? "" : strA;
    }

    public final int f() {
        return this.f6470b;
    }

    public String toString() {
        return e();
    }

    private d(int i10, int i11) {
        this.f6469a = i10;
        this.f6470b = i11;
    }

    public /* synthetic */ d(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, null);
    }

    public static final class t {
        public static int a(int i10) {
            return i10;
        }
    }
}
