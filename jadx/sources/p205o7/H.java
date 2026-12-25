package p205o7;

import A7.b;
import A7.f;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import p177m7.C2661a;
import p219p7.AbstractC2796c;
import p219p7.C2798e;
import p219p7.C2805l;
import p219p7.C2808o;
import p219p7.C2809p;

/* JADX INFO: loaded from: classes2.dex */
final class H implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2722e f40546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2719b f40548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f40549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f40550e;

    H(C2722e c2722e, int i10, C2719b c2719b, long j10, long j11, String str, String str2) {
        this.f40546a = c2722e;
        this.f40547b = i10;
        this.f40548c = c2719b;
        this.f40549d = j10;
        this.f40550e = j11;
    }

    static H b(C2722e c2722e, int i10, C2719b c2719b) {
        boolean zD;
        if (!c2722e.d()) {
            return null;
        }
        C2809p c2809pA = C2808o.b().a();
        if (c2809pA == null) {
            zD = true;
        } else {
            if (!c2809pA.c()) {
                return null;
            }
            zD = c2809pA.d();
            C2741y c2741yS = c2722e.s(c2719b);
            if (c2741yS != null) {
                if (!(c2741yS.s() instanceof AbstractC2796c)) {
                    return null;
                }
                AbstractC2796c abstractC2796c = (AbstractC2796c) c2741yS.s();
                if (abstractC2796c.H() && !abstractC2796c.c()) {
                    C2798e c2798eC = c(c2741yS, abstractC2796c, i10);
                    if (c2798eC == null) {
                        return null;
                    }
                    c2741yS.G();
                    zD = c2798eC.e();
                }
            }
        }
        return new H(c2722e, i10, c2719b, zD ? System.currentTimeMillis() : 0L, zD ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static C2798e c(C2741y c2741y, AbstractC2796c abstractC2796c, int i10) {
        int[] iArrB;
        int[] iArrC;
        C2798e c2798eF = abstractC2796c.F();
        if (c2798eF == null || !c2798eF.d() || ((iArrB = c2798eF.b()) != null ? !com.google.android.gms.common.util.b.a(iArrB, i10) : !((iArrC = c2798eF.c()) == null || !com.google.android.gms.common.util.b.a(iArrC, i10))) || c2741y.q() >= c2798eF.a()) {
            return null;
        }
        return c2798eF;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a A[PHI: r9
      0x009a: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x0098, B:44:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // A7.b
    public final void a(f fVar) {
        C2741y c2741yS;
        int iE;
        int i10;
        int i11;
        int iB;
        long j10;
        long j11;
        if (this.f40546a.d()) {
            C2809p c2809pA = C2808o.b().a();
            if ((c2809pA == null || c2809pA.c()) && (c2741yS = this.f40546a.s(this.f40548c)) != null && (c2741yS.s() instanceof AbstractC2796c)) {
                AbstractC2796c abstractC2796c = (AbstractC2796c) c2741yS.s();
                int i12 = 0;
                boolean zD = this.f40549d > 0;
                int iX = abstractC2796c.x();
                int iB2 = 100;
                if (c2809pA != null) {
                    zD &= c2809pA.d();
                    int iA = c2809pA.a();
                    int iB3 = c2809pA.b();
                    iE = c2809pA.e();
                    if (abstractC2796c.H() && !abstractC2796c.c()) {
                        C2798e c2798eC = c(c2741yS, abstractC2796c, this.f40547b);
                        if (c2798eC == null) {
                            return;
                        }
                        boolean z10 = c2798eC.e() && this.f40549d > 0;
                        iB3 = c2798eC.a();
                        zD = z10;
                    }
                    i11 = iA;
                    i10 = iB3;
                } else {
                    iE = 0;
                    i10 = 100;
                    i11 = 5000;
                }
                C2722e c2722e = this.f40546a;
                int iElapsedRealtime = -1;
                if (fVar.g()) {
                    iB = 0;
                } else if (fVar.e()) {
                    i12 = iB2;
                    iB = -1;
                } else {
                    Exception excC = fVar.c();
                    if (excC instanceof p191n7.b) {
                        Status statusA = ((p191n7.b) excC).a();
                        iB2 = statusA.b();
                        C2661a c2661aA = statusA.a();
                        if (c2661aA == null) {
                            i12 = iB2;
                            iB = -1;
                        } else {
                            iB = c2661aA.b();
                            i12 = iB2;
                        }
                    } else {
                        i12 = 101;
                        iB = -1;
                    }
                }
                if (zD) {
                    long j12 = this.f40549d;
                    long j13 = this.f40550e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j13);
                    j11 = jCurrentTimeMillis;
                    j10 = j12;
                } else {
                    j10 = 0;
                    j11 = 0;
                }
                c2722e.A(new C2805l(this.f40547b, i12, iB, j10, j11, null, null, iX, iElapsedRealtime), iE, i11, i10);
            }
        }
    }
}
