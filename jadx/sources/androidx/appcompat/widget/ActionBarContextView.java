package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1755k0;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC1656a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private View f20709A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private View f20710B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private View f20711C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private LinearLayout f20712D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private TextView f20713E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private TextView f20714F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f20715G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f20716H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f20717I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f20718J;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f20719y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f20720z;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f20721q;

        a(androidx.appcompat.view.b bVar) {
            this.f20721q = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f20721q.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f20712D == null) {
            LayoutInflater.from(getContext()).inflate(p099h.g.f36242a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f20712D = linearLayout;
            this.f20713E = (TextView) linearLayout.findViewById(p099h.f.f36221f);
            this.f20714F = (TextView) this.f20712D.findViewById(p099h.f.f36220e);
            if (this.f20715G != 0) {
                this.f20713E.setTextAppearance(getContext(), this.f20715G);
            }
            if (this.f20716H != 0) {
                this.f20714F.setTextAppearance(getContext(), this.f20716H);
            }
        }
        this.f20713E.setText(this.f20719y);
        this.f20714F.setText(this.f20720z);
        boolean zIsEmpty = TextUtils.isEmpty(this.f20719y);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f20720z);
        this.f20714F.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f20712D.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f20712D.getParent() == null) {
            addView(this.f20712D);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC1656a
    public /* bridge */ /* synthetic */ C1755k0 f(int i10, long j10) {
        return super.f(i10, j10);
    }

    public void g() {
        if (this.f20709A == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC1656a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC1656a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f20720z;
    }

    public CharSequence getTitle() {
        return this.f20719y;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f20709A;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f20718J, (ViewGroup) this, false);
            this.f20709A = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f20709A);
        }
        View viewFindViewById = this.f20709A.findViewById(p099h.f.f36225j);
        this.f20710B = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) bVar.e();
        C1658c c1658c = this.f21102t;
        if (c1658c != null) {
            c1658c.A();
        }
        C1658c c1658c2 = new C1658c(getContext());
        this.f21102t = c1658c2;
        c1658c2.L(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eVar.c(this.f21102t, this.f21100r);
        ActionMenuView actionMenuView = (ActionMenuView) this.f21102t.q(this);
        this.f21101s = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f21101s, layoutParams);
    }

    public boolean j() {
        return this.f20717I;
    }

    public void k() {
        removeAllViews();
        this.f20711C = null;
        this.f21101s = null;
        this.f21102t = null;
        View view = this.f20710B;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        C1658c c1658c = this.f21102t;
        if (c1658c != null) {
            return c1658c.M();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1658c c1658c = this.f21102t;
        if (c1658c != null) {
            c1658c.D();
            this.f21102t.E();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC1656a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zB = s0.b(this);
        int paddingRight = zB ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f20709A;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f20709A.getLayoutParams();
            int i14 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = AbstractC1656a.d(paddingRight, i14, zB);
            paddingRight = AbstractC1656a.d(iD + e(this.f20709A, iD, paddingTop, paddingTop2, zB), i15, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f20712D;
        if (linearLayout != null && this.f20711C == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f20712D, iE, paddingTop, paddingTop2, zB);
        }
        View view2 = this.f20711C;
        if (view2 != null) {
            e(view2, iE, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f21101s;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f21103u;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f20709A;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f20709A.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f21101s;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f21101s, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f20712D;
        if (linearLayout != null && this.f20711C == null) {
            if (this.f20717I) {
                this.f20712D.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f20712D.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f20712D.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f20711C;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f20711C.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.f21103u > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // androidx.appcompat.widget.AbstractC1656a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC1656a
    public void setContentHeight(int i10) {
        this.f21103u = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f20711C;
        if (view2 != null) {
            removeView(view2);
        }
        this.f20711C = view;
        if (view != null && (linearLayout = this.f20712D) != null) {
            removeView(linearLayout);
            this.f20712D = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f20720z = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f20719y = charSequence;
        i();
        AbstractC1735a0.p0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f20717I) {
            requestLayout();
        }
        this.f20717I = z10;
    }

    @Override // androidx.appcompat.widget.AbstractC1656a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p099h.a.f36112g);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        h0 h0VarV = h0.v(context, attributeSet, p099h.j.f36522y, i10, 0);
        setBackground(h0VarV.g(p099h.j.f36527z));
        this.f20715G = h0VarV.n(p099h.j.f36295D, 0);
        this.f20716H = h0VarV.n(p099h.j.f36290C, 0);
        this.f21103u = h0VarV.m(p099h.j.f36285B, 0);
        this.f20718J = h0VarV.n(p099h.j.f36280A, p099h.g.f36245d);
        h0VarV.x();
    }
}
