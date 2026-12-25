package p253s;

import K0.h;
import K0.j;
import K0.n;
import K0.r;
import Z.e;
import Z.g;
import Z.k;
import kotlin.jvm.functions.Function1;
import p026bb.C1950h;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final V f42719a = K(new Function1() { // from class: s.X
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.w(((Float) obj).floatValue());
        }
    }, new Function1() { // from class: s.o0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return Float.valueOf(p0.x((C2964m) obj));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final V f42720b = K(new Function1() { // from class: s.Y
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.C(((Integer) obj).intValue());
        }
    }, new Function1() { // from class: s.Z
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return Integer.valueOf(p0.D((C2964m) obj));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final V f42721c = K(new Function1() { // from class: s.a0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.u((h) obj);
        }
    }, new Function1() { // from class: s.b0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.v((C2964m) obj);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final V f42722d = K(new Function1() { // from class: s.c0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.s((j) obj);
        }
    }, new Function1() { // from class: s.d0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.t((C2965n) obj);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final V f42723e = K(new Function1() { // from class: s.e0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.I((k) obj);
        }
    }, new Function1() { // from class: s.f0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.J((C2965n) obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final V f42724f = K(new Function1() { // from class: s.g0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.E((e) obj);
        }
    }, new Function1() { // from class: s.h0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.F((C2965n) obj);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final V f42725g = K(new Function1() { // from class: s.i0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.y((n) obj);
        }
    }, new Function1() { // from class: s.j0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.z((C2965n) obj);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final V f42726h = K(new Function1() { // from class: s.k0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.A((r) obj);
        }
    }, new Function1() { // from class: s.l0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.B((C2965n) obj);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final V f42727i = K(new Function1() { // from class: s.m0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.G((g) obj);
        }
    }, new Function1() { // from class: s.n0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return p0.H((C2967p) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2965n A(r rVar) {
        return new C2965n((int) (rVar.h() >> 32), (int) (rVar.h() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r B(C2965n c2965n) {
        int iRound = Math.round(c2965n.f());
        if (iRound < 0) {
            iRound = 0;
        }
        int iRound2 = Math.round(c2965n.g());
        return r.b(r.c((((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L) | (((long) iRound) << 32)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2964m C(int i10) {
        return new C2964m(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(C2964m c2964m) {
        return (int) c2964m.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2965n E(e eVar) {
        return new C2965n(Float.intBitsToFloat((int) (eVar.t() >> 32)), Float.intBitsToFloat((int) (eVar.t() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e F(C2965n c2965n) {
        float f10 = c2965n.f();
        float fG = c2965n.g();
        return e.d(e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2967p G(g gVar) {
        return new C2967p(gVar.e(), gVar.h(), gVar.f(), gVar.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g H(C2967p c2967p) {
        return new g(c2967p.f(), c2967p.g(), c2967p.h(), c2967p.i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2965n I(k kVar) {
        return new C2965n(Float.intBitsToFloat((int) (kVar.m() >> 32)), Float.intBitsToFloat((int) (kVar.m() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k J(C2965n c2965n) {
        float f10 = c2965n.f();
        float fG = c2965n.g();
        return k.c(k.d((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L)));
    }

    public static final V K(Function1 function1, Function1 function2) {
        return new W(function1, function2);
    }

    public static final V L(h.a aVar) {
        return f42721c;
    }

    public static final V M(C1950h c1950h) {
        return f42719a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2965n s(j jVar) {
        return new C2965n(j.d(jVar.h()), j.e(jVar.h()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j t(C2965n c2965n) {
        float fJ = h.j(c2965n.f());
        float fJ2 = h.j(c2965n.g());
        return j.a(j.b((((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(fJ2)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2964m u(h hVar) {
        return new C2964m(hVar.p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h v(C2964m c2964m) {
        return h.f(h.j(c2964m.f()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2964m w(float f10) {
        return new C2964m(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float x(C2964m c2964m) {
        return c2964m.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2965n y(n nVar) {
        return new C2965n(n.g(nVar.m()), n.h(nVar.m()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n z(C2965n c2965n) {
        return n.c(n.d((((long) Math.round(c2965n.f())) << 32) | (((long) Math.round(c2965n.g())) & 4294967295L)));
    }
}
