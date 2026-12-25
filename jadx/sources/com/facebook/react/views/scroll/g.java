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
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactContext;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class g extends HorizontalScrollView implements N, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, e, T, o.c, o.e, o.a, o.b, o.d {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static boolean f30486e0 = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static String f30487f0 = "g";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static int f30488g0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static Field f30489h0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static boolean f30490i0 = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Runnable f30491A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f30492B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f30493C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f30494D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f30495E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Drawable f30496F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f30497G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f30498H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f30499I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private List f30500J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f30501K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f30502L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f30503M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f30504N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f30505O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f30506P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private InterfaceC2111l0 f30507Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final o.h f30508R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final ValueAnimator f30509S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private K f30510T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f30511U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f30512V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private View f30513W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private c f30514a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f30515b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f30516c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final Rect f30517d0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f30518q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f30519r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final OverScroller f30520s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final r f30521t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Rect f30522u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f30523v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Rect f30524w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p260s6.q f30525x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f30526y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f30527z;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f30528q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f30529r = 0;

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeAnimatedModule nativeAnimatedModule;
            if (g.this.f30523v) {
                g.this.f30523v = false;
                this.f30529r = 0;
                AbstractC1735a0.f0(g.this, this, 20L);
                return;
            }
            o.F(g.this);
            int i10 = this.f30529r + 1;
            this.f30529r = i10;
            if (i10 < 3) {
                if (g.this.f30527z && !this.f30528q) {
                    this.f30528q = true;
                    g.this.w(0);
                }
                AbstractC1735a0.f0(g.this, this, 20L);
                return;
            }
            g.this.f30491A = null;
            if (g.this.f30494D) {
                o.p(g.this);
            }
            ReactContext reactContext = (ReactContext) g.this.getContext();
            if (reactContext != null && (nativeAnimatedModule = (NativeAnimatedModule) reactContext.getNativeModule(NativeAnimatedModule.class)) != null) {
                nativeAnimatedModule.userDrivenScrollEnded(g.this.getId());
            }
            g.this.r();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30531a;

        static {
            int[] iArr = new int[p260s6.q.values().length];
            f30531a = iArr;
            try {
                iArr[p260s6.q.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30531a[p260s6.q.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30531a[p260s6.q.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public g(Context context, com.facebook.react.views.scroll.a aVar) {
        super(context);
        this.f30518q = f30488g0;
        this.f30519r = new d();
        this.f30521t = new r();
        this.f30522u = new Rect();
        this.f30525x = p260s6.q.SCROLL;
        this.f30527z = false;
        this.f30493C = true;
        this.f30497G = 0;
        this.f30498H = false;
        this.f30499I = 0;
        this.f30501K = true;
        this.f30502L = true;
        this.f30503M = 0;
        this.f30504N = false;
        this.f30505O = -1;
        this.f30506P = -1;
        this.f30507Q = null;
        this.f30509S = ObjectAnimator.ofInt(this, "scrollX", 0, 0);
        this.f30510T = K.AUTO;
        this.f30511U = 0L;
        this.f30512V = 0;
        this.f30515b0 = 0;
        this.f30516c0 = 0;
        this.f30517d0 = new Rect();
        AbstractC1735a0.m0(this, new i());
        this.f30520s = getOverScrollerFromParent();
        this.f30508R = new o.h();
        setOnHierarchyChangeListener(this);
        setClipChildren(false);
    }

    private void B(int i10, int i11) {
        if (f30486e0) {
            p146k4.a.u(f30487f0, "handlePostTouchScrolling[%d] velocityX %d velocityY %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        if (this.f30491A != null) {
            return;
        }
        if (this.f30494D) {
            o.o(this, i10, i11);
        }
        this.f30523v = false;
        a aVar = new a();
        this.f30491A = aVar;
        AbstractC1735a0.f0(this, aVar, 20L);
    }

    private boolean C() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    private boolean D(View view) {
        int iZ = z(view);
        view.getDrawingRect(this.f30517d0);
        return iZ != 0 && Math.abs(iZ) < this.f30517d0.width() / 2;
    }

    private boolean E() {
        return false;
    }

    private boolean F(View view) {
        return z(view) == 0;
    }

    private int G(int i10) {
        return getFlingAnimator() == this.f30509S ? o.w(this, i10, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x : o.t(this, getScrollX(), getReactScrollViewScrollState().b().x, i10) + x(i10);
    }

    private void H(int i10, int i11) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.f30520s;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currX = this.f30520s.getCurrX();
        boolean zComputeScrollOffset = this.f30520s.computeScrollOffset();
        this.f30520s.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo((this.f30520s.getCurrX() - currX) + i10, getScrollY());
            return;
        }
        this.f30520s.fling(i10, getScrollY(), (int) (this.f30520s.getCurrVelocity() * Math.signum(this.f30520s.getFinalX() - this.f30520s.getStartX())), 0, 0, i11, 0, 0);
    }

    private void I(View view) {
        int iZ = z(view);
        if (iZ != 0) {
            scrollBy(iZ, 0);
        }
    }

    private void K(int i10, int i11) {
        if (f30486e0) {
            p146k4.a.u(f30487f0, "setPendingContentOffsets[%d] x %d y %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        if (C()) {
            this.f30505O = -1;
            this.f30506P = -1;
        } else {
            this.f30505O = i10;
            this.f30506P = i11;
        }
    }

    private void L(int i10) {
        if (f30486e0) {
            p146k4.a.t(f30487f0, "smoothScrollAndSnap[%d] velocity %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        double snapInterval = getSnapInterval();
        double dT = o.t(this, getScrollX(), getReactScrollViewScrollState().b().x, i10);
        double dG = G(i10);
        double d10 = dT / snapInterval;
        int iFloor = (int) Math.floor(d10);
        int iCeil = (int) Math.ceil(d10);
        int iRound = (int) Math.round(d10);
        int iRound2 = (int) Math.round(dG / snapInterval);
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
            this.f30523v = true;
            b((int) d11, getScrollY());
        }
    }

    private void M(int i10) {
        if (f30486e0) {
            p146k4.a.t(f30487f0, "smoothScrollToNextPage[%d] direction %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        int width = getWidth();
        int scrollX = getScrollX();
        int i11 = scrollX / width;
        if (scrollX % width != 0) {
            i11++;
        }
        int i12 = i10 == 17 ? i11 - 1 : i11 + 1;
        if (i12 < 0) {
            i12 = 0;
        }
        b(i12 * width, getScrollY());
        B(0, 0);
    }

    private View getContentView() {
        return getChildAt(0);
    }

    private OverScroller getOverScrollerFromParent() {
        if (!f30490i0) {
            f30490i0 = true;
            try {
                Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                f30489h0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                p146k4.a.I(f30487f0, "Failed to get mScroller field for HorizontalScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = f30489h0;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    p146k4.a.I(f30487f0, "Failed to cast mScroller field in HorizontalScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Failed to get mScroller from HorizontalScrollView!", e10);
            }
        }
        return overScroller;
    }

    private int getSnapInterval() {
        int i10 = this.f30499I;
        return i10 != 0 ? i10 : getWidth();
    }

    private void p(int i10, int i11, int i12, int i13) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().end();
        }
        int i14 = i11 - i10;
        int scrollX = i14 - (i13 - getScrollX());
        scrollTo(scrollX, getScrollY());
        H(scrollX, i14 - getWidth());
    }

    private void q() {
        Runnable runnable = this.f30491A;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f30491A = null;
            getFlingAnimator().cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (E()) {
            A5.a.c(null);
            A5.a.c(this.f30495E);
            throw null;
        }
    }

    private void s() {
        if (E()) {
            A5.a.c(null);
            A5.a.c(this.f30495E);
            throw null;
        }
    }

    private static HorizontalScrollView t(View view, MotionEvent motionEvent) {
        return u(view, motionEvent, true);
    }

    private static HorizontalScrollView u(View view, MotionEvent motionEvent, boolean z10) {
        if (view == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return null;
        }
        if (!z10 && (view instanceof HorizontalScrollView) && AbstractC1735a0.S(view) && (view instanceof g) && ((g) view).f30493C) {
            return (HorizontalScrollView) view;
        }
        if (view instanceof ViewGroup) {
            int i10 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i10 >= viewGroup.getChildCount()) {
                    break;
                }
                HorizontalScrollView horizontalScrollViewU = u(viewGroup.getChildAt(i10), motionEvent, false);
                if (horizontalScrollViewU != null) {
                    return horizontalScrollViewU;
                }
                i10++;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(int i10) {
        int scrollX;
        int iMin;
        int iMax;
        int iIntValue;
        OverScroller overScroller;
        if (f30486e0) {
            p146k4.a.t(f30487f0, "smoothScrollAndSnap[%d] velocityX %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        if (getChildCount() <= 0) {
            return;
        }
        if (this.f30499I == 0 && this.f30500J == null && this.f30503M == 0) {
            L(i10);
            return;
        }
        boolean z10 = getFlingAnimator() != this.f30509S;
        int iMax2 = Math.max(0, computeHorizontalScrollRange() - getWidth());
        int iG = G(i10);
        if (this.f30498H) {
            iG = getScrollX();
        }
        int width = (getWidth() - AbstractC1735a0.E(this)) - AbstractC1735a0.D(this);
        if (getLayoutDirection() == 1) {
            iG = iMax2 - iG;
            scrollX = -i10;
        } else {
            scrollX = i10;
        }
        List list = this.f30500J;
        if (list == null || list.isEmpty()) {
            int i11 = this.f30503M;
            if (i11 != 0) {
                int i12 = this.f30499I;
                if (i12 > 0) {
                    double d10 = ((double) iG) / ((double) i12);
                    double dFloor = Math.floor(d10);
                    int i13 = this.f30499I;
                    int iMax3 = Math.max(y(i11, (int) (dFloor * ((double) i13)), i13, width), 0);
                    int i14 = this.f30503M;
                    double dCeil = Math.ceil(d10);
                    int i15 = this.f30499I;
                    iMin = Math.min(y(i14, (int) (dCeil * ((double) i15)), i15, width), iMax2);
                    iMax2 = iMax2;
                    iMax = iMax3;
                    iIntValue = 0;
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int iMin2 = iMax2;
                    int i16 = iMin2;
                    int i17 = 0;
                    int iMax4 = 0;
                    for (int i18 = 0; i18 < viewGroup.getChildCount(); i18++) {
                        View childAt = viewGroup.getChildAt(i18);
                        int iY = y(this.f30503M, childAt.getLeft(), childAt.getWidth(), width);
                        if (iY <= iG && iG - iY < iG - i17) {
                            i17 = iY;
                        }
                        if (iY >= iG && iY - iG < i16 - iG) {
                            i16 = iY;
                        }
                        iMin2 = Math.min(iMin2, iY);
                        iMax4 = Math.max(iMax4, iY);
                    }
                    iMax = Math.max(i17, iMin2);
                    iMin = Math.min(i16, iMax4);
                }
            } else {
                double snapInterval = getSnapInterval();
                double d11 = ((double) iG) / snapInterval;
                int iFloor = (int) (Math.floor(d11) * snapInterval);
                iMin = Math.min((int) (Math.ceil(d11) * snapInterval), iMax2);
                iMax = iFloor;
            }
            iIntValue = 0;
        } else {
            iIntValue = ((Integer) this.f30500J.get(0)).intValue();
            List list2 = this.f30500J;
            iMax2 = ((Integer) list2.get(list2.size() - 1)).intValue();
            iMin = iMax2;
            iMax = 0;
            for (int i19 = 0; i19 < this.f30500J.size(); i19++) {
                int iIntValue2 = ((Integer) this.f30500J.get(i19)).intValue();
                if (iIntValue2 <= iG && iG - iIntValue2 < iG - iMax) {
                    iMax = iIntValue2;
                }
                if (iIntValue2 >= iG && iIntValue2 - iG < iMin - iG) {
                    iMin = iIntValue2;
                }
            }
        }
        int i20 = iG - iMax;
        int i21 = iMin - iG;
        int i22 = Math.abs(i20) < Math.abs(i21) ? iMax : iMin;
        int scrollX2 = getScrollX();
        if (getLayoutDirection() == 1) {
            scrollX2 = iMax2 - scrollX2;
        }
        if (this.f30502L || iG < iMax2) {
            if (this.f30501K || iG > iIntValue) {
                if (scrollX > 0) {
                    if (!z10) {
                        scrollX += (int) (((double) i21) * 10.0d);
                    }
                    iG = iMin;
                } else if (scrollX < 0) {
                    if (!z10) {
                        scrollX -= (int) (((double) i20) * 10.0d);
                    }
                    iG = iMax;
                } else {
                    iG = i22;
                }
            } else if (scrollX2 > iIntValue) {
                iG = iIntValue;
            }
        } else if (scrollX2 < iMax2) {
            iG = iMax2;
        }
        int iMin3 = Math.min(Math.max(0, iG), iMax2);
        if (getLayoutDirection() == 1) {
            iMin3 = iMax2 - iMin3;
            scrollX = -scrollX;
        }
        int i23 = iMin3;
        if (z10 || (overScroller = this.f30520s) == null) {
            b(i23, getScrollY());
            return;
        }
        this.f30523v = true;
        int scrollX3 = getScrollX();
        int scrollY = getScrollY();
        if (scrollX == 0) {
            scrollX = i23 - getScrollX();
        }
        overScroller.fling(scrollX3, scrollY, scrollX, 0, i23, i23, 0, 0, (i23 == 0 || i23 == iMax2) ? width / 2 : 0, 0);
        postInvalidateOnAnimation();
    }

    private int y(int i10, int i11, int i12, int i13) {
        int i14;
        if (i10 == 1) {
            return i11;
        }
        if (i10 == 2) {
            i14 = (i13 - i12) / 2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f30503M);
            }
            i14 = i13 - i12;
        }
        return i11 - i14;
    }

    private int z(View view) {
        view.getDrawingRect(this.f30517d0);
        offsetDescendantRectToMyCoords(view, this.f30517d0);
        return computeScrollDeltaToGetChildRectOnScreen(this.f30517d0);
    }

    protected void A(MotionEvent motionEvent) {
        p218p6.p.b(this, motionEvent);
        o.j(this);
        this.f30526y = true;
        s();
        getFlingAnimator().cancel();
    }

    public void J(float f10, int i10) {
        C2088a.r(this, p260s6.d.values()[i10], Float.isNaN(f10) ? null : new A(J.g(f10), B.POINT));
    }

    public void N() {
        c(null);
    }

    @Override // com.facebook.react.views.scroll.o.d
    public void a(int i10, int i11) {
        scrollTo(i10, i11);
        H(i10, Integer.MAX_VALUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        if (!this.f30527z || this.f30504N) {
            super.addFocusables(arrayList, i10, i11);
            return;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        super.addFocusables(arrayList2, i10, i11);
        for (View view : arrayList2) {
            if (F(view) || d(view) || view.isFocused()) {
                arrayList.add(view);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public boolean arrowScroll(int i10) {
        if (!this.f30527z) {
            return super.arrowScroll(i10);
        }
        boolean z10 = true;
        this.f30504N = true;
        if (getChildCount() > 0) {
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus(), i10);
            View contentView = getContentView();
            if (contentView == null || viewFindNextFocus == null || viewFindNextFocus.getParent() != contentView) {
                M(i10);
            } else {
                if (!F(viewFindNextFocus) && !D(viewFindNextFocus)) {
                    M(i10);
                }
                viewFindNextFocus.requestFocus();
            }
        } else {
            z10 = false;
        }
        this.f30504N = false;
        return z10;
    }

    @Override // com.facebook.react.views.scroll.o.d
    public void b(int i10, int i11) {
        o.E(this, i10, i11);
        K(i10, i11);
    }

    @Override // com.facebook.react.uimanager.N
    public void c(Set set) {
        if (this.f30492B) {
            E6.a.c(0L, "ReactHorizontalScrollView.updateClippingRect");
            try {
                A5.a.c(this.f30524w);
                O.a(this, this.f30524w);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof N) {
                    ((N) contentView).c(set);
                }
            } finally {
                E6.a.i(0L);
            }
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f30493C && super.canScrollHorizontally(i10);
    }

    @Override // com.facebook.react.views.scroll.e
    public boolean d(View view) {
        int iZ = z(view);
        view.getDrawingRect(this.f30517d0);
        return iZ != 0 && Math.abs(iZ) < this.f30517d0.width();
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (K.g(this.f30510T)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void draw(Canvas canvas) {
        if (this.f30497G != 0) {
            View contentView = getContentView();
            if (this.f30496F != null && contentView != null && contentView.getRight() < getWidth()) {
                this.f30496F.setBounds(contentView.getRight(), 0, getWidth(), getHeight());
                this.f30496F.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // com.facebook.react.views.scroll.o.a
    public void e(int i10, int i11) {
        this.f30509S.cancel();
        int iS = o.s(getContext());
        this.f30509S.setDuration(iS).setIntValues(i10, i11);
        this.f30509S.start();
        if (this.f30494D) {
            o.o(this, iS > 0 ? (i11 - i10) / iS : 0, 0);
            o.g(this);
        }
    }

    @Override // android.widget.HorizontalScrollView
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f30493C || !(keyCode == 21 || keyCode == 22)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int i10) {
        if (f30486e0) {
            p146k4.a.t(f30487f0, "fling[%d] velocityX %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        if (Build.VERSION.SDK_INT == 28) {
            i10 = (int) (Math.abs(i10) * Math.signum(this.f30519r.a()));
        }
        int i11 = i10;
        if (this.f30527z) {
            w(i11);
        } else if (this.f30520s != null) {
            this.f30520s.fling(getScrollX(), getScrollY(), i11, 0, 0, Integer.MAX_VALUE, 0, 0, ((getWidth() - AbstractC1735a0.E(this)) - AbstractC1735a0.D(this)) / 2, 0);
            AbstractC1735a0.d0(this);
        } else {
            super.fling(i11);
        }
        B(i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewQ;
        View viewFocusSearch = super.focusSearch(view, i10);
        return (!Q5.b.g() || !(viewFocusSearch == null || findViewById(viewFocusSearch.getId()) == null) || (viewQ = o.q(this, view, i10)) == null) ? viewFocusSearch : viewQ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean getChildVisibleRect(View view, Rect rect, Point point) {
        return super.getChildVisibleRect(view, rect, point);
    }

    public int getFadingEdgeLengthEnd() {
        return this.f30516c0;
    }

    public int getFadingEdgeLengthStart() {
        return this.f30515b0;
    }

    @Override // com.facebook.react.views.scroll.o.a
    public ValueAnimator getFlingAnimator() {
        return this.f30509S;
    }

    @Override // com.facebook.react.views.scroll.o.b
    public long getLastScrollDispatchTime() {
        return this.f30511U;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected float getLeftFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? this.f30516c0 : this.f30515b0) / Math.max(this.f30515b0, this.f30516c0);
    }

    @Override // com.facebook.react.uimanager.S
    public String getOverflow() {
        int i10 = b.f30531a[this.f30525x.ordinal()];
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
        return this.f30522u;
    }

    public K getPointerEvents() {
        return this.f30510T;
    }

    @Override // com.facebook.react.views.scroll.o.c
    public o.h getReactScrollViewScrollState() {
        return this.f30508R;
    }

    @Override // com.facebook.react.uimanager.N
    public boolean getRemoveClippedSubviews() {
        return this.f30492B;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected float getRightFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? this.f30515b0 : this.f30516c0) / Math.max(this.f30515b0, this.f30516c0);
    }

    @Override // com.facebook.react.views.scroll.e
    public boolean getScrollEnabled() {
        return this.f30493C;
    }

    @Override // com.facebook.react.views.scroll.o.b
    public int getScrollEventThrottle() {
        return this.f30512V;
    }

    @Override // com.facebook.react.views.scroll.o.e
    public InterfaceC2111l0 getStateWrapper() {
        return this.f30507Q;
    }

    @Override // com.facebook.react.uimanager.T
    public void i(int i10, int i11, int i12, int i13) {
        this.f30522u.set(i10, i11, i12, i13);
    }

    @Override // com.facebook.react.uimanager.N
    public void j(Rect rect) {
        rect.set((Rect) A5.a.c(this.f30524w));
    }

    public void o() {
        OverScroller overScroller = this.f30520s;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        this.f30520s.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f30492B) {
            N();
        }
        c cVar = this.f30514a0;
        if (cVar != null) {
            cVar.f();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        this.f30513W = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        View view3 = this.f30513W;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.f30513W = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f30514a0;
        if (cVar != null) {
            cVar.g();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f30525x != p260s6.q.VISIBLE) {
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

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f30493C) {
            return false;
        }
        if (motionEvent.getAction() == 0 && t(this, motionEvent) != null) {
            return false;
        }
        if (!K.g(this.f30510T)) {
            return true;
        }
        try {
            if (super.onInterceptTouchEvent(motionEvent)) {
                A(motionEvent);
                return true;
            }
        } catch (IllegalArgumentException e10) {
            p146k4.a.J("ReactNative", "Error intercepting touch event.", e10);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        OverScroller overScroller;
        if (f30486e0) {
            p146k4.a.v(f30487f0, "onLayout[%d] l %d t %d r %d b %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }
        int i14 = this.f30518q;
        if (i14 != f30488g0 && (overScroller = this.f30520s) != null && i14 != overScroller.getFinalX() && !this.f30520s.isFinished()) {
            if (f30486e0) {
                p146k4.a.t(f30487f0, "onLayout[%d] scroll hack enabled: reset to previous scrollX position of %d", Integer.valueOf(getId()), Integer.valueOf(this.f30518q));
            }
            OverScroller overScroller2 = this.f30520s;
            overScroller2.startScroll(this.f30518q, overScroller2.getFinalY(), 0, 0);
            this.f30520s.forceFinished(true);
            this.f30518q = f30488g0;
        }
        if (C()) {
            int scrollX = this.f30505O;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.f30506P;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        o.i(this);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (this.f30513W == null) {
            return;
        }
        if (view.getLayoutDirection() == 1) {
            p(i10, i12, i14, i16);
        } else {
            c cVar = this.f30514a0;
            if (cVar != null) {
                cVar.h();
            }
        }
        o.h(this);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        OverScroller overScroller;
        D.a(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (f30486e0) {
            p146k4.a.u(f30487f0, "onMeasure[%d] measured width: %d measured height: %d", Integer.valueOf(getId()), Integer.valueOf(size), Integer.valueOf(size2));
        }
        boolean z10 = getMeasuredHeight() != size2;
        setMeasuredDimension(size, size2);
        if (!z10 || (overScroller = this.f30520s) == null) {
            return;
        }
        this.f30518q = overScroller.getCurrX();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        int iMax;
        if (f30486e0) {
            p146k4.a.v(f30487f0, "onOverScrolled[%d] scrollX %d scrollY %d clampedX %b clampedY %b", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10), Boolean.valueOf(z11));
        }
        OverScroller overScroller = this.f30520s;
        if (overScroller != null && !overScroller.isFinished() && this.f30520s.getCurrX() != this.f30520s.getFinalX() && i10 >= (iMax = Math.max(computeHorizontalScrollRange() - getWidth(), 0))) {
            this.f30520s.abortAnimation();
            i10 = iMax;
        }
        super.onOverScrolled(i10, i11, z10, z11);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        if (f30486e0) {
            p146k4.a.v(f30487f0, "onScrollChanged[%d] x %d y %d oldx %d oldy %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }
        E6.a.c(0L, "ReactHorizontalScrollView.onScrollChanged");
        try {
            super.onScrollChanged(i10, i11, i12, i13);
            this.f30523v = true;
            if (this.f30519r.c(i10, i11)) {
                if (this.f30492B) {
                    N();
                }
                o.H(this, this.f30519r.a(), this.f30519r.b());
            }
        } finally {
            E6.a.i(0L);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f30492B) {
            N();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f30493C || !K.f(this.f30510T)) {
            return false;
        }
        this.f30521t.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 && this.f30526y) {
            o.F(this);
            float fB = this.f30521t.b();
            float fC = this.f30521t.c();
            o.k(this, fB, fC);
            p218p6.p.a(this, motionEvent);
            this.f30526y = false;
            B(Math.round(fB), Math.round(fC));
        }
        if (actionMasked == 0) {
            q();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView
    public boolean pageScroll(int i10) {
        boolean zPageScroll = super.pageScroll(i10);
        if (this.f30527z && zPageScroll) {
            B(0, 0);
        }
        return zPageScroll;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 != null && !this.f30527z) {
            I(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        if (f30486e0) {
            p146k4.a.u(f30487f0, "scrollTo[%d] x %d y %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        super.scrollTo(i10, i11);
        o.F(this);
        K(i10, i11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C2088a.o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        J(f10, p260s6.d.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C2088a.s(this, str == null ? null : p260s6.f.f(str));
    }

    public void setDecelerationRate(float f10) {
        getReactScrollViewScrollState().h(f10);
        OverScroller overScroller = this.f30520s;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f10);
        }
    }

    public void setDisableIntervalMomentum(boolean z10) {
        this.f30498H = z10;
    }

    public void setEndFillColor(int i10) {
        if (i10 != this.f30497G) {
            this.f30497G = i10;
            this.f30496F = new ColorDrawable(this.f30497G);
        }
    }

    public void setFadingEdgeLengthEnd(int i10) {
        this.f30516c0 = i10;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i10) {
        this.f30515b0 = i10;
        invalidate();
    }

    @Override // com.facebook.react.views.scroll.o.b
    public void setLastScrollDispatchTime(long j10) {
        this.f30511U = j10;
    }

    public void setMaintainVisibleContentPosition(c.a aVar) {
        c cVar;
        if (aVar != null && this.f30514a0 == null) {
            c cVar2 = new c(this, true);
            this.f30514a0 = cVar2;
            cVar2.f();
        } else if (aVar == null && (cVar = this.f30514a0) != null) {
            cVar.g();
            this.f30514a0 = null;
        }
        c cVar3 = this.f30514a0;
        if (cVar3 != null) {
            cVar3.e(aVar);
        }
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f30525x = p260s6.q.SCROLL;
        } else {
            p260s6.q qVarF = p260s6.q.f(str);
            if (qVarF == null) {
                qVarF = p260s6.q.SCROLL;
            }
            this.f30525x = qVarF;
        }
        invalidate();
    }

    public void setPagingEnabled(boolean z10) {
        this.f30527z = z10;
    }

    public void setPointerEvents(K k10) {
        this.f30510T = k10;
    }

    public void setRemoveClippedSubviews(boolean z10) {
        if (z10 && this.f30524w == null) {
            this.f30524w = new Rect();
        }
        this.f30492B = z10;
        N();
    }

    public void setScrollEnabled(boolean z10) {
        this.f30493C = z10;
    }

    public void setScrollEventThrottle(int i10) {
        this.f30512V = i10;
    }

    public void setScrollPerfTag(String str) {
        this.f30495E = str;
    }

    public void setSendMomentumEvents(boolean z10) {
        this.f30494D = z10;
    }

    public void setSnapInterval(int i10) {
        this.f30499I = i10;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.f30500J = list;
    }

    public void setSnapToAlignment(int i10) {
        this.f30503M = i10;
    }

    public void setSnapToEnd(boolean z10) {
        this.f30502L = z10;
    }

    public void setSnapToStart(boolean z10) {
        this.f30501K = z10;
    }

    public void setStateWrapper(InterfaceC2111l0 interfaceC2111l0) {
        this.f30507Q = interfaceC2111l0;
    }

    public void v() {
        awakenScrollBars();
    }

    public int x(int i10) {
        return o.w(this, i10, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x;
    }
}
