package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class K implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f23386q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ViewTreeObserver f23387r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f23388s;

    private K(View view, Runnable runnable) {
        this.f23386q = view;
        this.f23387r = view.getViewTreeObserver();
        this.f23388s = runnable;
    }

    public static K a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        K k10 = new K(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(k10);
        view.addOnAttachStateChangeListener(k10);
        return k10;
    }

    public void b() {
        if (this.f23387r.isAlive()) {
            this.f23387r.removeOnPreDrawListener(this);
        } else {
            this.f23386q.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f23386q.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f23388s.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f23387r = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
