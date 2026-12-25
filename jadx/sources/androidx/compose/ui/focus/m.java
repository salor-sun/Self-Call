package androidx.compose.ui.focus;

import K0.t;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import p198o0.AbstractC2691d0;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f21799b;

        static {
            int[] iArr = new int[t.values().length];
            try {
                iArr[t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f21798a = iArr;
            int[] iArr2 = new int[Y.o.values().length];
            try {
                iArr2[Y.o.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Y.o.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Y.o.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Y.o.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f21799b = iArr2;
        }
    }

    public static final h a(k kVar, int i10, t tVar) {
        h hVarE;
        h hVar;
        h hVarB;
        f fVarR1 = kVar.R1();
        b.a aVar = b.f21752b;
        if (b.l(i10, aVar.e())) {
            return fVarR1.j();
        }
        if (b.l(i10, aVar.f())) {
            return fVarR1.h();
        }
        if (b.l(i10, aVar.h())) {
            return fVarR1.d();
        }
        if (b.l(i10, aVar.a())) {
            return fVarR1.f();
        }
        if (b.l(i10, aVar.d())) {
            int i11 = a.f21798a[tVar.ordinal()];
            if (i11 == 1) {
                hVarB = fVarR1.b();
            } else {
                if (i11 != 2) {
                    throw new Ma.n();
                }
                hVarB = fVarR1.e();
            }
            hVar = hVarB != h.f21779b.b() ? hVarB : null;
            return hVar == null ? fVarR1.a() : hVar;
        }
        if (b.l(i10, aVar.g())) {
            int i12 = a.f21798a[tVar.ordinal()];
            if (i12 == 1) {
                hVarE = fVarR1.e();
            } else {
                if (i12 != 2) {
                    throw new Ma.n();
                }
                hVarE = fVarR1.b();
            }
            hVar = hVarE != h.f21779b.b() ? hVarE : null;
            return hVar == null ? fVarR1.c() : hVar;
        }
        if (!b.l(i10, aVar.b()) && !b.l(i10, aVar.c())) {
            throw new IllegalStateException("invalid FocusDirection");
        }
        Y.a aVar2 = new Y.a(i10, null);
        Y.j focusOwner = AbstractC2703k.m(kVar).getFocusOwner();
        k kVarG = focusOwner.g();
        if (b.l(i10, aVar.b())) {
            fVarR1.i().c(aVar2);
        } else {
            fVarR1.k().c(aVar2);
        }
        if (aVar2.a()) {
            return h.f21779b.a();
        }
        return kVarG != focusOwner.g() ? h.f21779b.c() : h.f21779b.b();
    }

    public static final k b(k kVar) {
        k kVarG = AbstractC2703k.m(kVar).getFocusOwner().g();
        if (kVarG == null || !kVarG.t1()) {
            return null;
        }
        return kVarG;
    }

    private static final k c(k kVar) {
        C2687b0 c2687b0Q0;
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        if (!kVar.e0().t1()) {
            p156l0.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c cVarQ1 = kVar.e0().q1();
        I iL = AbstractC2703k.l(kVar);
        while (iL != null) {
            if ((iL.q0().k().j1() & iA) != 0) {
                while (cVarQ1 != null) {
                    if ((cVarQ1.o1() & iA) != 0) {
                        androidx.compose.ui.e.c cVarH = cVarQ1;
                        I.c cVar = null;
                        while (cVarH != null) {
                            if (cVarH instanceof k) {
                                k kVar2 = (k) cVarH;
                                if (kVar2.R1().g()) {
                                    return kVar2;
                                }
                            } else if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                int i10 = 0;
                                for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarH = cVarN1;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar.b(cVarN1);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarH = AbstractC2703k.h(cVar);
                        }
                    }
                    cVarQ1 = cVarQ1.q1();
                }
            }
            iL = iL.w0();
            cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
        return null;
    }

    public static final Z.g d(k kVar) {
        Z.g gVarV;
        AbstractC2691d0 abstractC2691d0L1 = kVar.l1();
        return (abstractC2691d0L1 == null || (gVarV = p170m0.j.d(abstractC2691d0L1).V(abstractC2691d0L1, false)) == null) ? Z.g.f19054e.a() : gVarV;
    }

    public static final Boolean e(k kVar, int i10, t tVar, Z.g gVar, Function1 function1) {
        int iG;
        b.a aVar = b.f21752b;
        if (b.l(i10, aVar.e()) || b.l(i10, aVar.f())) {
            return Boolean.valueOf(p.f(kVar, i10, function1));
        }
        if (b.l(i10, aVar.d()) || b.l(i10, aVar.g()) || b.l(i10, aVar.h()) || b.l(i10, aVar.a())) {
            return q.t(kVar, i10, gVar, function1);
        }
        if (!b.l(i10, aVar.b())) {
            if (b.l(i10, aVar.c())) {
                k kVarB = b(kVar);
                k kVarC = kVarB != null ? c(kVarB) : null;
                return Boolean.valueOf((kVarC == null || p026bb.n.c(kVarC, kVar)) ? false : ((Boolean) function1.c(kVarC)).booleanValue());
            }
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) b.n(i10))).toString());
        }
        int i11 = a.f21798a[tVar.ordinal()];
        if (i11 == 1) {
            iG = aVar.g();
        } else {
            if (i11 != 2) {
                throw new Ma.n();
            }
            iG = aVar.d();
        }
        k kVarB2 = b(kVar);
        if (kVarB2 != null) {
            return q.t(kVarB2, iG, gVar, function1);
        }
        return null;
    }

    public static final k f(k kVar) {
        if (!kVar.e0().t1()) {
            return null;
        }
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        if (!kVar.e0().t1()) {
            p156l0.a.b("visitChildren called on an unattached node");
        }
        I.c cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c cVarK1 = kVar.e0().k1();
        if (cVarK1 == null) {
            AbstractC2703k.c(cVar, kVar.e0(), false);
        } else {
            cVar.b(cVarK1);
        }
        while (cVar.o() != 0) {
            androidx.compose.ui.e.c cVarH = (androidx.compose.ui.e.c) cVar.t(cVar.o() - 1);
            if ((cVarH.j1() & iA) == 0) {
                AbstractC2703k.c(cVar, cVarH, false);
            } else {
                while (cVarH != null) {
                    if ((cVarH.o1() & iA) != 0) {
                        I.c cVar2 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof k) {
                                k kVar2 = (k) cVarH;
                                if (kVar2.e0().t1()) {
                                    int i10 = a.f21799b[kVar2.N().ordinal()];
                                    if (i10 == 1 || i10 == 2 || i10 == 3) {
                                        return kVar2;
                                    }
                                    if (i10 != 4) {
                                        throw new Ma.n();
                                    }
                                }
                            } else if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                int i11 = 0;
                                for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarH = cVarN1;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar2.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar2.b(cVarN1);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarH = AbstractC2703k.h(cVar2);
                        }
                        break;
                    }
                    cVarH = cVarH.k1();
                }
            }
        }
        return null;
    }

    public static final boolean g(k kVar) {
        I iP1;
        AbstractC2691d0 abstractC2691d0L1;
        I iP2;
        AbstractC2691d0 abstractC2691d0L2 = kVar.l1();
        return (abstractC2691d0L2 == null || (iP1 = abstractC2691d0L2.p1()) == null || !iP1.o() || (abstractC2691d0L1 = kVar.l1()) == null || (iP2 = abstractC2691d0L1.p1()) == null || !iP2.a()) ? false : true;
    }
}
