package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.D0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements I, androidx.core.view.E, androidx.core.view.F {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    static final int[] f20723W = {p099h.a.f36107b, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final D0 f20724a0 = new D0.a().d(X0.b.c(0, 1, 0, 1)).a();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Rect f20725b0 = new Rect();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f20726A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f20727B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Rect f20728C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Rect f20729D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Rect f20730E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Rect f20731F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Rect f20732G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Rect f20733H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Rect f20734I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Rect f20735J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private D0 f20736K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private D0 f20737L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private D0 f20738M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private D0 f20739N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private d f20740O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private OverScroller f20741P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    ViewPropertyAnimator f20742Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    final AnimatorListenerAdapter f20743R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final Runnable f20744S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Runnable f20745T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final androidx.core.view.G f20746U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final f f20747V;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f20748q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f20749r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ContentFrameLayout f20750s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ActionBarContainer f20751t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private J f20752u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f20753v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f20754w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f20755x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f20756y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f20757z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f20742Q = null;
            actionBarOverlayLayout.f20757z = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f20742Q = null;
            actionBarOverlayLayout.f20757z = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f20742Q = actionBarOverlayLayout.f20751t.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f20743R);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f20742Q = actionBarOverlayLayout.f20751t.animate().translationY(-ActionBarOverlayLayout.this.f20751t.getHeight()).setListener(ActionBarOverlayLayout.this.f20743R);
        }
    }

    public interface d {
        void a();

        void b();

        void c(boolean z10);

        void d();

        void e();

        void onWindowVisibilityChanged(int i10);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    private static final class f extends View {
        f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20749r = 0;
        this.f20728C = new Rect();
        this.f20729D = new Rect();
        this.f20730E = new Rect();
        this.f20731F = new Rect();
        this.f20732G = new Rect();
        this.f20733H = new Rect();
        this.f20734I = new Rect();
        this.f20735J = new Rect();
        D0 d10 = D0.f23353b;
        this.f20736K = d10;
        this.f20737L = d10;
        this.f20738M = d10;
        this.f20739N = d10;
        this.f20743R = new a();
        this.f20744S = new b();
        this.f20745T = new c();
        w(context);
        this.f20746U = new androidx.core.view.G(this);
        f fVar = new f(context);
        this.f20747V = fVar;
        addView(fVar);
    }

    private void B() {
        v();
        this.f20744S.run();
    }

    private boolean C(float f10) {
        this.f20741P.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f20741P.getFinalY() > this.f20751t.getHeight();
    }

    private void p() {
        v();
        this.f20745T.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private boolean q(View view, Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        e eVar = (e) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    private boolean r() {
        AbstractC1735a0.f(this.f20747V, f20724a0, this.f20731F);
        return !this.f20731F.equals(f20725b0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private J u(View view) {
        if (view instanceof J) {
            return (J) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void w(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f20723W);
        this.f20748q = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f20753v = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f20741P = new OverScroller(context);
    }

    private void y() {
        v();
        postDelayed(this.f20745T, 600L);
    }

    private void z() {
        v();
        postDelayed(this.f20744S, 600L);
    }

    void A() {
        if (this.f20750s == null) {
            this.f20750s = (ContentFrameLayout) findViewById(p099h.f.f36217b);
            this.f20751t = (ActionBarContainer) findViewById(p099h.f.f36218c);
            this.f20752u = u(findViewById(p099h.f.f36216a));
        }
    }

    @Override // androidx.core.view.E
    public void a(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // androidx.appcompat.widget.I
    public boolean b() {
        A();
        return this.f20752u.b();
    }

    @Override // androidx.appcompat.widget.I
    public boolean c() {
        A();
        return this.f20752u.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.I
    public boolean d() {
        A();
        return this.f20752u.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f20753v != null) {
            int bottom = this.f20751t.getVisibility() == 0 ? (int) (this.f20751t.getBottom() + this.f20751t.getTranslationY() + 0.5f) : 0;
            this.f20753v.setBounds(0, bottom, getWidth(), this.f20753v.getIntrinsicHeight() + bottom);
            this.f20753v.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.I
    public void e(Menu menu, androidx.appcompat.view.menu.j.a aVar) {
        A();
        this.f20752u.e(menu, aVar);
    }

    @Override // androidx.appcompat.widget.I
    public boolean f() {
        A();
        return this.f20752u.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.I
    public void g() {
        A();
        this.f20752u.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f20751t;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f20746U.a();
    }

    public CharSequence getTitle() {
        A();
        return this.f20752u.getTitle();
    }

    @Override // androidx.appcompat.widget.I
    public boolean h() {
        A();
        return this.f20752u.h();
    }

    @Override // androidx.appcompat.widget.I
    public void i(int i10) {
        A();
        if (i10 == 2) {
            this.f20752u.p();
        } else if (i10 == 5) {
            this.f20752u.x();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.core.view.E
    public void j(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.E
    public void k(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // androidx.appcompat.widget.I
    public void l() {
        A();
        this.f20752u.r();
    }

    @Override // androidx.core.view.F
    public void m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        n(view, i10, i11, i12, i13, i14);
    }

    @Override // androidx.core.view.E
    public void n(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // androidx.core.view.E
    public boolean o(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        A();
        D0 d0Z = D0.z(windowInsets, this);
        boolean zQ = q(this.f20751t, new Rect(d0Z.k(), d0Z.m(), d0Z.l(), d0Z.j()), true, true, false, true);
        AbstractC1735a0.f(this, d0Z, this.f20728C);
        Rect rect = this.f20728C;
        D0 d0N = d0Z.n(rect.left, rect.top, rect.right, rect.bottom);
        this.f20736K = d0N;
        boolean z10 = true;
        if (!this.f20737L.equals(d0N)) {
            this.f20737L = this.f20736K;
            zQ = true;
        }
        if (this.f20729D.equals(this.f20728C)) {
            z10 = zQ;
        } else {
            this.f20729D.set(this.f20728C);
        }
        if (z10) {
            requestLayout();
        }
        return d0Z.a().c().b().x();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        w(getContext());
        AbstractC1735a0.j0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredHeight;
        A();
        measureChildWithMargins(this.f20751t, i10, 0, i11, 0);
        e eVar = (e) this.f20751t.getLayoutParams();
        int iMax = Math.max(0, this.f20751t.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f20751t.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f20751t.getMeasuredState());
        boolean z10 = (AbstractC1735a0.K(this) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0;
        if (z10) {
            measuredHeight = this.f20748q;
            if (this.f20755x && this.f20751t.getTabContainer() != null) {
                measuredHeight += this.f20748q;
            }
        } else {
            measuredHeight = this.f20751t.getVisibility() != 8 ? this.f20751t.getMeasuredHeight() : 0;
        }
        this.f20730E.set(this.f20728C);
        this.f20738M = this.f20736K;
        if (this.f20754w || z10 || !r()) {
            this.f20738M = new D0.a(this.f20738M).d(X0.b.c(this.f20738M.k(), this.f20738M.m() + measuredHeight, this.f20738M.l(), this.f20738M.j())).a();
        } else {
            Rect rect = this.f20730E;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f20738M = this.f20738M.n(0, measuredHeight, 0, 0);
        }
        q(this.f20750s, this.f20730E, true, true, true, true);
        if (!this.f20739N.equals(this.f20738M)) {
            D0 d10 = this.f20738M;
            this.f20739N = d10;
            AbstractC1735a0.g(this.f20750s, d10);
        }
        measureChildWithMargins(this.f20750s, i10, 0, i11, 0);
        e eVar2 = (e) this.f20750s.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f20750s.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f20750s.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f20750s.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f20756y || !z10) {
            return false;
        }
        if (C(f11)) {
            p();
        } else {
            B();
        }
        this.f20757z = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f20726A + i11;
        this.f20726A = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f20746U.b(view, view2, i10);
        this.f20726A = getActionBarHideOffset();
        v();
        d dVar = this.f20740O;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f20751t.getVisibility() != 0) {
            return false;
        }
        return this.f20756y;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f20756y && !this.f20757z) {
            if (this.f20726A <= this.f20751t.getHeight()) {
                z();
            } else {
                y();
            }
        }
        d dVar = this.f20740O;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        A();
        int i11 = this.f20727B ^ i10;
        this.f20727B = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0;
        d dVar = this.f20740O;
        if (dVar != null) {
            dVar.c(!z11);
            if (z10 || !z11) {
                this.f20740O.a();
            } else {
                this.f20740O.d();
            }
        }
        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0 || this.f20740O == null) {
            return;
        }
        AbstractC1735a0.j0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f20749r = i10;
        d dVar = this.f20740O;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    public void setActionBarHideOffset(int i10) {
        v();
        this.f20751t.setTranslationY(-Math.max(0, Math.min(i10, this.f20751t.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f20740O = dVar;
        if (getWindowToken() != null) {
            this.f20740O.onWindowVisibilityChanged(this.f20749r);
            int i10 = this.f20727B;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                AbstractC1735a0.j0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f20755x = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f20756y) {
            this.f20756y = z10;
            if (z10) {
                return;
            }
            v();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        A();
        this.f20752u.setIcon(i10);
    }

    public void setLogo(int i10) {
        A();
        this.f20752u.t(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f20754w = z10;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // androidx.appcompat.widget.I
    public void setWindowCallback(Window.Callback callback) {
        A();
        this.f20752u.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.I
    public void setWindowTitle(CharSequence charSequence) {
        A();
        this.f20752u.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    void v() {
        removeCallbacks(this.f20744S);
        removeCallbacks(this.f20745T);
        ViewPropertyAnimator viewPropertyAnimator = this.f20742Q;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean x() {
        return this.f20754w;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        A();
        this.f20752u.setIcon(drawable);
    }
}
