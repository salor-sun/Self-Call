package com.facebook.react;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.uimanager.C2094d;
import com.facebook.react.uimanager.C2096e;
import com.facebook.react.uimanager.C2105i0;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.C2125u;
import com.facebook.react.uimanager.C2126v;
import com.facebook.react.uimanager.C2127w;
import com.facebook.react.uimanager.InterfaceC2103h0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class Z extends FrameLayout implements InterfaceC2103h0, com.facebook.react.uimanager.V {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f29152A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f29153B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f29154C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f29155D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f29156E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f29157F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f29158G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f29159H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final AtomicInteger f29160I;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private I f29161q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f29162r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Bundle f29163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f29164t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f29165u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f29166v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f29167w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private C2127w f29168x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C2126v f29169y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C2131v f29170z;

    private class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Rect f29171q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f29172r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f29173s = false;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f29174t = 0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f29175u = 0;

        a() {
            C2096e.g(Z.this.getContext().getApplicationContext());
            this.f29171q = new Rect();
            this.f29172r = (int) com.facebook.react.uimanager.J.i(60.0f);
        }

        private void a() {
            g();
        }

        private void b() {
            int rotation = ((WindowManager) Z.this.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            if (this.f29175u == rotation) {
                return;
            }
            this.f29175u = rotation;
            C2096e.f(Z.this.getContext().getApplicationContext());
            f(rotation);
        }

        private void c() {
            boolean zIsVisible;
            Z.this.getRootView().getWindowVisibleDisplayFrame(this.f29171q);
            WindowInsets rootWindowInsets = Z.this.getRootView().getRootWindowInsets();
            if (rootWindowInsets == null || (zIsVisible = rootWindowInsets.isVisible(WindowInsets.Type.ime())) == this.f29173s) {
                return;
            }
            this.f29173s = zIsVisible;
            if (!zIsVisible) {
                Z.this.r("keyboardDidHide", e(com.facebook.react.uimanager.J.g(this.f29171q.height()), 0.0d, com.facebook.react.uimanager.J.g(this.f29171q.width()), 0.0d));
                return;
            }
            int i10 = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom - rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).bottom;
            ViewGroup.LayoutParams layoutParams = Z.this.getRootView().getLayoutParams();
            A5.a.a(layoutParams instanceof WindowManager.LayoutParams);
            Z.this.r("keyboardDidShow", e(com.facebook.react.uimanager.J.g(((WindowManager.LayoutParams) layoutParams).softInputMode == 48 ? this.f29171q.bottom - i10 : this.f29171q.bottom), com.facebook.react.uimanager.J.g(this.f29171q.left), com.facebook.react.uimanager.J.g(this.f29171q.width()), com.facebook.react.uimanager.J.g(i10)));
        }

        private void d() {
            WindowInsets rootWindowInsets;
            DisplayCutout displayCutout;
            Z.this.getRootView().getWindowVisibleDisplayFrame(this.f29171q);
            int safeInsetTop = (Build.VERSION.SDK_INT < 28 || (rootWindowInsets = Z.this.getRootView().getRootWindowInsets()) == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) ? 0 : displayCutout.getSafeInsetTop();
            int i10 = C2096e.e().heightPixels;
            Rect rect = this.f29171q;
            int i11 = rect.bottom;
            int i12 = (i10 - i11) + safeInsetTop;
            int i13 = this.f29174t;
            if (i13 != i12 && i12 > this.f29172r) {
                this.f29174t = i12;
                this.f29173s = true;
                Z.this.r("keyboardDidShow", e(com.facebook.react.uimanager.J.g(i11), com.facebook.react.uimanager.J.g(this.f29171q.left), com.facebook.react.uimanager.J.g(this.f29171q.width()), com.facebook.react.uimanager.J.g(this.f29174t)));
            } else {
                if (i13 == 0 || i12 > this.f29172r) {
                    return;
                }
                this.f29174t = 0;
                this.f29173s = false;
                Z.this.r("keyboardDidHide", e(com.facebook.react.uimanager.J.g(rect.height()), 0.0d, com.facebook.react.uimanager.J.g(this.f29171q.width()), 0.0d));
            }
        }

        private WritableMap e(double d10, double d11, double d12, double d13) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putDouble(Snapshot.HEIGHT, d13);
            writableMapCreateMap2.putDouble("screenX", d11);
            writableMapCreateMap2.putDouble(Snapshot.WIDTH, d12);
            writableMapCreateMap2.putDouble("screenY", d10);
            writableMapCreateMap.putMap("endCoordinates", writableMapCreateMap2);
            writableMapCreateMap.putString("easing", "keyboard");
            writableMapCreateMap.putDouble("duration", 0.0d);
            return writableMapCreateMap;
        }

        private void f(int i10) {
            String str;
            double d10;
            boolean z10 = false;
            if (i10 != 0) {
                if (i10 == 1) {
                    str = "landscape-primary";
                    d10 = -90.0d;
                } else if (i10 == 2) {
                    str = "portrait-secondary";
                    d10 = 180.0d;
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    str = "landscape-secondary";
                    d10 = 90.0d;
                }
                z10 = true;
            } else {
                str = "portrait-primary";
                d10 = 0.0d;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("name", str);
            writableMapCreateMap.putDouble("rotationDegrees", d10);
            writableMapCreateMap.putBoolean("isLandscape", z10);
            Z.this.r("namedOrientationDidChange", writableMapCreateMap);
        }

        private void g() {
            DeviceInfoModule deviceInfoModule;
            ReactContext currentReactContext = Z.this.getCurrentReactContext();
            if (currentReactContext == null || (deviceInfoModule = (DeviceInfoModule) currentReactContext.getNativeModule(DeviceInfoModule.class)) == null) {
                return;
            }
            deviceInfoModule.emitUpdateDimensionsEvent();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Z.this.i() && Z.this.o()) {
                if (Build.VERSION.SDK_INT >= 30) {
                    c();
                } else {
                    d();
                }
                b();
                a();
            }
        }
    }

    public interface b {
    }

    public Z(Context context) {
        super(context);
        this.f29165u = 0;
        this.f29170z = new C2131v(this);
        this.f29152A = false;
        this.f29153B = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f29154C = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f29155D = 0;
        this.f29156E = 0;
        this.f29157F = Integer.MIN_VALUE;
        this.f29158G = Integer.MIN_VALUE;
        this.f29159H = 1;
        this.f29160I = new AtomicInteger(0);
        k();
    }

    private void d() {
        E6.a.c(0L, "attachToReactInstanceManager");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactRootView", new C2125u("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID."));
        }
        try {
            if (!this.f29166v) {
                this.f29166v = true;
                ((I) A5.a.c(this.f29161q)).t(this);
                getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            }
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            E6.a.i(0L);
        }
    }

    private a getCustomGlobalLayoutListener() {
        if (this.f29164t == null) {
            this.f29164t = new a();
        }
        return this.f29164t;
    }

    private void k() {
        setRootViewTag(com.facebook.react.uimanager.W.a());
        setClipChildren(false);
    }

    private boolean l() {
        if (!i() || !o()) {
            p146k4.a.I("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return false;
        }
        if (this.f29168x == null) {
            p146k4.a.I("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return false;
        }
        if (!ReactFeatureFlags.dispatchPointerEvents || this.f29169y != null) {
            return true;
        }
        p146k4.a.I("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
        return false;
    }

    private boolean m() {
        return getUIManagerType() == 2;
    }

    private boolean n() {
        int i10 = this.f29165u;
        return (i10 == 0 || i10 == -1) ? false : true;
    }

    private void q() {
        getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
    }

    private void s() {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f29153B = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
        this.f29154C = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
    }

    private void w(boolean z10, int i10, int i11) {
        UIManager uIManagerG;
        int i12;
        int i13;
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (!j()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            p146k4.a.I("ReactRootView", "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        boolean zM = m();
        if (zM && !n()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            p146k4.a.m("ReactRootView", "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null && (uIManagerG = C2121q0.g(currentReactContext, getUIManagerType())) != null) {
            if (zM) {
                Point pointB = C2105i0.b(this);
                int i14 = pointB.x;
                i13 = pointB.y;
                i12 = i14;
            } else {
                i12 = 0;
                i13 = 0;
            }
            if (z10 || i12 != this.f29157F || i13 != this.f29158G) {
                uIManagerG.updateRootLayoutSpecs(getRootViewTag(), i10, i11, i12, i13);
            }
            this.f29157F = i12;
            this.f29158G = i13;
        }
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    @Override // com.facebook.react.uimanager.V
    public void a(int i10) {
        if (i10 != 101) {
            return;
        }
        p();
    }

    @Override // com.facebook.react.uimanager.InterfaceC2103h0
    public void b(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcherB;
        C2126v c2126v;
        if (l() && (eventDispatcherB = C2121q0.b(getCurrentReactContext(), getUIManagerType())) != null) {
            this.f29168x.f(motionEvent, eventDispatcherB);
            if (view == null || (c2126v = this.f29169y) == null) {
                return;
            }
            c2126v.t(view, motionEvent, eventDispatcherB);
        }
    }

    @Override // com.facebook.react.uimanager.V
    public void c() {
        E6.a.c(0L, "ReactRootView.runApplication");
        try {
            if (j() && o()) {
                ReactContext currentReactContext = getCurrentReactContext();
                if (currentReactContext == null) {
                    return;
                }
                CatalystInstance catalystInstance = currentReactContext.getCatalystInstance();
                String jSModuleName = getJSModuleName();
                if (this.f29152A) {
                    w(true, this.f29153B, this.f29154C);
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("rootTag", getRootViewTag());
                Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    writableNativeMap.putMap("initialProps", Arguments.fromBundle(appProperties));
                }
                this.f29167w = true;
                ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).runApplication(jSModuleName, writableNativeMap);
            }
        } finally {
            E6.a.i(0L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e10) {
            h(e10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (i() && o()) {
            this.f29170z.d(keyEvent);
            return super.dispatchKeyEvent(keyEvent);
        }
        p146k4.a.I("ReactRootView", "Unable to handle key event as the catalyst instance has not been attached");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        Canvas canvas2;
        BlendMode blendModeA;
        if (Build.VERSION.SDK_INT >= 29 && p176m6.a.c(this) == 2 && C2094d.a(this)) {
            blendModeA = W.a(view.getTag(AbstractC2079l.f29609s));
            if (blendModeA != null) {
                Paint paint = new Paint();
                paint.setBlendMode(blendModeA);
                canvas2 = canvas;
                canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            blendModeA = null;
        }
        boolean zDrawChild = super.drawChild(canvas2, view, j10);
        if (blendModeA != null) {
            canvas2.restore();
        }
        return zDrawChild;
    }

    protected void e(MotionEvent motionEvent, boolean z10) {
        if (!i() || !o()) {
            p146k4.a.I("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f29169y == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                p146k4.a.I("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
            }
        } else {
            EventDispatcher eventDispatcherB = C2121q0.b(getCurrentReactContext(), getUIManagerType());
            if (eventDispatcherB != null) {
                this.f29169y.n(motionEvent, eventDispatcherB, z10);
            }
        }
    }

    protected void f(MotionEvent motionEvent) {
        if (!i() || !o()) {
            p146k4.a.I("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f29168x == null) {
            p146k4.a.I("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return;
        }
        EventDispatcher eventDispatcherB = C2121q0.b(getCurrentReactContext(), getUIManagerType());
        if (eventDispatcherB != null) {
            this.f29168x.c(motionEvent, eventDispatcherB, getCurrentReactContext());
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        A5.a.b(!this.f29166v, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    @Override // com.facebook.react.uimanager.InterfaceC2103h0
    public void g(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcherB;
        if (l() && (eventDispatcherB = C2121q0.b(getCurrentReactContext(), getUIManagerType())) != null) {
            this.f29168x.e(motionEvent, eventDispatcherB);
            C2126v c2126v = this.f29169y;
            if (c2126v != null) {
                c2126v.s();
            }
        }
    }

    @Override // com.facebook.react.uimanager.V
    public Bundle getAppProperties() {
        return this.f29163s;
    }

    public ReactContext getCurrentReactContext() {
        I i10 = this.f29161q;
        if (i10 == null) {
            return null;
        }
        return i10.D();
    }

    @Override // com.facebook.react.uimanager.V
    public int getHeightMeasureSpec() {
        return this.f29154C;
    }

    @Override // com.facebook.react.uimanager.V
    public String getJSModuleName() {
        return (String) A5.a.c(this.f29162r);
    }

    public I getReactInstanceManager() {
        return this.f29161q;
    }

    @Override // com.facebook.react.uimanager.V
    public ViewGroup getRootViewGroup() {
        return this;
    }

    @Override // com.facebook.react.uimanager.V
    public int getRootViewTag() {
        return this.f29165u;
    }

    @Override // com.facebook.react.uimanager.V
    public AtomicInteger getState() {
        return this.f29160I;
    }

    @Override // com.facebook.react.uimanager.V
    public String getSurfaceID() {
        Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.V
    public int getUIManagerType() {
        return this.f29159H;
    }

    @Override // com.facebook.react.uimanager.V
    public int getWidthMeasureSpec() {
        return this.f29153B;
    }

    public void h(Throwable th) {
        if (!i()) {
            throw new RuntimeException(th);
        }
        getCurrentReactContext().handleException(new C2125u(th.getMessage(), this, th));
    }

    public boolean i() {
        I i10 = this.f29161q;
        return (i10 == null || i10.D() == null) ? false : true;
    }

    public boolean j() {
        return this.f29161q != null;
    }

    public boolean o() {
        return this.f29166v;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (o()) {
            q();
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (o()) {
            q();
        }
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (i() && o()) {
            this.f29170z.a();
            super.onFocusChanged(z10, i10, rect);
        } else {
            p146k4.a.I("ReactRootView", "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        e(motionEvent, false);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        e(motionEvent, true);
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (t(motionEvent)) {
            f(motionEvent);
        }
        e(motionEvent, true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f29152A && m()) {
            w(false, this.f29153B, this.f29154C);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iMax;
        int iMax2;
        E6.a.c(0L, "ReactRootView.onMeasure");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START);
        try {
            boolean z10 = (i10 == this.f29153B && i11 == this.f29154C) ? false : true;
            this.f29153B = i10;
            this.f29154C = i11;
            int mode = View.MeasureSpec.getMode(i10);
            if (mode == Integer.MIN_VALUE || mode == 0) {
                iMax = 0;
                for (int i12 = 0; i12 < getChildCount(); i12++) {
                    View childAt = getChildAt(i12);
                    iMax = Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
                }
            } else {
                iMax = View.MeasureSpec.getSize(i10);
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
                iMax2 = 0;
                for (int i13 = 0; i13 < getChildCount(); i13++) {
                    View childAt2 = getChildAt(i13);
                    iMax2 = Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
                }
            } else {
                iMax2 = View.MeasureSpec.getSize(i11);
            }
            setMeasuredDimension(iMax, iMax2);
            this.f29152A = true;
            if (j() && !o()) {
                d();
            } else if (z10 || this.f29155D != iMax || this.f29156E != iMax2) {
                w(true, this.f29153B, this.f29154C);
            }
            this.f29155D = iMax;
            this.f29156E = iMax2;
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END);
            E6.a.i(0L);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (t(motionEvent)) {
            f(motionEvent);
        }
        e(motionEvent, false);
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.f29167w) {
            this.f29167w = false;
            ReactMarker.logMarker(ReactMarkerConstants.CONTENT_APPEARED, getJSModuleName(), this.f29165u);
        }
    }

    public void p() {
        this.f29168x = new C2127w(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.f29169y = new C2126v(this);
        }
    }

    void r(String str, WritableMap writableMap) {
        if (j()) {
            getCurrentReactContext().emitDeviceEvent(str, writableMap);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (i() && o()) {
            this.f29170z.e(view2);
            super.requestChildFocus(view, view2);
        } else {
            p146k4.a.I("ReactRootView", "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(view, view2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z10);
        }
    }

    public void setAppProperties(Bundle bundle) {
        UiThreadUtil.assertOnUiThread();
        this.f29163s = bundle;
        if (n()) {
            c();
        }
    }

    public void setEventListener(b bVar) {
    }

    public void setIsFabric(boolean z10) {
        this.f29159H = z10 ? 2 : 1;
    }

    @Override // com.facebook.react.uimanager.V
    public void setRootViewTag(int i10) {
        this.f29165u = i10;
    }

    @Override // com.facebook.react.uimanager.V
    public void setShouldLogContentAppeared(boolean z10) {
        this.f29167w = z10;
    }

    public boolean t(MotionEvent motionEvent) {
        return true;
    }

    public void u(I i10, String str, Bundle bundle) {
        E6.a.c(0L, "startReactApplication");
        try {
            UiThreadUtil.assertOnUiThread();
            A5.a.b(this.f29161q == null, "This root view has already been attached to a catalyst instance manager");
            this.f29161q = i10;
            this.f29162r = str;
            this.f29163s = bundle;
            i10.z();
            if (Q5.b.h()) {
                if (!this.f29152A) {
                    s();
                }
                d();
            }
        } finally {
            E6.a.i(0L);
        }
    }

    public void v() {
        UiThreadUtil.assertOnUiThread();
        I i10 = this.f29161q;
        if (i10 != null && this.f29166v) {
            i10.B(this);
            this.f29166v = false;
        }
        this.f29161q = null;
        this.f29167w = false;
    }
}
