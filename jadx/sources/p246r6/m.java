package p246r6;

import G5.b;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends Animation {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f42450q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final WeakReference f42451r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f42452s;

    public static final class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f42453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f42454b;

        public a(View view) {
            n.g(view, "view");
            this.f42453a = new WeakReference(view);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            n.g(animation, "animation");
            View view = (View) this.f42453a.get();
            if (view == null || !this.f42454b) {
                return;
            }
            view.setLayerType(0, null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            n.g(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            n.g(animation, "animation");
            View view = (View) this.f42453a.get();
            if (view != null && view.hasOverlappingRendering() && view.getLayerType() == 0) {
                this.f42454b = true;
                view.setLayerType(2, null);
            }
        }
    }

    public m(View view, float f10, float f11) {
        n.g(view, "view");
        this.f42450q = f10;
        this.f42451r = new WeakReference(view);
        this.f42452s = f11 - f10;
        setAnimationListener(new a(view));
        b.a("OpacityAnimation", G5.a.ERROR);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f10, Transformation transformation) {
        n.g(transformation, "t");
        View view = (View) this.f42451r.get();
        if (view != null) {
            view.setAlpha(this.f42450q + (this.f42452s * f10));
        }
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return false;
    }
}
