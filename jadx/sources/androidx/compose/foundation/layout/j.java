package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p170m0.t;
import p198o0.D;

/* JADX INFO: loaded from: classes.dex */
final class j extends androidx.compose.ui.e.c implements D {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f21585E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f21586F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f21587G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private float f21588H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f21589I;

    public /* synthetic */ j(float f10, float f11, float f12, float f13, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D N1(j jVar, androidx.compose.ui.layout.m mVar, androidx.compose.ui.layout.m.a aVar) {
        if (jVar.f21589I) {
            androidx.compose.ui.layout.m.a.S(aVar, mVar, aVar.i0(jVar.f21585E), aVar.i0(jVar.f21586F), 0.0f, 4, null);
        } else {
            androidx.compose.ui.layout.m.a.L(aVar, mVar, aVar.i0(jVar.f21585E), aVar.i0(jVar.f21586F), 0.0f, 4, null);
        }
        return Ma.D.f10906a;
    }

    public final void O1(float f10) {
        this.f21588H = f10;
    }

    public final void P1(float f10) {
        this.f21587G = f10;
    }

    public final void Q1(boolean z10) {
        this.f21589I = z10;
    }

    public final void R1(float f10) {
        this.f21585E = f10;
    }

    public final void S1(float f10) {
        this.f21586F = f10;
    }

    @Override // p198o0.D
    public t d0(androidx.compose.ui.layout.j jVar, p170m0.r rVar, long j10) {
        int iI0 = jVar.i0(this.f21585E) + jVar.i0(this.f21587G);
        int iI1 = jVar.i0(this.f21586F) + jVar.i0(this.f21588H);
        final androidx.compose.ui.layout.m mVarU = rVar.U(K0.c.i(j10, -iI0, -iI1));
        return androidx.compose.ui.layout.j.k0(jVar, K0.c.g(j10, mVarU.C0() + iI0), K0.c.f(j10, mVarU.t0() + iI1), null, new Function1() { // from class: androidx.compose.foundation.layout.i
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return j.N1(this.f21583q, mVarU, (androidx.compose.ui.layout.m.a) obj);
            }
        }, 4, null);
    }

    private j(float f10, float f11, float f12, float f13, boolean z10) {
        this.f21585E = f10;
        this.f21586F = f11;
        this.f21587G = f12;
        this.f21588H = f13;
        this.f21589I = z10;
    }
}
