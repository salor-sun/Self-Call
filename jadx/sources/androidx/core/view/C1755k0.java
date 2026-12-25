package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.core.view.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1755k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f23472a;

    /* JADX INFO: renamed from: androidx.core.view.k0$a */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1757l0 f23473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f23474b;

        a(InterfaceC1757l0 interfaceC1757l0, View view) {
            this.f23473a = interfaceC1757l0;
            this.f23474b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f23473a.a(this.f23474b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f23473a.b(this.f23474b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f23473a.c(this.f23474b);
        }
    }

    C1755k0(View view) {
        this.f23472a = new WeakReference(view);
    }

    private void h(View view, InterfaceC1757l0 interfaceC1757l0) {
        if (interfaceC1757l0 != null) {
            view.animate().setListener(new a(interfaceC1757l0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public C1755k0 b(float f10) {
        View view = (View) this.f23472a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = (View) this.f23472a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.f23472a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public C1755k0 e(long j10) {
        View view = (View) this.f23472a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public C1755k0 f(Interpolator interpolator) {
        View view = (View) this.f23472a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public C1755k0 g(InterfaceC1757l0 interfaceC1757l0) {
        View view = (View) this.f23472a.get();
        if (view != null) {
            h(view, interfaceC1757l0);
        }
        return this;
    }

    public C1755k0 i(long j10) {
        View view = (View) this.f23472a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public C1755k0 j(final InterfaceC1761n0 interfaceC1761n0) {
        final View view = (View) this.f23472a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC1761n0 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.j0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    interfaceC1761n0.a(view);
                }
            } : null);
        }
        return this;
    }

    public void k() {
        View view = (View) this.f23472a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public C1755k0 l(float f10) {
        View view = (View) this.f23472a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
