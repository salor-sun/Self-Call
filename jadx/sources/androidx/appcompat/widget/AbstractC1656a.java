package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1755k0;
import androidx.core.view.InterfaceC1757l0;

/* JADX INFO: renamed from: androidx.appcompat.widget.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1656a extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final C0295a f21099q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final Context f21100r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected ActionMenuView f21101s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected C1658c f21102t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f21103u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected C1755k0 f21104v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f21105w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f21106x;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0295a implements InterfaceC1757l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21107a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21108b;

        protected C0295a() {
        }

        @Override // androidx.core.view.InterfaceC1757l0
        public void a(View view) {
            this.f21107a = true;
        }

        @Override // androidx.core.view.InterfaceC1757l0
        public void b(View view) {
            if (this.f21107a) {
                return;
            }
            AbstractC1656a abstractC1656a = AbstractC1656a.this;
            abstractC1656a.f21104v = null;
            AbstractC1656a.super.setVisibility(this.f21108b);
        }

        @Override // androidx.core.view.InterfaceC1757l0
        public void c(View view) {
            AbstractC1656a.super.setVisibility(0);
            this.f21107a = false;
        }

        public C0295a d(C1755k0 c1755k0, int i10) {
            AbstractC1656a.this.f21104v = c1755k0;
            this.f21108b = i10;
            return this;
        }
    }

    AbstractC1656a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21099q = new C0295a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(p099h.a.f36106a, typedValue, true) || typedValue.resourceId == 0) {
            this.f21100r = context;
        } else {
            this.f21100r = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    protected int c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    protected int e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public C1755k0 f(int i10, long j10) {
        C1755k0 c1755k0 = this.f21104v;
        if (c1755k0 != null) {
            c1755k0.c();
        }
        if (i10 != 0) {
            C1755k0 c1755k0B = AbstractC1735a0.e(this).b(0.0f);
            c1755k0B.e(j10);
            c1755k0B.g(this.f21099q.d(c1755k0B, i10));
            return c1755k0B;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C1755k0 c1755k0B2 = AbstractC1735a0.e(this).b(1.0f);
        c1755k0B2.e(j10);
        c1755k0B2.g(this.f21099q.d(c1755k0B2, i10));
        return c1755k0B2;
    }

    public int getAnimatedVisibility() {
        return this.f21104v != null ? this.f21099q.f21108b : getVisibility();
    }

    public int getContentHeight() {
        return this.f21103u;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, p099h.j.f36402a, p099h.a.f36108c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(p099h.j.f36447j, 0));
        typedArrayObtainStyledAttributes.recycle();
        C1658c c1658c = this.f21102t;
        if (c1658c != null) {
            c1658c.H(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f21106x = false;
        }
        if (!this.f21106x) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f21106x = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f21106x = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f21105w = false;
        }
        if (!this.f21105w) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f21105w = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f21105w = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i10);

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            C1755k0 c1755k0 = this.f21104v;
            if (c1755k0 != null) {
                c1755k0.c();
            }
            super.setVisibility(i10);
        }
    }
}
