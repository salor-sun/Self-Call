package I8;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.swmansion.rnscreens.C2328z;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Animation {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2328z f7600q;

    public a(C2328z c2328z) {
        n.g(c2328z, "mFragment");
        this.f7600q = c2328z;
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f10, Transformation transformation) {
        n.g(transformation, "t");
        super.applyTransformation(f10, transformation);
        C2328z c2328z = this.f7600q;
        c2328z.e2(f10, !c2328z.v0());
    }
}
