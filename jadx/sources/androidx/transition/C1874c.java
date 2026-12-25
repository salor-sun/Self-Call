package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1874c extends K {

    /* JADX INFO: renamed from: androidx.transition.c$a */
    private static class a extends AnimatorListenerAdapter implements AbstractC1882k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f26120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26121b = false;

        a(View view) {
            this.f26120a = view;
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void a(AbstractC1882k abstractC1882k) {
            this.f26120a.setTag(AbstractC1879h.f26144d, null);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void b(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void c(AbstractC1882k abstractC1882k) {
            this.f26120a.setTag(AbstractC1879h.f26144d, Float.valueOf(this.f26120a.getVisibility() == 0 ? y.b(this.f26120a) : 0.0f));
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void f(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void g(AbstractC1882k abstractC1882k, boolean z10) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            y.e(this.f26120a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f26120a.hasOverlappingRendering() && this.f26120a.getLayerType() == 0) {
                this.f26121b = true;
                this.f26120a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f26121b) {
                this.f26120a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            y.e(this.f26120a, 1.0f);
            y.a(this.f26120a);
        }
    }

    public C1874c(int i10) {
        q0(i10);
    }

    private Animator r0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        y.e(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) y.f26223b, f11);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        A().c(aVar);
        return objectAnimatorOfFloat;
    }

    private static float s0(v vVar, float f10) {
        Float f11;
        return (vVar == null || (f11 = (Float) vVar.f26214a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // androidx.transition.K, androidx.transition.AbstractC1882k
    public void k(v vVar) {
        super.k(vVar);
        Float fValueOf = (Float) vVar.f26215b.getTag(AbstractC1879h.f26144d);
        if (fValueOf == null) {
            fValueOf = vVar.f26215b.getVisibility() == 0 ? Float.valueOf(y.b(vVar.f26215b)) : Float.valueOf(0.0f);
        }
        vVar.f26214a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.K
    public Animator m0(ViewGroup viewGroup, View view, v vVar, v vVar2) {
        y.c(view);
        return r0(view, s0(vVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.K
    public Animator o0(ViewGroup viewGroup, View view, v vVar, v vVar2) {
        y.c(view);
        Animator animatorR0 = r0(view, s0(vVar, 1.0f), 0.0f);
        if (animatorR0 == null) {
            y.e(view, s0(vVar2, 1.0f));
        }
        return animatorR0;
    }

    public C1874c() {
    }
}
