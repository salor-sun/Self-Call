package p198o0;

import K0.s;
import K0.t;
import androidx.compose.ui.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.AbstractC1627a0;
import p001a0.P;
import p001a0.S;
import p001a0.o0;
import p026bb.n;
import p029c0.a;
import p029c0.c;
import p029c0.d;
import p029c0.f;
import p029c0.g;
import p044d0.C2331c;

/* JADX INFO: loaded from: classes.dex */
public final class K implements f, c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a f40031q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private InterfaceC2711t f40032r;

    public K(a aVar) {
        this.f40031q = aVar;
    }

    @Override // p029c0.f
    public long B() {
        return this.f40031q.B();
    }

    @Override // K0.d
    public float L0(int i10) {
        return this.f40031q.L0(i10);
    }

    @Override // K0.l
    public long M(float f10) {
        return this.f40031q.M(f10);
    }

    @Override // K0.d
    public float M0(float f10) {
        return this.f40031q.M0(f10);
    }

    @Override // K0.l
    public float O(long j10) {
        return this.f40031q.O(j10);
    }

    @Override // K0.l
    public float P0() {
        return this.f40031q.P0();
    }

    @Override // p029c0.f
    public void R0(long j10, long j11, long j12, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f40031q.R0(j10, j11, j12, f10, gVar, abstractC1627a0, i10);
    }

    @Override // K0.d
    public float S0(float f10) {
        return this.f40031q.S0(f10);
    }

    @Override // K0.d
    public long T(float f10) {
        return this.f40031q.T(f10);
    }

    @Override // p029c0.f
    public d T0() {
        return this.f40031q.T0();
    }

    @Override // p029c0.f
    public void U0(long j10, long j11, long j12, long j13, g gVar, float f10, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f40031q.U0(j10, j11, j12, j13, gVar, f10, abstractC1627a0, i10);
    }

    @Override // p029c0.f
    public void W(P p10, long j10, long j11, long j12, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f40031q.W(p10, j10, j11, j12, f10, gVar, abstractC1627a0, i10);
    }

    @Override // p029c0.f
    public void W0(o0 o0Var, P p10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f40031q.W0(o0Var, p10, f10, gVar, abstractC1627a0, i10);
    }

    @Override // p029c0.f
    public long X0() {
        return this.f40031q.X0();
    }

    @Override // K0.d
    public long Z0(long j10) {
        return this.f40031q.Z0(j10);
    }

    public final void a(S s10, long j10, AbstractC2691d0 abstractC2691d0, e.c cVar, C2331c c2331c) {
        int iA = AbstractC2695f0.a(4);
        e.c cVarH = cVar;
        I.c cVar2 = null;
        while (cVarH != null) {
            if (cVarH instanceof InterfaceC2711t) {
                b(s10, j10, abstractC2691d0, (InterfaceC2711t) cVarH, c2331c);
            } else if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                int i10 = 0;
                for (e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                    if ((cVarN1.o1() & iA) != 0) {
                        i10++;
                        if (i10 == 1) {
                            cVarH = cVarN1;
                        } else {
                            if (cVar2 == null) {
                                cVar2 = new I.c(new e.c[16], 0);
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

    public final void b(S s10, long j10, AbstractC2691d0 abstractC2691d0, InterfaceC2711t interfaceC2711t, C2331c c2331c) {
        InterfaceC2711t interfaceC2711t2 = this.f40032r;
        this.f40032r = interfaceC2711t;
        a aVar = this.f40031q;
        t layoutDirection = abstractC2691d0.getLayoutDirection();
        K0.d density = aVar.T0().getDensity();
        t layoutDirection2 = aVar.T0().getLayoutDirection();
        S sF = aVar.T0().F();
        long jB = aVar.T0().B();
        C2331c c2331cH = aVar.T0().H();
        d dVarT0 = aVar.T0();
        dVarT0.b(abstractC2691d0);
        dVarT0.C(layoutDirection);
        dVarT0.I(s10);
        dVarT0.G(j10);
        dVarT0.E(c2331c);
        s10.l();
        try {
            interfaceC2711t.o(this);
            s10.g();
            d dVarT1 = aVar.T0();
            dVarT1.b(density);
            dVarT1.C(layoutDirection2);
            dVarT1.I(sF);
            dVarT1.G(jB);
            dVarT1.E(c2331cH);
            this.f40032r = interfaceC2711t2;
        } catch (Throwable th) {
            s10.g();
            d dVarT2 = aVar.T0();
            dVarT2.b(density);
            dVarT2.C(layoutDirection2);
            dVarT2.I(sF);
            dVarT2.G(jB);
            dVarT2.E(c2331cH);
            throw th;
        }
    }

    @Override // p029c0.f
    public void f1(long j10, float f10, long j11, float f11, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f40031q.f1(j10, f10, j11, f11, gVar, abstractC1627a0, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // p029c0.c
    public void g1() {
        S sF = T0().F();
        InterfaceC2711t interfaceC2711t = this.f40032r;
        if (interfaceC2711t == null) {
            p156l0.a.c("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
            throw new Ma.g();
        }
        ?? B10 = L.b(interfaceC2711t);
        if (B10 == 0) {
            AbstractC2691d0 abstractC2691d0I = AbstractC2703k.i(interfaceC2711t, AbstractC2695f0.a(4));
            if (abstractC2691d0I.r2() == interfaceC2711t.e0()) {
                abstractC2691d0I = abstractC2691d0I.s2();
                n.d(abstractC2691d0I);
            }
            abstractC2691d0I.Q2(sF, T0().H());
            return;
        }
        int iA = AbstractC2695f0.a(4);
        ?? cVar = 0;
        while (B10 != 0) {
            if (B10 instanceof InterfaceC2711t) {
                o((InterfaceC2711t) B10, sF, T0().H());
            } else if ((B10.o1() & iA) != 0 && (B10 instanceof AbstractC2705m)) {
                e.c cVarN1 = ((AbstractC2705m) B10).N1();
                int i10 = 0;
                B10 = B10;
                cVar = cVar;
                while (cVarN1 != null) {
                    if ((cVarN1.o1() & iA) != 0) {
                        i10++;
                        cVar = cVar;
                        if (i10 == 1) {
                            B10 = cVarN1;
                        } else {
                            if (cVar == 0) {
                                cVar = new I.c(new e.c[16], 0);
                            }
                            if (B10 != 0) {
                                cVar.b(B10);
                                B10 = 0;
                            }
                            cVar.b(cVarN1);
                        }
                    }
                    cVarN1 = cVarN1.k1();
                    B10 = B10;
                    cVar = cVar;
                }
                if (i10 == 1) {
                }
            }
            B10 = AbstractC2703k.h(cVar);
        }
    }

    @Override // K0.d
    public float getDensity() {
        return this.f40031q.getDensity();
    }

    @Override // p029c0.f
    public t getLayoutDirection() {
        return this.f40031q.getLayoutDirection();
    }

    @Override // K0.d
    public int i0(float f10) {
        return this.f40031q.i0(f10);
    }

    @Override // p029c0.f
    public void i1(o0 o0Var, long j10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f40031q.i1(o0Var, j10, f10, gVar, abstractC1627a0, i10);
    }

    @Override // K0.d
    public float m0(long j10) {
        return this.f40031q.m0(j10);
    }

    public final void o(InterfaceC2711t interfaceC2711t, S s10, C2331c c2331c) {
        AbstractC2691d0 abstractC2691d0I = AbstractC2703k.i(interfaceC2711t, AbstractC2695f0.a(4));
        abstractC2691d0I.p1().i0().b(s10, s.c(abstractC2691d0I.g()), abstractC2691d0I, interfaceC2711t, c2331c);
    }

    @Override // p029c0.f
    public void w0(P p10, long j10, long j11, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f40031q.w0(p10, j10, j11, f10, gVar, abstractC1627a0, i10);
    }

    public /* synthetic */ K(a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new a() : aVar);
    }
}
