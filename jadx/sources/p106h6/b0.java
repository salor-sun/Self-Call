package p106h6;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.Z;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.uimanager.C2125u;
import com.facebook.react.uimanager.C2126v;
import com.facebook.react.uimanager.C2127w;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends Z {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final a f37241P = new a(null);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final a0 f37242J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final C2127w f37243K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private C2126v f37244L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f37245M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f37246N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f37247O;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, a0 a0Var) {
        super(context);
        n.g(a0Var, "surface");
        this.f37242J = a0Var;
        this.f37243K = new C2127w(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.f37244L = new C2126v(this);
        }
    }

    private final Point getViewportOffset() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        return new Point(iArr[0], iArr[1]);
    }

    @Override // com.facebook.react.Z, com.facebook.react.uimanager.InterfaceC2103h0
    public void b(View view, MotionEvent motionEvent) {
        C2126v c2126v;
        n.g(motionEvent, "ev");
        EventDispatcher eventDispatcherH = this.f37242J.h();
        if (eventDispatcherH == null) {
            return;
        }
        this.f37243K.f(motionEvent, eventDispatcherH);
        if (view == null || (c2126v = this.f37244L) == null) {
            return;
        }
        c2126v.t(view, motionEvent, eventDispatcherH);
    }

    @Override // com.facebook.react.Z
    protected void e(MotionEvent motionEvent, boolean z10) {
        n.g(motionEvent, "event");
        if (this.f37244L == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                p146k4.a.I("ReactSurfaceView", "Unable to dispatch pointer events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        EventDispatcher eventDispatcherH = this.f37242J.h();
        if (eventDispatcherH == null) {
            p146k4.a.I("ReactSurfaceView", "Unable to dispatch pointer events to JS as the React instance has not been attached");
            return;
        }
        C2126v c2126v = this.f37244L;
        if (c2126v != null) {
            c2126v.n(motionEvent, eventDispatcherH, z10);
        }
    }

    @Override // com.facebook.react.Z
    protected void f(MotionEvent motionEvent) {
        n.g(motionEvent, "event");
        EventDispatcher eventDispatcherH = this.f37242J.h();
        if (eventDispatcherH == null) {
            p146k4.a.I("ReactSurfaceView", "Unable to dispatch touch events to JS as the React instance has not been attached");
            return;
        }
        C2127w c2127w = this.f37243K;
        ReactHostImpl reactHostImplJ = this.f37242J.j();
        c2127w.c(motionEvent, eventDispatcherH, reactHostImplJ != null ? reactHostImplJ.i() : null);
    }

    @Override // com.facebook.react.Z, com.facebook.react.uimanager.InterfaceC2103h0
    public void g(View view, MotionEvent motionEvent) {
        n.g(view, "childView");
        n.g(motionEvent, "ev");
        EventDispatcher eventDispatcherH = this.f37242J.h();
        if (eventDispatcherH == null) {
            return;
        }
        this.f37243K.e(motionEvent, eventDispatcherH);
        C2126v c2126v = this.f37244L;
        if (c2126v != null) {
            c2126v.s();
        }
    }

    @Override // com.facebook.react.Z
    public ReactContext getCurrentReactContext() {
        ReactHostImpl reactHostImplJ;
        if (!this.f37242J.m() || (reactHostImplJ = this.f37242J.j()) == null) {
            return null;
        }
        return reactHostImplJ.i();
    }

    @Override // com.facebook.react.Z, com.facebook.react.uimanager.V
    public String getJSModuleName() {
        return this.f37242J.i();
    }

    @Override // com.facebook.react.Z, com.facebook.react.uimanager.V
    public int getUIManagerType() {
        return 2;
    }

    @Override // com.facebook.react.Z
    public void h(Throwable th) {
        n.g(th, "t");
        String string = Objects.toString(th.getMessage(), "");
        n.f(string, "toString(...)");
        C2125u c2125u = new C2125u(string, this, th);
        ReactHostImpl reactHostImplJ = this.f37242J.j();
        if (reactHostImplJ == null) {
            throw c2125u;
        }
        reactHostImplJ.i1(c2125u);
    }

    @Override // com.facebook.react.Z
    public boolean i() {
        if (!this.f37242J.m()) {
            return false;
        }
        ReactHostImpl reactHostImplJ = this.f37242J.j();
        return (reactHostImplJ != null ? reactHostImplJ.i() : null) != null;
    }

    @Override // com.facebook.react.Z
    public boolean j() {
        ReactHostImpl reactHostImplJ;
        return this.f37242J.m() && (reactHostImplJ = this.f37242J.j()) != null && reactHostImplJ.k1();
    }

    @Override // com.facebook.react.Z
    public boolean o() {
        return this.f37242J.m();
    }

    @Override // com.facebook.react.Z, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f37245M && z10) {
            Point viewportOffset = getViewportOffset();
            this.f37242J.o(this.f37246N, this.f37247O, viewportOffset.x, viewportOffset.y);
        }
    }

    @Override // com.facebook.react.Z, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int size;
        int size2;
        E6.a.c(0L, "ReactSurfaceView.onMeasure");
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                iMax = Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
            }
            size = iMax;
        } else {
            size = View.MeasureSpec.getSize(i10);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int childCount2 = getChildCount();
            int iMax2 = 0;
            for (int i13 = 0; i13 < childCount2; i13++) {
                View childAt2 = getChildAt(i13);
                iMax2 = Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
            }
            size2 = iMax2;
        } else {
            size2 = View.MeasureSpec.getSize(i11);
        }
        setMeasuredDimension(size, size2);
        this.f37245M = true;
        this.f37246N = i10;
        this.f37247O = i11;
        Point viewportOffset = getViewportOffset();
        this.f37242J.o(i10, i11, viewportOffset.x, viewportOffset.y);
        E6.a.i(0L);
    }

    @Override // com.facebook.react.Z, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    @Override // com.facebook.react.Z
    public void setIsFabric(boolean z10) {
        super.setIsFabric(true);
    }
}
