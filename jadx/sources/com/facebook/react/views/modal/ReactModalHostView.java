package com.facebook.react.views.modal;

import Ma.D;
import Na.AbstractC1199u;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.core.view.D0;
import androidx.core.view.d1;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.AbstractC2083p;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.C2096e;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.C2126v;
import com.facebook.react.uimanager.C2127w;
import com.facebook.react.uimanager.InterfaceC2103h0;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.WindowUtilKt;
import com.facebook.react.views.view.g;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p028c.r;
import p028c.v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u008c\u00012\u00020\u00012\u00020\u0002:\u0005\u008d\u0001\u008e\u0001#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\tJ1\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010$\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0018H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0018H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0014¢\u0006\u0004\b)\u0010\tJ\u000f\u0010*\u001a\u00020\u0007H\u0014¢\u0006\u0004\b*\u0010\tJ!\u0010.\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0018H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b6\u0010(J'\u0010:\u001a\u00020\u00072\u0016\u00109\u001a\u0012\u0012\u0004\u0012\u00020+07j\b\u0012\u0004\u0012\u00020+`8H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0007¢\u0006\u0004\b@\u0010\tJ\u000f\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bA\u0010\tJ\u000f\u0010B\u001a\u00020\u0007H\u0016¢\u0006\u0004\bB\u0010\tJ\u000f\u0010C\u001a\u00020\u0007H\u0016¢\u0006\u0004\bC\u0010\tJ\r\u0010D\u001a\u00020\u0007¢\u0006\u0004\bD\u0010\tJ\u0017\u0010G\u001a\u00020\u00072\b\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bG\u0010HR(\u0010O\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010I8G@BX\u0086\u000e¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\"\u0010U\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010]\u001a\u0004\u0018\u00010V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010d\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR*\u0010h\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010P\u001a\u0004\bf\u0010R\"\u0004\bg\u0010TR*\u0010l\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010P\u001a\u0004\bj\u0010R\"\u0004\bk\u0010TR.\u0010r\u001a\u0004\u0018\u00010E2\b\u0010J\u001a\u0004\u0018\u00010E8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010HR*\u0010v\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010P\u001a\u0004\bt\u0010R\"\u0004\bu\u0010TR\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010|\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010PR\u0014\u0010\u007f\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R0\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00012\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R0\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/facebook/react/views/modal/ReactModalHostView;", "Landroid/view/ViewGroup;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/uimanager/m0;", "context", "<init>", "(Lcom/facebook/react/uimanager/m0;)V", "LMa/D;", "d", "()V", "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "activity", "", "e", "(Landroid/app/Activity;)Z", "k", "l", "Landroidx/core/view/D0;", "activityRootWindowInsets", "Landroidx/core/view/d1;", "dialogWindowInsetsController", "", "", "types", "i", "(Landroidx/core/view/D0;Landroidx/core/view/d1;Ljava/util/List;)V", "Landroid/view/ViewStructure;", "structure", "dispatchProvideStructure", "(Landroid/view/ViewStructure;)V", "changed", "t", "r", "b", "onLayout", "(ZIIII)V", "id", "setId", "(I)V", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/view/View;", "child", "index", "addView", "(Landroid/view/View;I)V", "getChildCount", "()I", "getChildAt", "(I)Landroid/view/View;", "removeView", "(Landroid/view/View;)V", "removeViewAt", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "outChildren", "addChildrenForAccessibility", "(Ljava/util/ArrayList;)V", "Landroid/view/accessibility/AccessibilityEvent;", "event", "dispatchPopulateAccessibilityEvent", "(Landroid/view/accessibility/AccessibilityEvent;)Z", "f", "onHostResume", "onHostPause", "onHostDestroy", "g", "", "testId", "setDialogRootViewGroupTestId", "(Ljava/lang/String;)V", "Lc/r;", "value", "q", "Lc/r;", "getDialog", "()Lc/r;", "dialog", "Z", "getTransparent", "()Z", "setTransparent", "(Z)V", "transparent", "Landroid/content/DialogInterface$OnShowListener;", "s", "Landroid/content/DialogInterface$OnShowListener;", "getOnShowListener", "()Landroid/content/DialogInterface$OnShowListener;", "setOnShowListener", "(Landroid/content/DialogInterface$OnShowListener;)V", "onShowListener", "Lcom/facebook/react/views/modal/ReactModalHostView$c;", "Lcom/facebook/react/views/modal/ReactModalHostView$c;", "getOnRequestCloseListener", "()Lcom/facebook/react/views/modal/ReactModalHostView$c;", "setOnRequestCloseListener", "(Lcom/facebook/react/views/modal/ReactModalHostView$c;)V", "onRequestCloseListener", "u", "getStatusBarTranslucent", "setStatusBarTranslucent", "statusBarTranslucent", "v", "getNavigationBarTranslucent", "setNavigationBarTranslucent", "navigationBarTranslucent", "w", "Ljava/lang/String;", "getAnimationType", "()Ljava/lang/String;", "setAnimationType", "animationType", "x", "getHardwareAccelerated", "setHardwareAccelerated", "hardwareAccelerated", "Lcom/facebook/react/views/modal/ReactModalHostView$b;", "y", "Lcom/facebook/react/views/modal/ReactModalHostView$b;", "dialogRootViewGroup", "z", "createNewDialog", "getContentView", "()Landroid/view/View;", "contentView", "Lcom/facebook/react/uimanager/l0;", "stateWrapper", "getStateWrapper", "()Lcom/facebook/react/uimanager/l0;", "setStateWrapper", "(Lcom/facebook/react/uimanager/l0;)V", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "getEventDispatcher", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "setEventDispatcher", "(Lcom/facebook/react/uimanager/events/EventDispatcher;)V", "A", "c", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class ReactModalHostView extends ViewGroup implements LifecycleEventListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final a f30419A = new a(null);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static int f30420B;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private r dialog;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean transparent;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private DialogInterface.OnShowListener onShowListener;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private c onRequestCloseListener;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean statusBarTranslucent;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean navigationBarTranslucent;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String animationType;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean hardwareAccelerated;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final b dialogRootViewGroup;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean createNewDialog;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final long c(float f10, float f11) {
            return ((long) Float.floatToRawIntBits(f11)) | (((long) Float.floatToRawIntBits(f10)) << 32);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(ReactContext reactContext) {
            ReactModalHostView.f30420B = C2096e.f30174a.d(reactContext.getCurrentActivity());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long getScreenDisplayMetricsWithoutInsets() {
            DisplayMetrics displayMetricsC = C2096e.c();
            J j10 = J.f29976a;
            return c(j10.e(displayMetricsC.widthPixels), j10.e(displayMetricsC.heightPixels - ReactModalHostView.f30420B));
        }

        private a() {
        }
    }

    public static final class b extends g implements InterfaceC2103h0 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private InterfaceC2111l0 f30431L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        private EventDispatcher f30432M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private int f30433N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        private int f30434O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        private final C2127w f30435P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        private C2126v f30436Q;

        public static final class a extends GuardedRunnable {
            a(C2113m0 c2113m0) {
                super(c2113m0);
            }

            @Override // com.facebook.react.bridge.GuardedRunnable
            public void runGuarded() {
                UIManagerModule uIManagerModule = (UIManagerModule) b.this.getReactContext().b().getNativeModule(UIManagerModule.class);
                if (uIManagerModule != null) {
                    uIManagerModule.updateNodeSize(b.this.getId(), b.this.f30433N, b.this.f30434O);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(context);
            n.g(context, "context");
            this.f30435P = new C2127w(this);
            if (ReactFeatureFlags.dispatchPointerEvents) {
                this.f30436Q = new C2126v(this);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C2113m0 getReactContext() {
            Context context = getContext();
            n.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
            return (C2113m0) context;
        }

        public final void O(int i10, int i11) {
            J j10 = J.f29976a;
            float fE = j10.e(i10);
            float fE2 = j10.e(i11);
            InterfaceC2111l0 interfaceC2111l0 = this.f30431L;
            if (interfaceC2111l0 == null) {
                if (I5.a.f7557f) {
                    return;
                }
                getReactContext().runOnNativeModulesQueueThread(new a(getReactContext()));
            } else {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("screenWidth", fE);
                writableNativeMap.putDouble("screenHeight", fE2);
                interfaceC2111l0.updateState(writableNativeMap);
            }
        }

        @Override // com.facebook.react.uimanager.InterfaceC2103h0
        public void b(View view, MotionEvent motionEvent) {
            n.g(motionEvent, "ev");
            EventDispatcher eventDispatcher = this.f30432M;
            if (eventDispatcher != null) {
                this.f30435P.f(motionEvent, eventDispatcher);
                C2126v c2126v = this.f30436Q;
                if (c2126v != null) {
                    c2126v.t(view, motionEvent, eventDispatcher);
                }
            }
        }

        @Override // com.facebook.react.uimanager.InterfaceC2103h0
        public void g(View view, MotionEvent motionEvent) {
            n.g(view, "childView");
            n.g(motionEvent, "ev");
            EventDispatcher eventDispatcher = this.f30432M;
            if (eventDispatcher != null) {
                this.f30435P.e(motionEvent, eventDispatcher);
            }
            C2126v c2126v = this.f30436Q;
            if (c2126v != null) {
                c2126v.s();
            }
        }

        public final EventDispatcher getEventDispatcher$ReactAndroid_release() {
            return this.f30432M;
        }

        public final InterfaceC2111l0 getStateWrapper$ReactAndroid_release() {
            return this.f30431L;
        }

        @Override // com.facebook.react.views.view.g, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C2126v c2126v;
            n.g(motionEvent, "event");
            EventDispatcher eventDispatcher = this.f30432M;
            if (eventDispatcher != null && (c2126v = this.f30436Q) != null) {
                c2126v.n(motionEvent, eventDispatcher, false);
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            n.g(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            String str = (String) getTag(AbstractC2079l.f29612v);
            if (str != null) {
                accessibilityNodeInfo.setViewIdResourceName(str);
            }
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
            C2126v c2126v;
            n.g(motionEvent, "event");
            EventDispatcher eventDispatcher = this.f30432M;
            if (eventDispatcher != null && (c2126v = this.f30436Q) != null) {
                c2126v.n(motionEvent, eventDispatcher, true);
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // com.facebook.react.views.view.g, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            n.g(motionEvent, "event");
            EventDispatcher eventDispatcher = this.f30432M;
            if (eventDispatcher != null) {
                this.f30435P.c(motionEvent, eventDispatcher, getReactContext());
                C2126v c2126v = this.f30436Q;
                if (c2126v != null) {
                    c2126v.n(motionEvent, eventDispatcher, true);
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // com.facebook.react.views.view.g, android.view.View
        protected void onSizeChanged(int i10, int i11, int i12, int i13) {
            super.onSizeChanged(i10, i11, i12, i13);
            this.f30433N = i10;
            this.f30434O = i11;
            O(i10, i11);
        }

        @Override // com.facebook.react.views.view.g, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            n.g(motionEvent, "event");
            EventDispatcher eventDispatcher = this.f30432M;
            if (eventDispatcher != null) {
                this.f30435P.c(motionEvent, eventDispatcher, getReactContext());
                C2126v c2126v = this.f30436Q;
                if (c2126v != null) {
                    c2126v.n(motionEvent, eventDispatcher, false);
                }
            }
            super.onTouchEvent(motionEvent);
            return true;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public void requestDisallowInterceptTouchEvent(boolean z10) {
        }

        public final void setEventDispatcher$ReactAndroid_release(EventDispatcher eventDispatcher) {
            this.f30432M = eventDispatcher;
        }

        public final void setStateWrapper$ReactAndroid_release(InterfaceC2111l0 interfaceC2111l0) {
            this.f30431L = interfaceC2111l0;
        }
    }

    public interface c {
        void a(DialogInterface dialogInterface);
    }

    public static final class d implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p012ab.a f30438q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ ReactModalHostView f30439r;

        d(p012ab.a aVar, ReactModalHostView reactModalHostView) {
            this.f30438q = aVar;
            this.f30439r = reactModalHostView;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            n.g(dialogInterface, "dialog");
            n.g(keyEvent, "event");
            if (keyEvent.getAction() != 1) {
                return false;
            }
            if (i10 == 4 || i10 == 111) {
                this.f30438q.invoke();
                return true;
            }
            Context context = this.f30439r.getContext();
            n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            Activity currentActivity = ((ReactContext) context).getCurrentActivity();
            if (currentActivity != null) {
                return currentActivity.onKeyUp(i10, keyEvent);
            }
            return false;
        }
    }

    public static final class e extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p012ab.a f30440d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(p012ab.a aVar) {
            super(true);
            this.f30440d = aVar;
        }

        @Override // p028c.v
        public void d() {
            this.f30440d.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactModalHostView(C2113m0 c2113m0) {
        super(c2113m0);
        n.g(c2113m0, "context");
        f30419A.d(c2113m0);
        this.dialogRootViewGroup = new b(c2113m0);
    }

    private final void d() {
        Activity activity;
        UiThreadUtil.assertOnUiThread();
        r rVar = this.dialog;
        if (rVar != null) {
            if (rVar.isShowing() && ((activity = (Activity) p316w6.a.a(rVar.getContext(), Activity.class)) == null || !activity.isFinishing())) {
                rVar.dismiss();
            }
            this.dialog = null;
            this.createNewDialog = true;
            ViewParent parent = this.dialogRootViewGroup.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeViewAt(0);
            }
        }
    }

    private final boolean e(Activity activity) {
        return (activity == null || (activity.getWindow().getAttributes().flags & 8192) == 0) ? false : true;
    }

    private final View getContentView() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(this.dialogRootViewGroup);
        if (!getStatusBarTranslucent()) {
            frameLayout.setFitsSystemWindows(true);
        }
        return frameLayout;
    }

    private final Activity getCurrentActivity() {
        Context context = getContext();
        n.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        return ((C2113m0) context).getCurrentActivity();
    }

    private static final long getScreenDisplayMetricsWithoutInsets() {
        return f30419A.getScreenDisplayMetricsWithoutInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D h(ReactModalHostView reactModalHostView, r rVar) {
        c cVar = reactModalHostView.onRequestCloseListener;
        if (cVar == null) {
            throw new IllegalStateException("onRequestClose callback must be set if back key is expected to close the modal");
        }
        cVar.a(rVar);
        return D.f10906a;
    }

    private final void i(D0 activityRootWindowInsets, d1 dialogWindowInsetsController, List types) {
        Iterator it = types.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (activityRootWindowInsets.q(iIntValue)) {
                if (dialogWindowInsetsController != null) {
                    dialogWindowInsetsController.f(iIntValue);
                }
            } else if (dialogWindowInsetsController != null) {
                dialogWindowInsetsController.a(iIntValue);
            }
        }
    }

    static /* synthetic */ void j(ReactModalHostView reactModalHostView, D0 d10, d1 d1Var, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = AbstractC1199u.o(Integer.valueOf(D0.n.g()), Integer.valueOf(D0.n.f()));
        }
        reactModalHostView.i(d10, d1Var, list);
    }

    private final void k() {
        r rVar = this.dialog;
        if (rVar == null) {
            throw new IllegalStateException("dialog must exist when we call updateProperties");
        }
        Window window = rVar.getWindow();
        if (window == null) {
            throw new IllegalStateException("dialog must have window when we call updateProperties");
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return;
        }
        try {
            Window window2 = currentActivity.getWindow();
            if (window2 != null) {
                if ((window2.getAttributes().flags & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0) {
                    window.addFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
                } else {
                    window.clearFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
                }
            }
            if (getNavigationBarTranslucent()) {
                WindowUtilKt.enableEdgeToEdge(window);
            } else {
                WindowUtilKt.disableEdgeToEdge(window);
                WindowUtilKt.setStatusBarTranslucency(window, getStatusBarTranslucent());
            }
            if (this.transparent) {
                window.clearFlags(2);
            } else {
                window.setDimAmount(0.5f);
                window.setFlags(2, 2);
            }
        } catch (IllegalArgumentException e10) {
            p146k4.a.o("ReactModalHost", "ReactModalHostView: error while setting window flags: ", e10.getMessage());
        }
    }

    private final void l() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        r rVar = this.dialog;
        if (rVar == null) {
            throw new IllegalStateException("dialog must exist when we call updateProperties");
        }
        Window window = rVar.getWindow();
        if (window == null) {
            throw new IllegalStateException("dialog must have window when we call updateProperties");
        }
        Window window2 = currentActivity.getWindow();
        if (Build.VERSION.SDK_INT <= 30) {
            window.getDecorView().setSystemUiVisibility(window2.getDecorView().getSystemUiVisibility());
            return;
        }
        d1 d1Var = new d1(window2, window2.getDecorView());
        d1 d1Var2 = new d1(window, window.getDecorView());
        if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
            d1Var.e(2);
            d1Var2.e(2);
        }
        d1Var2.d(d1Var.b());
        WindowInsets rootWindowInsets = window2.getDecorView().getRootWindowInsets();
        if (rootWindowInsets != null) {
            D0 d0Y = D0.y(rootWindowInsets);
            n.f(d0Y, "toWindowInsetsCompat(...)");
            j(this, d0Y, d1Var2, null, 4, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList outChildren) {
        n.g(outChildren, "outChildren");
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        UiThreadUtil.assertOnUiThread();
        this.dialogRootViewGroup.addView(child, index);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent event) {
        n.g(event, "event");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure structure) {
        n.g(structure, "structure");
        this.dialogRootViewGroup.dispatchProvideStructure(structure);
    }

    public final void f() {
        Context context = getContext();
        n.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((C2113m0) context).removeLifecycleEventListener(this);
        d();
    }

    public final void g() {
        int i10;
        UiThreadUtil.assertOnUiThread();
        if (!this.createNewDialog) {
            k();
            return;
        }
        d();
        this.createNewDialog = false;
        String str = this.animationType;
        if (n.c(str, "fade")) {
            i10 = AbstractC2083p.f29832e;
        } else {
            i10 = n.c(str, "slide") ? AbstractC2083p.f29833f : AbstractC2083p.f29831d;
        }
        Activity currentActivity = getCurrentActivity();
        Context context = currentActivity != null ? currentActivity : getContext();
        n.d(context);
        final r rVar = new r(context, i10);
        this.dialog = rVar;
        Window window = rVar.getWindow();
        if (window == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        window.setFlags(8, 8);
        rVar.setContentView(getContentView());
        k();
        rVar.setOnShowListener(this.onShowListener);
        p012ab.a aVar = new p012ab.a() { // from class: com.facebook.react.views.modal.c
            @Override // p012ab.a
            public final Object invoke() {
                return ReactModalHostView.h(this.f30447q, rVar);
            }
        };
        rVar.n().h(rVar, new e(aVar));
        rVar.setOnKeyListener(new d(aVar, this));
        window.setSoftInputMode(16);
        if (this.hardwareAccelerated) {
            window.addFlags(16777216);
        }
        if (e(currentActivity)) {
            window.setFlags(8192, 8192);
        }
        if (currentActivity == null || currentActivity.isFinishing()) {
            return;
        }
        rVar.show();
        l();
        window.clearFlags(8);
    }

    public final String getAnimationType() {
        return this.animationType;
    }

    @Override // android.view.ViewGroup
    public View getChildAt(int index) {
        return this.dialogRootViewGroup.getChildAt(index);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return this.dialogRootViewGroup.getChildCount();
    }

    public final r getDialog() {
        return this.dialog;
    }

    public final EventDispatcher getEventDispatcher() {
        return this.dialogRootViewGroup.getEventDispatcher$ReactAndroid_release();
    }

    public final boolean getHardwareAccelerated() {
        return this.hardwareAccelerated;
    }

    public final boolean getNavigationBarTranslucent() {
        return this.navigationBarTranslucent || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final c getOnRequestCloseListener() {
        return this.onRequestCloseListener;
    }

    public final DialogInterface.OnShowListener getOnShowListener() {
        return this.onShowListener;
    }

    public final InterfaceC2111l0 getStateWrapper() {
        return this.dialogRootViewGroup.getStateWrapper$ReactAndroid_release();
    }

    public final boolean getStatusBarTranslucent() {
        return this.statusBarTranslucent || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final boolean getTransparent() {
        return this.transparent;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        n.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((C2113m0) context).addLifecycleEventListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        f();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View child) {
        UiThreadUtil.assertOnUiThread();
        if (child != null) {
            this.dialogRootViewGroup.removeView(child);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
        UiThreadUtil.assertOnUiThread();
        this.dialogRootViewGroup.removeView(getChildAt(index));
    }

    public final void setAnimationType(String str) {
        this.animationType = str;
        this.createNewDialog = true;
    }

    public final void setDialogRootViewGroupTestId(String testId) {
        this.dialogRootViewGroup.setTag(AbstractC2079l.f29612v, testId);
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.dialogRootViewGroup.setEventDispatcher$ReactAndroid_release(eventDispatcher);
    }

    public final void setHardwareAccelerated(boolean z10) {
        this.hardwareAccelerated = z10;
        this.createNewDialog = true;
    }

    @Override // android.view.View
    public void setId(int id) {
        super.setId(id);
        this.dialogRootViewGroup.setId(id);
    }

    public final void setNavigationBarTranslucent(boolean z10) {
        this.navigationBarTranslucent = z10;
        this.createNewDialog = this.createNewDialog || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setOnRequestCloseListener(c cVar) {
        this.onRequestCloseListener = cVar;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.onShowListener = onShowListener;
    }

    public final void setStateWrapper(InterfaceC2111l0 interfaceC2111l0) {
        this.dialogRootViewGroup.setStateWrapper$ReactAndroid_release(interfaceC2111l0);
    }

    public final void setStatusBarTranslucent(boolean z10) {
        this.statusBarTranslucent = z10;
        this.createNewDialog = this.createNewDialog || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setTransparent(boolean z10) {
        this.transparent = z10;
    }
}
