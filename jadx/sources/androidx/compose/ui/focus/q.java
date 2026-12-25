package androidx.compose.ui.focus;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import p170m0.InterfaceC2660c;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.InterfaceC2702j;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21811a;

        static {
            int[] iArr = new int[Y.o.values().length];
            try {
                iArr[Y.o.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Y.o.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Y.o.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Y.o.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21811a = iArr;
        }
    }

    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k f21812r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k f21813s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Z.g f21814t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f21815u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1 f21816v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar, k kVar2, Z.g gVar, int i10, Function1 function1) {
            super(1);
            this.f21812r = kVar;
            this.f21813s = kVar2;
            this.f21814t = gVar;
            this.f21815u = i10;
            this.f21816v = function1;
        }

        public final Boolean a(InterfaceC2660c.a aVar) {
            if (this.f21812r != AbstractC2703k.m(this.f21813s).getFocusOwner().g()) {
                return Boolean.TRUE;
            }
            boolean zR = q.r(this.f21813s, this.f21814t, this.f21815u, this.f21816v);
            Boolean boolValueOf = Boolean.valueOf(zR);
            if (zR || !aVar.a()) {
                return boolValueOf;
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            android.support.v4.media.session.b.a(obj);
            return a(null);
        }
    }

    private static final k b(k kVar) {
        if (kVar.N() != Y.o.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        k kVarB = m.b(kVar);
        if (kVarB != null) {
            return kVarB;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(Z.g gVar, Z.g gVar2, Z.g gVar3, int i10) {
        if (d(gVar3, i10, gVar) || !d(gVar2, i10, gVar)) {
            return false;
        }
        if (!e(gVar3, i10, gVar)) {
            return true;
        }
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        return androidx.compose.ui.focus.b.l(i10, aVar.d()) || androidx.compose.ui.focus.b.l(i10, aVar.g()) || f(gVar2, i10, gVar) < g(gVar3, i10, gVar);
    }

    private static final boolean d(Z.g gVar, int i10, Z.g gVar2) {
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (androidx.compose.ui.focus.b.l(i10, aVar.d()) || androidx.compose.ui.focus.b.l(i10, aVar.g())) {
            return gVar.c() > gVar2.h() && gVar.h() < gVar2.c();
        }
        if (androidx.compose.ui.focus.b.l(i10, aVar.h()) || androidx.compose.ui.focus.b.l(i10, aVar.a())) {
            return gVar.f() > gVar2.e() && gVar.e() < gVar2.f();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    private static final boolean e(Z.g gVar, int i10, Z.g gVar2) {
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (androidx.compose.ui.focus.b.l(i10, aVar.d())) {
            return gVar2.e() >= gVar.f();
        }
        if (androidx.compose.ui.focus.b.l(i10, aVar.g())) {
            return gVar2.f() <= gVar.e();
        }
        if (androidx.compose.ui.focus.b.l(i10, aVar.h())) {
            return gVar2.h() >= gVar.c();
        }
        if (androidx.compose.ui.focus.b.l(i10, aVar.a())) {
            return gVar2.c() <= gVar.h();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[RETURN] */
    private static final float f(Z.g gVar, int i10, Z.g gVar2) {
        float fH;
        float fC;
        float fH2;
        float fC2;
        float f10;
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (!androidx.compose.ui.focus.b.l(i10, aVar.d())) {
            if (androidx.compose.ui.focus.b.l(i10, aVar.g())) {
                fH = gVar.e();
                fC = gVar2.f();
            } else if (androidx.compose.ui.focus.b.l(i10, aVar.h())) {
                fH2 = gVar2.h();
                fC2 = gVar.c();
            } else {
                if (!androidx.compose.ui.focus.b.l(i10, aVar.a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fH = gVar.h();
                fC = gVar2.c();
            }
            f10 = fH - fC;
            if (f10 < 0.0f) {
                return 0.0f;
            }
            return f10;
        }
        fH2 = gVar2.e();
        fC2 = gVar.f();
        f10 = fH2 - fC2;
        if (f10 < 0.0f) {
            return 0.0f;
        }
        return f10;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[RETURN] */
    private static final float g(Z.g gVar, int i10, Z.g gVar2) {
        float fC;
        float fC2;
        float fH;
        float fH2;
        float f10;
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (!androidx.compose.ui.focus.b.l(i10, aVar.d())) {
            if (androidx.compose.ui.focus.b.l(i10, aVar.g())) {
                fC = gVar.f();
                fC2 = gVar2.f();
            } else if (androidx.compose.ui.focus.b.l(i10, aVar.h())) {
                fH = gVar2.h();
                fH2 = gVar.h();
            } else {
                if (!androidx.compose.ui.focus.b.l(i10, aVar.a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fC = gVar.c();
                fC2 = gVar2.c();
            }
            f10 = fC - fC2;
            if (f10 < 1.0f) {
                return 1.0f;
            }
            return f10;
        }
        fH = gVar2.e();
        fH2 = gVar.e();
        f10 = fH - fH2;
        if (f10 < 1.0f) {
            return 1.0f;
        }
        return f10;
    }

    private static final Z.g h(Z.g gVar) {
        return new Z.g(gVar.f(), gVar.c(), gVar.f(), gVar.c());
    }

    private static final void i(InterfaceC2702j interfaceC2702j, I.c cVar) {
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        if (!interfaceC2702j.e0().t1()) {
            p156l0.a.b("visitChildren called on an unattached node");
        }
        I.c cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c cVarK1 = interfaceC2702j.e0().k1();
        if (cVarK1 == null) {
            AbstractC2703k.c(cVar2, interfaceC2702j.e0(), false);
        } else {
            cVar2.b(cVarK1);
        }
        while (cVar2.o() != 0) {
            androidx.compose.ui.e.c cVarH = (androidx.compose.ui.e.c) cVar2.t(cVar2.o() - 1);
            if ((cVarH.j1() & iA) == 0) {
                AbstractC2703k.c(cVar2, cVarH, false);
            } else {
                while (cVarH != null) {
                    if ((cVarH.o1() & iA) != 0) {
                        I.c cVar3 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof k) {
                                k kVar = (k) cVarH;
                                if (kVar.t1() && !AbstractC2703k.l(kVar).x()) {
                                    if (kVar.R1().g()) {
                                        cVar.b(kVar);
                                    } else {
                                        i(kVar, cVar);
                                    }
                                }
                            } else if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                int i10 = 0;
                                for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarH = cVarN1;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar3.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar3.b(cVarN1);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarH = AbstractC2703k.h(cVar3);
                        }
                        break;
                    }
                    cVarH = cVarH.k1();
                }
            }
        }
    }

    private static final k j(I.c cVar, Z.g gVar, int i10) {
        Z.g gVarM;
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (androidx.compose.ui.focus.b.l(i10, aVar.d())) {
            gVarM = gVar.m((gVar.f() - gVar.e()) + 1, 0.0f);
        } else if (androidx.compose.ui.focus.b.l(i10, aVar.g())) {
            gVarM = gVar.m(-((gVar.f() - gVar.e()) + 1), 0.0f);
        } else if (androidx.compose.ui.focus.b.l(i10, aVar.h())) {
            gVarM = gVar.m(0.0f, (gVar.c() - gVar.h()) + 1);
        } else {
            if (!androidx.compose.ui.focus.b.l(i10, aVar.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarM = gVar.m(0.0f, -((gVar.c() - gVar.h()) + 1));
        }
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        k kVar = null;
        for (int i11 = 0; i11 < iO; i11++) {
            k kVar2 = (k) objArr[i11];
            if (m.g(kVar2)) {
                Z.g gVarD = m.d(kVar2);
                if (m(gVarD, gVarM, gVar, i10)) {
                    kVar = kVar2;
                    gVarM = gVarD;
                }
            }
        }
        return kVar;
    }

    public static final boolean k(k kVar, int i10, Function1 function1) {
        Z.g gVarS;
        I.c cVar = new I.c(new k[16], 0);
        i(kVar, cVar);
        if (cVar.o() <= 1) {
            k kVar2 = (k) (cVar.o() == 0 ? null : cVar.f7230q[0]);
            if (kVar2 != null) {
                return ((Boolean) function1.c(kVar2)).booleanValue();
            }
            return false;
        }
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (androidx.compose.ui.focus.b.l(i10, aVar.b())) {
            i10 = aVar.g();
        }
        if (androidx.compose.ui.focus.b.l(i10, aVar.g()) || androidx.compose.ui.focus.b.l(i10, aVar.a())) {
            gVarS = s(m.d(kVar));
        } else {
            if (!androidx.compose.ui.focus.b.l(i10, aVar.d()) && !androidx.compose.ui.focus.b.l(i10, aVar.h())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarS = h(m.d(kVar));
        }
        k kVarJ = j(cVar, gVarS, i10);
        if (kVarJ != null) {
            return ((Boolean) function1.c(kVarJ)).booleanValue();
        }
        return false;
    }

    private static final boolean l(k kVar, Z.g gVar, int i10, Function1 function1) {
        if (r(kVar, gVar, i10, function1)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.a(kVar, i10, new b(AbstractC2703k.m(kVar).getFocusOwner().g(), kVar, gVar, i10, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(Z.g gVar, Z.g gVar2, Z.g gVar3, int i10) {
        if (!n(gVar, i10, gVar3)) {
            return false;
        }
        if (n(gVar2, i10, gVar3) && !c(gVar3, gVar, gVar2, i10)) {
            return !c(gVar3, gVar2, gVar, i10) && q(i10, gVar3, gVar) < q(i10, gVar3, gVar2);
        }
        return true;
    }

    private static final boolean n(Z.g gVar, int i10, Z.g gVar2) {
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (androidx.compose.ui.focus.b.l(i10, aVar.d())) {
            return (gVar2.f() > gVar.f() || gVar2.e() >= gVar.f()) && gVar2.e() > gVar.e();
        }
        if (androidx.compose.ui.focus.b.l(i10, aVar.g())) {
            return (gVar2.e() < gVar.e() || gVar2.f() <= gVar.e()) && gVar2.f() < gVar.f();
        }
        if (androidx.compose.ui.focus.b.l(i10, aVar.h())) {
            return (gVar2.c() > gVar.c() || gVar2.h() >= gVar.c()) && gVar2.h() > gVar.h();
        }
        if (androidx.compose.ui.focus.b.l(i10, aVar.a())) {
            return (gVar2.h() < gVar.h() || gVar2.c() <= gVar.h()) && gVar2.c() < gVar.c();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[RETURN] */
    private static final float o(Z.g gVar, int i10, Z.g gVar2) {
        float fH;
        float fC;
        float fH2;
        float fC2;
        float f10;
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (!androidx.compose.ui.focus.b.l(i10, aVar.d())) {
            if (androidx.compose.ui.focus.b.l(i10, aVar.g())) {
                fH = gVar.e();
                fC = gVar2.f();
            } else if (androidx.compose.ui.focus.b.l(i10, aVar.h())) {
                fH2 = gVar2.h();
                fC2 = gVar.c();
            } else {
                if (!androidx.compose.ui.focus.b.l(i10, aVar.a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fH = gVar.h();
                fC = gVar2.c();
            }
            f10 = fH - fC;
            if (f10 < 0.0f) {
                return 0.0f;
            }
            return f10;
        }
        fH2 = gVar2.e();
        fC2 = gVar.f();
        f10 = fH2 - fC2;
        if (f10 < 0.0f) {
            return 0.0f;
        }
        return f10;
    }

    private static final float p(Z.g gVar, int i10, Z.g gVar2) {
        float f10;
        float f11;
        float fH;
        float fC;
        float fH2;
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (androidx.compose.ui.focus.b.l(i10, aVar.d()) || androidx.compose.ui.focus.b.l(i10, aVar.g())) {
            float fH3 = gVar2.h();
            float fC2 = gVar2.c() - gVar2.h();
            f10 = 2;
            f11 = fH3 + (fC2 / f10);
            fH = gVar.h();
            fC = gVar.c();
            fH2 = gVar.h();
        } else {
            if (!androidx.compose.ui.focus.b.l(i10, aVar.h()) && !androidx.compose.ui.focus.b.l(i10, aVar.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float fE = gVar2.e();
            float f12 = gVar2.f() - gVar2.e();
            f10 = 2;
            f11 = fE + (f12 / f10);
            fH = gVar.e();
            fC = gVar.f();
            fH2 = gVar.e();
        }
        return f11 - (fH + ((fC - fH2) / f10));
    }

    private static final long q(int i10, Z.g gVar, Z.g gVar2) {
        long jO = (long) o(gVar2, i10, gVar);
        long jP = (long) p(gVar2, i10, gVar);
        return (((long) 13) * jO * jO) + (jP * jP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(k kVar, Z.g gVar, int i10, Function1 function1) {
        k kVarJ;
        I.c cVar = new I.c(new k[16], 0);
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        if (!kVar.e0().t1()) {
            p156l0.a.b("visitChildren called on an unattached node");
        }
        I.c cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c cVarK1 = kVar.e0().k1();
        if (cVarK1 == null) {
            AbstractC2703k.c(cVar2, kVar.e0(), false);
        } else {
            cVar2.b(cVarK1);
        }
        while (cVar2.o() != 0) {
            androidx.compose.ui.e.c cVarH = (androidx.compose.ui.e.c) cVar2.t(cVar2.o() - 1);
            if ((cVarH.j1() & iA) == 0) {
                AbstractC2703k.c(cVar2, cVarH, false);
            } else {
                while (cVarH != null) {
                    if ((cVarH.o1() & iA) != 0) {
                        I.c cVar3 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof k) {
                                k kVar2 = (k) cVarH;
                                if (kVar2.t1()) {
                                    cVar.b(kVar2);
                                }
                            } else if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                int i11 = 0;
                                for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarH = cVarN1;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar3.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar3.b(cVarN1);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarH = AbstractC2703k.h(cVar3);
                        }
                        break;
                    }
                    cVarH = cVarH.k1();
                }
            }
        }
        while (cVar.o() != 0 && (kVarJ = j(cVar, gVar, i10)) != null) {
            if (kVarJ.R1().g()) {
                return ((Boolean) function1.c(kVarJ)).booleanValue();
            }
            if (l(kVarJ, gVar, i10, function1)) {
                return true;
            }
            cVar.r(kVarJ);
        }
        return false;
    }

    private static final Z.g s(Z.g gVar) {
        return new Z.g(gVar.e(), gVar.h(), gVar.e(), gVar.h());
    }

    public static final Boolean t(k kVar, int i10, Z.g gVar, Function1 function1) {
        Y.o oVarN = kVar.N();
        int[] iArr = a.f21811a;
        int i11 = iArr[oVarN.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return Boolean.valueOf(k(kVar, i10, function1));
            }
            if (i11 != 4) {
                throw new Ma.n();
            }
            if (kVar.R1().g()) {
                return (Boolean) function1.c(kVar);
            }
            return gVar == null ? Boolean.valueOf(k(kVar, i10, function1)) : Boolean.valueOf(r(kVar, gVar, i10, function1));
        }
        k kVarF = m.f(kVar);
        if (kVarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i12 = iArr[kVarF.N().ordinal()];
        if (i12 == 1) {
            Boolean boolT = t(kVarF, i10, gVar, function1);
            if (!p026bb.n.c(boolT, Boolean.FALSE)) {
                return boolT;
            }
            if (gVar == null) {
                gVar = m.d(b(kVarF));
            }
            return Boolean.valueOf(l(kVar, gVar, i10, function1));
        }
        if (i12 == 2 || i12 == 3) {
            if (gVar == null) {
                gVar = m.d(kVarF);
            }
            return Boolean.valueOf(l(kVar, gVar, i10, function1));
        }
        if (i12 != 4) {
            throw new Ma.n();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }
}
