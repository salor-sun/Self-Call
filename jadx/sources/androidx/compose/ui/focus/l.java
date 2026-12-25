package androidx.compose.ui.focus;

import Ma.D;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2701i0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21796a;

        static {
            int[] iArr = new int[Y.o.values().length];
            try {
                iArr[Y.o.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Y.o.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Y.o.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Y.o.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21796a = iArr;
        }
    }

    static final class b extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k f21797r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar) {
            super(0);
            this.f21797r = kVar;
        }

        public final void a() {
            this.f21797r.R1();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    private static final boolean a(k kVar, boolean z10, boolean z11) {
        k kVarF = m.f(kVar);
        if (kVarF != null) {
            return b(kVarF, z10, z11);
        }
        return true;
    }

    public static final boolean b(k kVar, boolean z10, boolean z11) {
        int i10 = a.f21796a[kVar.N().ordinal()];
        if (i10 == 1) {
            AbstractC2703k.m(kVar).getFocusOwner().p(null);
            if (z11) {
                kVar.Q1(Y.o.Active, Y.o.Inactive);
            }
            return true;
        }
        if (i10 == 2) {
            if (z10) {
                AbstractC2703k.m(kVar).getFocusOwner().p(null);
                if (z11) {
                    kVar.Q1(Y.o.Captured, Y.o.Inactive);
                }
            }
            return z10;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return true;
            }
            throw new Ma.n();
        }
        if (!a(kVar, z10, z11)) {
            return false;
        }
        if (z11) {
            kVar.Q1(Y.o.ActiveParent, Y.o.Inactive);
        }
        return true;
    }

    public static /* synthetic */ boolean c(k kVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return b(kVar, z10, z11);
    }

    private static final boolean d(k kVar) {
        AbstractC2701i0.a(kVar, new b(kVar));
        int i10 = a.f21796a[kVar.N().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                throw new Ma.n();
            }
            AbstractC2703k.m(kVar).getFocusOwner().p(kVar);
        }
        return true;
    }

    public static final Y.b e(k kVar, int i10) {
        int i11 = a.f21796a[kVar.N().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return Y.b.Cancelled;
            }
            if (i11 == 3) {
                Y.b bVarE = e(l(kVar), i10);
                if (bVarE == Y.b.None) {
                    bVarE = null;
                }
                return bVarE == null ? g(kVar, i10) : bVarE;
            }
            if (i11 != 4) {
                throw new Ma.n();
            }
        }
        return Y.b.None;
    }

    private static final Y.b f(k kVar, int i10) {
        if (!kVar.f21788H) {
            kVar.f21788H = true;
            try {
                f fVarR1 = kVar.R1();
                Y.a aVar = new Y.a(i10, null);
                Y.j focusOwner = AbstractC2703k.m(kVar).getFocusOwner();
                k kVarG = focusOwner.g();
                fVarR1.i().c(aVar);
                k kVarG2 = focusOwner.g();
                if (aVar.a()) {
                    h.a aVar2 = h.f21779b;
                    h hVarA = aVar2.a();
                    if (hVarA == aVar2.a()) {
                        return Y.b.Cancelled;
                    }
                    if (hVarA == aVar2.c()) {
                        return Y.b.Redirected;
                    }
                    return h.f(hVarA, 0, 1, null) ? Y.b.Redirected : Y.b.RedirectCancelled;
                }
                if (kVarG != kVarG2 && kVarG2 != null) {
                    h.a aVar3 = h.f21779b;
                    h hVarC = aVar3.c();
                    if (hVarC == aVar3.a()) {
                        return Y.b.Cancelled;
                    }
                    if (hVarC == aVar3.c()) {
                        return Y.b.Redirected;
                    }
                    return h.f(hVarC, 0, 1, null) ? Y.b.Redirected : Y.b.RedirectCancelled;
                }
            } finally {
                kVar.f21788H = false;
            }
        }
        return Y.b.None;
    }

    private static final Y.b g(k kVar, int i10) {
        if (!kVar.f21787G) {
            kVar.f21787G = true;
            try {
                f fVarR1 = kVar.R1();
                Y.a aVar = new Y.a(i10, null);
                Y.j focusOwner = AbstractC2703k.m(kVar).getFocusOwner();
                k kVarG = focusOwner.g();
                fVarR1.k().c(aVar);
                k kVarG2 = focusOwner.g();
                if (aVar.a()) {
                    h.a aVar2 = h.f21779b;
                    h hVarA = aVar2.a();
                    if (hVarA == aVar2.a()) {
                        return Y.b.Cancelled;
                    }
                    if (hVarA == aVar2.c()) {
                        return Y.b.Redirected;
                    }
                    return h.f(hVarA, 0, 1, null) ? Y.b.Redirected : Y.b.RedirectCancelled;
                }
                if (kVarG != kVarG2 && kVarG2 != null) {
                    h.a aVar3 = h.f21779b;
                    h hVarC = aVar3.c();
                    if (hVarC == aVar3.a()) {
                        return Y.b.Cancelled;
                    }
                    if (hVarC == aVar3.c()) {
                        return Y.b.Redirected;
                    }
                    return h.f(hVarC, 0, 1, null) ? Y.b.Redirected : Y.b.RedirectCancelled;
                }
            } finally {
                kVar.f21787G = false;
            }
        }
        return Y.b.None;
    }

    public static final Y.b h(k kVar, int i10) {
        androidx.compose.ui.e.c cVarH;
        C2687b0 c2687b0Q0;
        int i11 = a.f21796a[kVar.N().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return Y.b.None;
        }
        if (i11 == 3) {
            return e(l(kVar), i10);
        }
        if (i11 != 4) {
            throw new Ma.n();
        }
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        if (!kVar.e0().t1()) {
            p156l0.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c cVarQ1 = kVar.e0().q1();
        I iL = AbstractC2703k.l(kVar);
        loop0: while (true) {
            if (iL == null) {
                cVarH = null;
                break;
            }
            if ((iL.q0().k().j1() & iA) != 0) {
                while (cVarQ1 != null) {
                    if ((cVarQ1.o1() & iA) != 0) {
                        cVarH = cVarQ1;
                        I.c cVar = null;
                        while (cVarH != null) {
                            if (cVarH instanceof k) {
                                break loop0;
                            }
                            if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                int i12 = 0;
                                for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i12++;
                                        if (i12 == 1) {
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
                                if (i12 == 1) {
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
        k kVar2 = (k) cVarH;
        if (kVar2 == null) {
            return Y.b.None;
        }
        int i13 = a.f21796a[kVar2.N().ordinal()];
        if (i13 == 1) {
            return f(kVar2, i10);
        }
        if (i13 == 2) {
            return Y.b.Cancelled;
        }
        if (i13 == 3) {
            return h(kVar2, i10);
        }
        if (i13 != 4) {
            throw new Ma.n();
        }
        Y.b bVarH = h(kVar2, i10);
        Y.b bVar = bVarH != Y.b.None ? bVarH : null;
        return bVar == null ? f(kVar2, i10) : bVar;
    }

    public static final boolean i(k kVar) {
        I.c cVar;
        int i10;
        C2687b0 c2687b0Q0;
        C2687b0 c2687b0Q1;
        Y.j focusOwner = AbstractC2703k.m(kVar).getFocusOwner();
        k kVarG = focusOwner.g();
        Y.o oVarN = kVar.N();
        int i11 = 1;
        if (kVarG == kVar) {
            kVar.Q1(oVarN, oVarN);
            return true;
        }
        I.c cVar2 = null;
        int i12 = 0;
        if (kVarG == null && !k(kVar, null, null, 3, null)) {
            return false;
        }
        int i13 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        int i14 = 16;
        if (kVarG != null) {
            cVar = new I.c(new k[16], 0);
            int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            if (!kVarG.e0().t1()) {
                p156l0.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c cVarQ1 = kVarG.e0().q1();
            I iL = AbstractC2703k.l(kVarG);
            while (iL != null) {
                if ((iL.q0().k().j1() & iA) != 0) {
                    while (cVarQ1 != null) {
                        if ((cVarQ1.o1() & iA) != 0) {
                            I.c cVar3 = cVar2;
                            androidx.compose.ui.e.c cVarH = cVarQ1;
                            while (cVarH != null) {
                                i13 = i13;
                                if (cVarH instanceof k) {
                                    cVar.b((k) cVarH);
                                } else if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                    androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1();
                                    int i15 = 0;
                                    while (cVarN1 != null) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i15++;
                                            if (i15 == i11) {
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
                                        cVarN1 = cVarN1.k1();
                                        i11 = 1;
                                    }
                                    if (i15 == i11) {
                                    }
                                }
                                cVarH = AbstractC2703k.h(cVar3);
                                i11 = 1;
                            }
                        }
                        cVarQ1 = cVarQ1.q1();
                        i13 = i13;
                        i11 = 1;
                        cVar2 = null;
                    }
                }
                int i16 = i13;
                iL = iL.w0();
                cVarQ1 = (iL == null || (c2687b0Q1 = iL.q0()) == null) ? null : c2687b0Q1.o();
                i13 = i16;
                i11 = 1;
                cVar2 = null;
            }
        } else {
            cVar = null;
        }
        int i17 = i13;
        I.c cVar4 = new I.c(new k[16], 0);
        int iA2 = AbstractC2695f0.a(i17);
        if (!kVar.e0().t1()) {
            p156l0.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c cVarQ2 = kVar.e0().q1();
        I iL2 = AbstractC2703k.l(kVar);
        int i18 = 1;
        while (iL2 != null) {
            if ((iL2.q0().k().j1() & iA2) != 0) {
                while (cVarQ2 != null) {
                    if ((cVarQ2.o1() & iA2) != 0) {
                        androidx.compose.ui.e.c cVarH2 = cVarQ2;
                        I.c cVar5 = null;
                        while (cVarH2 != null) {
                            if (cVarH2 instanceof k) {
                                k kVar2 = (k) cVarH2;
                                Boolean boolValueOf = cVar != null ? Boolean.valueOf(cVar.r(kVar2)) : null;
                                if (boolValueOf == null || !boolValueOf.booleanValue()) {
                                    cVar4.b(kVar2);
                                }
                                if (kVar2 == kVarG) {
                                    i18 = i12;
                                }
                            } else {
                                if ((cVarH2.o1() & iA2) != 0 && (cVarH2 instanceof AbstractC2705m)) {
                                    androidx.compose.ui.e.c cVarN2 = ((AbstractC2705m) cVarH2).N1();
                                    int i19 = i12;
                                    while (cVarN2 != null) {
                                        if ((cVarN2.o1() & iA2) != 0) {
                                            i19++;
                                            if (i19 == 1) {
                                                cVarH2 = cVarN2;
                                            } else {
                                                if (cVar5 == null) {
                                                    cVar5 = new I.c(new androidx.compose.ui.e.c[i14], 0);
                                                }
                                                if (cVarH2 != null) {
                                                    cVar5.b(cVarH2);
                                                    cVarH2 = null;
                                                }
                                                cVar5.b(cVarN2);
                                            }
                                        }
                                        cVarN2 = cVarN2.k1();
                                        i14 = 16;
                                    }
                                    if (i19 == 1) {
                                    }
                                }
                                i12 = 0;
                                i14 = 16;
                            }
                            cVarH2 = AbstractC2703k.h(cVar5);
                            i12 = 0;
                            i14 = 16;
                        }
                    }
                    cVarQ2 = cVarQ2.q1();
                    i12 = 0;
                    i14 = 16;
                }
            }
            iL2 = iL2.w0();
            cVarQ2 = (iL2 == null || (c2687b0Q0 = iL2.q0()) == null) ? null : c2687b0Q0.o();
            i12 = 0;
            i14 = 16;
        }
        if (i18 == 0 || kVarG == null) {
            i10 = 1;
        } else {
            i10 = 1;
            if (!c(kVarG, false, true, 1, null)) {
                return false;
            }
        }
        d(kVar);
        if (cVar != null) {
            int iO = cVar.o() - i10;
            Object[] objArr = cVar.f7230q;
            if (iO < objArr.length) {
                while (iO >= 0) {
                    k kVar3 = (k) objArr[iO];
                    if (focusOwner.g() != kVar) {
                        return false;
                    }
                    kVar3.Q1(Y.o.ActiveParent, Y.o.Inactive);
                    iO--;
                }
            }
        }
        int iO2 = cVar4.o() - 1;
        Object[] objArr2 = cVar4.f7230q;
        if (iO2 < objArr2.length) {
            while (iO2 >= 0) {
                k kVar4 = (k) objArr2[iO2];
                if (focusOwner.g() != kVar) {
                    return false;
                }
                kVar4.Q1(kVar4 == kVarG ? Y.o.Active : Y.o.Inactive, Y.o.ActiveParent);
                iO2--;
            }
        }
        if (focusOwner.g() != kVar) {
            return false;
        }
        kVar.Q1(oVarN, Y.o.Active);
        if (focusOwner.g() != kVar) {
            return false;
        }
        if (!T.f.f16466d || AbstractC2703k.l(kVar).Y() != null) {
            return true;
        }
        j(kVar, androidx.compose.ui.focus.b.i(androidx.compose.ui.focus.b.f21752b.e()), null);
        return true;
    }

    private static final boolean j(k kVar, androidx.compose.ui.focus.b bVar, Z.g gVar) {
        return AbstractC2703k.m(kVar).getFocusOwner().a(bVar, gVar);
    }

    static /* synthetic */ boolean k(k kVar, androidx.compose.ui.focus.b bVar, Z.g gVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = null;
        }
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        return j(kVar, bVar, gVar);
    }

    private static final k l(k kVar) {
        k kVarF = m.f(kVar);
        if (kVarF != null) {
            return kVarF;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }
}
