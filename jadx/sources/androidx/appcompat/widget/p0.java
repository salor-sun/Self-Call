package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1741d0;

/* JADX INFO: loaded from: classes.dex */
class p0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static p0 f21312A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static p0 f21313B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f21314q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final CharSequence f21315r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f21316s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f21317t = new Runnable() { // from class: androidx.appcompat.widget.n0
        @Override // java.lang.Runnable
        public final void run() {
            this.f21307q.h(false);
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f21318u = new Runnable() { // from class: androidx.appcompat.widget.o0
        @Override // java.lang.Runnable
        public final void run() {
            this.f21308q.d();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f21319v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21320w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private q0 f21321x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f21322y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f21323z;

    private p0(View view, CharSequence charSequence) {
        this.f21314q = view;
        this.f21315r = charSequence;
        this.f21316s = AbstractC1741d0.g(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f21314q.removeCallbacks(this.f21317t);
    }

    private void c() {
        this.f21323z = true;
    }

    private void e() {
        this.f21314q.postDelayed(this.f21317t, ViewConfiguration.getLongPressTimeout());
    }

    private static void f(p0 p0Var) {
        p0 p0Var2 = f21312A;
        if (p0Var2 != null) {
            p0Var2.b();
        }
        f21312A = p0Var;
        if (p0Var != null) {
            p0Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        p0 p0Var = f21312A;
        if (p0Var != null && p0Var.f21314q == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new p0(view, charSequence);
            return;
        }
        p0 p0Var2 = f21313B;
        if (p0Var2 != null && p0Var2.f21314q == view) {
            p0Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean i(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f21323z && Math.abs(x10 - this.f21319v) <= this.f21316s && Math.abs(y10 - this.f21320w) <= this.f21316s) {
            return false;
        }
        this.f21319v = x10;
        this.f21320w = y10;
        this.f21323z = false;
        return true;
    }

    void d() {
        if (f21313B == this) {
            f21313B = null;
            q0 q0Var = this.f21321x;
            if (q0Var != null) {
                q0Var.c();
                this.f21321x = null;
                c();
                this.f21314q.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f21312A == this) {
            f(null);
        }
        this.f21314q.removeCallbacks(this.f21318u);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z10) {
        long longPressTimeout;
        long j10;
        long j11;
        if (this.f21314q.isAttachedToWindow()) {
            f(null);
            p0 p0Var = f21313B;
            if (p0Var != null) {
                p0Var.d();
            }
            f21313B = this;
            this.f21322y = z10;
            q0 q0Var = new q0(this.f21314q.getContext());
            this.f21321x = q0Var;
            q0Var.e(this.f21314q, this.f21319v, this.f21320w, this.f21322y, this.f21315r);
            this.f21314q.addOnAttachStateChangeListener(this);
            if (this.f21322y) {
                j11 = 2500;
            } else {
                if ((AbstractC1735a0.K(this.f21314q) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 15000;
                }
                j11 = j10 - longPressTimeout;
            }
            this.f21314q.removeCallbacks(this.f21318u);
            this.f21314q.postDelayed(this.f21318u, j11);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f21321x != null && this.f21322y) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f21314q.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f21314q.isEnabled() && this.f21321x == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f21319v = view.getWidth() / 2;
        this.f21320w = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
