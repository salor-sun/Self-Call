package p126ic;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import p026bb.n;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class F {
    public static /* synthetic */ B0 b(F f10, m0 m0Var, G g10, A0 a10, S s10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if ((i10 & 8) != 0) {
            s10 = a10.e(m0Var, g10);
        }
        return f10.a(m0Var, g10, a10, s10);
    }

    public B0 a(m0 m0Var, G g10, A0 a10, S s10) {
        n.g(m0Var, "parameter");
        n.g(g10, ReactProgressBarViewManager.PROP_ATTR);
        n.g(a10, "typeParameterUpperBoundEraser");
        n.g(s10, "erasedUpperBound");
        return new D0(N0.OUT_VARIANCE, s10);
    }
}
