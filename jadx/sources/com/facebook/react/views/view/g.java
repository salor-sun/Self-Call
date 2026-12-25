package com.facebook.react.views.view;

import Ma.InterfaceC1149a;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.W;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.B;
import com.facebook.react.uimanager.B0;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.C2094d;
import com.facebook.react.uimanager.D;
import com.facebook.react.uimanager.InterfaceC2097e0;
import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.M;
import com.facebook.react.uimanager.N;
import com.facebook.react.uimanager.O;
import com.facebook.react.uimanager.T;
import com.facebook.react.uimanager.U;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p260s6.q;

/* JADX INFO: loaded from: classes2.dex */
public class g extends ViewGroup implements p148k6.d, N, U, p148k6.c, InterfaceC2097e0, T {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final b f30937J = new b(null);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f30938K = new ViewGroup.LayoutParams(0, 0);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private a f30939A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private p148k6.b f30940B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f30941C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float f30942D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f30943E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Set f30944F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private AccessibilityManager.AccessibilityStateChangeListener f30945G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private B0 f30946H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private q f30947I;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f30948q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f30949r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f30950s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile boolean f30951t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View[] f30952u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f30953v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Rect f30954w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Rect f30955x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private K f30956y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f30957z;

    private static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private g f30958q;

        public a(g gVar) {
            this.f30958q = gVar;
        }

