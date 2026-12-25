package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import p170m0.t;
import p198o0.D;
import p337y.w;

/* JADX INFO: loaded from: classes.dex */
final class d extends androidx.compose.ui.e.c implements D {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private w f21576E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f21577F;

    public d(w wVar, float f10) {
        this.f21576E = wVar;
        this.f21577F = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D N1(androidx.compose.ui.layout.m mVar, androidx.compose.ui.layout.m.a aVar) {
        androidx.compose.ui.layout.m.a.S(aVar, mVar, 0, 0, 0.0f, 4, null);
        return Ma.D.f10906a;
    }

    public final void O1(w wVar) {
        this.f21576E = wVar;
    }

    public final void P1(float f10) {
        this.f21577F = f10;
    }

    @Override // p198o0.D
    public t d0(androidx.compose.ui.layout.j jVar, p170m0.r rVar, long j10) {
        int iN;
        int iL;
        int iK;
        int iK2;
        if (!K0.b.h(j10) || this.f21576E == w.Vertical) {
            iN = K0.b.n(j10);
            iL = K0.b.l(j10);
        } else {
            int iRound = Math.round(K0.b.l(j10) * this.f21577F);
            int iN2 = K0.b.n(j10);
            iN = K0.b.l(j10);
            if (iRound < iN2) {
                iRound = iN2;
            }
            if (iRound <= iN) {
                iN = iRound;
            }
            iL = iN;
        }
        if (!K0.b.g(j10) || this.f21576E == w.Horizontal) {
            int iM = K0.b.m(j10);
            iK = K0.b.k(j10);
            iK2 = iM;
        } else {
            int iRound2 = Math.round(K0.b.k(j10) * this.f21577F);
            int iM2 = K0.b.m(j10);
            iK2 = K0.b.k(j10);
            if (iRound2 < iM2) {
                iRound2 = iM2;
            }
            if (iRound2 <= iK2) {
                iK2 = iRound2;
            }
            iK = iK2;
        }
        final androidx.compose.ui.layout.m mVarU = rVar.U(K0.c.a(iN, iL, iK2, iK));
        return androidx.compose.ui.layout.j.k0(jVar, mVarU.C0(), mVarU.t0(), null, new Function1() { // from class: androidx.compose.foundation.layout.c
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return d.N1(mVarU, (androidx.compose.ui.layout.m.a) obj);
            }
        }, 4, null);
    }
}
