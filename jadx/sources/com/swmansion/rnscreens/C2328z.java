package com.swmansion.rnscreens;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.swmansion.rnscreens.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\b\u0016\b\u0016\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0003\u0018U\u0015B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0004J-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b&\u0010\"J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0004J\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0014H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\b2\u0006\u0010\r\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\b2\u0006\u0010\r\u001a\u00020-H\u0016¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u0010\u0004J\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\u0004J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0014H\u0002¢\u0006\u0004\b:\u0010;R(\u0010B\u001a\u00020\u00058\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0004\b<\u0010=\u0012\u0004\bA\u0010\u0004\u001a\u0004\b>\u0010?\"\u0004\b@\u0010\u0007R \u0010H\u001a\b\u0012\u0004\u0012\u00020-0C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010JR\u0016\u0010R\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010JR\u0016\u0010T\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010JR\u0014\u0010W\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lcom/swmansion/rnscreens/z;", "Landroidx/fragment/app/i;", "Lcom/swmansion/rnscreens/A;", "<init>", "()V", "Lcom/swmansion/rnscreens/s;", "screenView", "(Lcom/swmansion/rnscreens/s;)V", "LMa/D;", "Z0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "I0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "l", "", "a", "()Z", "Landroid/app/Activity;", "b", "()Landroid/app/Activity;", "Lcom/facebook/react/bridge/ReactContext;", "q", "()Lcom/facebook/react/bridge/ReactContext;", "Lcom/swmansion/rnscreens/z$b;", "event", "X1", "(Lcom/swmansion/rnscreens/z$b;)Z", "o", "(Lcom/swmansion/rnscreens/z$b;)V", "fragmentWrapper", "Z1", "(Lcom/swmansion/rnscreens/z$b;Lcom/swmansion/rnscreens/A;)V", "h", "Y1", "", "alpha", "closing", "e2", "(FZ)V", "Lcom/swmansion/rnscreens/u;", "k", "(Lcom/swmansion/rnscreens/u;)V", "m", "i2", "h2", "J0", "k2", "c2", "a2", "d2", "b2", "animationEnd", "f2", "(Z)V", "t0", "Lcom/swmansion/rnscreens/s;", "f", "()Lcom/swmansion/rnscreens/s;", "j2", "getScreen$annotations", "screen", "", "u0", "Ljava/util/List;", "i", "()Ljava/util/List;", "childScreenContainers", "v0", "Z", "shouldUpdateOnResume", "w0", "F", "transitionProgress", "x0", "canDispatchWillAppear", "y0", "canDispatchAppear", "z0", "isTransitioning", "c", "()Landroidx/fragment/app/i;", "fragment", "A0", "react-native-screens_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public class C2328z extends androidx.fragment.app.i implements A {

    /* JADX INFO: renamed from: A0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t0, reason: collision with root package name and from kotlin metadata */
    public C2321s screen;

    /* JADX INFO: renamed from: u0, reason: collision with root package name and from kotlin metadata */
    private final List childScreenContainers;

    /* JADX INFO: renamed from: v0, reason: collision with root package name and from kotlin metadata */
    private boolean shouldUpdateOnResume;

    /* JADX INFO: renamed from: w0, reason: collision with root package name and from kotlin metadata */
    private float transitionProgress;

    /* JADX INFO: renamed from: x0, reason: collision with root package name and from kotlin metadata */
    private boolean canDispatchWillAppear;

    /* JADX INFO: renamed from: y0, reason: collision with root package name and from kotlin metadata */
    private boolean canDispatchAppear;

    /* JADX INFO: renamed from: z0, reason: collision with root package name and from kotlin metadata */
    private boolean isTransitioning;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.z$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final short a(float f10) {
            int i10;
            if (f10 == 0.0f) {
                i10 = 1;
            } else {
                i10 = f10 == 1.0f ? 2 : 3;
            }
            return (short) i10;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.z$b */
    public enum b {
        DID_APPEAR,
        WILL_APPEAR,
        DID_DISAPPEAR,
        WILL_DISAPPEAR;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33842v = Ta.a.a(a());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.z$c */
    private static final class c extends FrameLayout {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(context);
            p026bb.n.g(context, "context");
        }

        @Override // android.view.ViewGroup, android.view.View
        public void clearFocus() {
            if (getVisibility() != 4) {
                super.clearFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.z$d */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33843a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.WILL_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.DID_APPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.WILL_DISAPPEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.DID_DISAPPEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f33843a = iArr;
        }
    }

    public C2328z() {
        this.childScreenContainers = new ArrayList();
        this.transitionProgress = -1.0f;
        this.canDispatchWillAppear = true;
        this.canDispatchAppear = true;
        throw new IllegalStateException("Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    private final void a2() {
        Z1(b.DID_APPEAR, this);
        e2(1.0f, false);
    }

    private final void b2() {
        Z1(b.DID_DISAPPEAR, this);
        e2(1.0f, true);
    }

    private final void c2() {
        Z1(b.WILL_APPEAR, this);
        e2(0.0f, false);
    }

    private final void d2() {
        Z1(b.WILL_DISAPPEAR, this);
        e2(0.0f, true);
    }

    private final void f2(final boolean animationEnd) {
        this.isTransitioning = !animationEnd;
        androidx.fragment.app.i iVarU = U();
        if (iVarU == null || ((iVarU instanceof C2328z) && !((C2328z) iVarU).isTransitioning)) {
            if (v0()) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2328z.g2(animationEnd, this);
                    }
                });
            } else if (animationEnd) {
                b2();
            } else {
                d2();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g2(boolean z10, C2328z c2328z) {
        if (z10) {
            c2328z.a2();
        } else {
            c2328z.c2();
        }
    }

    private final void k2() {
        androidx.fragment.app.j jVarB = B();
        if (jVarB == null) {
            this.shouldUpdateOnResume = true;
        } else {
            d0.f33525a.x(f(), jVarB, q());
        }
    }

    @Override // androidx.fragment.app.i
    public View I0(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        p026bb.n.g(inflater, "inflater");
        f().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Context contextH = H();
        if (contextH == null) {
            return null;
        }
        c cVar = new c(contextH);
        cVar.addView(E8.c.b(f()));
        return cVar;
    }

    @Override // androidx.fragment.app.i
    public void J0() {
        super.J0();
        C2323u container = f().getContainer();
        if (container == null || !container.n(f().getFragmentWrapper())) {
            Context context = f().getContext();
            if (context instanceof ReactContext) {
                int iE = C2121q0.e(context);
                EventDispatcher eventDispatcherC = C2121q0.c((ReactContext) context, f().getId());
                if (eventDispatcherC != null) {
                    eventDispatcherC.d(new D8.h(iE, f().getId()));
                }
            }
        }
        getChildScreenContainers().clear();
    }

    public boolean X1(b event) {
        p026bb.n.g(event, "event");
        int i10 = d.f33843a[event.ordinal()];
        if (i10 == 1) {
            return this.canDispatchWillAppear;
        }
        if (i10 == 2) {
            return this.canDispatchAppear;
        }
        if (i10 == 3) {
            return !this.canDispatchWillAppear;
        }
        if (i10 == 4) {
            return !this.canDispatchAppear;
        }
        throw new Ma.n();
    }

    public void Y1() {
        Context context = f().getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int iE = C2121q0.e(reactContext);
        EventDispatcher eventDispatcherC = C2121q0.c(reactContext, f().getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(new D8.b(iE, f().getId()));
        }
    }

    @Override // androidx.fragment.app.i
    public void Z0() {
        super.Z0();
        if (this.shouldUpdateOnResume) {
            this.shouldUpdateOnResume = false;
            d0.f33525a.x(f(), b(), q());
        }
    }

    public void Z1(b event, A fragmentWrapper) {
        p218p6.d kVar;
        p026bb.n.g(event, "event");
        p026bb.n.g(fragmentWrapper, "fragmentWrapper");
        androidx.fragment.app.i iVarC = fragmentWrapper.c();
        if (iVarC instanceof T) {
            T t10 = (T) iVarC;
            if (t10.X1(event)) {
                C2321s c2321sF = t10.f();
                fragmentWrapper.o(event);
                int iF = C2121q0.f(c2321sF);
                int i10 = d.f33843a[event.ordinal()];
                if (i10 == 1) {
                    kVar = new D8.k(iF, c2321sF.getId());
                } else if (i10 == 2) {
                    kVar = new D8.f(iF, c2321sF.getId());
                } else if (i10 == 3) {
                    kVar = new D8.l(iF, c2321sF.getId());
                } else {
                    if (i10 != 4) {
                        throw new Ma.n();
                    }
                    kVar = new D8.g(iF, c2321sF.getId());
                }
                Context context = f().getContext();
                p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                EventDispatcher eventDispatcherC = C2121q0.c((ReactContext) context, f().getId());
                if (eventDispatcherC != null) {
                    eventDispatcherC.d(kVar);
                }
                fragmentWrapper.h(event);
            }
        }
    }

    public boolean a() {
        return false;
    }

    @Override // com.swmansion.rnscreens.A
    public Activity b() {
        androidx.fragment.app.i fragment;
        androidx.fragment.app.j jVarB;
        androidx.fragment.app.j jVarB2 = B();
        if (jVarB2 != null) {
            return jVarB2;
        }
        Context context = f().getContext();
        if (context instanceof ReactContext) {
            ReactContext reactContext = (ReactContext) context;
            if (reactContext.getCurrentActivity() != null) {
                return reactContext.getCurrentActivity();
            }
        }
        for (ViewParent container = f().getContainer(); container != null; container = container.getParent()) {
            if ((container instanceof C2321s) && (fragment = ((C2321s) container).getFragment()) != null && (jVarB = fragment.B()) != null) {
                return jVarB;
            }
        }
        return null;
    }

    @Override // com.swmansion.rnscreens.InterfaceC2312i
    public androidx.fragment.app.i c() {
        return this;
    }

    public void e2(float alpha, boolean closing) {
        if (!(this instanceof T) || this.transitionProgress == alpha) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, alpha));
        this.transitionProgress = fMax;
        short sA = INSTANCE.a(fMax);
        T t10 = (T) this;
        C2323u container = t10.f().getContainer();
        boolean goingForward = container instanceof L ? ((L) container).getGoingForward() : false;
        Context context = t10.f().getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcherC = C2121q0.c(reactContext, t10.f().getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(new D8.j(C2121q0.e(reactContext), t10.f().getId(), this.transitionProgress, closing, goingForward, sA));
        }
    }

    @Override // com.swmansion.rnscreens.A
    public C2321s f() {
        C2321s c2321s = this.screen;
        if (c2321s != null) {
            return c2321s;
        }
        p026bb.n.t("screen");
        return null;
    }

    @Override // com.swmansion.rnscreens.InterfaceC2325w
    public void h(b event) {
        A fragmentWrapper;
        p026bb.n.g(event, "event");
        List childScreenContainers = getChildScreenContainers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : childScreenContainers) {
            if (((C2323u) obj).getScreenCount() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2321s topScreen = ((C2323u) it.next()).getTopScreen();
            if (topScreen != null && (fragmentWrapper = topScreen.getFragmentWrapper()) != null) {
                Z1(event, fragmentWrapper);
            }
        }
    }

    public void h2() {
        f2(true);
    }

    @Override // com.swmansion.rnscreens.A
    /* JADX INFO: renamed from: i, reason: from getter */
    public List getChildScreenContainers() {
        return this.childScreenContainers;
    }

    public void i2() {
        f2(false);
    }

    public void j2(C2321s c2321s) {
        p026bb.n.g(c2321s, "<set-?>");
        this.screen = c2321s;
    }

    @Override // com.swmansion.rnscreens.A
    public void k(C2323u container) {
        p026bb.n.g(container, "container");
        getChildScreenContainers().add(container);
    }

    public void l() {
        k2();
    }

    @Override // com.swmansion.rnscreens.A
    public void m(C2323u container) {
        p026bb.n.g(container, "container");
        getChildScreenContainers().remove(container);
    }

    @Override // com.swmansion.rnscreens.InterfaceC2325w
    public void o(b event) {
        p026bb.n.g(event, "event");
        int i10 = d.f33843a[event.ordinal()];
        if (i10 == 1) {
            this.canDispatchWillAppear = false;
            return;
        }
        if (i10 == 2) {
            this.canDispatchAppear = false;
        } else if (i10 == 3) {
            this.canDispatchWillAppear = true;
        } else {
            if (i10 != 4) {
                throw new Ma.n();
            }
            this.canDispatchAppear = true;
        }
    }

    @Override // com.swmansion.rnscreens.A
    public ReactContext q() {
        if (H() instanceof ReactContext) {
            Context contextH = H();
            p026bb.n.e(contextH, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) contextH;
        }
        if (f().getContext() instanceof ReactContext) {
            Context context = f().getContext();
            p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) context;
        }
        for (ViewParent container = f().getContainer(); container != null; container = container.getParent()) {
            if (container instanceof C2321s) {
                C2321s c2321s = (C2321s) container;
                if (c2321s.getContext() instanceof ReactContext) {
                    Context context2 = c2321s.getContext();
                    p026bb.n.e(context2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    return (ReactContext) context2;
                }
            }
        }
        return null;
    }

    public C2328z(C2321s c2321s) {
        p026bb.n.g(c2321s, "screenView");
        this.childScreenContainers = new ArrayList();
        this.transitionProgress = -1.0f;
        this.canDispatchWillAppear = true;
        this.canDispatchAppear = true;
        j2(c2321s);
    }
}
