package com.google.android.material.bottomappbar;

import B7.a;
import B7.j;
import android.content.Context;
import android.graphics.Rect;
import android.support.v4.media.session.b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1735a0;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final int f31961n0 = j.f1583o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final int f31962o0 = a.f1298K;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f31963p0 = a.f1305R;

    static /* synthetic */ void U(BottomAppBar bottomAppBar) {
        throw null;
    }

    static /* synthetic */ View V(BottomAppBar bottomAppBar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void X(BottomAppBar bottomAppBar, View view) {
        ((CoordinatorLayout.f) view.getLayoutParams()).f23306d = 17;
        throw null;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Rect f31964m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private WeakReference f31965n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f31966o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final View.OnLayoutChangeListener f31967p;

        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                b.a(Behavior.this.f31965n.get());
                view.removeOnLayoutChangeListener(this);
            }
        }

        public Behavior() {
            this.f31967p = new a();
            this.f31964m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            b.a(view);
            return P(coordinatorLayout, null, view2, view3, i10, i11);
        }

        public boolean O(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i10) {
            this.f31965n = new WeakReference(bottomAppBar);
            View viewV = BottomAppBar.V(bottomAppBar);
            if (viewV != null && !AbstractC1735a0.R(viewV)) {
                BottomAppBar.X(bottomAppBar, viewV);
                this.f31966o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) viewV.getLayoutParams())).bottomMargin;
                viewV.addOnLayoutChangeListener(this.f31967p);
                BottomAppBar.U(bottomAppBar);
            }
            coordinatorLayout.K(bottomAppBar, i10);
            return super.l(coordinatorLayout, bottomAppBar, i10);
        }

        public boolean P(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i10, int i11) {
            throw null;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            b.a(view);
            return O(coordinatorLayout, null, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f31967p = new a();
            this.f31964m = new Rect();
        }
    }
}
