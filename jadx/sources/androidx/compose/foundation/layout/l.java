package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import p170m0.t;
import p198o0.D;

/* JADX INFO: loaded from: classes.dex */
final class l extends androidx.compose.ui.e.c implements D {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private p337y.D f21593E;

    public l(p337y.D d10) {
        this.f21593E = d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D N1(androidx.compose.ui.layout.m mVar, int i10, int i11, androidx.compose.ui.layout.m.a aVar) {
        androidx.compose.ui.layout.m.a.L(aVar, mVar, i10, i11, 0.0f, 4, null);
        return Ma.D.f10906a;
    }

    public final void O1(p337y.D d10) {
        this.f21593E = d10;
    }

    @Override // p198o0.D
    public t d0(androidx.compose.ui.layout.j jVar, p170m0.r rVar, long j10) {
        float fD = this.f21593E.d(jVar.getLayoutDirection());
        float fC = this.f21593E.c();
        float fB = this.f21593E.b(jVar.getLayoutDirection());
        float fA = this.f21593E.a();
        float f10 = 0;
        if (!((K0.h.h(fA, K0.h.j(f10)) >= 0) & (K0.h.h(fD, K0.h.j(f10)) >= 0) & (K0.h.h(fC, K0.h.j(f10)) >= 0) & (K0.h.h(fB, K0.h.j(f10)) >= 0))) {
            p351z.a.a("Padding must be non-negative");
        }
        final int iI0 = jVar.i0(fD);
        int iI1 = jVar.i0(fB) + iI0;
        final int iI2 = jVar.i0(fC);
        int iI3 = jVar.i0(fA) + iI2;
        final androidx.compose.ui.layout.m mVarU = rVar.U(K0.c.i(j10, -iI1, -iI3));
        return androidx.compose.ui.layout.j.k0(jVar, K0.c.g(j10, mVarU.C0() + iI1), K0.c.f(j10, mVarU.t0() + iI3), null, new Function1() { // from class: androidx.compose.foundation.layout.k
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return l.N1(mVarU, iI0, iI2, (androidx.compose.ui.layout.m.a) obj);
            }
        }, 4, null);
    }
}
