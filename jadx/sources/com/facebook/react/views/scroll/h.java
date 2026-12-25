package com.facebook.react.views.scroll;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.B;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.D;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.N;
import com.facebook.react.uimanager.O;
import com.facebook.react.uimanager.T;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class h extends ScrollView implements N, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, e, T, o.c, o.e, o.a, o.b, o.d {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static Field f30532d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static boolean f30533e0 = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Runnable f30534A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f30535B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f30536C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f30537D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f30538E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Drawable f30539F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f30540G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f30541H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f30542I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private List f30543J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f30544K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f30545L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f30546M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private View f30547N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private ReadableMap f30548O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f30549P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f30550Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private InterfaceC2111l0 f30551R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final o.h f30552S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final ValueAnimator f30553T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private K f30554U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f30555V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f30556W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private c f30557a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f30558b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f30559c0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f30560q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final OverScroller f30561r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final r f30562s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Rect f30563t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Rect f30564u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f30565v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Rect f30566w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p260s6.q f30567x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f30568y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f30569z;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f30570q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f30571r = 0;

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeAnimatedModule nativeAnimatedModule;
            if (h.this.f30565v) {
                h.this.f30565v = false;
                this.f30571r = 0;
                AbstractC1735a0.f0(h.this, this, 20L);
                return;
            }
            o.F(h.this);
            int i10 = this.f30571r + 1;
            this.f30571r = i10;
            if (i10 < 3) {
                if (h.this.f30569z && !this.f30570q) {
                    this.f30570q = true;
                    h.this.u(0);
                }
                AbstractC1735a0.f0(h.this, this, 20L);
                return;
            }
            h.this.f30534A = null;
            if (h.this.f30537D) {
                o.p(h.this);
            }
            ReactContext reactContext = (ReactContext) h.this.getContext();
            if (reactContext != null && (nativeAnimatedModule = (NativeAnimatedModule) reactContext.getNativeModule(NativeAnimatedModule.class)) != null) {
                nativeAnimatedModule.userDrivenScrollEnded(h.this.getId());
            }
            h.this.r();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30573a;

        static {
            int[] iArr = new int[p260s6.q.values().length];
            f30573a = iArr;
            try {
                iArr[p260s6.q.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30573a[p260s6.q.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30573a[p260s6.q.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public h(Context context, com.facebook.react.views.scroll.a aVar) {
        super(context);
        this.f30560q = new d();
        this.f30562s = new r();
        this.f30563t = new Rect();
        this.f30564u = new Rect();
        this.f30567x = p260s6.q.SCROLL;
        this.f30569z = false;
        this.f30536C = true;
        this.f30540G = 0;
        this.f30541H = false;
        this.f30542I = 0;
        this.f30544K = true;
        this.f30545L = true;
        this.f30546M = 0;
        this.f30548O = null;
        this.f30549P = -1;
        this.f30550Q = -1;
        this.f30551R = null;
        this.f30552S = new o.h();
        this.f30553T = ObjectAnimator.ofInt(this, "scrollY", 0, 0);
        this.f30554U = K.AUTO;
        this.f30555V = 0L;
        this.f30556W = 0;
        this.f30557a0 = null;
        this.f30558b0 = 0;
        this.f30559c0 = 0;
        this.f30561r = getOverScrollerFromParent();
        setOnHierarchyChangeListener(this);
        setScrollBarStyle(33554432);
        setClipChildren(false);
        AbstractC1735a0.m0(this, new i());
    }

    private boolean A() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    private boolean B() {
        return false;
    }

    private int C(int i10) {
        return getFlingAnimator() == this.f30553T ? o.w(this, 0, i10, 0, getMaxScrollY()).y : o.t(this, getScrollY(), getReactScrollViewScrollState().b().y, i10) + v(i10);
    }

    private void D(int i10) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.f30561r;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currY = this.f30561r.getCurrY();
        boolean zComputeScrollOffset = this.f30561r.computeScrollOffset();
        this.f30561r.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo(getScrollX(), i10 + (this.f30561r.getCurrX() - currY));
            return;
        }
        this.f30561r.fling(getScrollX(), i10, 0, (int) (this.f30561r.getCurrVelocity() * Math.signum(this.f30561r.getFinalY() - this.f30561r.getStartY())), 0, 0, 0, Integer.MAX_VALUE);
    }

    private void E(View view) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
    }

    private void G(int i10, int i11) {
        if (A()) {
            this.f30549P = -1;
            this.f30550Q = -1;
        } else {
            this.f30549P = i10;
            this.f30550Q = i11;
        }
    }

    private void H(int i10) {
        double snapInterval = getSnapInterval();
        double dT = o.t(this, getScrollY(), getReactScrollViewScrollState().b().y, i10);
        double dC = C(i10);
        double d10 = dT / snapInterval;
        int iFloor = (int) Math.floor(d10);
        int iCeil = (int) Math.ceil(d10);
        int iRound = (int) Math.round(d10);
        int iRound2 = (int) Math.round(dC / snapInterval);
        if (i10 > 0 && iCeil == iFloor) {
            iCeil++;
        } else if (i10 < 0 && iFloor == iCeil) {
            iFloor--;
        }
        if (i10 > 0 && iRound < iCeil && iRound2 > iFloor) {
            iRound = iCeil;
        } else if (i10 < 0 && iRound > iFloor && iRound2 < iCeil) {
            iRound = iFloor;
        }
        double d11 = ((double) iRound) * snapInterval;
        if (d11 != dT) {
            this.f30565v = true;
            b(getScrollX(), (int) d11);
        }
    }

    private void J(int i10) {
        getReactScrollViewScrollState().l(i10);
        o.r(this);
    }

    private View getContentView() {
        return getChildAt(0);
    }

    private int getMaxScrollY() {
        View view = this.f30547N;
        return Math.max(0, (view == null ? 0 : view.getHeight()) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
    }

    private int getSnapInterval() {
        int i10 = this.f30542I;
        return i10 != 0 ? i10 : getHeight();
    }

    private void p() {
        Runnable runnable = this.f30534A;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f30534A = null;
            getFlingAnimator().cancel();
        }
    }

    private int q(int i10) {
        if (Build.VERSION.SDK_INT != 28) {
            return i10;
        }
        float fSignum = Math.signum(this.f30560q.b());
        if (fSignum == 0.0f) {
            fSignum = Math.signum(i10);
        }
        return (int) (Math.abs(i10) * fSignum);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (B()) {
            A5.a.c(null);
            A5.a.c(this.f30538E);
            throw null;
        }
    }

    private void s() {
        if (B()) {
            A5.a.c(null);
            A5.a.c(this.f30538E);
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    public void u(int i10) {
        int iFloor;
        int iMin;
        int iIntValue;
        int top;
        int top2;
        int height;
        int scrollY;
        OverScroller overScroller;
        if (getChildCount() <= 0) {
            return;
        }
        if (this.f30542I == 0 && this.f30543J == null && this.f30546M == 0) {
            H(i10);
            return;
        }
        boolean z10 = getFlingAnimator() != this.f30553T;
        int maxScrollY = getMaxScrollY();
        int iC = C(i10);
        if (this.f30541H) {
            iC = getScrollY();
        }
        int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        List list = this.f30543J;
        int i11 = 2;
        if (list != null) {
            iIntValue = ((Integer) list.get(0)).intValue();
            List list2 = this.f30543J;
            maxScrollY = ((Integer) list2.get(list2.size() - 1)).intValue();
            iMin = maxScrollY;
            iFloor = 0;
            for (int i12 = 0; i12 < this.f30543J.size(); i12++) {
                int iIntValue2 = ((Integer) this.f30543J.get(i12)).intValue();
                if (iIntValue2 <= iC && iC - iIntValue2 < iC - iFloor) {
                    iFloor = iIntValue2;
                }
                if (iIntValue2 >= iC && iIntValue2 - iC < iMin - iC) {
                    iMin = iIntValue2;
                }
            }
        } else {
            int i13 = this.f30546M;
            if (i13 != 0) {
                int i14 = this.f30542I;
                if (i14 > 0) {
                    double d10 = ((double) iC) / ((double) i14);
                    double dFloor = Math.floor(d10);
                    int i15 = this.f30542I;
                    int iMax = Math.max(w(i13, (int) (dFloor * ((double) i15)), i15, height2), 0);
                    int i16 = this.f30546M;
                    double dCeil = Math.ceil(d10);
                    int i17 = this.f30542I;
                    iMin = Math.min(w(i16, (int) (dCeil * ((double) i17)), i17, height2), maxScrollY);
                    iFloor = iMax;
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int iMin2 = maxScrollY;
                    int i18 = iMin2;
                    int i19 = 0;
                    int i20 = 0;
                    int iMax2 = 0;
                    while (i19 < viewGroup.getChildCount()) {
                        View childAt = viewGroup.getChildAt(i19);
                        int i21 = this.f30546M;
                        if (i21 != 1) {
                            if (i21 == i11) {
                                top2 = childAt.getTop();
                                height = (height2 - childAt.getHeight()) / 2;
                            } else {
                                if (i21 != 3) {
                                    throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f30546M);
                                }
                                top2 = childAt.getTop();
                                height = height2 - childAt.getHeight();
                            }
                            top = top2 - height;
                        } else {
                            i11 = i11;
                            top = childAt.getTop();
                        }
                        if (top <= iC && iC - top < iC - i20) {
                            i20 = top;
                        }
                        if (top >= iC && top - iC < i18 - iC) {
                            i18 = top;
                        }
                        iMin2 = Math.min(iMin2, top);
                        iMax2 = Math.max(iMax2, top);
                        i19++;
                        i11 = i11;
                    }
                    iFloor = Math.max(i20, iMin2);
                    iMin = Math.min(i18, iMax2);
                }
                iIntValue = 0;
            } else {
                double snapInterval = getSnapInterval();
                double d11 = ((double) iC) / snapInterval;
                iFloor = (int) (Math.floor(d11) * snapInterval);
                iMin = Math.min((int) (Math.ceil(d11) * snapInterval), maxScrollY);
            }
            iIntValue = 0;
        }
        int i22 = iC - iFloor;
        int i23 = iMin - iC;
        int i24 = Math.abs(i22) < Math.abs(i23) ? iFloor : iMin;
        if (this.f30545L || iC < maxScrollY) {
            if (!this.f30544K && iC <= iIntValue) {
                if (getScrollY() <= iIntValue) {
                    iIntValue = iC;
                }
                scrollY = i10;
            } else if (i10 > 0) {
                scrollY = !z10 ? i10 + ((int) (((double) i23) * 10.0d)) : i10;
                iIntValue = iMin;
            } else if (i10 < 0) {
                scrollY = !z10 ? i10 - ((int) (((double) i22) * 10.0d)) : i10;
                iIntValue = iFloor;
            } else {
                scrollY = i10;
                iIntValue = i24;
            }
        } else if (getScrollY() >= maxScrollY) {
            iIntValue = iC;
            scrollY = i10;
        } else {
            scrollY = i10;
            iIntValue = maxScrollY;
        }
        int iMin3 = Math.min(Math.max(0, iIntValue), maxScrollY);
        if (z10 || (overScroller = this.f30561r) == null) {
            b(getScrollX(), iMin3);
            return;
        }
        this.f30565v = true;
        int scrollX = getScrollX();
        int scrollY2 = getScrollY();
        if (scrollY == 0) {
            scrollY = iMin3 - getScrollY();
        }
        overScroller.fling(scrollX, scrollY2, 0, scrollY, 0, 0, iMin3, iMin3, 0, (iMin3 == 0 || iMin3 == maxScrollY) ? height2 / 2 : 0);
        postInvalidateOnAnimation();
    }

    private int w(int i10, int i11, int i12, int i13) {
        int i14;
        if (i10 == 1) {
            return i11;
        }
        if (i10 == 2) {
            i14 = (i13 - i12) / 2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f30546M);
            }
            i14 = i13 - i12;
        }
        return i11 - i14;
    }

    private int x(View view) {
        view.getDrawingRect(this.f30563t);
        offsetDescendantRectToMyCoords(view, this.f30563t);
        return computeScrollDeltaToGetChildRectOnScreen(this.f30563t);
    }

    private void z(int i10, int i11) {
        if (this.f30534A != null) {
            return;
        }
        if (this.f30537D) {
            s();
            o.o(this, i10, i11);
        }
        this.f30565v = false;
        a aVar = new a();
        this.f30534A = aVar;
        AbstractC1735a0.f0(this, aVar, 20L);
    }

    public void F(float f10, int i10) {
        C2088a.r(this, p260s6.d.values()[i10], Float.isNaN(f10) ? null : new A(J.g(f10), B.POINT));
    }

    public void I() {
        c(null);
    }

    @Override // com.facebook.react.views.scroll.o.d
    public void a(int i10, int i11) {
        scrollTo(i10, i11);
        D(i11);
    }

    @Override // com.facebook.react.views.scroll.o.d
    public void b(int i10, int i11) {
        o.E(this, i10, i11);
        G(i10, i11);
    }

    @Override // com.facebook.react.uimanager.N
    public void c(Set set) {
        if (this.f30535B) {
            E6.a.c(0L, "ReactScrollView.updateClippingRect");
            try {
                A5.a.c(this.f30566w);
                O.a(this, this.f30566w);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof N) {
                    ((N) contentView).c(set);
                }
            } finally {
                E6.a.i(0L);
            }
        }
    }

    @Override // com.facebook.react.views.scroll.e
    public boolean d(View view) {
        int iX = x(view);
        view.getDrawingRect(this.f30563t);
        return iX != 0 && Math.abs(iX) < this.f30563t.width();
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (K.g(this.f30554U)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void draw(Canvas canvas) {
        if (this.f30540G != 0) {
            View contentView = getContentView();
            if (this.f30539F != null && contentView != null && contentView.getBottom() < getHeight()) {
                this.f30539F.setBounds(0, contentView.getBottom(), getWidth(), getHeight());
                this.f30539F.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // com.facebook.react.views.scroll.o.a
    public void e(int i10, int i11) {
        this.f30553T.cancel();
        int iS = o.s(getContext());
        this.f30553T.setDuration(iS).setIntValues(i10, i11);
        this.f30553T.start();
        if (this.f30537D) {
            o.o(this, 0, iS > 0 ? (i11 - i10) / iS : 0);
            o.g(this);
        }
    }

    @Override // android.widget.ScrollView
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f30536C || !(keyCode == 19 || keyCode == 20)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.widget.ScrollView
    public void fling(int i10) {
        int iQ = q(i10);
        if (this.f30569z) {
            u(iQ);
        } else if (this.f30561r != null) {
            this.f30561r.fling(getScrollX(), getScrollY(), 0, iQ, 0, 0, 0, Integer.MAX_VALUE, 0, ((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
            AbstractC1735a0.d0(this);
        } else {
            super.fling(iQ);
        }
        z(0, iQ);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewQ;
        View viewFocusSearch = super.focusSearch(view, i10);
        return (!Q5.b.g() || !(viewFocusSearch == null || findViewById(viewFocusSearch.getId()) == null) || (viewQ = o.q(this, view, i10)) == null) ? viewFocusSearch : viewQ;
    }

    @Override // android.widget.ScrollView, android.view.View
    protected float getBottomFadingEdgeStrength() {
        return this.f30559c0 / Math.max(this.f30558b0, this.f30559c0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean getChildVisibleRect(View view, Rect rect, Point point) {
        return super.getChildVisibleRect(view, rect, point);
    }

    public int getFadingEdgeLengthEnd() {
        return this.f30559c0;
    }

    public int getFadingEdgeLengthStart() {
        return this.f30558b0;
    }

    @Override // com.facebook.react.views.scroll.o.a
    public ValueAnimator getFlingAnimator() {
        return this.f30553T;
    }

    @Override // com.facebook.react.views.scroll.o.b
    public long getLastScrollDispatchTime() {
        return this.f30555V;
    }

    protected OverScroller getOverScrollerFromParent() {
        if (!f30533e0) {
            f30533e0 = true;
            try {
                Field declaredField = ScrollView.class.getDeclaredField("mScroller");
                f30532d0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                p146k4.a.I("ReactNative", "Failed to get mScroller field for ScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = f30532d0;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    p146k4.a.I("ReactNative", "Failed to cast mScroller field in ScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Failed to get mScroller from ScrollView!", e10);
            }
        }
        return overScroller;
    }

    @Override // com.facebook.react.uimanager.S
    public String getOverflow() {
        int i10 = b.f30573a[this.f30567x.ordinal()];
        if (i10 == 1) {
            return "hidden";
        }
        if (i10 == 2) {
            return "scroll";
        }
        if (i10 != 3) {
            return null;
        }
        return "visible";
    }

    @Override // com.facebook.react.uimanager.T
    public Rect getOverflowInset() {
        return this.f30564u;
    }

    public K getPointerEvents() {
        return this.f30554U;
    }

    @Override // com.facebook.react.views.scroll.o.c
    public o.h getReactScrollViewScrollState() {
        return this.f30552S;
    }

    @Override // com.facebook.react.uimanager.N
    public boolean getRemoveClippedSubviews() {
        return this.f30535B;
    }

    @Override // com.facebook.react.views.scroll.e
    public boolean getScrollEnabled() {
        return this.f30536C;
    }

    @Override // com.facebook.react.views.scroll.o.b
    public int getScrollEventThrottle() {
        return this.f30556W;
    }

    @Override // com.facebook.react.views.scroll.o.e
    public InterfaceC2111l0 getStateWrapper() {
        return this.f30551R;
    }

    @Override // android.widget.ScrollView, android.view.View
    protected float getTopFadingEdgeStrength() {
        return this.f30558b0 / Math.max(this.f30558b0, this.f30559c0);
    }

    @Override // com.facebook.react.uimanager.T
    public void i(int i10, int i11, int i12, int i13) {
        this.f30564u.set(i10, i11, i12, i13);
    }

    @Override // com.facebook.react.uimanager.N
    public void j(Rect rect) {
        rect.set((Rect) A5.a.c(this.f30566w));
    }

    public void o() {
        OverScroller overScroller = this.f30561r;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        this.f30561r.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f30535B) {
            I();
        }
        c cVar = this.f30557a0;
        if (cVar != null) {
            cVar.f();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        this.f30547N = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        View view3 = this.f30547N;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
            this.f30547N = null;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f30557a0;
        if (cVar != null) {
            cVar.g();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f30567x != p260s6.q.VISIBLE) {
            C2088a.a(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(AbstractC2079l.f29612v);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f30536C) {
            return false;
        }
        if (!K.g(this.f30554U)) {
            return true;
        }
        try {
            if (super.onInterceptTouchEvent(motionEvent)) {
                y(motionEvent);
                return true;
            }
        } catch (IllegalArgumentException e10) {
            p146k4.a.J("ReactNative", "Error intercepting touch event.", e10);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (A()) {
            int scrollX = this.f30549P;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.f30550Q;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        o.i(this);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (this.f30547N == null) {
            return;
        }
        c cVar = this.f30557a0;
        if (cVar != null) {
            cVar.h();
        }
        if (isShown() && A()) {
            int scrollY = getScrollY();
            int maxScrollY = getMaxScrollY();
            if (scrollY > maxScrollY) {
                scrollTo(getScrollX(), maxScrollY);
            }
        }
        o.h(this);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        D.a(i10, i11);
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        int maxScrollY;
        OverScroller overScroller = this.f30561r;
        if (overScroller != null && this.f30547N != null && !overScroller.isFinished() && this.f30561r.getCurrY() != this.f30561r.getFinalY() && i11 >= (maxScrollY = getMaxScrollY())) {
            this.f30561r.abortAnimation();
            i11 = maxScrollY;
        }
        super.onOverScrolled(i10, i11, z10, z11);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        E6.a.c(0L, "ReactScrollView.onScrollChanged");
        try {
            super.onScrollChanged(i10, i11, i12, i13);
            this.f30565v = true;
            if (this.f30560q.c(i10, i11)) {
                if (this.f30535B) {
                    I();
                }
                o.H(this, this.f30560q.a(), this.f30560q.b());
            }
        } finally {
            E6.a.i(0L);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f30535B) {
            I();
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f30536C || !K.f(this.f30554U)) {
            return false;
        }
        this.f30562s.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 && this.f30568y) {
            o.F(this);
            float fB = this.f30562s.b();
            float fC = this.f30562s.c();
            o.k(this, fB, fC);
            p218p6.p.a(this, motionEvent);
            this.f30568y = false;
            z(Math.round(fB), Math.round(fC));
        }
        if (actionMasked == 0) {
            p();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 != null) {
            E(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        super.scrollTo(i10, i11);
        o.F(this);
        G(i10, i11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C2088a.o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        F(f10, p260s6.d.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C2088a.s(this, str == null ? null : p260s6.f.f(str));
    }

    public void setContentOffset(ReadableMap readableMap) {
        ReadableMap readableMap2 = this.f30548O;
        if (readableMap2 == null || !readableMap2.equals(readableMap)) {
            this.f30548O = readableMap;
            if (readableMap != null) {
                scrollTo((int) J.h(readableMap.hasKey("x") ? readableMap.getDouble("x") : 0.0d), (int) J.h(readableMap.hasKey("y") ? readableMap.getDouble("y") : 0.0d));
            } else {
                scrollTo(0, 0);
            }
        }
    }

    public void setDecelerationRate(float f10) {
        getReactScrollViewScrollState().h(f10);
        OverScroller overScroller = this.f30561r;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f10);
        }
    }

    public void setDisableIntervalMomentum(boolean z10) {
        this.f30541H = z10;
    }

    public void setEndFillColor(int i10) {
        if (i10 != this.f30540G) {
            this.f30540G = i10;
            this.f30539F = new ColorDrawable(this.f30540G);
        }
    }

    public void setFadingEdgeLengthEnd(int i10) {
        this.f30559c0 = i10;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i10) {
        this.f30558b0 = i10;
        invalidate();
    }

    @Override // com.facebook.react.views.scroll.o.b
    public void setLastScrollDispatchTime(long j10) {
        this.f30555V = j10;
    }

    public void setMaintainVisibleContentPosition(c.a aVar) {
        c cVar;
        if (aVar != null && this.f30557a0 == null) {
            c cVar2 = new c(this, false);
            this.f30557a0 = cVar2;
            cVar2.f();
        } else if (aVar == null && (cVar = this.f30557a0) != null) {
            cVar.g();
            this.f30557a0 = null;
        }
        c cVar3 = this.f30557a0;
        if (cVar3 != null) {
            cVar3.e(aVar);
        }
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f30567x = p260s6.q.SCROLL;
        } else {
            p260s6.q qVarF = p260s6.q.f(str);
            if (qVarF == null) {
                qVarF = p260s6.q.SCROLL;
            }
            this.f30567x = qVarF;
        }
        invalidate();
    }

    public void setPagingEnabled(boolean z10) {
        this.f30569z = z10;
    }

    public void setPointerEvents(K k10) {
        this.f30554U = k10;
    }

    public void setRemoveClippedSubviews(boolean z10) {
        if (z10 && this.f30566w == null) {
            this.f30566w = new Rect();
        }
        this.f30535B = z10;
        I();
    }

    public void setScrollAwayTopPaddingEnabledUnstable(int i10) {
        int childCount = getChildCount();
        A5.a.b(childCount <= 1, "React Native ScrollView should not have more than one child, it should have exactly 1 child; a content View");
        if (childCount > 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                getChildAt(i11).setTranslationY(i10);
            }
            setPadding(0, 0, 0, i10);
        }
        J(i10);
        setRemoveClippedSubviews(this.f30535B);
    }

    public void setScrollEnabled(boolean z10) {
        this.f30536C = z10;
    }

    public void setScrollEventThrottle(int i10) {
        this.f30556W = i10;
    }

    public void setScrollPerfTag(String str) {
        this.f30538E = str;
    }

    public void setSendMomentumEvents(boolean z10) {
        this.f30537D = z10;
    }

    public void setSnapInterval(int i10) {
        this.f30542I = i10;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.f30543J = list;
    }

    public void setSnapToAlignment(int i10) {
        this.f30546M = i10;
    }

    public void setSnapToEnd(boolean z10) {
        this.f30545L = z10;
    }

    public void setSnapToStart(boolean z10) {
        this.f30544K = z10;
    }

    public void setStateWrapper(InterfaceC2111l0 interfaceC2111l0) {
        this.f30551R = interfaceC2111l0;
    }

    public void t() {
        awakenScrollBars();
    }

    public int v(int i10) {
        return o.w(this, 0, i10, 0, getMaxScrollY()).y;
    }

    protected void y(MotionEvent motionEvent) {
        p218p6.p.b(this, motionEvent);
        o.j(this);
        this.f30568y = true;
        s();
        getFlingAnimator().cancel();
    }
}
