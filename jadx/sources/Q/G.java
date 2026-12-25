package Q;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f13129a = new Object();

    public static final F a(int i10, Function1 function1) {
        if (i10 == 0) {
            return new F();
        }
        J.e.a aVarBuilder = J.a.b().builder();
        for (int i11 = 0; i11 < i10; i11++) {
            aVarBuilder.add(function1.c(Integer.valueOf(i11)));
        }
        return new F(aVarBuilder.build());
    }

    public static final boolean f(P p10, int i10, J.e eVar, boolean z10) {
        boolean z11;
        synchronized (f13129a) {
            try {
                if (p10.j() == i10) {
                    p10.l(eVar);
                    z11 = true;
                    if (z10) {
                        p10.n(p10.k() + 1);
                    }
                    p10.m(p10.j() + 1);
                } else {
                    z11 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z11;
    }

    public static final P g(F f10) {
        X x10 = f10.x();
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (P) AbstractC1241w.e0((P) x10, f10);
    }

    public static final int h(F f10) {
        X x10 = f10.x();
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((P) AbstractC1241w.K((P) x10)).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void j() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    public static final boolean k(F f10, Function1 function1) {
        int iJ;
        J.e eVarI;
        Object objC;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        do {
            synchronized (f13129a) {
                X x10 = f10.x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e.a aVarBuilder = eVarI.builder();
            objC = function1.c(aVarBuilder);
            J.e eVarBuild = aVarBuilder.build();
            if (p026bb.n.c(eVarBuild, eVarI)) {
                break;
            }
            X x11 = f10.x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = f((P) AbstractC1241w.p0(p11, f10, abstractC1231lC), iJ, eVarBuild, true);
            }
            AbstractC1241w.X(abstractC1231lC, f10);
        } while (!zF);
        return ((Boolean) objC).booleanValue();
    }

    public static final X l(F f10, J.e eVar) {
        AbstractC1231l abstractC1231lM = AbstractC1241w.M();
        P p10 = new P(abstractC1231lM.i(), eVar);
        if (!(abstractC1231lM instanceof C1221b)) {
            p10.g(new P(r.c(1), eVar));
        }
        return p10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException("index (" + i10 + ") is out of bound of [0, " + i11 + ')');
        }
    }
}
