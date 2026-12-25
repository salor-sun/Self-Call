package androidx.compose.ui.focus;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import p170m0.InterfaceC2660c;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21805a;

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
            f21805a = iArr;
        }
    }

    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k f21806r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k f21807s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ k f21808t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f21809u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1 f21810v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar, k kVar2, k kVar3, int i10, Function1 function1) {
            super(1);
            this.f21806r = kVar;
            this.f21807s = kVar2;
            this.f21808t = kVar3;
            this.f21809u = i10;
            this.f21810v = function1;
        }

        public final Boolean a(InterfaceC2660c.a aVar) {
            if (this.f21806r != AbstractC2703k.m(this.f21807s).getFocusOwner().g()) {
                return Boolean.TRUE;
            }
            boolean zI = p.i(this.f21807s, this.f21808t, this.f21809u, this.f21810v);
            Boolean boolValueOf = Boolean.valueOf(zI);
            if (zI || !aVar.a()) {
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

    private static final boolean b(k kVar, Function1 function1) {
        Y.o oVarN = kVar.N();
        int[] iArr = a.f21805a;
        int i10 = iArr[oVarN.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return g(kVar, function1);
            }
            if (i10 != 4) {
                throw new Ma.n();
            }
            if (!g(kVar, function1)) {
                if (!(kVar.R1().g() ? ((Boolean) function1.c(kVar)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        k kVarF = m.f(kVar);
        if (kVarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i11 = iArr[kVarF.N().ordinal()];
        if (i11 == 1) {
            return b(kVarF, function1) || d(kVar, kVarF, androidx.compose.ui.focus.b.f21752b.f(), function1) || (kVarF.R1().g() && ((Boolean) function1.c(kVarF)).booleanValue());
        }
        if (i11 == 2 || i11 == 3) {
            return d(kVar, kVarF, androidx.compose.ui.focus.b.f21752b.f(), function1);
        }
        if (i11 != 4) {
            throw new Ma.n();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(k kVar, Function1 function1) {
        int i10 = a.f21805a[kVar.N().ordinal()];
        if (i10 == 1) {
            k kVarF = m.f(kVar);
            if (kVarF != null) {
                return c(kVarF, function1) || d(kVar, kVarF, androidx.compose.ui.focus.b.f21752b.e(), function1);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i10 == 2 || i10 == 3) {
            return h(kVar, function1);
        }
        if (i10 == 4) {
            return kVar.R1().g() ? ((Boolean) function1.c(kVar)).booleanValue() : h(kVar, function1);
        }
        throw new Ma.n();
    }

    private static final boolean d(k kVar, k kVar2, int i10, Function1 function1) {
        if (i(kVar, kVar2, i10, function1)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.a(kVar, i10, new b(AbstractC2703k.m(kVar).getFocusOwner().g(), kVar, kVar2, i10, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static final boolean e(k kVar) {
        androidx.compose.ui.e.c cVar;
        C2687b0 c2687b0Q0;
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        if (!kVar.e0().t1()) {
            p156l0.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c cVarQ1 = kVar.e0().q1();
        I iL = AbstractC2703k.l(kVar);
        loop0: while (true) {
            cVar = null;
            if (iL == null) {
                break;
            }
            if ((iL.q0().k().j1() & iA) != 0) {
                while (cVarQ1 != null) {
                    if ((cVarQ1.o1() & iA) != 0) {
                        androidx.compose.ui.e.c cVarH = cVarQ1;
                        I.c cVar2 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof k) {
                                cVar = cVarH;
                                break loop0;
                            }
                            if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                int i10 = 0;
                                for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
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
                                if (i10 == 1) {
                                }
                            }
                            cVarH = AbstractC2703k.h(cVar2);
                        }
                    }
                    cVarQ1 = cVarQ1.q1();
                }
            }
            iL = iL.w0();
            cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
        return cVar == null;
    }

    public static final boolean f(k kVar, int i10, Function1 function1) {
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (androidx.compose.ui.focus.b.l(i10, aVar.e())) {
            return c(kVar, function1);
        }
        if (androidx.compose.ui.focus.b.l(i10, aVar.f())) {
            return b(kVar, function1);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    private static final boolean g(k kVar, Function1 function1) {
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
                                cVar.b((k) cVarH);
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
        cVar.A(o.f21804q);
        int iO = cVar.o() - 1;
        Object[] objArr = cVar.f7230q;
        if (iO < objArr.length) {
            while (iO >= 0) {
                k kVar2 = (k) objArr[iO];
                if (m.g(kVar2) && b(kVar2, function1)) {
                    return true;
                }
                iO--;
            }
        }
        return false;
    }

    private static final boolean h(k kVar, Function1 function1) {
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
                                cVar.b((k) cVarH);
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
        cVar.A(o.f21804q);
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        for (int i11 = 0; i11 < iO; i11++) {
            k kVar2 = (k) objArr[i11];
            if (m.g(kVar2) && c(kVar2, function1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(k kVar, k kVar2, int i10, Function1 function1) {
        if (kVar.N() != Y.o.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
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
                                cVar.b((k) cVarH);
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
        cVar.A(o.f21804q);
        androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
        if (androidx.compose.ui.focus.b.l(i10, aVar.e())) {
            p111hb.f fVarQ = p111hb.g.q(0, cVar.o());
            int iN = fVarQ.n();
            int iO = fVarQ.o();
            if (iN <= iO) {
                boolean z10 = false;
                while (true) {
                    if (z10) {
                        k kVar3 = (k) cVar.f7230q[iN];
                        if (m.g(kVar3) && c(kVar3, function1)) {
                            return true;
                        }
                    }
                    if (p026bb.n.c(cVar.f7230q[iN], kVar2)) {
                        z10 = true;
                    }
                    if (iN == iO) {
                        break;
                    }
                    iN++;
                }
            }
        } else {
            if (!androidx.compose.ui.focus.b.l(i10, aVar.f())) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            p111hb.f fVarQ2 = p111hb.g.q(0, cVar.o());
            int iN2 = fVarQ2.n();
            int iO2 = fVarQ2.o();
            if (iN2 <= iO2) {
                boolean z11 = false;
                while (true) {
                    if (z11) {
                        k kVar4 = (k) cVar.f7230q[iO2];
                        if (m.g(kVar4) && b(kVar4, function1)) {
                            return true;
                        }
                    }
                    if (p026bb.n.c(cVar.f7230q[iO2], kVar2)) {
                        z11 = true;
                    }
                    if (iO2 == iN2) {
                        break;
                    }
                    iO2--;
                }
            }
        }
        if (androidx.compose.ui.focus.b.l(i10, androidx.compose.ui.focus.b.f21752b.e()) || !kVar.R1().g() || e(kVar)) {
            return false;
        }
        return ((Boolean) function1.c(kVar)).booleanValue();
    }
}
