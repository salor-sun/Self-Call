package androidx.compose.ui.platform;

import B0.AbstractC0689h;
import B0.InterfaceC0688g;
import G.InterfaceC0877z0;
import G.Q1;
import G.W1;
import G.c2;
import Ma.InterfaceC1149a;
import Q.AbstractC1231l;
import U.AbstractC1472a;
import U.AbstractC1473b;
import U.AbstractC1479h;
import U.C1475d;
import U.C1477f;
import U.InterfaceC1482k;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.draganddrop.AndroidDragAndDropManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1741d0;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1797e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1954l;
import p044d0.C2331c;
import p114i0.C2513i;
import p114i0.InterfaceC2512h;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.InterfaceC2702j;
import p225q.AbstractC2870o;
import p296v0.C3036c;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView extends ViewGroup implements p198o0.n0, Y.q, f1, InterfaceC2512h, InterfaceC1797e, p198o0.l0 {

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private static Class f22095h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static Method f22096i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private static Method f22097j1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private static Runnable f22099l1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Qa.i f22100A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private Function1 f22101A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final AndroidDragAndDropManager f22102B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f22103B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final N0 f22104C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private final ViewTreeObserver.OnScrollChangedListener f22105C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f22106D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private final ViewTreeObserver.OnTouchModeChangeListener f22107D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final androidx.compose.ui.e f22108E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private final C0.J f22109E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final androidx.compose.ui.e f22110F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private final C0.I f22111F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final p001a0.T f22112G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private final AtomicReference f22113G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final d1 f22114H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private final W0 f22115H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final androidx.compose.ui.layout.f f22116I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private final InterfaceC0688g f22117I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final p198o0.I f22118J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private final InterfaceC0877z0 f22119J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final p225q.F f22120K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f22121K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final p310w0.b f22122L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private final InterfaceC0877z0 f22123L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final p198o0.v0 f22124M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private final p058e0.a f22125M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final p296v0.v f22126N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private final p072f0.c f22127N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final C1728x f22128O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private final p184n0.e f22129O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private V.b f22130P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private final Y0 f22131P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final C1701j f22132Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private MotionEvent f22133Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final p001a0.f0 f22134R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private long f22135R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final U.H f22136S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private final g1 f22137S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final List f22138T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private final p225q.L f22139T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private List f22140U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private float f22141U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f22142V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private float f22143V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f22144W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private final s f22145W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private final Runnable f22146X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private boolean f22147Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private final p012ab.a f22148Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final C2513i f22149a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private final InterfaceC1700i0 f22150a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final p114i0.G f22151b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f22152b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Function1 f22153c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final p282u0.k f22154c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final C1475d f22155d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private View f22156d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final C1477f f22157e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private final p114i0.z f22158e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f22159f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final C1705l f22160g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final C1703k f22161h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final p198o0.p0 f22162i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f22163j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private W f22164k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private AbstractC1727w0 f22165l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private K0.b f22166m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f22167n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final p198o0.V f22168o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private long f22169p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f22170q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final int[] f22171q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f22172r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final float[] f22173r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p198o0.K f22174s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final float[] f22175s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final InterfaceC0877z0 f22176t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final float[] f22177t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f22178u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private long f22179u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f22180v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f22181v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final C3036c f22182w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f22183w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final EmptySemanticsElement f22184x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f22185x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AndroidComposeView$bringIntoViewNode$1 f22186y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final InterfaceC0877z0 f22187y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Y.j f22188z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final c2 f22189z0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final a f22093f1 = new a(null);

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final int f22094g1 = 8;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private static final p225q.L f22098k1 = new p225q.L(0, 1, null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(AndroidComposeView androidComposeView) {
            if (Build.VERSION.SDK_INT > 28) {
                if (AndroidComposeView.f22099l1 == null) {
                    Runnable runnable = new Runnable() { // from class: androidx.compose.ui.platform.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            AndroidComposeView.a.f();
                        }
                    };
                    AndroidComposeView.f22099l1 = runnable;
                    StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                    try {
                        try {
                            if (AndroidComposeView.f22095h1 == null) {
                                AndroidComposeView.f22095h1 = Class.forName("android.os.SystemProperties");
                            }
                            if (AndroidComposeView.f22097j1 == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = AndroidComposeView.f22095h1;
                                AndroidComposeView.f22097j1 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                            }
                            Method method = AndroidComposeView.f22097j1;
                            if (method != null) {
                                method.invoke(null, runnable);
                            }
                        } catch (Throwable unused) {
                            Ma.D d10 = Ma.D.f10906a;
                        }
                        StrictMode.setVmPolicy(vmPolicy);
                    } catch (Throwable th) {
                        StrictMode.setVmPolicy(vmPolicy);
                        throw th;
                    }
                }
                synchronized (AndroidComposeView.f22098k1) {
                    AndroidComposeView.f22098k1.k(androidComposeView);
                    Ma.D d11 = Ma.D.f10906a;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f() {
            synchronized (AndroidComposeView.f22098k1) {
                try {
                    int i10 = 0;
                    if (Build.VERSION.SDK_INT < 30) {
                        p225q.L l10 = AndroidComposeView.f22098k1;
                        Object[] objArr = l10.f41685a;
                        int i11 = l10.f41686b;
                        while (i10 < i11) {
                            AndroidComposeView androidComposeView = (AndroidComposeView) objArr[i10];
                            boolean showLayoutBounds = androidComposeView.getShowLayoutBounds();
                            androidComposeView.setShowLayoutBounds(AndroidComposeView.f22093f1.g());
                            if (showLayoutBounds != androidComposeView.getShowLayoutBounds()) {
                                androidComposeView.t0();
                            }
                            i10++;
                        }
                    } else {
                        p225q.L l11 = AndroidComposeView.f22098k1;
                        Object[] objArr2 = l11.f41685a;
                        int i12 = l11.f41686b;
                        while (i10 < i12) {
                            ((AndroidComposeView) objArr2[i10]).t0();
                            i10++;
                        }
                    }
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean g() {
            try {
                if (AndroidComposeView.f22095h1 == null) {
                    AndroidComposeView.f22095h1 = Class.forName("android.os.SystemProperties");
                }
                if (AndroidComposeView.f22096i1 == null) {
                    Class cls = AndroidComposeView.f22095h1;
                    AndroidComposeView.f22096i1 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                }
                Method method = AndroidComposeView.f22096i1;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                return p026bb.n.c(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
            } catch (Exception unused) {
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h(AndroidComposeView androidComposeView) {
            if (Build.VERSION.SDK_INT > 28) {
                synchronized (AndroidComposeView.f22098k1) {
                    AndroidComposeView.f22098k1.q(androidComposeView);
                    Ma.D d10 = Ma.D.f10906a;
                }
            }
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.r f22190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final W2.i f22191b;

        public b(androidx.lifecycle.r rVar, W2.i iVar) {
            this.f22190a = rVar;
            this.f22191b = iVar;
        }

        public final androidx.lifecycle.r a() {
            return this.f22190a;
        }

        public final W2.i b() {
            return this.f22191b;
        }
    }

    static final class c extends p026bb.p implements Function1 {
        c() {
            super(1);
        }

        public final Boolean a(int i10) {
            boolean zRequestFocusFromTouch;
            p072f0.a.C0465a c0465a = p072f0.a.f35156b;
            if (p072f0.a.f(i10, c0465a.b())) {
                zRequestFocusFromTouch = AndroidComposeView.this.isInTouchMode();
            } else if (p072f0.a.f(i10, c0465a.a())) {
                zRequestFocusFromTouch = AndroidComposeView.this.isInTouchMode() ? AndroidComposeView.this.requestFocusFromTouch() : true;
            } else {
                zRequestFocusFromTouch = false;
            }
            return Boolean.valueOf(zRequestFocusFromTouch);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            return a(((p072f0.a) obj).i());
        }
    }

    static final class d extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final d f22194r = new d();

        d() {
            super(1);
        }

        public final void a(Configuration configuration) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Configuration) obj);
            return Ma.D.f10906a;
        }
    }

    /* synthetic */ class e extends AbstractC1954l implements p012ab.a {
        e(Object obj) {
            super(0, obj, M.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final p240r0.d invoke() {
            return M.g((View) this.f27342r);
        }
    }

    static final class f extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ MotionEvent f22196s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(MotionEvent motionEvent) {
            super(0);
            this.f22196s = motionEvent;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(AndroidComposeView.super.dispatchGenericMotionEvent(this.f22196s));
        }
    }

    static final class g extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ KeyEvent f22198s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(KeyEvent keyEvent) {
            super(0);
            this.f22198s = keyEvent;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(AndroidComposeView.super.dispatchKeyEvent(this.f22198s));
        }
    }

    /* synthetic */ class h extends AbstractC1954l implements p012ab.o {
        h(Object obj) {
            super(3, obj, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
        }

        public final Boolean J(W.g gVar, long j10, Function1 function1) {
            return Boolean.valueOf(((AndroidComposeView) this.f27342r).R0(gVar, j10, function1));
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            android.support.v4.media.session.b.a(obj);
            return J(null, ((Z.k) obj2).m(), (Function1) obj3);
        }
    }

    static final class i extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p026bb.D f22199r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(p026bb.D d10) {
            super(1);
            this.f22199r = d10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(androidx.compose.ui.focus.k kVar) {
            this.f22199r.f27317q = kVar;
            return Boolean.TRUE;
        }
    }

    static final class j extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final j f22200r = new j();

        j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(androidx.compose.ui.focus.k kVar) {
            return Boolean.TRUE;
        }
    }

    static final class k extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ MotionEvent f22202s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(MotionEvent motionEvent) {
            super(0);
            this.f22202s = motionEvent;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(AndroidComposeView.super.dispatchGenericMotionEvent(this.f22202s));
        }
    }

    static final class l extends p026bb.p implements Function1 {

        static final class a extends p026bb.p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.b f22204r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.focus.b bVar) {
                super(1);
                this.f22204r = bVar;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean c(androidx.compose.ui.focus.k kVar) {
                return Boolean.valueOf(kVar.b(this.f22204r.o()));
            }
        }

        static final class b extends p026bb.p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.b f22205r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.ui.focus.b bVar) {
                super(1);
                this.f22205r = bVar;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean c(androidx.compose.ui.focus.k kVar) {
                return Boolean.valueOf(kVar.b(this.f22205r.o()));
            }
        }

        l() {
            super(1);
        }

        public final Boolean a(KeyEvent keyEvent) {
            androidx.compose.ui.focus.b bVarE = androidx.compose.ui.focus.d.e(keyEvent);
            if (bVarE == null || !p100h0.c.e(p100h0.d.b(keyEvent), p100h0.c.f36821a.a())) {
                return Boolean.FALSE;
            }
            Integer numC = androidx.compose.ui.focus.d.c(bVarE.o());
            if (T.f.f16466d && AndroidComposeView.this.hasFocus() && numC != null && AndroidComposeView.this.B0(bVarE.o())) {
                return Boolean.TRUE;
            }
            Z.g embeddedViewFocusRect = AndroidComposeView.this.getEmbeddedViewFocusRect();
            Boolean boolS = AndroidComposeView.this.getFocusOwner().s(bVarE.o(), embeddedViewFocusRect, new b(bVarE));
            if (boolS != null ? boolS.booleanValue() : true) {
                return Boolean.TRUE;
            }
            if (!androidx.compose.ui.focus.e.a(bVarE.o())) {
                return Boolean.FALSE;
            }
            if (numC != null) {
                View viewM0 = AndroidComposeView.this.m0(numC.intValue());
                if (p026bb.n.c(viewM0, AndroidComposeView.this)) {
                    viewM0 = null;
                }
                if (viewM0 != null) {
                    Rect rectB = embeddedViewFocusRect != null ? p001a0.s0.b(embeddedViewFocusRect) : null;
                    if (rectB == null) {
                        throw new IllegalStateException("Invalid rect");
                    }
                    View rootView = AndroidComposeView.this.getRootView();
                    p026bb.n.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) rootView;
                    viewGroup.offsetDescendantRectToMyCoords(AndroidComposeView.this, rectB);
                    viewGroup.offsetRectIntoDescendantCoords(viewM0, rectB);
                    if (androidx.compose.ui.focus.d.b(viewM0, numC, rectB)) {
                        return Boolean.TRUE;
                    }
                }
            }
            if (!AndroidComposeView.this.getFocusOwner().m(false, true, false, bVarE.o())) {
                return Boolean.TRUE;
            }
            Boolean boolS2 = AndroidComposeView.this.getFocusOwner().s(bVarE.o(), null, new a(bVarE));
            return Boolean.valueOf(boolS2 != null ? boolS2.booleanValue() : true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            return a(((p100h0.b) obj).f());
        }
    }

    static final class m extends p026bb.p implements p012ab.a {
        m() {
            super(0);
        }

        public final long a() {
            return Z.d(AndroidComposeView.this);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            return K0.r.b(a());
        }
    }

    public static final class n implements p114i0.z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p114i0.x f22207a = p114i0.x.f37509a.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p114i0.x f22208b;

        n() {
        }

        @Override // p114i0.z
        public p114i0.x a() {
            return this.f22208b;
        }

        @Override // p114i0.z
        public void b(p114i0.x xVar) {
            if (xVar == null) {
                xVar = p114i0.x.f37509a.a();
            }
            this.f22207a = xVar;
            I.f22266a.a(AndroidComposeView.this, xVar);
        }
    }

    static final class o extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f22210r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(int i10) {
            super(1);
            this.f22210r = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(androidx.compose.ui.focus.k kVar) {
            return Boolean.valueOf(kVar.b(this.f22210r));
        }
    }

    static final class p extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f22211r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(int i10) {
            super(1);
            this.f22211r = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(androidx.compose.ui.focus.k kVar) {
            return Boolean.valueOf(kVar.b(this.f22211r));
        }
    }

    static final class q extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p026bb.z f22212r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f22213s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(p026bb.z zVar, int i10) {
            super(1);
            this.f22212r = zVar;
            this.f22213s = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(androidx.compose.ui.focus.k kVar) {
            this.f22212r.f27359q = true;
            return Boolean.valueOf(kVar.b(this.f22213s));
        }
    }

    static final class r extends p026bb.p implements p012ab.a {
        r() {
            super(0);
        }

        public final void a() {
            MotionEvent motionEvent = AndroidComposeView.this.f22133Q0;
            if (motionEvent != null) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 7 || actionMasked == 9) {
                    AndroidComposeView.this.f22135R0 = SystemClock.uptimeMillis();
                    AndroidComposeView androidComposeView = AndroidComposeView.this;
                    androidComposeView.post(androidComposeView.f22145W0);
                }
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public static final class s implements Runnable {
        s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidComposeView.this.removeCallbacks(this);
            MotionEvent motionEvent = AndroidComposeView.this.f22133Q0;
            if (motionEvent != null) {
                boolean z10 = motionEvent.getToolType(0) == 3;
                int actionMasked = motionEvent.getActionMasked();
                if (z10) {
                    if (actionMasked == 10 || actionMasked == 1) {
                        return;
                    }
                } else if (actionMasked == 1) {
                    return;
                }
                int i10 = 7;
                if (actionMasked != 7 && actionMasked != 9) {
                    i10 = 2;
                }
                AndroidComposeView androidComposeView = AndroidComposeView.this;
                androidComposeView.P0(motionEvent, i10, androidComposeView.f22135R0, false);
            }
        }
    }

    static final class t extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final t f22216r = new t();

        t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(p142k0.b bVar) {
            return Boolean.FALSE;
        }
    }

    static final class u extends p026bb.p implements Function1 {
        u() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(p012ab.a aVar) {
            aVar.invoke();
        }

        public final void b(final p012ab.a aVar) {
            Handler handler = AndroidComposeView.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                aVar.invoke();
                return;
            }
            Handler handler2 = AndroidComposeView.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.platform.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        AndroidComposeView.u.d(aVar);
                    }
                });
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            b((p012ab.a) obj);
            return Ma.D.f10906a;
        }
    }

    static final class v extends p026bb.p implements p012ab.a {
        v() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            return AndroidComposeView.this.get_viewTreeOwners();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.compose.ui.e, androidx.compose.ui.platform.AndroidComposeView$bringIntoViewNode$1] */
    public AndroidComposeView(Context context, Qa.i iVar) {
        AndroidComposeView androidComposeView;
        C1477f c1477f;
        super(context);
        Z.e.a aVar = Z.e.f19049b;
        this.f22170q = aVar.b();
        this.f22172r = true;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        this.f22174s = new p198o0.K(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        this.f22176t = Q1.e(K0.a.a(context), Q1.h());
        boolean z10 = false;
        Object[] objArr4 = 0;
        boolean z11 = T.f.f16472j && Build.VERSION.SDK_INT >= 35;
        this.f22180v = z11;
        C3036c c3036c = new C3036c();
        this.f22182w = c3036c;
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(c3036c);
        this.f22184x = emptySemanticsElement;
        ?? r10 = new p198o0.X() { // from class: androidx.compose.ui.platform.AndroidComposeView$bringIntoViewNode$1
            public boolean equals(Object other) {
                return other == this;
            }

            @Override // p198o0.X
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public C1698h0 e() {
                return new C1698h0(this.f22192b);
            }

            @Override // p198o0.X
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void f(C1698h0 node) {
                node.M1(this.f22192b);
            }

            public int hashCode() {
                return this.f22192b.hashCode();
            }
        };
        this.f22186y = r10;
        this.f22188z = new FocusOwnerImpl(this, this);
        this.f22100A = iVar;
        this.f22102B = new AndroidDragAndDropManager(new h(this));
        this.f22104C = new N0();
        androidx.compose.ui.e eVar = androidx.compose.ui.e.f21722a;
        androidx.compose.ui.e eVarA = androidx.compose.ui.input.key.a.a(eVar, new l());
        this.f22108E = eVarA;
        androidx.compose.ui.e eVarA2 = androidx.compose.ui.input.rotary.a.a(eVar, t.f22216r);
        this.f22110F = eVarA2;
        this.f22112G = new p001a0.T();
        this.f22114H = new V(ViewConfiguration.get(context));
        androidx.compose.ui.layout.f fVar = new androidx.compose.ui.layout.f(this);
        this.f22116I = fVar;
        p198o0.I i10 = new p198o0.I(z10, objArr4 == true ? 1 : 0, 3, objArr3 == true ? 1 : 0);
        i10.e(androidx.compose.ui.layout.r.f22044b);
        i10.b(getDensity());
        i10.i(getViewConfiguration());
        i10.l((T.f.f16467e ? androidx.compose.ui.layout.B.e(eVar, fVar) : eVar).c(emptySemanticsElement).c(eVarA2).c(eVarA).c(getFocusOwner().j()).c(getDragAndDropManager().d()).c(r10));
        this.f22118J = i10;
        this.f22120K = AbstractC2870o.c();
        this.f22122L = new p310w0.b(m0getLayoutNodes());
        this.f22124M = this;
        this.f22126N = new p296v0.v(getRoot(), c3036c, m0getLayoutNodes());
        C1728x c1728x = new C1728x(this);
        this.f22128O = c1728x;
        this.f22130P = new V.b(this, new e(this));
        this.f22132Q = new C1701j(context);
        this.f22134R = p001a0.I.a(this);
        this.f22136S = new U.H();
        this.f22138T = new ArrayList();
        this.f22149a0 = new C2513i();
        this.f22151b0 = new p114i0.G(getRoot());
        this.f22153c0 = d.f22194r;
        this.f22155d0 = f0() ? new C1475d(this, getAutofillTree()) : null;
        if (f0()) {
            AutofillManager autofillManagerA = AbstractC1473b.a(context.getSystemService(AbstractC1472a.a()));
            if (autofillManagerA == null) {
                p156l0.a.c("Autofill service could not be located.");
                throw new Ma.g();
            }
            androidComposeView = this;
            c1477f = new C1477f(new U.S(autofillManagerA), getSemanticsOwner(), androidComposeView, getRectManager(), context.getPackageName());
        } else {
            androidComposeView = this;
            c1477f = null;
        }
        androidComposeView.f22157e0 = c1477f;
        androidComposeView.f22160g0 = new C1705l(context);
        androidComposeView.f22161h0 = new C1703k(getClipboardManager());
        androidComposeView.f22162i0 = new p198o0.p0(new u());
        androidComposeView.f22168o0 = new p198o0.V(getRoot());
        long j10 = Integer.MAX_VALUE;
        androidComposeView.f22169p0 = K0.n.d((j10 & 4294967295L) | (j10 << 32));
        androidComposeView.f22171q0 = new int[]{0, 0};
        float[] fArrC = p001a0.i0.c(null, 1, null);
        androidComposeView.f22173r0 = fArrC;
        androidComposeView.f22175s0 = p001a0.i0.c(null, 1, null);
        androidComposeView.f22177t0 = p001a0.i0.c(null, 1, null);
        androidComposeView.f22179u0 = -1L;
        androidComposeView.f22183w0 = aVar.a();
        androidComposeView.f22185x0 = true;
        androidComposeView.f22187y0 = W1.d(null, null, 2, null);
        androidComposeView.f22189z0 = Q1.b(new v());
        androidComposeView.f22103B0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.n
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                AndroidComposeView.p0(this.f22472q);
            }
        };
        androidComposeView.f22105C0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.o
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                AndroidComposeView.M0(this.f22488a);
            }
        };
        androidComposeView.f22107D0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.p
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z12) {
                AndroidComposeView.S0(this.f22492q, z12);
            }
        };
        C0.J j11 = new C0.J(getView(), this);
        androidComposeView.f22109E0 = j11;
        androidComposeView.f22111F0 = new C0.I((C0.z) M.h().c(j11));
        androidComposeView.f22113G0 = T.l.a();
        androidComposeView.f22115H0 = new C1719s0(getTextInputService());
        androidComposeView.f22117I0 = new O(context);
        androidComposeView.f22119J0 = Q1.e(B0.m.a(context), Q1.h());
        androidComposeView.f22121K0 = o0(context.getResources().getConfiguration());
        K0.t tVarF = androidx.compose.ui.focus.d.f(context.getResources().getConfiguration().getLayoutDirection());
        androidComposeView.f22123L0 = W1.d(tVarF == null ? K0.t.Ltr : tVarF, null, 2, null);
        androidComposeView.f22125M0 = new p058e0.c(this);
        androidComposeView.f22127N0 = new p072f0.c(isInTouchMode() ? p072f0.a.f35156b.b() : p072f0.a.f35156b.a(), new c(), objArr2 == true ? 1 : 0);
        androidComposeView.f22129O0 = new p184n0.e(this);
        androidComposeView.f22131P0 = new P(this);
        androidComposeView.f22137S0 = new g1();
        androidComposeView.f22139T0 = new p225q.L(0, 1, null);
        androidComposeView.f22145W0 = new s();
        androidComposeView.f22146X0 = new Runnable() { // from class: androidx.compose.ui.platform.q
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.N0(this.f22498q);
            }
        };
        androidComposeView.f22148Z0 = new r();
        int i11 = Build.VERSION.SDK_INT;
        androidComposeView.f22150a1 = i11 < 29 ? new C1702j0(fArrC, objArr == true ? 1 : 0) : new C1706l0();
        addOnAttachStateChangeListener(androidComposeView.f22130P);
        setWillNotDraw(false);
        setFocusable(true);
        if (i11 >= 26) {
            L.f22271a.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        AbstractC1735a0.m0(this, c1728x);
        Function1 function1A = f1.f22411g.a();
        if (function1A != null) {
            function1A.c(this);
        }
        setOnDragListener(getDragAndDropManager());
        getRoot().y(this);
        if (i11 >= 29) {
            B.f22219a.a(this);
        }
        if (z11) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(T.j.f16491I, Boolean.TRUE);
            androidComposeView.f22178u = view;
            addView(view);
        }
        androidComposeView.f22154c1 = i11 >= 31 ? new p282u0.k() : null;
        androidComposeView.f22158e1 = new n();
    }

    private final boolean A0(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f22133Q0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    private final long D0(int i10, int i11) {
        return Ma.z.f(Ma.z.f(i11) | Ma.z.f(Ma.z.f(i10) << 32));
    }

    private final void E0() {
        if (this.f22181v0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f22179u0) {
            this.f22179u0 = jCurrentAnimationTimeMillis;
            G0();
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(this.f22171q0);
            int[] iArr = this.f22171q0;
            float f10 = iArr[0];
            float f11 = iArr[1];
            view.getLocationInWindow(iArr);
            int[] iArr2 = this.f22171q0;
            this.f22183w0 = Z.e.e((((long) Float.floatToRawIntBits(f10 - iArr2[0])) << 32) | (((long) Float.floatToRawIntBits(f11 - iArr2[1])) & 4294967295L));
        }
    }

    private final void F0(MotionEvent motionEvent) {
        this.f22179u0 = AnimationUtils.currentAnimationTimeMillis();
        G0();
        float[] fArr = this.f22175s0;
        float x10 = motionEvent.getX();
        long jF = p001a0.i0.f(fArr, Z.e.e((((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (Float.floatToRawIntBits(x10) << 32)));
        this.f22183w0 = Z.e.e((((long) Float.floatToRawIntBits(motionEvent.getRawX() - Float.intBitsToFloat((int) (jF >> 32)))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY() - Float.intBitsToFloat((int) (jF & 4294967295L)))) & 4294967295L));
    }

    private final void G0() {
        this.f22150a1.a(this, this.f22175s0);
        L0.a(this.f22175s0, this.f22177t0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(p012ab.a aVar) {
        Trace.beginSection("AndroidOwner:outOfFrameExecutor");
        try {
            aVar.invoke();
        } finally {
            Trace.endSection();
        }
    }

    private final void K0(p198o0.I i10) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (i10 != null) {
            while (i10 != null && i10.m0() == o0.I.g.InMeasureBlock && i0(i10)) {
                i10 = i10.w0();
            }
            if (i10 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    static /* synthetic */ void L0(AndroidComposeView androidComposeView, p198o0.I i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = null;
        }
        androidComposeView.K0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(AndroidComposeView androidComposeView) {
        androidComposeView.T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(AndroidComposeView androidComposeView) {
        androidComposeView.f22147Y0 = false;
        MotionEvent motionEvent = androidComposeView.f22133Q0;
        p026bb.n.d(motionEvent);
        if (motionEvent.getActionMasked() != 10) {
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
        }
        androidComposeView.O0(motionEvent);
    }

    private final int O0(MotionEvent motionEvent) {
        Object obj;
        if (this.f22152b1) {
            this.f22152b1 = false;
            this.f22104C.b(p114i0.K.b(motionEvent.getMetaState()));
        }
        p114i0.E eC = this.f22149a0.c(motionEvent, this);
        if (eC == null) {
            this.f22151b0.c();
            return p114i0.H.a(false, false, false);
        }
        List listB = eC.b();
        int size = listB.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i10 = size - 1;
            obj = listB.get(size);
            if (((p114i0.F) obj).b()) {
                break;
            }
            if (i10 < 0) {
                obj = null;
                break;
            }
            size = i10;
        }
        p114i0.F f10 = (p114i0.F) obj;
        if (f10 != null) {
            this.f22170q = f10.f();
        }
        int iB = this.f22151b0.b(eC, this, z0(motionEvent));
        eC.c(null);
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iB & 1) != 0) {
            return iB;
        }
        this.f22149a0.e(motionEvent.getPointerId(motionEvent.getActionIndex()));
        return iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P0(MotionEvent motionEvent, int i10, long j10, boolean z10) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i10 != 9 && i10 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i11 = 0; i11 < pointerCount; i11++) {
            pointerPropertiesArr[i11] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i12 = 0; i12 < pointerCount; i12++) {
            pointerCoordsArr[i12] = new MotionEvent.PointerCoords();
        }
        int i13 = 0;
        while (i13 < pointerCount) {
            int i14 = ((actionIndex < 0 || i13 < actionIndex) ? 0 : 1) + i13;
            motionEvent.getPointerProperties(i14, pointerPropertiesArr[i13]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i13];
            motionEvent.getPointerCoords(i14, pointerCoords);
            float f10 = pointerCoords.x;
            long jZ = z(Z.e.e((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32)));
            pointerCoords.x = Float.intBitsToFloat((int) (jZ >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jZ & 4294967295L));
            i13++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j10 : motionEvent.getDownTime(), j10, i10, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z10 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        p114i0.E eC = this.f22149a0.c(motionEventObtain, this);
        p026bb.n.d(eC);
        this.f22151b0.b(eC, this, true);
        motionEventObtain.recycle();
    }

    static /* synthetic */ void Q0(AndroidComposeView androidComposeView, MotionEvent motionEvent, int i10, long j10, boolean z10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        androidComposeView.P0(motionEvent, i10, j10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean R0(W.g gVar, long j10, Function1 function1) {
        Resources resources = getContext().getResources();
        return C.f22220a.a(this, gVar, new W.a(K0.f.a(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), j10, function1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S0(AndroidComposeView androidComposeView, boolean z10) {
        androidComposeView.f22127N0.b(z10 ? p072f0.a.f35156b.b() : p072f0.a.f35156b.a());
    }

    private final void T0() {
        getLocationOnScreen(this.f22171q0);
        long j10 = this.f22169p0;
        int iG = K0.n.g(j10);
        int iH = K0.n.h(j10);
        int[] iArr = this.f22171q0;
        boolean z10 = false;
        int i10 = iArr[0];
        if (iG != i10 || iH != iArr[1] || this.f22179u0 < 0) {
            this.f22169p0 = K0.n.d((((long) i10) << 32) | (((long) iArr[1]) & 4294967295L));
            if (iG != Integer.MAX_VALUE && iH != Integer.MAX_VALUE) {
                getRoot().b0().v().H1();
                z10 = true;
            }
        }
        E0();
        View rootView = this.f22156d1;
        if (rootView == null) {
            rootView = getRootView();
            this.f22156d1 = rootView;
        }
        getRectManager().q(this.f22169p0, K0.o.d(this.f22183w0), this.f22175s0, rootView.getWidth(), rootView.getHeight());
        this.f22168o0.e(z10);
        if (T.f.f16464b) {
            getRectManager().c();
        }
    }

    private final void U0() {
        InterfaceC0877z0 interfaceC0877z0 = this.f22104C.f22307b;
        if (interfaceC0877z0 != null) {
            interfaceC0877z0.setValue(K0.r.b(Z.d(this)));
        }
    }

    private final boolean f0() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @InterfaceC1149a
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @InterfaceC1149a
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b get_viewTreeOwners() {
        return (b) this.f22187y0.getValue();
    }

    private final boolean i0(p198o0.I i10) {
        if (this.f22167n0) {
            return true;
        }
        p198o0.I iW0 = i10.w0();
        return (iW0 == null || iW0.U()) ? false : true;
    }

    private final void j0(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).C();
            } else if (childAt instanceof ViewGroup) {
                j0((ViewGroup) childAt);
            }
        }
    }

    private final long k0(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            return D0(0, size);
        }
        if (mode == 0) {
            return D0(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return D0(size, size);
        }
        throw new IllegalStateException();
    }

    private final void l0() {
        if (this.f22144W) {
            getViewTreeObserver().dispatchOnGlobalLayout();
            this.f22144W = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View m0(int i10) {
        C1731y0 c1731y0A = C1731y0.f22635f.a();
        View viewD = this;
        while (viewD != null) {
            View rootView = getRootView();
            p026bb.n.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            viewD = c1731y0A.d((ViewGroup) rootView, viewD, i10);
            if (viewD != null && !M.e(this, viewD)) {
                return viewD;
            }
        }
        return null;
    }

    private final View n0(int i10, View view) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (p026bb.n.c(declaredMethod.invoke(view, null), Integer.valueOf(i10))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View viewN0 = n0(i10, viewGroup.getChildAt(i11));
                    if (viewN0 != null) {
                        return viewN0;
                    }
                }
            }
        }
        return null;
    }

    private final int o0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            return configuration.fontWeightAdjustment;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(AndroidComposeView androidComposeView) {
        androidComposeView.T0();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    private final int q0(MotionEvent motionEvent) {
        AndroidComposeView androidComposeView;
        int i10;
        removeCallbacks(this.f22145W0);
        try {
            F0(motionEvent);
            boolean z10 = true;
            this.f22181v0 = true;
            c(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.f22133Q0;
                boolean z11 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null) {
                    try {
                        if (s0(motionEvent, motionEvent2)) {
                            if (y0(motionEvent2)) {
                                this.f22151b0.c();
                            } else if (motionEvent2.getActionMasked() != 10 && z11) {
                                Q0(this, motionEvent2, 10, motionEvent2.getEventTime(), false, 8, null);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                }
                boolean z12 = motionEvent.getToolType(0) == 3;
                if (z11 || !z12 || actionMasked == 3 || actionMasked == 9 || !z0(motionEvent)) {
                    androidComposeView = this;
                    i10 = 9;
                } else {
                    i10 = 9;
                    androidComposeView = this;
                    Q0(androidComposeView, motionEvent, 9, motionEvent.getEventTime(), false, 8, null);
                }
                if (motionEvent2 != 0) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = androidComposeView.f22133Q0;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = androidComposeView.f22133Q0;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    if (motionEvent.getAction() == i10 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            androidComposeView.f22149a0.e(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = androidComposeView.f22133Q0;
                        float x10 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = androidComposeView.f22133Q0;
                        boolean z13 = (x10 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = androidComposeView.f22133Q0;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z10 = false;
                        }
                        if (z13 || z10) {
                            if (pointerId >= 0) {
                                androidComposeView.f22149a0.e(pointerId);
                            }
                            androidComposeView.f22151b0.a();
                        }
                    }
                }
                androidComposeView.f22133Q0 = MotionEvent.obtainNoHistory(motionEvent);
                int iO0 = O0(motionEvent);
                Trace.endSection();
                androidComposeView.f22181v0 = false;
                return iO0;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            this.f22181v0 = false;
            throw th3;
        }
    }

    private final boolean r0(MotionEvent motionEvent) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f10 = -motionEvent.getAxisValue(26);
        return getFocusOwner().e(new p142k0.b(AbstractC1741d0.j(viewConfiguration, getContext()) * f10, f10 * AbstractC1741d0.f(viewConfiguration, getContext()), motionEvent.getEventTime(), motionEvent.getDeviceId()), new k(motionEvent));
    }

    private final boolean s0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        return (motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true;
    }

    private void setDensity(K0.d dVar) {
        this.f22176t.setValue(dVar);
    }

    private void setFontFamilyResolver(AbstractC0689h.b bVar) {
        this.f22119J0.setValue(bVar);
    }

    private void setLayoutDirection(K0.t tVar) {
        this.f22123L0.setValue(tVar);
    }

    private final void set_viewTreeOwners(b bVar) {
        this.f22187y0.setValue(bVar);
    }

    private final void u0(p198o0.I i10) {
        i10.M0();
        I.c cVarF0 = i10.F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i11 = 0; i11 < iO; i11++) {
            u0((p198o0.I) objArr[i11]);
        }
    }

    private final void v0(p198o0.I i10) {
        p198o0.V.H(this.f22168o0, i10, false, 2, null);
        I.c cVarF0 = i10.F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i11 = 0; i11 < iO; i11++) {
            v0((p198o0.I) objArr[i11]);
        }
    }

    private final boolean x0(MotionEvent motionEvent) {
        boolean z10 = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z10) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i10 = 1; i10 < pointerCount; i10++) {
                z10 = (Float.floatToRawIntBits(motionEvent.getX(i10)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i10)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !P0.f22316a.a(motionEvent, i10));
                if (z10) {
                    break;
                }
            }
        }
        return z10;
    }

    private final boolean y0(MotionEvent motionEvent) {
        int actionMasked;
        return motionEvent.getButtonState() != 0 || (actionMasked = motionEvent.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6;
    }

    private final boolean z0(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return 0.0f <= x10 && x10 <= ((float) getWidth()) && 0.0f <= y10 && y10 <= ((float) getHeight());
    }

    @Override // p114i0.M
    public long A(long j10) {
        E0();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (this.f22183w0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (this.f22183w0 & 4294967295L));
        return p001a0.i0.f(this.f22177t0, Z.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)))));
    }

    @Override // androidx.lifecycle.InterfaceC1797e
    public void B(androidx.lifecycle.r rVar) {
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(f22093f1.g());
        }
    }

    public boolean B0(int i10) {
        W w10;
        Rect rectB = null;
        if (!T.f.f16466d) {
            androidx.compose.ui.focus.b.a aVar = androidx.compose.ui.focus.b.f21752b;
            if (androidx.compose.ui.focus.b.l(i10, aVar.b()) || androidx.compose.ui.focus.b.l(i10, aVar.c())) {
                return false;
            }
            Integer numC = androidx.compose.ui.focus.d.c(i10);
            if (numC == null) {
                throw new IllegalStateException("Invalid focus direction");
            }
            int iIntValue = numC.intValue();
            Z.g embeddedViewFocusRect = getEmbeddedViewFocusRect();
            rectB = embeddedViewFocusRect != null ? p001a0.s0.b(embeddedViewFocusRect) : null;
            C1731y0 c1731y0A = C1731y0.f22635f.a();
            View viewD = rectB == null ? c1731y0A.d(this, findFocus(), iIntValue) : c1731y0A.f(this, rectB, iIntValue);
            if (viewD != null) {
                return androidx.compose.ui.focus.d.b(viewD, Integer.valueOf(iIntValue), rectB);
            }
            return false;
        }
        androidx.compose.ui.focus.b.a aVar2 = androidx.compose.ui.focus.b.f21752b;
        if (androidx.compose.ui.focus.b.l(i10, aVar2.b()) || androidx.compose.ui.focus.b.l(i10, aVar2.c()) || !hasFocus() || (w10 = this.f22164k0) == null) {
            return false;
        }
        Integer numC2 = androidx.compose.ui.focus.d.c(i10);
        if (numC2 == null) {
            throw new IllegalStateException("Invalid focus direction");
        }
        int iIntValue2 = numC2.intValue();
        View rootView = getRootView();
        p026bb.n.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) rootView;
        View viewFindFocus = viewGroup.findFocus();
        if (viewFindFocus == null) {
            throw new IllegalStateException("view hasFocus but root can't find it");
        }
        View viewD2 = C1731y0.f22635f.a().d(viewGroup, viewFindFocus, iIntValue2);
        if (!androidx.compose.ui.focus.e.a(i10) || !w10.hasFocus()) {
            Z.g embeddedViewFocusRect2 = getEmbeddedViewFocusRect();
            rectB = embeddedViewFocusRect2 != null ? p001a0.s0.b(embeddedViewFocusRect2) : null;
            if (viewD2 != null && rectB != null) {
                viewGroup.offsetDescendantRectToMyCoords(this, rectB);
                viewGroup.offsetRectIntoDescendantCoords(viewD2, rectB);
            }
        }
        if (viewD2 == null || viewD2 == viewFindFocus) {
            return false;
        }
        View focusedChild = w10.getFocusedChild();
        ViewParent parent = viewD2.getParent();
        while (parent != null && parent != focusedChild) {
            parent = parent.getParent();
        }
        if (parent == null) {
            return false;
        }
        return androidx.compose.ui.focus.d.b(viewD2, Integer.valueOf(iIntValue2), rectB);
    }

    @Override // p198o0.n0
    public void C() {
        C1477f c1477f;
        if (this.f22159f0) {
            getSnapshotObserver().a();
            this.f22159f0 = false;
        }
        W w10 = this.f22164k0;
        if (w10 != null) {
            j0(w10);
        }
        if (f0() && T.f.f16465c && (c1477f = this.f22157e0) != null) {
            c1477f.f();
        }
        while (this.f22139T0.g() && this.f22139T0.c(0) != null) {
            int iD = this.f22139T0.d();
            for (int i10 = 0; i10 < iD; i10++) {
                p012ab.a aVar = (p012ab.a) this.f22139T0.c(i10);
                this.f22139T0.u(i10, null);
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            this.f22139T0.s(0, iD);
        }
    }

    public final void C0(p198o0.m0 m0Var, boolean z10) {
        if (!z10) {
            if (this.f22142V) {
                return;
            }
            this.f22138T.remove(m0Var);
            List list = this.f22140U;
            if (list != null) {
                list.remove(m0Var);
                return;
            }
            return;
        }
        if (!this.f22142V) {
            this.f22138T.add(m0Var);
            return;
        }
        List arrayList = this.f22140U;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f22140U = arrayList;
        }
        arrayList.add(m0Var);
    }

    @Override // p198o0.n0
    public void D() {
        this.f22128O.o0();
        this.f22130P.w();
    }

    @Override // p198o0.n0
    public p198o0.m0 F(Function2 function2, p012ab.a aVar, C2331c c2331c) {
        if (c2331c != null) {
            return new E0(c2331c, null, this, function2, aVar);
        }
        p198o0.m0 m0Var = (p198o0.m0) this.f22137S0.b();
        if (m0Var == null) {
            return new E0(getGraphicsContext().b(), getGraphicsContext(), this, function2, aVar);
        }
        m0Var.h(function2, aVar);
        return m0Var;
    }

    @Override // p198o0.n0
    public void G(p012ab.a aVar) {
        if (this.f22139T0.a(aVar)) {
            return;
        }
        this.f22139T0.k(aVar);
    }

    public final boolean H0(p198o0.m0 m0Var) {
        this.f22137S0.c(m0Var);
        this.f22138T.remove(m0Var);
        return true;
    }

    public final void I0() {
        this.f22159f0 = true;
    }

    @Override // Y.q
    public boolean a(androidx.compose.ui.focus.b bVar, Z.g gVar) {
        Integer numC;
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus((bVar == null || (numC = androidx.compose.ui.focus.d.c(bVar.o())) == null) ? 130 : numC.intValue(), gVar != null ? p001a0.s0.b(gVar) : null);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public void autofill(SparseArray sparseArray) {
        C1477f c1477f;
        if (f0()) {
            if (T.f.f16465c && (c1477f = this.f22157e0) != null) {
                c1477f.j(sparseArray);
            }
            C1475d c1475d = this.f22155d0;
            if (c1475d != null) {
                AbstractC1479h.a(c1475d, sparseArray);
            }
        }
    }

    @Override // Y.q
    public void b() {
        if (isFocused() || (!T.f.f16466d && hasFocus())) {
            super.clearFocus();
        } else if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            super.clearFocus();
        }
    }

    @Override // p198o0.n0
    public void c(boolean z10) {
        p012ab.a aVar;
        if (this.f22168o0.o() || this.f22168o0.p()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z10) {
                try {
                    aVar = this.f22148Z0;
                } finally {
                    Trace.endSection();
                }
            } else {
                aVar = null;
            }
            if (this.f22168o0.u(aVar)) {
                requestLayout();
            }
            p198o0.V.f(this.f22168o0, false, 1, null);
            l0();
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f22128O.O(false, i10, this.f22170q);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.f22128O.O(true, i10, this.f22170q);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) throws Throwable {
        if (!isAttachedToWindow()) {
            u0(getRoot());
        }
        View view = null;
        p198o0.n0.y(this, false, 1, null);
        AbstractC1231l.f13229e.f();
        this.f22142V = true;
        p001a0.T t10 = this.f22112G;
        Canvas canvasO = t10.a().o();
        t10.a().p(canvas);
        getRoot().H(t10.a(), null);
        t10.a().p(canvasO);
        if (!this.f22138T.isEmpty()) {
            int size = this.f22138T.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((p198o0.m0) this.f22138T.get(i10)).j();
            }
        }
        if (e1.f22400r.a()) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.f22138T.clear();
        this.f22142V = false;
        List list = this.f22140U;
        if (list != null) {
            p026bb.n.d(list);
            this.f22138T.addAll(list);
            list.clear();
        }
        if (this.f22180v) {
            C1686b0.a(this, this.f22141U0);
            View view2 = this.f22178u;
            if (view2 == null) {
                p026bb.n.t("frameRateCategoryView");
                view2 = null;
            }
            C1686b0.a(view2, this.f22143V0);
            if (!Float.isNaN(this.f22143V0)) {
                View view3 = this.f22178u;
                if (view3 == null) {
                    p026bb.n.t("frameRateCategoryView");
                    view3 = null;
                }
                view3.invalidate();
                View view4 = this.f22178u;
                if (view4 == null) {
                    p026bb.n.t("frameRateCategoryView");
                } else {
                    view = view4;
                }
                drawChild(canvas, view, getDrawingTime());
            }
            this.f22141U0 = Float.NaN;
            this.f22143V0 = Float.NaN;
        }
        if (T.f.f16464b) {
            getRectManager().c();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (this.f22147Y0) {
            removeCallbacks(this.f22146X0);
            if (motionEvent.getActionMasked() == 8) {
                this.f22147Y0 = false;
            } else {
                this.f22146X0.run();
            }
        }
        if (x0(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 8) {
            if (motionEvent.isFromSource(4194304)) {
                return r0(motionEvent);
            }
            return (q0(motionEvent) & 1) != 0;
        }
        if (motionEvent.isFromSource(2)) {
            motionEvent2 = motionEvent;
        } else {
            float x10 = motionEvent.getX();
            motionEvent2 = motionEvent;
            if (getFocusOwner().r(new p086g0.a(Z.e.e((((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (((long) Float.floatToRawIntBits(x10)) << 32)), motionEvent.getEventTime(), p086g0.b.a(motionEvent.getActionMasked()), motionEvent2, null), new f(motionEvent2))) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f22147Y0) {
            removeCallbacks(this.f22146X0);
            this.f22146X0.run();
        }
        if (!x0(motionEvent) && isAttachedToWindow()) {
            this.f22128O.W(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && z0(motionEvent)) {
                    if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                        return false;
                    }
                    MotionEvent motionEvent2 = this.f22133Q0;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.f22133Q0 = MotionEvent.obtainNoHistory(motionEvent);
                    this.f22147Y0 = true;
                    postDelayed(this.f22146X0, 8L);
                    return false;
                }
            } else if (!A0(motionEvent)) {
                return false;
            }
            if ((q0(motionEvent) & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return getFocusOwner().c(p100h0.b.b(keyEvent), new g(keyEvent));
        }
        this.f22104C.b(p114i0.K.b(keyEvent.getMetaState()));
        return Y.j.d(getFocusOwner(), p100h0.b.b(keyEvent), null, 2, null) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        return (isFocused() && getFocusOwner().f(p100h0.b.b(keyEvent))) || super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            C1732z.f22649a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f22147Y0) {
            removeCallbacks(this.f22146X0);
            MotionEvent motionEvent2 = this.f22133Q0;
            p026bb.n.d(motionEvent2);
            if (motionEvent.getActionMasked() != 0 || s0(motionEvent, motionEvent2)) {
                this.f22146X0.run();
            } else {
                this.f22147Y0 = false;
            }
        }
        if (x0(motionEvent) || !isAttachedToWindow() || (motionEvent.getActionMasked() == 2 && !A0(motionEvent))) {
            return false;
        }
        int iQ0 = q0(motionEvent);
        if ((iQ0 & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (iQ0 & 1) != 0;
    }

    @Override // p198o0.n0
    public void f(p198o0.I i10, int i11) {
        C1477f c1477f;
        if (f0() && T.f.f16465c && (c1477f = this.f22157e0) != null) {
            c1477f.i(i10, i11);
        }
        getRectManager().k(i10, true);
    }

    public final View findViewByAccessibilityIdTraversal(int i10) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return n0(i10, this);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i10));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        Z.g gVarA;
        if (view == null || this.f22168o0.n()) {
            return super.focusSearch(view, i10);
        }
        View viewD = C1731y0.f22635f.a().d(this, view, i10);
        if (view != this || (gVarA = getFocusOwner().o()) == null) {
            gVarA = androidx.compose.ui.focus.d.a(view, this);
        }
        androidx.compose.ui.focus.b bVarD = androidx.compose.ui.focus.d.d(i10);
        int iO = bVarD != null ? bVarD.o() : androidx.compose.ui.focus.b.f21752b.a();
        p026bb.D d10 = new p026bb.D();
        if (getFocusOwner().s(iO, gVarA, new i(d10)) != null) {
            if (d10.f27317q != null) {
                if (viewD != null) {
                    if (androidx.compose.ui.focus.e.a(iO)) {
                        return super.focusSearch(view, i10);
                    }
                    if (androidx.compose.ui.focus.q.m(androidx.compose.ui.focus.m.d((androidx.compose.ui.focus.k) d10.f27317q), androidx.compose.ui.focus.d.a(viewD, this), gVarA, iO)) {
                    }
                }
                return this;
            }
            if (viewD == null) {
            }
            return viewD;
        }
        return view;
    }

    @Override // p198o0.n0
    public long g(long j10) {
        E0();
        return p001a0.i0.f(this.f22175s0, j10);
    }

    public final Object g0(Qa.e eVar) {
        Object objN = this.f22128O.N(eVar);
        return objN == Ra.b.e() ? objN : Ma.D.f10906a;
    }

    public final W getAndroidViewsHandler$ui_release() {
        if (this.f22164k0 == null) {
            W w10 = new W(getContext());
            this.f22164k0 = w10;
            addView(w10);
            requestLayout();
        }
        W w11 = this.f22164k0;
        p026bb.n.d(w11);
        return w11;
    }

    @Override // p198o0.n0
    public InterfaceC1482k getAutofill() {
        return this.f22155d0;
    }

    @Override // p198o0.n0
    public U.G getAutofillManager() {
        return this.f22157e0;
    }

    @Override // p198o0.n0
    public U.H getAutofillTree() {
        return this.f22136S;
    }

    public final Function1 getConfigurationChangeObserver() {
        return this.f22153c0;
    }

    public final V.b getContentCaptureManager$ui_release() {
        return this.f22130P;
    }

    @Override // p198o0.n0
    public Qa.i getCoroutineContext() {
        return this.f22100A;
    }

    @Override // p198o0.n0
    public K0.d getDensity() {
        return (K0.d) this.f22176t.getValue();
    }

    public Z.g getEmbeddedViewFocusRect() {
        if (isFocused()) {
            return getFocusOwner().o();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return androidx.compose.ui.focus.d.a(viewFindFocus, this);
        }
        return null;
    }

    @Override // p198o0.n0
    public Y.j getFocusOwner() {
        return this.f22188z;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        Z.g embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.e());
            rect.top = Math.round(embeddedViewFocusRect.h());
            rect.right = Math.round(embeddedViewFocusRect.f());
            rect.bottom = Math.round(embeddedViewFocusRect.c());
            return;
        }
        if (p026bb.n.c(getFocusOwner().s(androidx.compose.ui.focus.b.f21752b.a(), null, j.f22200r), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    @Override // p198o0.n0
    public AbstractC0689h.b getFontFamilyResolver() {
        return (AbstractC0689h.b) this.f22119J0.getValue();
    }

    @Override // p198o0.n0
    public InterfaceC0688g getFontLoader() {
        return this.f22117I0;
    }

    @Override // p198o0.n0
    public p001a0.f0 getGraphicsContext() {
        return this.f22134R;
    }

    @Override // p198o0.n0
    public p058e0.a getHapticFeedBack() {
        return this.f22125M0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f22168o0.o();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    @Override // p198o0.n0
    public p072f0.b getInputModeManager() {
        return this.f22127N0;
    }

    public final androidx.compose.ui.layout.f getInsetsListener() {
        return this.f22116I;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f22179u0;
    }

    @Override // android.view.View, android.view.ViewParent, p198o0.n0
    public K0.t getLayoutDirection() {
        return (K0.t) this.f22123L0.getValue();
    }

    public long getMeasureIteration() {
        return this.f22168o0.r();
    }

    public p184n0.e getModifierLocalManager() {
        return this.f22129O0;
    }

    @Override // p198o0.n0
    public androidx.compose.ui.layout.m.a getPlacementScope() {
        return androidx.compose.ui.layout.n.b(this);
    }

    @Override // p198o0.n0
    public p114i0.z getPointerIconService() {
        return this.f22158e1;
    }

    @Override // p198o0.n0
    public p310w0.b getRectManager() {
        return this.f22122L;
    }

    @Override // p198o0.n0
    public p198o0.I getRoot() {
        return this.f22118J;
    }

    public p198o0.v0 getRootForTest() {
        return this.f22124M;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        p282u0.k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.f22154c1) == null) {
            return false;
        }
        return kVar.c();
    }

    @Override // p198o0.n0
    public p296v0.v getSemanticsOwner() {
        return this.f22126N;
    }

    @Override // p198o0.n0
    public p198o0.K getSharedDrawScope() {
        return this.f22174s;
    }

    @Override // p198o0.n0
    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? C1684a0.f22366a.a(this) : this.f22163j0;
    }

    @Override // p198o0.n0
    public p198o0.p0 getSnapshotObserver() {
        return this.f22162i0;
    }

    @Override // p198o0.n0
    public W0 getSoftwareKeyboardController() {
        return this.f22115H0;
    }

    @Override // p198o0.n0
    public C0.I getTextInputService() {
        return this.f22111F0;
    }

    @Override // p198o0.n0
    public Y0 getTextToolbar() {
        return this.f22131P0;
    }

    public final o0.v0.a getUncaughtExceptionHandler$ui_release() {
        return null;
    }

    public View getView() {
        return this;
    }

    @Override // p198o0.n0
    public d1 getViewConfiguration() {
        return this.f22114H;
    }

    public final b getViewTreeOwners() {
        return (b) this.f22189z0.getValue();
    }

    @Override // p198o0.n0
    public h1 getWindowInfo() {
        return this.f22104C;
    }

    public final C1477f get_autofillManager$ui_release() {
        return this.f22157e0;
    }

    @Override // p198o0.n0
    public void h(p198o0.I i10, boolean z10, boolean z11) {
        if (z10) {
            if (this.f22168o0.C(i10, z11)) {
                L0(this, null, 1, null);
            }
        } else if (this.f22168o0.F(i10, z11)) {
            L0(this, null, 1, null);
        }
    }

    public final Object h0(Qa.e eVar) {
        Object objD = this.f22130P.d(eVar);
        return objD == Ra.b.e() ? objD : Ma.D.f10906a;
    }

    @Override // p198o0.n0
    public void i(p198o0.I i10, boolean z10, boolean z11, boolean z12) {
        if (z10) {
            if (this.f22168o0.D(i10, z11) && z12) {
                K0(i10);
                return;
            }
            return;
        }
        if (this.f22168o0.G(i10, z11) && z12) {
            K0(i10);
        }
    }

    @Override // p198o0.n0
    public void k(p198o0.I i10, boolean z10) {
        this.f22168o0.j(i10, z10);
    }

    @Override // p114i0.InterfaceC2512h
    public void l(float[] fArr) {
        E0();
        p001a0.i0.j(fArr, this.f22175s0);
        M.j(fArr, Float.intBitsToFloat((int) (this.f22183w0 >> 32)), Float.intBitsToFloat((int) (this.f22183w0 & 4294967295L)), this.f22173r0);
    }

    @Override // p198o0.n0
    public void m(p198o0.I i10) {
        C1477f c1477f;
        m0getLayoutNodes().n(i10.w());
        this.f22168o0.x(i10);
        I0();
        if (T.f.f16464b) {
            getRectManager().n(i10);
        }
        if (f0() && T.f.f16465c && (c1477f = this.f22157e0) != null) {
            c1477f.e(i10);
        }
    }

    @Override // p198o0.n0
    public void n(p198o0.I i10) {
        C1477f c1477f;
        if (f0() && T.f.f16465c && (c1477f = this.f22157e0) != null) {
            c1477f.h(i10);
        }
    }

    @Override // p198o0.n0
    public void o(p198o0.I i10) {
        this.f22128O.n0(i10);
        this.f22130P.v();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        androidx.lifecycle.r rVarA;
        AbstractC1803k abstractC1803kY;
        androidx.lifecycle.r rVarA2;
        C1475d c1475d;
        super.onAttachedToWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            setShowLayoutBounds(f22093f1.g());
        }
        if (T.f.f16467e) {
            this.f22116I.onViewAttachedToWindow(this);
        }
        f22093f1.e(this);
        this.f22104C.d(hasWindowFocus());
        this.f22104C.c(new m());
        U0();
        v0(getRoot());
        u0(getRoot());
        getSnapshotObserver().j();
        if (f0() && (c1475d = this.f22155d0) != null) {
            U.F.f16982a.a(c1475d);
        }
        androidx.lifecycle.r rVarA3 = androidx.lifecycle.W.a(this);
        W2.i iVarA = W2.m.a(this);
        b viewTreeOwners = getViewTreeOwners();
        AbstractC1803k abstractC1803kY2 = null;
        if (viewTreeOwners == null || (rVarA3 != null && iVarA != null && (rVarA3 != viewTreeOwners.a() || iVarA != viewTreeOwners.a()))) {
            if (rVarA3 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (iVarA == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (rVarA = viewTreeOwners.a()) != null && (abstractC1803kY = rVarA.y()) != null) {
                abstractC1803kY.d(this);
            }
            rVarA3.y().a(this);
            b bVar = new b(rVarA3, iVarA);
            set_viewTreeOwners(bVar);
            Function1 function1 = this.f22101A0;
            if (function1 != null) {
                function1.c(bVar);
            }
            this.f22101A0 = null;
        }
        this.f22127N0.b(isInTouchMode() ? p072f0.a.f35156b.b() : p072f0.a.f35156b.a());
        b viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (rVarA2 = viewTreeOwners2.a()) != null) {
            abstractC1803kY2 = rVarA2.y();
        }
        if (abstractC1803kY2 == null) {
            p156l0.a.c("No lifecycle owner exists");
            throw new Ma.g();
        }
        abstractC1803kY2.a(this);
        abstractC1803kY2.a(this.f22130P);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f22103B0);
        getViewTreeObserver().addOnScrollChangedListener(this.f22105C0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f22107D0);
        if (i10 >= 31) {
            H.f22263a.b(this);
        }
        C1477f c1477f = this.f22157e0;
        if (c1477f != null) {
            getFocusOwner().t().k(c1477f);
            getSemanticsOwner().b().k(c1477f);
        }
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        android.support.v4.media.session.b.a(T.l.c(this.f22113G0));
        return this.f22109E0.i();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(K0.a.a(getContext()));
        U0();
        if (o0(configuration) != this.f22121K0) {
            this.f22121K0 = o0(configuration);
            setFontFamilyResolver(B0.m.a(getContext()));
        }
        this.f22153c0.c(configuration);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        android.support.v4.media.session.b.a(T.l.c(this.f22113G0));
        return this.f22109E0.f(editorInfo);
    }

    @Override // android.view.View
    public void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        this.f22130P.t(jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        C1475d c1475d;
        androidx.lifecycle.r rVarA;
        super.onDetachedFromWindow();
        if (T.f.f16467e) {
            this.f22116I.onViewDetachedFromWindow(this);
        }
        AbstractC1803k abstractC1803kY = null;
        if (this.f22180v) {
            View view = this.f22178u;
            if (view == null) {
                p026bb.n.t("frameRateCategoryView");
                view = null;
            }
            removeView(view);
        }
        f22093f1.h(this);
        getSnapshotObserver().k();
        this.f22104C.c(null);
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (rVarA = viewTreeOwners.a()) != null) {
            abstractC1803kY = rVarA.y();
        }
        if (abstractC1803kY == null) {
            p156l0.a.c("No lifecycle owner exists");
            throw new Ma.g();
        }
        abstractC1803kY.d(this.f22130P);
        abstractC1803kY.d(this);
        if (f0() && (c1475d = this.f22155d0) != null) {
            U.F.f16982a.b(c1475d);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f22103B0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f22105C0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f22107D0);
        if (Build.VERSION.SDK_INT >= 31) {
            H.f22263a.a(this);
        }
        C1477f c1477f = this.f22157e0;
        if (c1477f != null) {
            getSemanticsOwner().b().q(c1477f);
            getFocusOwner().t().q(c1477f);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (z10 || hasFocus()) {
            return;
        }
        getFocusOwner().q();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f22179u0 = 0L;
        this.f22168o0.u(this.f22148Z0);
        this.f22166m0 = null;
        T0();
        if (this.f22164k0 != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                v0(getRoot());
            }
            long jK0 = k0(i10);
            int iF = (int) Ma.z.f(jK0 >>> 32);
            int iF2 = (int) Ma.z.f(jK0 & 4294967295L);
            long jK1 = k0(i11);
            long jA = K0.b.f8068b.a(iF, iF2, (int) Ma.z.f(jK1 >>> 32), (int) Ma.z.f(4294967295L & jK1));
            K0.b bVar = this.f22166m0;
            boolean zF = false;
            if (bVar == null) {
                this.f22166m0 = K0.b.a(jA);
                this.f22167n0 = false;
            } else {
                if (bVar != null) {
                    zF = K0.b.f(bVar.q(), jA);
                }
                if (!zF) {
                    this.f22167n0 = true;
                }
            }
            this.f22168o0.J(jA);
            this.f22168o0.v();
            setMeasuredDimension(getRoot().C0(), getRoot().V());
            if (this.f22164k0 != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().C0(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().V(), 1073741824));
            }
            Ma.D d10 = Ma.D.f10906a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i10) {
        C1477f c1477f;
        if (!f0() || viewStructure == null) {
            return;
        }
        if (T.f.f16465c && (c1477f = this.f22157e0) != null) {
            c1477f.k(viewStructure);
        }
        C1475d c1475d = this.f22155d0;
        if (c1475d != null) {
            AbstractC1479h.b(c1475d, viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        p114i0.x xVarA;
        int toolType = motionEvent.getToolType(i10);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (xVarA = getPointerIconService().a()) == null) ? super.onResolvePointerIcon(motionEvent, i10) : I.f22266a.b(getContext(), xVarA);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        if (this.f22172r) {
            K0.t tVarF = androidx.compose.ui.focus.d.f(i10);
            if (tVarF == null) {
                tVarF = K0.t.Ltr;
            }
            setLayoutDirection(tVarF);
        }
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        p282u0.k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.f22154c1) == null) {
            return;
        }
        kVar.d(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        V.b bVar = this.f22130P;
        bVar.y(bVar, longSparseArray);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        boolean zG;
        this.f22104C.d(z10);
        this.f22152b1 = true;
        super.onWindowFocusChanged(z10);
        if (!z10 || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zG = f22093f1.g())) {
            return;
        }
        setShowLayoutBounds(zG);
        t0();
    }

    @Override // p198o0.n0
    public void q(p198o0.I i10) {
        this.f22168o0.E(i10);
        L0(this, null, 1, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        View viewM0;
        if (!T.f.f16466d) {
            if (isFocused()) {
                return true;
            }
            if (getFocusOwner().n().f()) {
                return super.requestFocus(i10, rect);
            }
            androidx.compose.ui.focus.b bVarD = androidx.compose.ui.focus.d.d(i10);
            int iO = bVarD != null ? bVarD.o() : androidx.compose.ui.focus.b.f21752b.b();
            return p026bb.n.c(getFocusOwner().s(iO, rect != null ? p001a0.s0.e(rect) : null, new o(iO)), Boolean.TRUE);
        }
        if (isFocused()) {
            return true;
        }
        if (this.f22106D) {
            return false;
        }
        androidx.compose.ui.focus.b bVarD2 = androidx.compose.ui.focus.d.d(i10);
        int iO2 = bVarD2 != null ? bVarD2.o() : androidx.compose.ui.focus.b.f21752b.b();
        if (hasFocus() && B0(iO2)) {
            return true;
        }
        p026bb.z zVar = new p026bb.z();
        Boolean boolS = getFocusOwner().s(iO2, rect != null ? p001a0.s0.e(rect) : null, new q(zVar, iO2));
        if (boolS == null) {
            return false;
        }
        if (boolS.booleanValue()) {
            return true;
        }
        if (zVar.f27359q) {
            return false;
        }
        if ((rect != null && !hasFocus() && p026bb.n.c(getFocusOwner().s(iO2, null, new p(iO2)), Boolean.TRUE)) || (viewM0 = m0(i10)) == null || viewM0 == this) {
            return true;
        }
        this.f22106D = true;
        boolean zRequestFocus = viewM0.requestFocus(i10);
        this.f22106D = false;
        return zRequestFocus;
    }

    @Override // p198o0.l0
    public void s(final p012ab.a aVar) {
        Handler handler = getHandler();
        if (handler == null) {
            throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
        }
        handler.postAtFrontOfQueue(new Runnable() { // from class: androidx.compose.ui.platform.r
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.J0(aVar);
            }
        });
    }

    public void setAccessibilityEventBatchIntervalMillis(long j10) {
        this.f22128O.I0(j10);
    }

    public final void setConfigurationChangeObserver(Function1 function1) {
        this.f22153c0 = function1;
    }

    public final void setContentCaptureManager$ui_release(V.b bVar) {
        this.f22130P = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public void setCoroutineContext(Qa.i iVar) {
        this.f22100A = iVar;
        InterfaceC2702j interfaceC2702jK = getRoot().q0().k();
        if (interfaceC2702jK instanceof p114i0.Q) {
            ((p114i0.Q) interfaceC2702jK).r0();
        }
        int iA = AbstractC2695f0.a(16);
        if (!interfaceC2702jK.e0().t1()) {
            p156l0.a.b("visitSubtreeIf called on an unattached node");
        }
        I.c cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c cVarK1 = interfaceC2702jK.e0().k1();
        if (cVarK1 == null) {
            AbstractC2703k.c(cVar, interfaceC2702jK.e0(), false);
        } else {
            cVar.b(cVarK1);
        }
        while (cVar.o() != 0) {
            androidx.compose.ui.e.c cVar2 = (androidx.compose.ui.e.c) cVar.t(cVar.o() - 1);
            if ((cVar2.j1() & iA) != 0) {
                for (androidx.compose.ui.e.c cVarK2 = cVar2; cVarK2 != null; cVarK2 = cVarK2.k1()) {
                    if ((cVarK2.o1() & iA) != 0) {
                        ?? H10 = cVarK2;
                        ?? cVar3 = 0;
                        while (H10 != 0) {
                            if (H10 instanceof p198o0.t0) {
                                p198o0.t0 t0Var = (p198o0.t0) H10;
                                if (t0Var instanceof p114i0.Q) {
                                    ((p114i0.Q) t0Var).r0();
                                }
                            } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                                androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                int i10 = 0;
                                H10 = H10;
                                cVar3 = cVar3;
                                while (cVarN1 != null) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i10++;
                                        cVar3 = cVar3;
                                        if (i10 == 1) {
                                            H10 = cVarN1;
                                        } else {
                                            if (cVar3 == 0) {
                                                cVar3 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (H10 != 0) {
                                                cVar3.b(H10);
                                                H10 = 0;
                                            }
                                            cVar3.b(cVarN1);
                                        }
                                    }
                                    cVarN1 = cVarN1.k1();
                                    H10 = H10;
                                    cVar3 = cVar3;
                                }
                                if (i10 == 1) {
                                }
                            }
                            H10 = AbstractC2703k.h(cVar3);
                        }
                    }
                }
            }
            AbstractC2703k.c(cVar, cVar2, false);
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j10) {
        this.f22179u0 = j10;
    }

    public final void setOnViewTreeOwnersAvailable(Function1 function1) {
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            function1.c(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f22101A0 = function1;
    }

    @Override // p198o0.n0
    public void setShowLayoutBounds(boolean z10) {
        this.f22163j0 = z10;
    }

    public void setUncaughtExceptionHandler(o0.v0.a aVar) {
        this.f22168o0.I(aVar);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // p198o0.n0
    public void t(p198o0.I i10, int i11) {
        m0getLayoutNodes().n(i11);
        m0getLayoutNodes().q(i10.w(), i10);
    }

    public void t0() {
        u0(getRoot());
    }

    @Override // p198o0.n0
    public void u(p198o0.I i10) {
        C1477f c1477f;
        if (T.f.f16464b) {
            getRectManager().n(i10);
        }
        if (f0() && T.f.f16465c && (c1477f = this.f22157e0) != null) {
            c1477f.g(i10);
        }
    }

    @Override // p198o0.n0
    public void w(float f10) {
        if (this.f22180v) {
            if (f10 > 0.0f) {
                if (Float.isNaN(this.f22141U0) || f10 > this.f22141U0) {
                    this.f22141U0 = f10;
                    return;
                }
                return;
            }
            if (f10 < 0.0f) {
                if (Float.isNaN(this.f22143V0) || f10 < this.f22143V0) {
                    this.f22143V0 = f10;
                }
            }
        }
    }

    public final boolean w0() {
        return this.f22180v;
    }

    @Override // p198o0.n0
    public void x(p198o0.I i10) {
        m0getLayoutNodes().q(i10.w(), i10);
    }

    @Override // p114i0.M
    public long z(long j10) {
        E0();
        long jF = p001a0.i0.f(this.f22175s0, j10);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jF >> 32)) + Float.intBitsToFloat((int) (this.f22183w0 >> 32));
        return Z.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jF & 4294967295L)) + Float.intBitsToFloat((int) (this.f22183w0 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        p026bb.n.d(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(view, i10, layoutParams);
    }

    @Override // p198o0.n0
    public C1701j getAccessibilityManager() {
        return this.f22132Q;
    }

    @Override // p198o0.n0
    public C1703k getClipboard() {
        return this.f22161h0;
    }

    @Override // p198o0.n0
    public C1705l getClipboardManager() {
        return this.f22160g0;
    }

    @Override // p198o0.n0
    public AndroidDragAndDropManager getDragAndDropManager() {
        return this.f22102B;
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public p225q.F m0getLayoutNodes() {
        return this.f22120K;
    }

    @Override // p198o0.n0
    public AndroidComposeView getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i10;
        layoutParamsGenerateDefaultLayoutParams.height = i11;
        Ma.D d10 = Ma.D.f10906a;
        addView(view, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addView(view, -1, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i10, layoutParams, true);
    }

    public final void setUncaughtExceptionHandler$ui_release(o0.v0.a aVar) {
    }
}
