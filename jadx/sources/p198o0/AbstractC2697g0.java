package p198o0;

import X.c;
import Y.d;
import Y.k;
import Y.l;
import androidx.compose.ui.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p156l0.a;
import p170m0.v;
import p184n0.g;
import p225q.K;
import p225q.T;
import p296v0.q;

/* JADX INFO: renamed from: o0.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2697g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final K f40300a = T.b();

    public static final void a(e.c cVar) {
        if (!cVar.t1()) {
            a.b("autoInvalidateInsertedNode called on unattached node");
        }
        b(cVar, -1, 1);
    }

    public static final void b(e.c cVar, int i10, int i11) {
        if (!(cVar instanceof AbstractC2705m)) {
            c(cVar, i10 & cVar.o1(), i11);
            return;
        }
        AbstractC2705m abstractC2705m = (AbstractC2705m) cVar;
        c(cVar, abstractC2705m.O1() & i10, i11);
        int i12 = (~abstractC2705m.O1()) & i10;
        for (e.c cVarN1 = abstractC2705m.N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
            b(cVarN1, i12, i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void c(e.c cVar, int i10, int i11) {
        if (i11 != 0 || cVar.r1()) {
            if ((AbstractC2695f0.a(2) & i10) != 0 && (cVar instanceof D)) {
                G.b((D) cVar);
                if (i11 == 2) {
                    AbstractC2703k.i(cVar, AbstractC2695f0.a(2)).N2();
                }
            }
            if ((AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) & i10) != 0 && (cVar instanceof C) && i11 != 2) {
                AbstractC2703k.l(cVar).N0();
            }
            if ((AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) & i10) != 0 && (cVar instanceof InterfaceC2713v)) {
                if (i11 == 1) {
                    I iL = AbstractC2703k.l(cVar);
                    iL.C1(iL.T() + 1);
                } else if (i11 == 2) {
                    I iL2 = AbstractC2703k.l(cVar);
                    iL2.C1(iL2.T() - 1);
                }
                if (i11 != 2) {
                    AbstractC2703k.l(cVar).P0();
                }
            }
            if ((AbstractC2695f0.a(4) & i10) != 0 && (cVar instanceof InterfaceC2711t)) {
                AbstractC2712u.a((InterfaceC2711t) cVar);
            }
            if ((AbstractC2695f0.a(8) & i10) != 0 && (cVar instanceof x0)) {
                AbstractC2703k.l(cVar).L1(true);
            }
            if ((AbstractC2695f0.a(64) & i10) != 0 && (cVar instanceof q0)) {
                r0.a((q0) cVar);
            }
            if ((AbstractC2695f0.a(2048) & i10) != 0 && (cVar instanceof k)) {
                k kVar = (k) cVar;
                if (j(kVar)) {
                    l.a(kVar);
                }
            }
            if ((i10 & AbstractC2695f0.a(4096)) == 0 || !(cVar instanceof d)) {
                return;
            }
            Y.e.a((d) cVar);
        }
    }

    public static final void d(e.c cVar) {
        if (!cVar.t1()) {
            a.b("autoInvalidateRemovedNode called on unattached node");
        }
        b(cVar, -1, 2);
    }

    public static final void e(e.c cVar) {
        if (!cVar.t1()) {
            a.b("autoInvalidateUpdatedNode called on unattached node");
        }
        b(cVar, -1, 0);
    }

    public static final int f(e.b bVar) {
        int iA = AbstractC2695f0.a(1);
        if (bVar instanceof c) {
            iA |= AbstractC2695f0.a(4);
        }
        if (bVar instanceof q) {
            iA |= AbstractC2695f0.a(8);
        }
        if (bVar instanceof v) {
            iA |= AbstractC2695f0.a(64);
        }
        return bVar instanceof p254s0.a ? AbstractC2695f0.a(524288) | iA : iA;
    }

    public static final int g(e.c cVar) {
        if (cVar.o1() != 0) {
            return cVar.o1();
        }
        K k10 = f40300a;
        Object objB = T.c.b(cVar);
        int iB = k10.b(objB);
        if (iB >= 0) {
            return k10.f41681c[iB];
        }
        int iA = AbstractC2695f0.a(1);
        if (cVar instanceof D) {
            iA |= AbstractC2695f0.a(2);
        }
        if (cVar instanceof InterfaceC2711t) {
            iA |= AbstractC2695f0.a(4);
        }
        if (cVar instanceof x0) {
            iA |= AbstractC2695f0.a(8);
        }
        if (cVar instanceof t0) {
            iA |= AbstractC2695f0.a(16);
        }
        if (cVar instanceof g) {
            iA |= AbstractC2695f0.a(32);
        }
        if (cVar instanceof q0) {
            iA |= AbstractC2695f0.a(64);
        }
        if (cVar instanceof C) {
            iA |= AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        }
        if (cVar instanceof InterfaceC2713v) {
            iA |= AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
        }
        if (cVar instanceof androidx.compose.ui.focus.k) {
            iA |= AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        }
        if (cVar instanceof k) {
            iA |= AbstractC2695f0.a(2048);
        }
        if (cVar instanceof d) {
            iA |= AbstractC2695f0.a(4096);
        }
        if (cVar instanceof p100h0.e) {
            iA |= AbstractC2695f0.a(8192);
        }
        if (cVar instanceof p142k0.a) {
            iA |= AbstractC2695f0.a(16384);
        }
        if (cVar instanceof InterfaceC2698h) {
            iA |= AbstractC2695f0.a(32768);
        }
        if (cVar instanceof F0) {
            iA |= AbstractC2695f0.a(262144);
        }
        if (cVar instanceof p254s0.a) {
            iA |= AbstractC2695f0.a(524288);
        }
        k10.u(objB, iA);
        return iA;
    }

    public static final int h(e.c cVar) {
        if (!(cVar instanceof AbstractC2705m)) {
            return g(cVar);
        }
        AbstractC2705m abstractC2705m = (AbstractC2705m) cVar;
        int iO1 = abstractC2705m.O1();
        for (e.c cVarN1 = abstractC2705m.N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
            iO1 |= h(cVarN1);
        }
        return iO1;
    }

    public static final boolean i(int i10) {
        return (i10 & AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) != 0;
    }

    private static final boolean j(k kVar) {
        C2692e c2692e = C2692e.f40279a;
        c2692e.m();
        kVar.B0(c2692e);
        return c2692e.l();
    }
}