        public final void a() {
            this.f30958q = null;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            g gVar;
            n.g(view, "v");
            g gVar2 = this.f30958q;
            if (gVar2 == null || !gVar2.getRemoveClippedSubviews() || (gVar = this.f30958q) == null) {
                return;
            }
            gVar.J(view);
        }
    }

    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(View view, boolean z10) {
            view.setTag(AbstractC2079l.f29588F, Boolean.valueOf(z10));
        }

        private b() {
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30959a;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30959a = iArr;
        }
    }

    public g(Context context) {
        super(context);
        this.f30948q = new Rect();
        this.f30956y = K.AUTO;
        u();
    }

    private final void B() {
        setPointerEvents(K.AUTO);
    }

    private final void D(int i10) {
        if (this.f30944F == null) {
            this.f30944F = new LinkedHashSet();
        }
        Set set = this.f30944F;
        if (set != null) {
            set.add(Integer.valueOf(i10));
        }
    }

    private final void E(Drawable drawable) {
        super.setBackground(drawable);
    }

    private final void G(Rect rect, Set set) {
        View[] viewArr = this.f30952u;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f30951t = true;
        int i10 = this.f30953v;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            try {
                I(rect, i12, i11, set);
                if (w(viewArr[i12], Integer.valueOf(i12))) {
                    i11++;
                }
                if (i12 - i11 > getChildCount()) {
                    throw new IllegalStateException("Invalid clipping state. i=" + i12 + " clippedSoFar=" + i11 + " count=" + getChildCount() + " allChildrenCount=" + this.f30953v + " recycleCount=" + this.f30949r + "  excludedViews=" + (set != null ? set.size() : 0));
                }
            } catch (IndexOutOfBoundsException e10) {
                HashSet hashSet = new HashSet();
                int i13 = 0;
                for (int i14 = 0; i14 < i12; i14++) {
                    i13 += w(viewArr[i14], Integer.valueOf(i14)) ? 1 : 0;
                    hashSet.add(viewArr[i14]);
                }
                throw new IllegalStateException("Invalid clipping state. i=" + i12 + " clippedSoFar=" + i11 + " count=" + getChildCount() + " allChildrenCount=" + this.f30953v + " recycleCount=" + this.f30949r + " realClippedSoFar=" + i13 + " uniqueViewsCount=" + hashSet.size() + " excludedViews=" + (set != null ? set.size() : 0), e10);
            }
        }
        this.f30951t = false;
    }

    static /* synthetic */ void H(g gVar, Rect rect, Set set, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateClippingToRect");
        }
        if ((i10 & 2) != 0) {
            set = null;
        }
        gVar.G(rect, set);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final void I(Rect rect, int i10, int i11, Set set) {
        N n10;
        UiThreadUtil.assertOnUiThread();
        View[] viewArr = this.f30952u;
        View view = viewArr != null ? viewArr[i10] : 0;
        if (view == 0) {
            throw new IllegalStateException("Required value was null.");
        }
        boolean zIntersects = rect.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        Animation animation = view.getAnimation();
        boolean z10 = false;
        boolean z11 = (animation == null || animation.hasEnded()) ? false : true;
        boolean z12 = set != null && set.contains(Integer.valueOf(view.getId()));
        boolean z13 = set != null;
        if (!zIntersects && !w(view, Integer.valueOf(i10)) && !z11 && view != getFocusedChild() && !z12) {
            f30937J.b(view, true);
            removeViewInLayout(view);
        } else {
            if ((!z12 && !zIntersects) || !w(view, Integer.valueOf(i10))) {
                if (zIntersects) {
                }
                if (z13) {
                    n10 = view instanceof N ? (N) view : null;
                    if (n10 != null && n10.getRemoveClippedSubviews()) {
                        z10 = true;
                    }
                    if (z10) {
                        ((N) view).c(set);
                    }
                }
            }
            int i12 = i10 - i11;
            if (i12 < 0) {
                throw new IllegalStateException("Check failed.");
            }
            f30937J.b(view, false);
            addViewInLayout(view, i12, f30938K, true);
            invalidate();
        }
        z13 = true;
        if (z13) {
            if (view instanceof N) {
            }
            if (n10 != null) {
                z10 = true;
            }
            if (z10) {
                ((N) view).c(set);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(View view) {
        g gVar;
        if (this.f30950s && getParent() != null) {
            Rect rect = this.f30954w;
            if (rect == null) {
                throw new IllegalStateException("Required value was null.");
            }
            View[] viewArr = this.f30952u;
            if (viewArr == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (rect.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) != (!w(view, null))) {
                this.f30951t = true;
                int i10 = this.f30953v;
                int i11 = 0;
                int i12 = 0;
                while (i11 < i10) {
                    View view2 = viewArr[i11];
                    if (view2 == view) {
                        K(this, rect, i11, i12, null, 8, null);
                        gVar = this;
                        gVar.f30951t = false;
                    } else {
                        int i13 = i11;
                        Rect rect2 = rect;
                        if (w(view2, Integer.valueOf(i13))) {
                            i12++;
                        }
                        rect = rect2;
                        i11 = i13 + 1;
                    }
                }
                gVar = this;
                gVar.f30951t = false;
            }
        }
    }

    static /* synthetic */ void K(g gVar, Rect rect, int i10, int i11, Set set, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSubviewClipStatus");
        }
        if ((i12 & 8) != 0) {
            set = null;
        }
        gVar.I(rect, i10, i11, set);
    }

    private final B0 getDrawingOrderHelper() {
        if (this.f30946H == null) {
            this.f30946H = new B0(this);
        }
        B0 b10 = this.f30946H;
        if (b10 != null) {
            return b10;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(g gVar, boolean z10) {
        if (z10) {
            return;
        }
        M.f(gVar);
    }

    private final void n(View view, int i10) {
        View[] viewArr = this.f30952u;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i11 = this.f30953v;
        int length = viewArr.length;
        if (i10 == i11) {
            if (length == i11) {
                View[] viewArr2 = new View[length + 12];
                System.arraycopy(viewArr, 0, viewArr2, 0, length);
                this.f30952u = viewArr2;
                viewArr = viewArr2;
            }
            int i12 = this.f30953v;
            this.f30953v = i12 + 1;
            viewArr[i12] = view;
            return;
        }
        if (i10 >= i11) {
            throw new IndexOutOfBoundsException("index=" + i10 + " count=" + i11);
        }
        if (length == i11) {
            View[] viewArr3 = new View[length + 12];
            System.arraycopy(viewArr, 0, viewArr3, 0, i10);
            System.arraycopy(viewArr, i10, viewArr3, i10 + 1, i11 - i10);
            this.f30952u = viewArr3;
            viewArr = viewArr3;
        } else {
            System.arraycopy(viewArr, i10, viewArr, i10 + 1, i11 - i10);
        }
        viewArr[i10] = view;
        this.f30953v++;
    }

    private final void p(View view, boolean z10) {
        if (this.f30951t) {
            Object tag = view.getTag(AbstractC2079l.f29588F);
            if (!n.c(Boolean.valueOf(z10), tag)) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ON_VIEW_REMOVED, new ReactNoCrashSoftException("View clipping tag mismatch: tag=" + tag + " expected=" + z10));
            }
        }
        if (this.f30950s) {
            view.setTag(AbstractC2079l.f29588F, Boolean.valueOf(z10));
        } else {
            view.setTag(AbstractC2079l.f29588F, null);
        }
    }

    private final boolean r() {
        return getId() != -1 && p176m6.a.a(getId()) == 2;
    }

    private final int t(View view) {
        int i10 = this.f30953v;
        View[] viewArr = this.f30952u;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (viewArr[i11] == view) {
                return i11;
            }
        }
        return -1;
    }

    private final void u() {
        setClipChildren(false);
        this.f30950s = false;
        this.f30951t = false;
        this.f30952u = null;
        this.f30953v = 0;
        this.f30954w = null;
        setHitSlopRect(null);
        this.f30947I = q.VISIBLE;
        setPointerEvents(K.AUTO);
        this.f30939A = null;
        this.f30940B = null;
        this.f30941C = false;
        this.f30946H = null;
        this.f30942D = 1.0f;
        this.f30943E = true;
        this.f30944F = null;
    }

    private final boolean v(View view) {
        Set set = this.f30944F;
        return set != null && set.contains(Integer.valueOf(view.getId()));
    }

    private final boolean w(View view, Integer num) {
        if (view == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object tag = view.getTag(AbstractC2079l.f29588F);
        if (tag != null) {
            return ((Boolean) tag).booleanValue();
        }
        ViewParent parent = view.getParent();
        boolean zV = v(view);
        if (num != null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_IS_VIEW_CLIPPED, new ReactNoCrashSoftException("View missing clipping tag: index=" + num + " parentNull=" + (parent == null) + " parentThis=" + (parent == this) + " transitioning=" + zV));
        }
        if (parent == null || zV) {
            return true;
        }
        if (parent == this) {
            return false;
        }
        throw new IllegalStateException("Check failed.");
    }

    private final void z(int i10) {
        View[] viewArr = this.f30952u;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i11 = this.f30953v;
        if (i10 == i11 - 1) {
            int i12 = i11 - 1;
            this.f30953v = i12;
            viewArr[i12] = null;
        } else {
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException();
            }
            System.arraycopy(viewArr, i10 + 1, viewArr, i10, (i11 - i10) - 1);
            int i13 = this.f30953v - 1;
            this.f30953v = i13;
            viewArr[i13] = null;
        }
    }

    public final void A(View view) {
        n.g(view, "view");
        UiThreadUtil.assertOnUiThread();
        if (!this.f30950s) {
            throw new IllegalStateException("Check failed.");
        }
        View[] viewArr = this.f30952u;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        view.removeOnLayoutChangeListener(this.f30939A);
        int iT = t(view);
        if (!w(viewArr[iT], Integer.valueOf(iT))) {
            int i10 = 0;
            for (int i11 = 0; i11 < iT; i11++) {
                if (w(viewArr[i11], Integer.valueOf(i11))) {
                    i10++;
                }
            }
            removeViewsInLayout(iT - i10, 1);
            invalidate();
        }
        z(iT);
    }

    public final void C() {
        if (this.f30943E) {
            setAlpha(this.f30942D);
            return;
        }
        float rotationX = getRotationX();
        float rotationY = getRotationY();
        if (rotationX < -90.0f || rotationX >= 90.0f || rotationY < -90.0f || rotationY >= 90.0f) {
            setAlpha(0.0f);
        } else {
            setAlpha(this.f30942D);
        }
    }

    public void F() {
        c(null);
    }

    @Override // com.facebook.react.uimanager.InterfaceC2097e0
    public int a(int i10) {
        UiThreadUtil.assertOnUiThread();
        return (r() || !getDrawingOrderHelper().h()) ? i10 : getDrawingOrderHelper().c(getChildCount(), i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList arrayList) {
        n.g(arrayList, "outChildren");
        g gVar = (g) getTag(AbstractC2079l.f29597g);
        List list = gVar != null ? gVar.f30957z : null;
        List list2 = this.f30957z;
        if (list2 == null) {
            if (list == null) {
                super.addChildrenForAccessibility(arrayList);
                return;
            }
            if (!isFocusable()) {
                super.addChildrenForAccessibility(arrayList);
                return;
            }
            if (isFocusable() && (getContentDescription() == null || n.c(getContentDescription(), ""))) {
                super.addChildrenForAccessibility(arrayList);
                M.f30105a.d(this, list);
                return;
            } else {
                if (!isFocusable() || getContentDescription() == null) {
                    return;
                }
                n.c(getContentDescription(), "");
                return;
            }
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (this.f30945G == null && accessibilityManager != null) {
            AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: com.facebook.react.views.view.f
                @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                public final void onAccessibilityStateChanged(boolean z10) {
                    g.m(this.f30936a, z10);
                }
            };
            accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
            this.f30945G = accessibilityStateChangeListener;
        }
        int size = list2.size();
        View[] viewArr = new View[size];
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            M m10 = M.f30105a;
            View childAt = getChildAt(i10);
            n.f(childAt, "getChildAt(...)");
            m10.a(childAt, list2, viewArr);
        }
        for (int i11 = 0; i11 < size; i11++) {
            View view = viewArr[i11];
            if (view != null) {
                if (view.isFocusable()) {
                    arrayList.add(view);
                } else {
                    view.addChildrenForAccessibility(arrayList);
                }
            }
        }
    }

    @Override // com.facebook.react.uimanager.N
    public void c(Set set) {
        if (this.f30950s) {
            Rect rect = this.f30954w;
            if (rect == null) {
                throw new IllegalStateException("Required value was null.");
            }
            O.a(this, rect);
            G(rect, set);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        n.g(canvas, "canvas");
        if (this.f30947I != q.VISIBLE || getTag(AbstractC2079l.f29605o) != null) {
            C2088a.a(this, canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        n.g(motionEvent, "ev");
        if (K.f29978q.b(getPointerEvents())) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure viewStructure) {
        n.g(viewStructure, "structure");
        try {
            super.dispatchProvideStructure(viewStructure);
        } catch (NullPointerException e10) {
            p146k4.a.n("ReactNative", "NullPointerException when executing dispatchProvideStructure", e10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSetPressed(boolean z10) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        n.g(canvas, "canvas");
        if (Build.VERSION.SDK_INT < 29 || p176m6.a.c(this) != 2 || !C2094d.a(this)) {
            super.draw(canvas);
            return;
        }
        Rect overflowInset = getOverflowInset();
        canvas.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), null);
        super.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c A[PHI: r4
      0x006c: PHI (r4v1 android.graphics.BlendMode) = 
      (r4v0 android.graphics.BlendMode)
      (r4v0 android.graphics.BlendMode)
      (r4v0 android.graphics.BlendMode)
      (r4v3 android.graphics.BlendMode)
     binds: [B:9:0x0022, B:11:0x0029, B:13:0x002f, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        Canvas canvas2;
        n.g(canvas, "canvas");
        n.g(view, "child");
        boolean z10 = view.getElevation() > 0.0f;
        if (z10) {
            com.facebook.react.views.view.a.a(canvas, true);
        }
        BlendMode blendModeA = null;
        if (Build.VERSION.SDK_INT >= 29 && p176m6.a.c(this) == 2 && C2094d.a(this)) {
            Object tag = view.getTag(AbstractC2079l.f29609s);
            blendModeA = e.a(tag) ? W.a(tag) : null;
            if (blendModeA != null) {
                Paint paint = new Paint();
                paint.setBlendMode(blendModeA);
                Rect overflowInset = getOverflowInset();
                canvas2 = canvas;
                canvas2.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
        }
        boolean zDrawChild = super.drawChild(canvas2, view, j10);
        if (blendModeA != null) {
            canvas2.restore();
        }
        if (z10) {
            com.facebook.react.views.view.a.a(canvas2, false);
        }
        return zDrawChild;
    }

    @Override // com.facebook.react.uimanager.InterfaceC2097e0
    public void e() {
        if (r()) {
            return;
        }
        getDrawingOrderHelper().i();
        setChildrenDrawingOrderEnabled(getDrawingOrderHelper().h());
        invalidate();
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        n.g(view, "view");
        super.endViewTransition(view);
        Set set = this.f30944F;
        if (set != null) {
            set.remove(Integer.valueOf(view.getId()));
        }
    }

    public final int getAllChildrenCount$ReactAndroid_release() {
        return this.f30953v;
    }

    public final List<String> getAxOrderList() {
        return this.f30957z;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        UiThreadUtil.assertOnUiThread();
        return !r() ? getDrawingOrderHelper().c(i10, i11) : i11;
    }

    @Override // p148k6.c
    public Rect getHitSlopRect() {
        return this.f30955x;
    }

    @Override // com.facebook.react.uimanager.S
    public String getOverflow() {
        q qVar = this.f30947I;
        int i10 = qVar == null ? -1 : c.f30959a[qVar.ordinal()];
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
        return this.f30948q;
    }

    @Override // com.facebook.react.uimanager.U
    public K getPointerEvents() {
        return this.f30956y;
    }

    public boolean getRemoveClippedSubviews() {
        return this.f30950s;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f30941C;
    }

    @Override // com.facebook.react.uimanager.T
    public void i(int i10, int i11, int i12, int i13) {
        if (C2094d.a(this) && (getOverflowInset().left != i10 || getOverflowInset().top != i11 || getOverflowInset().right != i12 || getOverflowInset().bottom != i13)) {
            invalidate();
        }
        getOverflowInset().set(i10, i11, i12, i13);
    }

    @Override // com.facebook.react.uimanager.N
    public void j(Rect rect) {
        n.g(rect, "outClippingRect");
        Rect rect2 = this.f30954w;
        if (rect2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        rect.set(rect2);
    }

    public final void o(View view, int i10) {
        n.g(view, "child");
        if (!this.f30950s) {
            throw new IllegalStateException("Check failed.");
        }
        f30937J.b(view, true);
        n(view, i10);
        Rect rect = this.f30954w;
        if (rect == null) {
            throw new IllegalStateException("Required value was null.");
        }
        View[] viewArr = this.f30952u;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f30951t = true;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (w(viewArr[i12], Integer.valueOf(i12))) {
                i11++;
            }
        }
        K(this, rect, i10, i11, null, 8, null);
        this.f30951t = false;
        view.addOnLayoutChangeListener(this.f30939A);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f30950s) {
            F();
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        n.g(motionEvent, "event");
        return ReactFeatureFlags.dispatchPointerEvents ? K.f29978q.a(getPointerEvents()) : super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n.g(motionEvent, "event");
        p148k6.b bVar = this.f30940B;
        if ((bVar == null || !bVar.a(this, motionEvent)) && K.f29978q.b(getPointerEvents())) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        D.a(i10, i11);
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f30950s) {
            F();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        n.g(motionEvent, "event");
        return K.f29978q.a(getPointerEvents());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        n.g(view, "child");
        UiThreadUtil.assertOnUiThread();
        p(view, false);
        if (r()) {
            setChildrenDrawingOrderEnabled(false);
        } else {
            getDrawingOrderHelper().f(view);
            setChildrenDrawingOrderEnabled(getDrawingOrderHelper().h());
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        n.g(view, "child");
        UiThreadUtil.assertOnUiThread();
        p(view, true);
        if (r()) {
            setChildrenDrawingOrderEnabled(false);
        } else {
            getDrawingOrderHelper().g(view);
            setChildrenDrawingOrderEnabled(getDrawingOrderHelper().h());
        }
        if (view.getParent() != null) {
            D(view.getId());
        }
        super.onViewRemoved(view);
    }

    public final void q() {
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener;
        Object systemService = getContext().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && (accessibilityStateChangeListener = this.f30945G) != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
        }
        this.f30945G = null;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    public final View s(int i10) {
        if (i10 < 0 || i10 >= this.f30953v) {
            return null;
        }
        View[] viewArr = this.f30952u;
        if (viewArr != null) {
            return viewArr[i10];
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void setAxOrderList(List<String> list) {
        this.f30957z = list;
    }

    public final void setBackfaceVisibility(String str) {
        n.g(str, "backfaceVisibility");
        this.f30943E = n.c("visible", str);
        C();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C2088a.o(this, Integer.valueOf(i10));
    }

    @InterfaceC1149a
    public final void setBorderRadius(float f10) {
        C2088a.r(this, p260s6.d.BORDER_RADIUS, Float.isNaN(f10) ? null : new A(f10, B.POINT));
    }

    public final void setBorderStyle(String str) {
        C2088a.s(this, str != null ? p260s6.f.f42884q.a(str) : null);
    }

    public void setHitSlopRect(Rect rect) {
        this.f30955x = rect;
    }

    public final void setNeedsOffscreenAlphaCompositing(boolean z10) {
        this.f30941C = z10;
    }

    @Override // p148k6.d
    public void setOnInterceptTouchEventListener(p148k6.b bVar) {
        n.g(bVar, "listener");
        this.f30940B = bVar;
    }

    public final void setOpacityIfPossible(float f10) {
        this.f30942D = f10;
        C();
    }

    public void setOverflow(String str) {
        this.f30947I = str == null ? q.VISIBLE : q.f42947q.a(str);
        invalidate();
    }

    public void setPointerEvents(K k10) {
        n.g(k10, "<set-?>");
        this.f30956y = k10;
    }

    public void setRemoveClippedSubviews(boolean z10) {
        if (z10 == this.f30950s) {
            return;
        }
        this.f30950s = z10;
        this.f30944F = null;
        if (z10) {
            Rect rect = new Rect();
            O.a(this, rect);
            this.f30954w = rect;
            int childCount = getChildCount();
            this.f30953v = childCount;
            View[] viewArr = new View[Math.max(12, childCount)];
            this.f30939A = new a(this);
            int i10 = this.f30953v;
            for (int i11 = 0; i11 < i10; i11++) {
                View childAt = getChildAt(i11);
                viewArr[i11] = childAt;
                childAt.addOnLayoutChangeListener(this.f30939A);
                b bVar = f30937J;
                n.d(childAt);
                bVar.b(childAt, false);
            }
            this.f30952u = viewArr;
            F();
            return;
        }
        View[] viewArr2 = this.f30952u;
        if (viewArr2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (this.f30939A == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i12 = this.f30953v;
        for (int i13 = 0; i13 < i12; i13++) {
            View view = viewArr2[i13];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.f30939A);
            }
        }
        Rect rect2 = this.f30954w;
        if (rect2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        getDrawingRect(rect2);
        H(this, rect2, null, 2, null);
        this.f30952u = null;
        this.f30954w = null;
        this.f30953v = 0;
        this.f30939A = null;
    }

    @InterfaceC1149a
    public final void setTranslucentBackgroundDrawable(Drawable drawable) {
        C2088a.w(this, drawable);
    }

    public void x() {
        a aVar;
        this.f30949r++;
        View[] viewArr = this.f30952u;
        if (viewArr != null && (aVar = this.f30939A) != null) {
            if (aVar != null) {
                aVar.a();
            }
            int i10 = this.f30953v;
            for (int i11 = 0; i11 < i10; i11++) {
                View view = viewArr[i11];
                if (view != null) {
                    view.removeOnLayoutChangeListener(this.f30939A);
                }
            }
        }
        u();
        getOverflowInset().setEmpty();
        removeAllViews();
        if (getParent() != null) {
            ViewParent parent = getParent();
            n.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this);
        }
        E(null);
        B();
    }

    public final void y() {
        if (!this.f30950s) {
            throw new IllegalStateException("Check failed.");
        }
        View[] viewArr = this.f30952u;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i10 = this.f30953v;
        for (int i11 = 0; i11 < i10; i11++) {
            View view = viewArr[i11];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.f30939A);
            }
        }
        removeAllViewsInLayout();
        this.f30953v = 0;
    }
}
