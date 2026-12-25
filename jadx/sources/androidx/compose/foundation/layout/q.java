package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p170m0.t;
import p198o0.D;

/* JADX INFO: loaded from: classes.dex */
final class q extends androidx.compose.ui.e.c implements D {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f21615E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f21616F;

    public /* synthetic */ q(float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D N1(androidx.compose.ui.layout.m mVar, androidx.compose.ui.layout.m.a aVar) {
        androidx.compose.ui.layout.m.a.S(aVar, mVar, 0, 0, 0.0f, 4, null);
        return Ma.D.f10906a;
    }

    public final void O1(float f10) {
        this.f21616F = f10;
    }

    public final void P1(float f10) {
        this.f21615E = f10;
    }

    @Override // p198o0.D
    public t d0(androidx.compose.ui.layout.j jVar, p170m0.r rVar, long j10) {
        int iN;
        int iM;
        if (Float.isNaN(this.f21615E) || K0.b.n(j10) != 0) {
            iN = K0.b.n(j10);
        } else {
            int iI0 = jVar.i0(this.f21615E);
            iN = K0.b.l(j10);
            if (iI0 < 0) {
                iI0 = 0;
            }
            if (iI0 <= iN) {
                iN = iI0;
            }
        }
        int iL = K0.b.l(j10);
        if (Float.isNaN(this.f21616F) || K0.b.m(j10) != 0) {
            iM = K0.b.m(j10);
        } else {
            int iI1 = jVar.i0(this.f21616F);
            iM = K0.b.k(j10);
            int i10 = iI1 >= 0 ? iI1 : 0;
            if (i10 <= iM) {
                iM = i10;
            }
        }
        final androidx.compose.ui.layout.m mVarU = rVar.U(K0.c.a(iN, iL, iM, K0.b.k(j10)));
        return androidx.compose.ui.layout.j.k0(jVar, mVarU.C0(), mVarU.t0(), null, new Function1() { // from class: androidx.compose.foundation.layout.p
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return q.N1(mVarU, (androidx.compose.ui.layout.m.a) obj);
            }
        }, 4, null);
    }

    private q(float f10, float f11) {
        this.f21615E = f10;
        this.f21616F = f11;
    }
}
