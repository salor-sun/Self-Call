package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import p170m0.t;
import p198o0.D;
import p198o0.G;

/* JADX INFO: loaded from: classes.dex */
final class g extends androidx.compose.ui.e.c implements D {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Function1 f21580E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f21581F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f21582G;

    public g(Function1 function1, boolean z10) {
        this.f21580E = function1;
        this.f21581F = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D N1(g gVar, androidx.compose.ui.layout.m mVar, androidx.compose.ui.layout.m.a aVar) {
        long jM = ((K0.n) gVar.f21580E.c(aVar)).m();
        if (gVar.f21581F) {
            androidx.compose.ui.layout.m.a.V(aVar, mVar, K0.n.g(jM), K0.n.h(jM), 0.0f, null, 12, null);
        } else {
            androidx.compose.ui.layout.m.a.Y(aVar, mVar, K0.n.g(jM), K0.n.h(jM), 0.0f, null, 12, null);
        }
        return Ma.D.f10906a;
    }

    public final void O1(Function1 function1, boolean z10) {
        if (this.f21580E != function1 || this.f21581F != z10) {
            G.c(this);
        }
        this.f21580E = function1;
        this.f21581F = z10;
    }

    @Override // p198o0.D
    public t d0(androidx.compose.ui.layout.j jVar, p170m0.r rVar, long j10) {
        final androidx.compose.ui.layout.m mVarU = rVar.U(j10);
        return androidx.compose.ui.layout.j.k0(jVar, mVarU.C0(), mVarU.t0(), null, new Function1() { // from class: androidx.compose.foundation.layout.f
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return g.N1(this.f21578q, mVarU, (androidx.compose.ui.layout.m.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.e.c
    public boolean r1() {
        return this.f21582G;
    }
}
