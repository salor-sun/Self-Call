package Fb;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.List;
import p026bb.n;
import p126ic.A0;
import p126ic.B0;
import p126ic.D0;
import p126ic.F;
import p126ic.G;
import p126ic.J0;
import p126ic.N0;
import p126ic.S;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends F {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5575a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5575a = iArr;
        }
    }

    @Override // p126ic.F
    public B0 a(m0 m0Var, G g10, A0 a10, S s10) {
        n.g(m0Var, "parameter");
        n.g(g10, ReactProgressBarViewManager.PROP_ATTR);
        n.g(a10, "typeParameterUpperBoundEraser");
        n.g(s10, "erasedUpperBound");
        if (!(g10 instanceof Fb.a)) {
            return super.a(m0Var, g10, a10, s10);
        }
        Fb.a aVarL = (Fb.a) g10;
        if (!aVarL.i()) {
            aVarL = aVarL.l(c.INFLEXIBLE);
        }
        int i10 = a.f5575a[aVarL.g().ordinal()];
        if (i10 == 1) {
            return new D0(N0.INVARIANT, s10);
        }
        if (i10 != 2 && i10 != 3) {
            throw new Ma.n();
        }
        if (!m0Var.o().f()) {
            return new D0(N0.INVARIANT, Yb.e.m(m0Var).I());
        }
        List listB = s10.U0().b();
        n.f(listB, "getParameters(...)");
        if (!listB.isEmpty()) {
            return new D0(N0.OUT_VARIANCE, s10);
        }
        B0 b0T = J0.t(m0Var, aVarL);
        n.d(b0T);
        return b0T;
    }
}
