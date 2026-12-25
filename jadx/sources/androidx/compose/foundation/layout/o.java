package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p170m0.t;
import p198o0.D;

/* JADX INFO: loaded from: classes.dex */
final class o extends androidx.compose.ui.e.c implements D {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f21609E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f21610F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f21611G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private float f21612H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f21613I;

    public /* synthetic */ o(float f10, float f11, float f12, float f13, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    private final long N1(K0.d dVar) {
        int iI0;
        int iI1;
        int iI2;
        int i10 = 0;
        if (Float.isNaN(this.f21611G)) {
            iI0 = Integer.MAX_VALUE;
        } else {
            iI0 = dVar.i0(this.f21611G);
            if (iI0 < 0) {
                iI0 = 0;
            }
        }
        if (Float.isNaN(this.f21612H)) {
            iI1 = Integer.MAX_VALUE;
        } else {
            iI1 = dVar.i0(this.f21612H);
            if (iI1 < 0) {
                iI1 = 0;
            }
        }
        if (Float.isNaN(this.f21609E)) {
            iI2 = 0;
        } else {
            iI2 = dVar.i0(this.f21609E);
            if (iI2 < 0) {
                iI2 = 0;
            }
            if (iI2 > iI0) {
                iI2 = iI0;
            }
            if (iI2 == Integer.MAX_VALUE) {
                iI2 = 0;
            }
        }
        if (!Float.isNaN(this.f21610F)) {
            int iI3 = dVar.i0(this.f21610F);
            if (iI3 < 0) {
                iI3 = 0;
            }
            if (iI3 > iI1) {
                iI3 = iI1;
            }
            if (iI3 != Integer.MAX_VALUE) {
                i10 = iI3;
            }
        }
        return K0.c.a(iI2, iI0, i10, iI1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D O1(androidx.compose.ui.layout.m mVar, androidx.compose.ui.layout.m.a aVar) {
        androidx.compose.ui.layout.m.a.S(aVar, mVar, 0, 0, 0.0f, 4, null);
        return Ma.D.f10906a;
    }

    public final void P1(boolean z10) {
        this.f21613I = z10;
    }

    public final void Q1(float f10) {
        this.f21612H = f10;
    }

    public final void R1(float f10) {
        this.f21611G = f10;
    }

    public final void S1(float f10) {
        this.f21610F = f10;
    }

    public final void T1(float f10) {
        this.f21609E = f10;
    }

    @Override // p198o0.D
    public t d0(androidx.compose.ui.layout.j jVar, p170m0.r rVar, long j10) {
        int iN;
        int iL;
        int iM;
        int iK;
        long jA;
        long jN1 = N1(jVar);
        if (this.f21613I) {
            jA = K0.c.e(j10, jN1);
        } else {
            if (Float.isNaN(this.f21609E)) {
                iN = K0.b.n(j10);
                int iL2 = K0.b.l(jN1);
                if (iN > iL2) {
                    iN = iL2;
                }
            } else {
                iN = K0.b.n(jN1);
            }
            if (Float.isNaN(this.f21611G)) {
                iL = K0.b.l(j10);
                int iN2 = K0.b.n(jN1);
                if (iL < iN2) {
                    iL = iN2;
                }
            } else {
                iL = K0.b.l(jN1);
            }
            if (Float.isNaN(this.f21610F)) {
                iM = K0.b.m(j10);
                int iK2 = K0.b.k(jN1);
                if (iM > iK2) {
                    iM = iK2;
                }
            } else {
                iM = K0.b.m(jN1);
            }
            if (Float.isNaN(this.f21612H)) {
                iK = K0.b.k(j10);
                int iM2 = K0.b.m(jN1);
                if (iK < iM2) {
                    iK = iM2;
                }
            } else {
                iK = K0.b.k(jN1);
            }
            jA = K0.c.a(iN, iL, iM, iK);
        }
        final androidx.compose.ui.layout.m mVarU = rVar.U(jA);
        return androidx.compose.ui.layout.j.k0(jVar, mVarU.C0(), mVarU.t0(), null, new Function1() { // from class: androidx.compose.foundation.layout.n
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return o.O1(mVarU, (androidx.compose.ui.layout.m.a) obj);
            }
        }, 4, null);
    }

    private o(float f10, float f11, float f12, float f13, boolean z10) {
        this.f21609E = f10;
        this.f21610F = f11;
        this.f21611G = f12;
        this.f21612H = f13;
        this.f21613I = z10;
    }
}
