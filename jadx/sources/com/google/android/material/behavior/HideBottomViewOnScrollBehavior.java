package com.google.android.material.behavior;

import O7.d;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.support.v4.media.session.b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f31931j = B7.a.f1298K;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f31932k = B7.a.f1300M;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f31933l = B7.a.f1305R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f31934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f31937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeInterpolator f31938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f31939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f31940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f31941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewPropertyAnimator f31942i;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f31942i = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f31934a = new LinkedHashSet();
        this.f31939f = 0;
        this.f31940g = 2;
        this.f31941h = 0;
    }

    private void F(View view, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f31942i = view.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new a());
    }

    private void M(View view, int i10) {
        this.f31940g = i10;
        Iterator it = this.f31934a.iterator();
        if (it.hasNext()) {
            b.a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        return i10 == 2;
    }

    public boolean G() {
        return this.f31940g == 1;
    }

    public boolean H() {
        return this.f31940g == 2;
    }

    public void I(View view) {
        J(view, true);
    }

    public void J(View view, boolean z10) {
        if (G()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f31942i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 1);
        int i10 = this.f31939f + this.f31941h;
        if (z10) {
            F(view, i10, this.f31936c, this.f31938e);
        } else {
            view.setTranslationY(i10);
        }
    }

    public void K(View view) {
        L(view, true);
    }

    public void L(View view, boolean z10) {
        if (H()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f31942i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 2);
        if (z10) {
            F(view, 0, this.f31935b, this.f31937d);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        this.f31939f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f31935b = d.f(view.getContext(), f31931j, 225);
        this.f31936c = d.f(view.getContext(), f31932k, 175);
        Context context = view.getContext();
        int i11 = f31933l;
        this.f31937d = d.g(context, i11, C7.a.f2536d);
        this.f31938e = d.g(view.getContext(), i11, C7.a.f2535c);
        return super.l(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            I(view);
        } else if (i11 < 0) {
            K(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31934a = new LinkedHashSet();
        this.f31939f = 0;
        this.f31940g = 2;
        this.f31941h = 0;
    }
}
