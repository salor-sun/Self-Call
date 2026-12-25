package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f20699q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f20700r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f20701s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f20702t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Drawable f20703u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Drawable f20704v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Drawable f20705w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f20706x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f20707y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f20708z;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C1657b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p099h.j.f36402a);
        this.f20703u = typedArrayObtainStyledAttributes.getDrawable(p099h.j.f36407b);
        this.f20704v = typedArrayObtainStyledAttributes.getDrawable(p099h.j.f36417d);
        this.f20708z = typedArrayObtainStyledAttributes.getDimensionPixelSize(p099h.j.f36447j, -1);
        boolean z10 = true;
        if (getId() == p099h.f.f36207I) {
            this.f20706x = true;
            this.f20705w = typedArrayObtainStyledAttributes.getDrawable(p099h.j.f36412c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f20706x ? this.f20703u != null || this.f20704v != null : this.f20705w != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f20703u;
        if (drawable != null && drawable.isStateful()) {
            this.f20703u.setState(getDrawableState());
        }
        Drawable drawable2 = this.f20704v;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f20704v.setState(getDrawableState());
        }
        Drawable drawable3 = this.f20705w;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f20705w.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f20700r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f20703u;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f20704v;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f20705w;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f20701s = findViewById(p099h.f.f36216a);
        this.f20702t = findViewById(p099h.f.f36222g);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f20699q || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[PHI: r1
      0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f20700r;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f20706x) {
            Drawable drawable2 = this.f20705w;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f20703u != null) {
                if (this.f20701s.getVisibility() == 0) {
                    this.f20703u.setBounds(this.f20701s.getLeft(), this.f20701s.getTop(), this.f20701s.getRight(), this.f20701s.getBottom());
                } else {
                    View view2 = this.f20702t;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f20703u.setBounds(0, 0, 0, 0);
                    } else {
                        this.f20703u.setBounds(this.f20702t.getLeft(), this.f20702t.getTop(), this.f20702t.getRight(), this.f20702t.getBottom());
                    }
                }
                z12 = true;
            }
            this.f20707y = z13;
            if (!z13 || (drawable = this.f20704v) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iA;
        int i12;
        if (this.f20701s == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f20708z) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f20701s == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f20700r;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f20701s)) {
            iA = !b(this.f20702t) ? a(this.f20702t) : 0;
        } else {
            iA = a(this.f20701s);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f20700r), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f20703u;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f20703u);
        }
        this.f20703u = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f20701s;
            if (view != null) {
                this.f20703u.setBounds(view.getLeft(), this.f20701s.getTop(), this.f20701s.getRight(), this.f20701s.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f20706x ? !(this.f20703u != null || this.f20704v != null) : this.f20705w == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f20705w;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f20705w);
        }
        this.f20705w = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f20706x && (drawable2 = this.f20705w) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f20706x ? !(this.f20703u != null || this.f20704v != null) : this.f20705w == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f20704v;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f20704v);
        }
        this.f20704v = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f20707y && (drawable2 = this.f20704v) != null) {
                drawable2.setBounds(this.f20700r.getLeft(), this.f20700r.getTop(), this.f20700r.getRight(), this.f20700r.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f20706x ? !(this.f20703u != null || this.f20704v != null) : this.f20705w == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(a0 a0Var) {
        View view = this.f20700r;
        if (view != null) {
            removeView(view);
        }
        this.f20700r = a0Var;
    }

    public void setTransitioning(boolean z10) {
        this.f20699q = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f20703u;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f20704v;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f20705w;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f20703u && !this.f20706x) {
            return true;
        }
        if (drawable == this.f20704v && this.f20707y) {
            return true;
        }
        return (drawable == this.f20705w && this.f20706x) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
