package J8;

import C8.l;
import android.content.Context;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.U;
import com.swmansion.rnscreens.C2318o;
import com.swmansion.rnscreens.T;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends CoordinatorLayout implements U {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final T f7909O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final U f7910P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final Animation.AnimationListener f7911Q;

    public static final class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            n.g(animation, "animation");
            e.this.getFragment$react_native_screens_release().h2();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            n.g(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            n.g(animation, "animation");
            e.this.getFragment$react_native_screens_release().i2();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, T t10, U u10) {
        super(context);
        n.g(context, "context");
        n.g(t10, "fragment");
        n.g(u10, "pointerEventsImpl");
        this.f7909O = t10;
        this.f7910P = u10;
        this.f7911Q = new a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        if (getVisibility() != 4) {
            super.clearFocus();
        }
    }

    public final T getFragment$react_native_screens_release() {
        return this.f7909O;
    }

    @Override // com.facebook.react.uimanager.U
    public K getPointerEvents() {
        return this.f7910P.getPointerEvents();
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        n.f(windowInsetsOnApplyWindowInsets, "onApplyWindowInsets(...)");
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (l.d(this.f7909O.f())) {
            this.f7909O.f().s(z10);
        }
    }

    @Override // android.view.View
    public void startAnimation(Animation animation) {
        n.g(animation, "animation");
        I8.a aVar = new I8.a(this.f7909O);
        aVar.setDuration(animation.getDuration());
        if ((animation instanceof AnimationSet) && !this.f7909O.u0()) {
            AnimationSet animationSet = (AnimationSet) animation;
            animationSet.addAnimation(aVar);
            animationSet.setAnimationListener(this.f7911Q);
            super.startAnimation(animationSet);
            return;
        }
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.addAnimation(animation);
        animationSet2.addAnimation(aVar);
        animationSet2.setAnimationListener(this.f7911Q);
        super.startAnimation(animationSet2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Context context, T t10) {
        this(context, t10, new C2318o());
        n.g(context, "context");
        n.g(t10, "fragment");
    }
}
