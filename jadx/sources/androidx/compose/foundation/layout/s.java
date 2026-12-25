package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p170m0.t;
import p198o0.D;
import p337y.w;

/* JADX INFO: loaded from: classes.dex */
final class s extends androidx.compose.ui.e.c implements D {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private w f21622E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f21623F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Function2 f21624G;

    public s(w wVar, boolean z10, Function2 function2) {
        this.f21622E = wVar;
        this.f21623F = z10;
        this.f21624G = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D N1(s sVar, int i10, androidx.compose.ui.layout.m mVar, int i11, androidx.compose.ui.layout.j jVar, androidx.compose.ui.layout.m.a aVar) {
        androidx.compose.ui.layout.m.a.P(aVar, mVar, ((K0.n) sVar.f21624G.w(K0.r.b(K0.r.c((((long) (i10 - mVar.C0())) << 32) | (((long) (i11 - mVar.t0())) & 4294967295L))), jVar.getLayoutDirection())).m(), 0.0f, 2, null);
        return Ma.D.f10906a;
    }

    public final void O1(Function2 function2) {
        this.f21624G = function2;
    }

    public final void P1(w wVar) {
        this.f21622E = wVar;
    }

    public final void Q1(boolean z10) {
        this.f21623F = z10;
    }

    @Override // p198o0.D
    public t d0(final androidx.compose.ui.layout.j jVar, p170m0.r rVar, long j10) {
        w wVar = this.f21622E;
        w wVar2 = w.Vertical;
        int iN = wVar != wVar2 ? 0 : K0.b.n(j10);
        w wVar3 = this.f21622E;
        w wVar4 = w.Horizontal;
        final androidx.compose.ui.layout.m mVarU = rVar.U(K0.c.a(iN, (this.f21622E == wVar2 || !this.f21623F) ? K0.b.l(j10) : Integer.MAX_VALUE, wVar3 == wVar4 ? K0.b.m(j10) : 0, (this.f21622E == wVar4 || !this.f21623F) ? K0.b.k(j10) : Integer.MAX_VALUE));
        final int iM = p111hb.g.m(mVarU.C0(), K0.b.n(j10), K0.b.l(j10));
        final int iM2 = p111hb.g.m(mVarU.t0(), K0.b.m(j10), K0.b.k(j10));
        return androidx.compose.ui.layout.j.k0(jVar, iM, iM2, null, new Function1() { // from class: androidx.compose.foundation.layout.r
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return s.N1(this.f21617q, iM, mVarU, iM2, jVar, (androidx.compose.ui.layout.m.a) obj);
            }
        }, 4, null);
    }
}
