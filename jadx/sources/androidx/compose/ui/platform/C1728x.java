package androidx.compose.ui.platform;

import Na.AbstractC1199u;
import android.R;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.C1734a;
import androidx.lifecycle.AbstractC1803k;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p087g1.AbstractC2413b;
import p087g1.AbstractC2414c;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.C2714w;
import p225q.AbstractC2866k;
import p225q.AbstractC2867l;
import p225q.AbstractC2868m;
import p225q.AbstractC2869n;
import p225q.AbstractC2870o;
import p225q.AbstractC2872q;
import p225q.C2857b;
import p296v0.C3034a;
import p296v0.C3037d;
import p296v0.C3039f;
import p296v0.C3040g;
import p338y0.C3206d;

/* JADX INFO: renamed from: androidx.compose.ui.platform.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1728x extends C1734a {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final d f22565S = new d(null);

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final int f22566T = 8;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final AbstractC2867l f22567U = AbstractC2868m.a(T.j.f16494a, T.j.f16495b, T.j.f16506m, T.j.f16517x, T.j.f16483A, T.j.f16484B, T.j.f16485C, T.j.f16486D, T.j.f16487E, T.j.f16488F, T.j.f16496c, T.j.f16497d, T.j.f16498e, T.j.f16499f, T.j.f16500g, T.j.f16501h, T.j.f16502i, T.j.f16503j, T.j.f16504k, T.j.f16505l, T.j.f16507n, T.j.f16508o, T.j.f16509p, T.j.f16510q, T.j.f16511r, T.j.f16512s, T.j.f16513t, T.j.f16514u, T.j.f16515v, T.j.f16516w, T.j.f16518y, T.j.f16519z);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C2857b f22568A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p364zc.g f22569B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f22570C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private f f22571D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private AbstractC2869n f22572E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p225q.G f22573F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p225q.D f22574G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p225q.D f22575H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final String f22576I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final String f22577J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final F0.u f22578K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private p225q.F f22579L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private T0 f22580M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f22581N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final p225q.D f22582O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Runnable f22583P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final List f22584Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final Function1 f22585R;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AndroidComposeView f22586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22587e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Function1 f22588f = new h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AccessibilityManager f22589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f22591i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AccessibilityManager.AccessibilityStateChangeListener f22592j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AccessibilityManager.TouchExplorationStateChangeListener f22593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f22594l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f22595m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Handler f22596n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private e f22597o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22598p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22599q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p087g1.B f22600r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p087g1.B f22601s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f22602t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p225q.F f22603u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p225q.F f22604v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p225q.g0 f22605w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p225q.g0 f22606x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22607y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Integer f22608z;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$a */
    public static final class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager = C1728x.this.f22589g;
            C1728x c1728x = C1728x.this;
            c1728x.f22594l = c1728x.f22589g.getEnabledAccessibilityServiceList(-1);
            accessibilityManager.addAccessibilityStateChangeListener(c1728x.f22592j);
            accessibilityManager.addTouchExplorationStateChangeListener(c1728x.f22593k);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C1728x.this.f22596n.removeCallbacks(C1728x.this.f22583P);
            AccessibilityManager accessibilityManager = C1728x.this.f22589g;
            C1728x c1728x = C1728x.this;
            accessibilityManager.removeAccessibilityStateChangeListener(c1728x.f22592j);
            accessibilityManager.removeTouchExplorationStateChangeListener(c1728x.f22593k);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f22610a = new b();

        private b() {
        }

        public static final void a(p087g1.B b10, p296v0.s sVar) {
            C3034a c3034a;
            if (!AbstractC1730y.n(sVar) || (c3034a = (C3034a) p296v0.m.a(sVar.y(), p296v0.k.f44418a.v())) == null) {
                return;
            }
            b10.b(new g1.B.a(R.id.accessibilityActionSetProgress, c3034a.b()));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$c */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f22611a = new c();

        private c() {
        }

        public static final void a(p087g1.B b10, p296v0.s sVar) {
            C3040g c3040g = (C3040g) p296v0.m.a(sVar.y(), p296v0.x.f44485a.A());
            if (AbstractC1730y.n(sVar)) {
                if (c3040g == null ? false : C3040g.m(c3040g.p(), C3040g.f44400b.b())) {
                    return;
                }
                p296v0.l lVarY = sVar.y();
                p296v0.k kVar = p296v0.k.f44418a;
                C3034a c3034a = (C3034a) p296v0.m.a(lVarY, kVar.q());
                if (c3034a != null) {
                    b10.b(new g1.B.a(R.id.accessibilityActionPageUp, c3034a.b()));
                }
                C3034a c3034a2 = (C3034a) p296v0.m.a(sVar.y(), kVar.n());
                if (c3034a2 != null) {
                    b10.b(new g1.B.a(R.id.accessibilityActionPageDown, c3034a2.b()));
                }
                C3034a c3034a3 = (C3034a) p296v0.m.a(sVar.y(), kVar.o());
                if (c3034a3 != null) {
                    b10.b(new g1.B.a(R.id.accessibilityActionPageLeft, c3034a3.b()));
                }
                C3034a c3034a4 = (C3034a) p296v0.m.a(sVar.y(), kVar.p());
                if (c3034a4 != null) {
                    b10.b(new g1.B.a(R.id.accessibilityActionPageRight, c3034a4.b()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$d */
    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$e */
    private final class e extends p087g1.C {
        public e() {
        }

        @Override // p087g1.C
        public void a(int i10, p087g1.B b10, String str, Bundle bundle) {
            C1728x.this.L(i10, b10, str, bundle);
        }

        @Override // p087g1.C
        public p087g1.B b(int i10) {
            p087g1.B bT = C1728x.this.T(i10);
            C1728x c1728x = C1728x.this;
            if (c1728x.f22602t) {
                if (i10 == c1728x.f22598p) {
                    c1728x.f22600r = bT;
                }
                if (i10 == c1728x.f22599q) {
                    c1728x.f22601s = bT;
                }
            }
            return bT;
        }

        @Override // p087g1.C
        public p087g1.B d(int i10) {
            if (i10 == 1) {
                if (C1728x.this.f22599q == Integer.MIN_VALUE) {
                    return null;
                }
                return b(C1728x.this.f22599q);
            }
            if (i10 == 2) {
                return b(C1728x.this.f22598p);
            }
            throw new IllegalArgumentException("Unknown focus type: " + i10);
        }

        @Override // p087g1.C
        public boolean f(int i10, int i11, Bundle bundle) {
            return C1728x.this.p0(i10, i11, bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$f */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p296v0.s f22613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f22616d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f22617e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f22618f;

        public f(p296v0.s sVar, int i10, int i11, int i12, int i13, long j10) {
            this.f22613a = sVar;
            this.f22614b = i10;
            this.f22615c = i11;
            this.f22616d = i12;
            this.f22617e = i13;
            this.f22618f = j10;
        }

        public final int a() {
            return this.f22614b;
        }

        public final int b() {
            return this.f22616d;
        }

        public final int c() {
            return this.f22615c;
        }

        public final p296v0.s d() {
            return this.f22613a;
        }

        public final int e() {
            return this.f22617e;
        }

        public final long f() {
            return this.f22618f;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$g */
    static final class g extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f22619t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f22620u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f22621v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f22623x;

        g(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f22621v = obj;
            this.f22623x |= Integer.MIN_VALUE;
            return C1728x.this.N(this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$h */
    static final class h extends p026bb.p implements Function1 {
        h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(C1728x.this.f0().getParent().requestSendAccessibilityEvent(C1728x.this.f0(), accessibilityEvent));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$i */
    static final class i extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ S0 f22625r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ C1728x f22626s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(S0 s10, C1728x c1728x) {
            super(0);
            this.f22625r = s10;
            this.f22626s = c1728x;
        }

        public final void a() {
            p296v0.s sVarB;
            p198o0.I iS;
            this.f22625r.a();
            this.f22625r.e();
            this.f22625r.b();
            this.f22625r.c();
            if (0.0f == 0.0f && 0.0f == 0.0f) {
                return;
            }
            int iW0 = this.f22626s.w0(this.f22625r.d());
            p296v0.u uVar = (p296v0.u) this.f22626s.b0().b(this.f22626s.f22598p);
            if (uVar != null) {
                C1728x c1728x = this.f22626s;
                try {
                    p087g1.B b10 = c1728x.f22600r;
                    if (b10 != null) {
                        b10.r0(c1728x.M(uVar));
                        Ma.D d10 = Ma.D.f10906a;
                    }
                } catch (IllegalStateException unused) {
                    Ma.D d11 = Ma.D.f10906a;
                }
            }
            p296v0.u uVar2 = (p296v0.u) this.f22626s.b0().b(this.f22626s.f22599q);
            if (uVar2 != null) {
                C1728x c1728x2 = this.f22626s;
                try {
                    p087g1.B b11 = c1728x2.f22601s;
                    if (b11 != null) {
                        b11.r0(c1728x2.M(uVar2));
                        Ma.D d12 = Ma.D.f10906a;
                    }
                } catch (IllegalStateException unused2) {
                    Ma.D d13 = Ma.D.f10906a;
                }
            }
            this.f22626s.f0().invalidate();
            p296v0.u uVar3 = (p296v0.u) this.f22626s.b0().b(iW0);
            if (uVar3 == null || (sVarB = uVar3.b()) == null || (iS = sVarB.s()) == null) {
                return;
            }
            this.f22626s.m0(iS);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$j */
    static final class j extends p026bb.p implements Function1 {
        j() {
            super(1);
        }

        public final void a(S0 s10) {
            C1728x.this.u0(s10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((S0) obj);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$k */
    static final class k extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final k f22628r = new k();

        k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(p198o0.I i10) {
            p296v0.l lVarD = i10.d();
            boolean z10 = false;
            if (lVarD != null && lVarD.B()) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.x$l */
    static final class l extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final l f22629r = new l();

        l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(p198o0.I i10) {
            return Boolean.valueOf(i10.q0().p(AbstractC2695f0.a(8)));
        }
    }

    public C1728x(AndroidComposeView androidComposeView) {
        this.f22586d = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        p026bb.n.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f22589g = accessibilityManager;
        this.f22591i = 100L;
        this.f22592j = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.u
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z10) {
                C1728x.Y(this.f22556a, z10);
            }
        };
        this.f22593k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.v
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                C1728x.Q0(this.f22558a, z10);
            }
        };
        this.f22594l = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f22596n = new Handler(Looper.getMainLooper());
        this.f22597o = new e();
        this.f22598p = Integer.MIN_VALUE;
        this.f22599q = Integer.MIN_VALUE;
        this.f22603u = new p225q.F(0, 1, null);
        this.f22604v = new p225q.F(0, 1, null);
        this.f22605w = new p225q.g0(0, 1, null);
        this.f22606x = new p225q.g0(0, 1, null);
        this.f22607y = -1;
        this.f22568A = new C2857b(0, 1, null);
        this.f22569B = p364zc.j.b(1, null, null, 6, null);
        this.f22570C = true;
        this.f22572E = AbstractC2870o.b();
        this.f22573F = new p225q.G(0, 1, null);
        this.f22574G = new p225q.D(0, 1, null);
        this.f22575H = new p225q.D(0, 1, null);
        this.f22576I = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f22577J = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f22578K = new F0.u();
        this.f22579L = AbstractC2870o.c();
        this.f22580M = new T0(androidComposeView.getSemanticsOwner().d(), AbstractC2870o.b());
        this.f22582O = AbstractC2866k.a();
        androidComposeView.addOnAttachStateChangeListener(new a());
        this.f22583P = new Runnable() { // from class: androidx.compose.ui.platform.w
            @Override // java.lang.Runnable
            public final void run() {
                C1728x.v0(this.f22564q);
            }
        };
        this.f22584Q = new ArrayList();
        this.f22585R = new j();
    }

    static /* synthetic */ boolean A0(C1728x c1728x, int i10, int i11, Integer num, List list, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        if ((i12 & 8) != 0) {
            list = null;
        }
        return c1728x.z0(i10, i11, num, list);
    }

    private final void B0(int i10, int i11, String str) {
        AccessibilityEvent accessibilityEventS = S(w0(i10), 32);
        accessibilityEventS.setContentChangeTypes(i11);
        if (str != null) {
            accessibilityEventS.getText().add(str);
        }
        y0(accessibilityEventS);
    }

    private final void C0(int i10) {
        f fVar = this.f22571D;
        if (fVar != null) {
            if (i10 != fVar.d().q()) {
                return;
            }
            if (SystemClock.uptimeMillis() - fVar.f() <= 1000) {
                AccessibilityEvent accessibilityEventS = S(w0(fVar.d().q()), 131072);
                accessibilityEventS.setFromIndex(fVar.b());
                accessibilityEventS.setToIndex(fVar.e());
                accessibilityEventS.setAction(fVar.a());
                accessibilityEventS.setMovementGranularity(fVar.c());
                accessibilityEventS.getText().add(c0(fVar.d()));
                y0(accessibilityEventS);
            }
        }
        this.f22571D = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.ui.platform.x] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15, types: [v0.i] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r1v114, types: [android.view.accessibility.AccessibilityEvent, android.view.accessibility.AccessibilityRecord] */
    /* JADX WARN: Type inference failed for: r1v46, types: [androidx.compose.ui.platform.S0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.Collection, java.util.LinkedHashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.Collection, java.util.LinkedHashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v60 */
    private final void D0(AbstractC2869n abstractC2869n) {
        Integer num;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i10;
        Integer num2;
        int i11;
        Integer num3;
        int i12;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i13;
        Integer num4;
        int i14;
        p296v0.s sVar;
        int i15;
        boolean zV;
        Object[] objArr;
        ?? r14;
        int i16;
        int i17;
        long[] jArr3;
        int i18;
        Integer num5;
        Object[] objArr2;
        int i19;
        long[] jArr4;
        long[] jArr5;
        int[] iArr3;
        ArrayList arrayList3;
        ?? r15;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Integer num6;
        Integer num7;
        ?? r16;
        int i25;
        int i26;
        AccessibilityEvent accessibilityEventV;
        C1728x c1728x = this;
        AbstractC2869n abstractC2869n2 = abstractC2869n;
        Integer num8 = 64;
        ArrayList arrayList4 = new ArrayList(c1728x.f22584Q);
        c1728x.f22584Q.clear();
        int[] iArr4 = abstractC2869n2.f41779b;
        long[] jArr6 = abstractC2869n2.f41778a;
        int i27 = 2;
        int length = jArr6.length - 2;
        int i28 = 0;
        Integer num9 = 0;
        if (length < 0) {
            return;
        }
        int i29 = 0;
        C1728x c1728x2 = c1728x;
        while (true) {
            long j10 = jArr6[i29];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i30 = 8;
                int i31 = 8 - ((~(i29 - length)) >>> 31);
                long j11 = j10;
                int i32 = i28;
                ?? r10 = c1728x2;
                while (i32 < i31) {
                    if ((j11 & 255) < 128) {
                        int i33 = iArr4[(i29 << 3) + i32];
                        T0 t10 = (T0) r10.f22579L.b(i33);
                        if (t10 == null) {
                            i11 = i32;
                            num3 = num8;
                            i12 = i31;
                            arrayList2 = arrayList4;
                            iArr2 = iArr4;
                            jArr2 = jArr6;
                            i13 = i27;
                            num4 = num9;
                        } else {
                            p296v0.u uVar = (p296v0.u) abstractC2869n2.b(i33);
                            i13 = i27;
                            p296v0.s sVarB = uVar != null ? uVar.b() : null;
                            if (sVarB == null) {
                                p156l0.a.c("no value for specified key");
                                throw new Ma.g();
                            }
                            ?? r28 = 0;
                            p225q.O oY = sVarB.y().y();
                            Object[] objArr3 = oY.f41701b;
                            int i34 = i31;
                            Object[] objArr4 = oY.f41702c;
                            long[] jArr7 = oY.f41700a;
                            int i35 = i30;
                            int length2 = jArr7.length - 2;
                            if (length2 >= 0) {
                                Integer num10 = num8;
                                zV = false;
                                int i36 = 0;
                                while (true) {
                                    long j12 = jArr7[i36];
                                    int i37 = length2;
                                    sVar = sVarB;
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i38 = 8 - ((~(i36 - i37)) >>> 31);
                                        long j13 = j12;
                                        int i39 = 0;
                                        ?? r29 = r28;
                                        while (i39 < i38) {
                                            if ((j13 & 255) < 128) {
                                                int i40 = (i36 << 3) + i39;
                                                Object obj = objArr3[i40];
                                                Object obj2 = objArr4[i40];
                                                p296v0.B b10 = (p296v0.B) obj;
                                                p296v0.x xVar = p296v0.x.f44485a;
                                                i18 = i32;
                                                if (((p026bb.n.c(b10, xVar.l()) || p026bb.n.c(b10, xVar.L())) ? r10.s0(i33, arrayList4) : false) || !p026bb.n.c(obj2, p296v0.m.a(t10.b(), b10))) {
                                                    if (p026bb.n.c(b10, xVar.x())) {
                                                        p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.String");
                                                        String str = (String) obj2;
                                                        if (t10.b().n(xVar.x())) {
                                                            r10.B0(i33, i35, str);
                                                        }
                                                        Ma.D d10 = Ma.D.f10906a;
                                                    } else if (p026bb.n.c(b10, xVar.E()) || p026bb.n.c(b10, xVar.J())) {
                                                        iArr3 = iArr4;
                                                        objArr2 = objArr3;
                                                        Integer num11 = num9;
                                                        r15 = r29;
                                                        i24 = i34;
                                                        num5 = num10;
                                                        i22 = i37;
                                                        i19 = i39;
                                                        arrayList3 = arrayList4;
                                                        jArr5 = jArr6;
                                                        i21 = i36;
                                                        i23 = i33;
                                                        jArr4 = jArr7;
                                                        i20 = i38;
                                                        A0(r10, r10.w0(i23), 2048, num5, null, 8, null);
                                                        num6 = num11;
                                                        A0(r10, r10.w0(i23), 2048, num6, null, 8, null);
                                                    } else {
                                                        if (p026bb.n.c(b10, xVar.z())) {
                                                            iArr3 = iArr4;
                                                            i24 = i34;
                                                            i22 = i37;
                                                            i19 = i39;
                                                            arrayList3 = arrayList4;
                                                            Integer num12 = num10;
                                                            i23 = i33;
                                                            jArr5 = jArr6;
                                                            i21 = i36;
                                                            jArr4 = jArr7;
                                                            i20 = i38;
                                                            objArr2 = objArr3;
                                                            A0(r10, r10.w0(i33), 2048, num12, null, 8, null);
                                                            num5 = num12;
                                                            num6 = num9;
                                                            A0(r10, r10.w0(i23), 2048, num6, null, 8, null);
                                                        } else {
                                                            iArr3 = iArr4;
                                                            objArr2 = objArr3;
                                                            i24 = i34;
                                                            num5 = num10;
                                                            i22 = i37;
                                                            i19 = i39;
                                                            arrayList3 = arrayList4;
                                                            jArr5 = jArr6;
                                                            num6 = num9;
                                                            i21 = i36;
                                                            i23 = i33;
                                                            jArr4 = jArr7;
                                                            i20 = i38;
                                                            if (p026bb.n.c(b10, xVar.C())) {
                                                                C3040g c3040g = (C3040g) p296v0.m.a(sVar.y(), xVar.A());
                                                                if (!(c3040g == null ? false : C3040g.m(c3040g.p(), C3040g.f44400b.h()))) {
                                                                    A0(r10, r10.w0(i23), 2048, num5, null, 8, null);
                                                                    num6 = num6;
                                                                    A0(r10, r10.w0(i23), 2048, num6, null, 8, null);
                                                                } else if (p026bb.n.c(p296v0.m.a(sVar.y(), xVar.C()), Boolean.TRUE)) {
                                                                    ?? S10 = r10.S(r10.w0(i23), 4);
                                                                    p296v0.s sVarB2 = sVar.b();
                                                                    List list = (List) p296v0.m.a(sVarB2.p(), xVar.d());
                                                                    ?? D10 = list != null ? M0.a.d(list, ",", null, null, 0, null, null, 62, null) : r29;
                                                                    List list2 = (List) p296v0.m.a(sVarB2.p(), xVar.G());
                                                                    ?? D11 = list2 != null ? M0.a.d(list2, ",", null, null, 0, null, null, 62, null) : r29;
                                                                    if (D10 != 0) {
                                                                        S10.setContentDescription(D10);
                                                                        Ma.D d11 = Ma.D.f10906a;
                                                                    }
                                                                    if (D11 != 0) {
                                                                        S10.getText().add(D11);
                                                                    }
                                                                    r10.y0(S10);
                                                                } else {
                                                                    A0(r10, r10.w0(i23), 2048, num6, null, 8, null);
                                                                }
                                                            } else if (p026bb.n.c(b10, xVar.d())) {
                                                                int iW0 = r10.w0(i23);
                                                                p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                                r10.z0(iW0, 2048, 4, (List) obj2);
                                                            } else {
                                                                if (!p026bb.n.c(b10, xVar.g())) {
                                                                    num7 = num6;
                                                                    if (p026bb.n.c(b10, xVar.H())) {
                                                                        C3206d c3206dE0 = r10.e0(sVar.y());
                                                                        String str2 = "";
                                                                        if (c3206dE0 != null) {
                                                                            String strI = c3206dE0.i();
                                                                            str2 = "";
                                                                            if (strI != null) {
                                                                                str2 = strI;
                                                                            }
                                                                        }
                                                                        long jN = ((p338y0.P0) sVar.y().q(xVar.H())).n();
                                                                        r10.y0(r10.V(r10.w0(i23), Integer.valueOf(p338y0.P0.k(jN)), Integer.valueOf(p338y0.P0.g(jN)), Integer.valueOf(str2.length()), r10.S0(str2, 100000)));
                                                                        r10.C0(sVar.q());
                                                                        Ma.D d12 = Ma.D.f10906a;
                                                                    } else {
                                                                        if (p026bb.n.c(b10, xVar.l()) || p026bb.n.c(b10, xVar.L())) {
                                                                            r10.m0(sVar.s());
                                                                            ?? A10 = U0.a(r10.f22584Q, i23);
                                                                            p026bb.n.d(A10);
                                                                            android.support.v4.media.session.b.a(p296v0.m.a(sVar.y(), xVar.l()));
                                                                            ?? r17 = r29;
                                                                            A10.f(r17);
                                                                            android.support.v4.media.session.b.a(p296v0.m.a(sVar.y(), xVar.L()));
                                                                            A10.g(r17);
                                                                            r10.u0(A10);
                                                                            Ma.D d13 = Ma.D.f10906a;
                                                                            r16 = r17;
                                                                        } else if (p026bb.n.c(b10, xVar.i())) {
                                                                            p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                                                            if (((Boolean) obj2).booleanValue()) {
                                                                                r10.y0(r10.S(r10.w0(sVar.q()), 8));
                                                                            }
                                                                            num6 = num7;
                                                                            A0(r10, r10.w0(sVar.q()), 2048, num6, null, 8, null);
                                                                        } else {
                                                                            p296v0.k kVar = p296v0.k.f44418a;
                                                                            if (p026bb.n.c(b10, kVar.d())) {
                                                                                List list3 = (List) sVar.y().q(kVar.d());
                                                                                List list4 = (List) p296v0.m.a(t10.b(), kVar.d());
                                                                                if (list4 != null) {
                                                                                    ?? linkedHashSet = new LinkedHashSet();
                                                                                    if (list3.size() > 0) {
                                                                                        android.support.v4.media.session.b.a(list3.get(0));
                                                                                        throw r29;
                                                                                    }
                                                                                    ?? linkedHashSet2 = new LinkedHashSet();
                                                                                    if (list4.size() > 0) {
                                                                                        android.support.v4.media.session.b.a(list4.get(0));
                                                                                        throw r29;
                                                                                    }
                                                                                    zV = (linkedHashSet.containsAll(linkedHashSet2) && linkedHashSet2.containsAll(linkedHashSet)) ? false : true;
                                                                                } else if (!list3.isEmpty()) {
                                                                                    zV = true;
                                                                                }
                                                                                Ma.D d14 = Ma.D.f10906a;
                                                                            } else {
                                                                                zV = ((obj2 instanceof C3034a) && AbstractC1730y.l((C3034a) obj2, p296v0.m.a(t10.b(), b10))) ? false : true;
                                                                                Ma.D d15 = Ma.D.f10906a;
                                                                            }
                                                                            r16 = r29;
                                                                        }
                                                                        num6 = num7;
                                                                        r15 = r16;
                                                                    }
                                                                } else if (sVar.y().n(p296v0.k.f44418a.x())) {
                                                                    CharSequence charSequenceE0 = r10.e0(t10.b());
                                                                    if (charSequenceE0 == null) {
                                                                        charSequenceE0 = "";
                                                                    }
                                                                    C3206d c3206dE1 = r10.e0(sVar.y());
                                                                    CharSequence charSequence = c3206dE1 != null ? c3206dE1 : "";
                                                                    CharSequence charSequenceS0 = r10.S0(charSequence, 100000);
                                                                    int length3 = charSequenceE0.length();
                                                                    int length4 = charSequence.length();
                                                                    int i41 = p111hb.g.i(length3, length4);
                                                                    int i42 = 0;
                                                                    while (true) {
                                                                        num7 = num6;
                                                                        if (i42 >= i41) {
                                                                            i25 = length3;
                                                                            break;
                                                                        }
                                                                        i25 = length3;
                                                                        if (charSequenceE0.charAt(i42) != charSequence.charAt(i42)) {
                                                                            break;
                                                                        }
                                                                        i42++;
                                                                        length3 = i25;
                                                                        num6 = num7;
                                                                    }
                                                                    int i43 = 0;
                                                                    while (true) {
                                                                        if (i43 >= i41 - i42) {
                                                                            i26 = i43;
                                                                            break;
                                                                        }
                                                                        i26 = i43;
                                                                        if (charSequenceE0.charAt((i25 - 1) - i43) != charSequence.charAt((length4 - 1) - i26)) {
                                                                            break;
                                                                        } else {
                                                                            i43 = i26 + 1;
                                                                        }
                                                                    }
                                                                    int i44 = (i25 - i26) - i42;
                                                                    int i45 = (length4 - i26) - i42;
                                                                    p296v0.l lVarB = t10.b();
                                                                    p296v0.x xVar2 = p296v0.x.f44485a;
                                                                    boolean zN = lVarB.n(xVar2.y());
                                                                    boolean zN2 = sVar.y().n(xVar2.y());
                                                                    boolean zN3 = t10.b().n(xVar2.g());
                                                                    boolean z10 = zN3 && !zN && zN2;
                                                                    boolean z11 = zN3 && zN && !zN2;
                                                                    if (z10 || z11) {
                                                                        accessibilityEventV = r10.V(r10.w0(i23), num7, num7, Integer.valueOf(length4), charSequenceS0);
                                                                    } else {
                                                                        accessibilityEventV = r10.S(r10.w0(i23), 16);
                                                                        accessibilityEventV.setFromIndex(i42);
                                                                        accessibilityEventV.setRemovedCount(i44);
                                                                        accessibilityEventV.setAddedCount(i45);
                                                                        accessibilityEventV.setBeforeText(charSequenceE0);
                                                                        accessibilityEventV.getText().add(charSequenceS0);
                                                                    }
                                                                    accessibilityEventV.setClassName("android.widget.EditText");
                                                                    r10.y0(accessibilityEventV);
                                                                    if (z10 || z11) {
                                                                        long jN2 = ((p338y0.P0) sVar.y().q(xVar2.H())).n();
                                                                        accessibilityEventV.setFromIndex(p338y0.P0.k(jN2));
                                                                        accessibilityEventV.setToIndex(p338y0.P0.g(jN2));
                                                                        r10.y0(accessibilityEventV);
                                                                    }
                                                                    Ma.D d16 = Ma.D.f10906a;
                                                                } else {
                                                                    num7 = num6;
                                                                    A0(r10, r10.w0(i23), 2048, Integer.valueOf(i13), null, 8, null);
                                                                }
                                                                num6 = num7;
                                                                r15 = r29;
                                                            }
                                                        }
                                                        r15 = r29;
                                                    }
                                                }
                                                j13 >>= 8;
                                                int i46 = i19 + 1;
                                                i37 = i22;
                                                i38 = i20;
                                                r29 = r15;
                                                iArr4 = iArr3;
                                                jArr7 = jArr4;
                                                objArr3 = objArr2;
                                                i35 = 8;
                                                num9 = num6;
                                                i36 = i21;
                                                jArr6 = jArr5;
                                                i32 = i18;
                                                num10 = num5;
                                                i39 = i46;
                                                i33 = i23;
                                                arrayList4 = arrayList3;
                                                i34 = i24;
                                            } else {
                                                i18 = i32;
                                            }
                                            iArr3 = iArr4;
                                            objArr2 = objArr3;
                                            i24 = i34;
                                            num5 = num10;
                                            i22 = i37;
                                            i19 = i39;
                                            arrayList3 = arrayList4;
                                            jArr5 = jArr6;
                                            num6 = num9;
                                            r15 = r29;
                                            i21 = i36;
                                            i23 = i33;
                                            jArr4 = jArr7;
                                            i20 = i38;
                                            j13 >>= 8;
                                            int i47 = i19 + 1;
                                            i37 = i22;
                                            i38 = i20;
                                            r29 = r15;
                                            iArr4 = iArr3;
                                            jArr7 = jArr4;
                                            objArr3 = objArr2;
                                            i35 = 8;
                                            num9 = num6;
                                            i36 = i21;
                                            jArr6 = jArr5;
                                            i32 = i18;
                                            num10 = num5;
                                            i39 = i47;
                                            i33 = i23;
                                            arrayList4 = arrayList3;
                                            i34 = i24;
                                        }
                                        i11 = i32;
                                        objArr = objArr3;
                                        num4 = num9;
                                        r14 = r29;
                                        i12 = i34;
                                        int i48 = i35;
                                        num3 = num10;
                                        i28 = 0;
                                        arrayList2 = arrayList4;
                                        iArr2 = iArr4;
                                        jArr2 = jArr6;
                                        i17 = i36;
                                        i16 = i37;
                                        i15 = i33;
                                        jArr3 = jArr7;
                                        if (i38 != i48) {
                                            break;
                                        }
                                    } else {
                                        i11 = i32;
                                        iArr2 = iArr4;
                                        objArr = objArr3;
                                        num4 = num9;
                                        r14 = r28;
                                        i12 = i34;
                                        num3 = num10;
                                        i16 = i37;
                                        i28 = 0;
                                        arrayList2 = arrayList4;
                                        jArr2 = jArr6;
                                        i17 = i36;
                                        i15 = i33;
                                        jArr3 = jArr7;
                                    }
                                    if (i17 == i16) {
                                        break;
                                    }
                                    int i49 = i17 + 1;
                                    i33 = i15;
                                    length2 = i16;
                                    r28 = r14;
                                    arrayList4 = arrayList2;
                                    iArr4 = iArr2;
                                    jArr6 = jArr2;
                                    jArr7 = jArr3;
                                    sVarB = sVar;
                                    objArr3 = objArr;
                                    num10 = num3;
                                    i35 = 8;
                                    i36 = i49;
                                    num9 = num4;
                                    i34 = i12;
                                    i32 = i11;
                                }
                            } else {
                                i11 = i32;
                                num3 = num8;
                                sVar = sVarB;
                                iArr2 = iArr4;
                                jArr2 = jArr6;
                                num4 = num9;
                                i12 = i34;
                                i28 = 0;
                                arrayList2 = arrayList4;
                                i15 = i33;
                                zV = false;
                            }
                            if (!zV) {
                                zV = AbstractC1730y.v(sVar, t10.b());
                            }
                            if (zV) {
                                A0(r10, r10.w0(i15), 2048, num4, null, 8, null);
                            }
                        }
                        i14 = 8;
                    } else {
                        i11 = i32;
                        num3 = num8;
                        i12 = i31;
                        arrayList2 = arrayList4;
                        iArr2 = iArr4;
                        jArr2 = jArr6;
                        i13 = i27;
                        num4 = num9;
                        i14 = i30;
                    }
                    j11 >>= i14;
                    i30 = i14;
                    num9 = num4;
                    i31 = i12;
                    i27 = i13;
                    arrayList4 = arrayList2;
                    iArr4 = iArr2;
                    jArr6 = jArr2;
                    num8 = num3;
                    abstractC2869n2 = abstractC2869n;
                    i32 = i11 + 1;
                    r10 = this;
                }
                num = num8;
                arrayList = arrayList4;
                iArr = iArr4;
                jArr = jArr6;
                i10 = i27;
                num2 = num9;
                if (i31 != i30) {
                    return;
                }
            } else {
                num = num8;
                arrayList = arrayList4;
                iArr = iArr4;
                jArr = jArr6;
                i10 = i27;
                num2 = num9;
            }
            if (i29 == length) {
                return;
            }
            i29++;
            c1728x2 = this;
            abstractC2869n2 = abstractC2869n;
            num9 = num2;
            i27 = i10;
            arrayList4 = arrayList;
            iArr4 = iArr;
            jArr6 = jArr;
            num8 = num;
        }
    }

    private final void E0(p198o0.I i10, p225q.G g10) {
        p296v0.l lVarD;
        p198o0.I iP;
        if (i10.a() && !this.f22586d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(i10)) {
            if (!i10.q0().p(AbstractC2695f0.a(8))) {
                i10 = AbstractC1730y.p(i10, l.f22629r);
            }
            if (i10 == null || (lVarD = i10.d()) == null) {
                return;
            }
            if (!lVarD.B() && (iP = AbstractC1730y.p(i10, k.f22628r)) != null) {
                i10 = iP;
            }
            int iW = i10.w();
            if (g10.g(iW)) {
                A0(this, w0(iW), 2048, 1, null, 8, null);
            }
        }
    }

    private final void F0(p198o0.I i10) {
        if (i10.a() && !this.f22586d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(i10)) {
            int iW = i10.w();
            android.support.v4.media.session.b.a(this.f22603u.b(iW));
            android.support.v4.media.session.b.a(this.f22604v.b(iW));
        }
    }

    private final boolean G0(p296v0.s sVar, int i10, int i11, boolean z10) {
        String strC0;
        p296v0.l lVarY = sVar.y();
        p296v0.k kVar = p296v0.k.f44418a;
        if (lVarY.n(kVar.w()) && AbstractC1730y.n(sVar)) {
            p012ab.o oVar = (p012ab.o) ((C3034a) sVar.y().q(kVar.w())).a();
            if (oVar != null) {
                return ((Boolean) oVar.r(Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
            }
            return false;
        }
        if ((i10 == i11 && i11 == this.f22607y) || (strC0 = c0(sVar)) == null) {
            return false;
        }
        if (i10 < 0 || i10 != i11 || i11 > strC0.length()) {
            i10 = -1;
        }
        this.f22607y = i10;
        boolean z11 = strC0.length() > 0;
        y0(V(w0(sVar.q()), z11 ? Integer.valueOf(this.f22607y) : null, z11 ? Integer.valueOf(this.f22607y) : null, z11 ? Integer.valueOf(strC0.length()) : null, strC0));
        C0(sVar.q());
        return true;
    }

    private final void H0(p296v0.s sVar, p087g1.B b10) {
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        if (lVarY.n(xVar.h())) {
            b10.z0(true);
            b10.D0((CharSequence) p296v0.m.a(sVar.y(), xVar.h()));
        }
    }

    private final void J0(p296v0.s sVar, p087g1.B b10) {
        C3206d c3206dS = AbstractC1730y.s(sVar);
        b10.d1(c3206dS != null ? P0(c3206dS) : null);
    }

    private final Rect K0(Z.g gVar) {
        return new Rect((int) gVar.e(), (int) gVar.h(), (int) gVar.f(), (int) gVar.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(int i10, p087g1.B b10, String str, Bundle bundle) {
        p296v0.s sVarB;
        Region regionN0;
        float[] fArrM0;
        Rect rectL0;
        p296v0.u uVar = (p296v0.u) b0().b(i10);
        if (uVar == null || (sVarB = uVar.b()) == null) {
            return;
        }
        String strC0 = c0(sVarB);
        if (p026bb.n.c(str, this.f22576I)) {
            int iE = this.f22574G.e(i10, -1);
            if (iE != -1) {
                b10.w().putInt(str, iE);
                return;
            }
            return;
        }
        if (p026bb.n.c(str, this.f22577J)) {
            int iE2 = this.f22575H.e(i10, -1);
            if (iE2 != -1) {
                b10.w().putInt(str, iE2);
                return;
            }
            return;
        }
        if (sVarB.y().n(p296v0.k.f44418a.i()) && bundle != null && p026bb.n.c(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i11 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i12 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i12 > 0 && i11 >= 0) {
                if (i11 < (strC0 != null ? strC0.length() : Integer.MAX_VALUE)) {
                    p338y0.N0 n0C = U0.c(sVarB.y());
                    if (n0C == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i13 = 0; i13 < i12; i13++) {
                        int i14 = i11 + i13;
                        if (i14 >= n0C.k().j().length()) {
                            arrayList.add(null);
                        } else {
                            arrayList.add(O0(sVarB, n0C.d(i14)));
                        }
                    }
                    b10.w().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        p296v0.l lVarY = sVarB.y();
        p296v0.x xVar = p296v0.x.f44485a;
        if (lVarY.n(xVar.F()) && bundle != null && p026bb.n.c(str, "androidx.compose.ui.semantics.testTag")) {
            String str2 = (String) p296v0.m.a(sVarB.y(), xVar.F());
            if (str2 != null) {
                b10.w().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (p026bb.n.c(str, "androidx.compose.ui.semantics.id")) {
            b10.w().putInt(str, sVarB.q());
            return;
        }
        if (p026bb.n.c(str, "androidx.compose.ui.semantics.shapeType")) {
            p001a0.x0 x0Var = (p001a0.x0) p296v0.m.a(sVarB.y(), xVar.D());
            if (x0Var != null) {
                p001a0.k0 k0VarU = U(x0Var, sVarB);
                if (k0VarU instanceof a0.k0.b) {
                    b10.w().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    b10.w().putParcelable("androidx.compose.ui.semantics.shapeRect", L0(k0VarU));
                    return;
                } else if (k0VarU instanceof a0.k0.c) {
                    b10.w().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    b10.w().putParcelable("androidx.compose.ui.semantics.shapeRect", L0(k0VarU));
                    b10.w().putFloatArray("androidx.compose.ui.semantics.shapeCorners", M0(k0VarU));
                    return;
                } else {
                    if (!(k0VarU instanceof a0.k0.a)) {
                        throw new Ma.n();
                    }
                    b10.w().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    b10.w().putParcelable("androidx.compose.ui.semantics.shapeRegion", N0(k0VarU));
                    return;
                }
            }
            return;
        }
        if (p026bb.n.c(str, "androidx.compose.ui.semantics.shapeRect")) {
            p001a0.x0 x0Var2 = (p001a0.x0) p296v0.m.a(sVarB.y(), xVar.D());
            if (x0Var2 == null || (rectL0 = L0(U(x0Var2, sVarB))) == null) {
                return;
            }
            b10.w().putParcelable("androidx.compose.ui.semantics.shapeRect", rectL0);
            return;
        }
        if (p026bb.n.c(str, "androidx.compose.ui.semantics.shapeCorners")) {
            p001a0.x0 x0Var3 = (p001a0.x0) p296v0.m.a(sVarB.y(), xVar.D());
            if (x0Var3 == null || (fArrM0 = M0(U(x0Var3, sVarB))) == null) {
                return;
            }
            b10.w().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrM0);
            return;
        }
        if (p026bb.n.c(str, "androidx.compose.ui.semantics.shapeRegion")) {
            p001a0.x0 x0Var4 = (p001a0.x0) p296v0.m.a(sVarB.y(), xVar.D());
            if (x0Var4 == null || (regionN0 = N0(U(x0Var4, sVarB))) == null) {
                return;
            }
            b10.w().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionN0);
            return;
        }
        p225q.b0 b0VarR = sVarB.y().r();
        if (b0VarR == null) {
            return;
        }
        Object[] objArr = b0VarR.f41724b;
        long[] jArr = b0VarR.f41723a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j10 = jArr[i15];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8 - ((~(i15 - length)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((255 & j10) < 128) {
                        p296v0.B b11 = (p296v0.B) objArr[(i15 << 3) + i17];
                        String strA = b11.a();
                        if (p026bb.n.c(strA, str)) {
                            Object objA = p296v0.m.a(sVarB.y(), b11);
                            if (objA instanceof Serializable) {
                                b10.w().putSerializable(strA, (Serializable) objA);
                            } else {
                                if (!(objA instanceof Parcelable)) {
                                    throw new IllegalStateException("Accessibility extra values must be either Serializable or Parcelable.");
                                }
                                b10.w().putParcelable(strA, (Parcelable) objA);
                            }
                        } else {
                            continue;
                        }
                    }
                    j10 >>= 8;
                }
                if (i16 != 8) {
                    return;
                }
            }
            if (i15 == length) {
                return;
            } else {
                i15++;
            }
        }
    }

    private final Rect L0(p001a0.k0 k0Var) {
        if ((k0Var instanceof a0.k0.b) || (k0Var instanceof a0.k0.c)) {
            return K0(k0Var.a());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect M(p296v0.u uVar) {
        K0.p pVarA = uVar.a();
        AndroidComposeView androidComposeView = this.f22586d;
        float f10 = pVarA.f();
        long jZ = androidComposeView.z(Z.e.e((((long) Float.floatToRawIntBits(pVarA.h())) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32)));
        long jZ2 = this.f22586d.z(Z.e.e((((long) Float.floatToRawIntBits(pVarA.g())) << 32) | (((long) Float.floatToRawIntBits(pVarA.d())) & 4294967295L)));
        int i10 = (int) (jZ >> 32);
        int i11 = (int) (jZ2 >> 32);
        int i12 = (int) (jZ & 4294967295L);
        int i13 = (int) (jZ2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.floor(Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))));
    }

    private final float[] M0(p001a0.k0 k0Var) {
        if (!(k0Var instanceof a0.k0.c)) {
            return null;
        }
        a0.k0.c cVar = (a0.k0.c) k0Var;
        return new float[]{Float.intBitsToFloat((int) (cVar.b().h() >> 32)), Float.intBitsToFloat((int) (cVar.b().h() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().i() >> 32)), Float.intBitsToFloat((int) (cVar.b().i() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().c() >> 32)), Float.intBitsToFloat((int) (cVar.b().c() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().b() >> 32)), Float.intBitsToFloat((int) (cVar.b().b() & 4294967295L))};
    }

    private final Region N0(p001a0.k0 k0Var) {
        if (!(k0Var instanceof a0.k0.a)) {
            return null;
        }
        a0.k0.a aVar = (a0.k0.a) k0Var;
        Region region = new Region(K0(aVar.a()));
        Region region2 = new Region();
        p001a0.o0 o0VarB = aVar.b();
        if (!(o0VarB instanceof p001a0.L)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        region2.setPath(((p001a0.L) o0VarB).j(), region);
        return region2;
    }

    private final RectF O0(p296v0.s sVar, Z.g gVar) {
        if (sVar == null) {
            return null;
        }
        Z.g gVarN = gVar.n(sVar.u());
        Z.g gVarK = sVar.k();
        Z.g gVarJ = gVarN.l(gVarK) ? gVarN.j(gVarK) : null;
        if (gVarJ == null) {
            return null;
        }
        AndroidComposeView androidComposeView = this.f22586d;
        float fE = gVarJ.e();
        long jZ = androidComposeView.z(Z.e.e((((long) Float.floatToRawIntBits(gVarJ.h())) & 4294967295L) | (((long) Float.floatToRawIntBits(fE)) << 32)));
        long jZ2 = this.f22586d.z(Z.e.e((((long) Float.floatToRawIntBits(gVarJ.f())) << 32) | (((long) Float.floatToRawIntBits(gVarJ.c())) & 4294967295L)));
        int i10 = (int) (jZ >> 32);
        int i11 = (int) (jZ2 >> 32);
        int i12 = (int) (jZ & 4294967295L);
        int i13 = (int) (jZ2 & 4294967295L);
        return new RectF(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13)), Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13)));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0099 A[LOOP:0: B:14:0x0047->B:27:0x0099, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x009c A[EDGE_INSN: B:33:0x009c->B:28:0x009c BREAK  A[LOOP:0: B:14:0x0047->B:27:0x0099], SYNTHETIC] */
    private final boolean P(AbstractC2869n abstractC2869n, boolean z10, int i10, long j10) {
        p296v0.B bL;
        if (Z.e.j(j10, Z.e.f19049b.b()) || (((9223372034707292159L & j10) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z10) {
            bL = p296v0.x.f44485a.L();
        } else {
            if (z10) {
                throw new Ma.n();
            }
            bL = p296v0.x.f44485a.l();
        }
        Object[] objArr = abstractC2869n.f41780c;
        long[] jArr = abstractC2869n.f41778a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128) {
                            p296v0.u uVar = (p296v0.u) objArr[(i11 << 3) + i13];
                            if (K0.q.b(uVar.a()).b(j10)) {
                                android.support.v4.media.session.b.a(p296v0.m.a(uVar.b().y(), bL));
                            }
                        }
                        j11 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i11 != length) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return false;
    }

    private final SpannableString P0(C3206d c3206d) {
        return (SpannableString) S0(F0.a.b(c3206d, this.f22586d.getDensity(), this.f22586d.getFontFamilyResolver(), this.f22578K), 100000);
    }

    private final void Q() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (j0()) {
                x0(this.f22586d.getSemanticsOwner().d(), this.f22580M);
            }
            Ma.D d10 = Ma.D.f10906a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                D0(b0());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    U0();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(C1728x c1728x, boolean z10) {
        c1728x.f22594l = c1728x.f22589g.getEnabledAccessibilityServiceList(-1);
    }

    private final boolean R(int i10) {
        if (!h0(i10)) {
            return false;
        }
        this.f22598p = Integer.MIN_VALUE;
        this.f22600r = null;
        this.f22586d.invalidate();
        A0(this, i10, 65536, null, null, 12, null);
        return true;
    }

    private final boolean R0(p296v0.s sVar, int i10, boolean z10, boolean z11) {
        int iA0;
        int i11;
        int iQ = sVar.q();
        Integer num = this.f22608z;
        if (num == null || iQ != num.intValue()) {
            this.f22607y = -1;
            this.f22608z = Integer.valueOf(sVar.q());
        }
        String strC0 = c0(sVar);
        boolean z12 = false;
        if (strC0 != null && strC0.length() != 0) {
            InterfaceC1695g interfaceC1695gD0 = d0(sVar, i10);
            if (interfaceC1695gD0 == null) {
                return false;
            }
            int iZ = Z(sVar);
            if (iZ == -1) {
                iZ = z10 ? 0 : strC0.length();
            }
            int[] iArrA = z10 ? interfaceC1695gD0.a(iZ) : interfaceC1695gD0.b(iZ);
            if (iArrA == null) {
                return false;
            }
            int i12 = iArrA[0];
            z12 = true;
            int i13 = iArrA[1];
            if (z11 && i0(sVar)) {
                iA0 = a0(sVar);
                if (iA0 == -1) {
                    iA0 = z10 ? i12 : i13;
                }
                i11 = z10 ? i13 : i12;
            } else {
                iA0 = z10 ? i13 : i12;
                i11 = iA0;
            }
            this.f22571D = new f(sVar, z10 ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER : IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, i10, i12, i13, SystemClock.uptimeMillis());
            G0(sVar, iA0, i11, true);
        }
        return z12;
    }

    private final AccessibilityEvent S(int i10, int i11) {
        p296v0.u uVar;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.f22586d.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.f22586d, i10);
        if (j0() && (uVar = (p296v0.u) b0().b(i10)) != null) {
            p296v0.l lVarY = uVar.b().y();
            p296v0.x xVar = p296v0.x.f44485a;
            accessibilityEventObtain.setPassword(lVarY.n(xVar.y()));
            AbstractC2413b.b(accessibilityEventObtain, p026bb.n.c(p296v0.m.a(uVar.b().y(), xVar.r()), Boolean.TRUE));
        }
        return accessibilityEventObtain;
    }

    private final CharSequence S0(CharSequence charSequence, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (charSequence == null || charSequence.length() == 0 || charSequence.length() <= i10) {
            return charSequence;
        }
        int i11 = i10 - 1;
        if (Character.isHighSurrogate(charSequence.charAt(i11)) && Character.isLowSurrogate(charSequence.charAt(i10))) {
            i10 = i11;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i10);
        p026bb.n.e(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return charSequenceSubSequence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final p087g1.B T(int i10) {
        androidx.lifecycle.r rVarA;
        AbstractC1803k abstractC1803kY;
        AndroidComposeView.b viewTreeOwners = this.f22586d.getViewTreeOwners();
        if (((viewTreeOwners == null || (rVarA = viewTreeOwners.a()) == null || (abstractC1803kY = rVarA.y()) == null) ? null : abstractC1803kY.b()) == AbstractC1803k.b.DESTROYED) {
            return X();
        }
        p296v0.u uVar = (p296v0.u) b0().b(i10);
        if (uVar == null) {
            return X();
        }
        p296v0.s sVarB = uVar.b();
        boolean zC = p026bb.n.c(p296v0.m.a(sVarB.p(), p296v0.x.f44485a.r()), Boolean.TRUE);
        if (zC && !k0()) {
            return null;
        }
        p087g1.B bF0 = p087g1.B.f0();
        bF0.m0(zC);
        if (i10 == -1) {
            ViewParent parentForAccessibility = this.f22586d.getParentForAccessibility();
            bF0.R0(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
        } else {
            p296v0.s sVarT = sVarB.t();
            Integer numValueOf = sVarT != null ? Integer.valueOf(sVarT.q()) : null;
            if (numValueOf == null) {
                p156l0.a.c("semanticsNode " + i10 + " has null parent");
                throw new Ma.g();
            }
            int iIntValue = numValueOf.intValue();
            bF0.S0(this.f22586d, iIntValue != this.f22586d.getSemanticsOwner().d().q() ? iIntValue : -1);
        }
        bF0.b1(this.f22586d, i10);
        bF0.r0(M(uVar));
        r0(i10, bF0, sVarB);
        return bF0;
    }

    private final void T0(int i10) {
        int i11 = this.f22587e;
        if (i11 == i10) {
            return;
        }
        this.f22587e = i10;
        A0(this, i10, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, null, null, 12, null);
        A0(this, i11, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, null, null, 12, null);
    }

    private final p001a0.k0 U(p001a0.x0 x0Var, p296v0.s sVar) {
        return x0Var.a(K0.s.c(sVar.w()), sVar.r().getLayoutDirection(), this.f22586d.getDensity());
    }

    /* JADX WARN: Code duplicated, block: B:53:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0150 A[LOOP:2: B:39:0x00da->B:54:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0159 A[EDGE_INSN: B:64:0x0159->B:55:0x0159 BREAK  A[LOOP:2: B:39:0x00da->B:54:0x0150], SYNTHETIC] */
    private final void U0() {
        long j10;
        long j11;
        long j12;
        long j13;
        p296v0.l lVarB;
        p225q.G g10 = new p225q.G(0, 1, null);
        p225q.G g11 = this.f22573F;
        int[] iArr = g11.f41785b;
        long[] jArr = g11.f41784a;
        int length = jArr.length - 2;
        long j14 = 128;
        long j15 = 255;
        char c10 = 7;
        long j16 = -9187201950435737472L;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j17 = jArr[i10];
                int[] iArr2 = iArr;
                if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j17 & j15) < j14) {
                            j12 = j14;
                            int i13 = iArr2[(i10 << 3) + i12];
                            p296v0.u uVar = (p296v0.u) b0().b(i13);
                            p296v0.s sVarB = uVar != null ? uVar.b() : null;
                            if (sVarB != null) {
                                j13 = j15;
                                if (!sVarB.y().n(p296v0.x.f44485a.x())) {
                                }
                            } else {
                                j13 = j15;
                            }
                            g10.g(i13);
                            T0 t10 = (T0) this.f22579L.b(i13);
                            B0(i13, 32, (t10 == null || (lVarB = t10.b()) == null) ? null : (String) p296v0.m.a(lVarB, p296v0.x.f44485a.x()));
                        } else {
                            j12 = j14;
                            j13 = j15;
                        }
                        j17 >>= 8;
                        i12++;
                        j14 = j12;
                        j15 = j13;
                    }
                    j10 = j14;
                    j11 = j15;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    j10 = j14;
                    j11 = j15;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                iArr = iArr2;
                j14 = j10;
                j15 = j11;
            }
        } else {
            j10 = 128;
            j11 = 255;
        }
        this.f22573F.s(g10);
        this.f22579L.g();
        AbstractC2869n abstractC2869nB0 = b0();
        int[] iArr3 = abstractC2869nB0.f41779b;
        Object[] objArr = abstractC2869nB0.f41780c;
        long[] jArr2 = abstractC2869nB0.f41778a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i14 = 0;
            while (true) {
                long j18 = jArr2[i14];
                if ((((~j18) << c10) & j18 & j16) != j16) {
                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                    for (int i16 = 0; i16 < i15; i16++) {
                        if ((j18 & j11) < j10) {
                            int i17 = (i14 << 3) + i16;
                            int i18 = iArr3[i17];
                            p296v0.u uVar2 = (p296v0.u) objArr[i17];
                            p296v0.l lVarY = uVar2.b().y();
                            p296v0.x xVar = p296v0.x.f44485a;
                            if (lVarY.n(xVar.x()) && this.f22573F.g(i18)) {
                                B0(i18, 16, (String) uVar2.b().y().q(xVar.x()));
                            }
                            this.f22579L.q(i18, new T0(uVar2.b(), b0()));
                        }
                        j18 >>= 8;
                    }
                    if (i15 != 8) {
                        break;
                    }
                    if (i14 != length2) {
                        break;
                    }
                    i14++;
                    c10 = 7;
                    j16 = -9187201950435737472L;
                } else if (i14 != length2) {
                    break;
                    break;
                } else {
                    i14++;
                    c10 = 7;
                    j16 = -9187201950435737472L;
                }
            }
        }
        this.f22580M = new T0(this.f22586d.getSemanticsOwner().d(), b0());
    }

    private final AccessibilityEvent V(int i10, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventS = S(i10, 8192);
        if (num != null) {
            accessibilityEventS.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventS.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventS.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventS.getText().add(charSequence);
        }
        return accessibilityEventS;
    }

    private final p087g1.B X() {
        if (this.f22589g.isEnabled()) {
            return null;
        }
        return p087g1.B.f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(C1728x c1728x, boolean z10) {
        c1728x.f22594l = z10 ? c1728x.f22589g.getEnabledAccessibilityServiceList(-1) : AbstractC1199u.l();
    }

    private final int Z(p296v0.s sVar) {
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        return (lVarY.n(xVar.d()) || !sVar.y().n(xVar.H())) ? this.f22607y : p338y0.P0.g(((p338y0.P0) sVar.y().q(xVar.H())).n());
    }

    private final int a0(p296v0.s sVar) {
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        return (lVarY.n(xVar.d()) || !sVar.y().n(xVar.H())) ? this.f22607y : p338y0.P0.k(((p338y0.P0) sVar.y().q(xVar.H())).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC2869n b0() {
        if (this.f22570C) {
            this.f22570C = false;
            this.f22572E = p296v0.w.a(this.f22586d.getSemanticsOwner(), -1);
            if (j0()) {
                AbstractC1730y.w(this.f22572E, this.f22574G, this.f22575H, this.f22586d.getContext().getResources());
            }
        }
        return this.f22572E;
    }

    private final String c0(p296v0.s sVar) {
        C3206d c3206d;
        if (sVar == null) {
            return null;
        }
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        if (lVarY.n(xVar.d())) {
            return M0.a.d((List) sVar.y().q(xVar.d()), ",", null, null, 0, null, null, 62, null);
        }
        if (sVar.y().n(xVar.g())) {
            C3206d c3206dE0 = e0(sVar.y());
            if (c3206dE0 != null) {
                return c3206dE0.i();
            }
            return null;
        }
        List list = (List) p296v0.m.a(sVar.y(), xVar.G());
        if (list == null || (c3206d = (C3206d) AbstractC1199u.l0(list)) == null) {
            return null;
        }
        return c3206d.i();
    }

    private final InterfaceC1695g d0(p296v0.s sVar, int i10) {
        String strC0;
        p338y0.N0 n0C;
        if (sVar == null || (strC0 = c0(sVar)) == null || strC0.length() == 0) {
            return null;
        }
        if (i10 == 1) {
            C1687c c1687cA = C1687c.f22377d.a(this.f22586d.getContext().getResources().getConfiguration().locale);
            c1687cA.e(strC0);
            return c1687cA;
        }
        if (i10 == 2) {
            C1697h c1697hA = C1697h.f22417d.a(this.f22586d.getContext().getResources().getConfiguration().locale);
            c1697hA.e(strC0);
            return c1697hA;
        }
        if (i10 != 4) {
            if (i10 == 8) {
                C1693f c1693fA = C1693f.f22407c.a();
                c1693fA.e(strC0);
                return c1693fA;
            }
            if (i10 != 16) {
                return null;
            }
        }
        if (!sVar.y().n(p296v0.k.f44418a.i()) || (n0C = U0.c(sVar.y())) == null) {
            return null;
        }
        if (i10 == 4) {
            C1689d c1689dA = C1689d.f22384d.a();
            c1689dA.j(strC0, n0C);
            return c1689dA;
        }
        C1691e c1691eA = C1691e.f22391f.a();
        c1691eA.j(strC0, n0C, sVar);
        return c1691eA;
    }

    private final C3206d e0(p296v0.l lVar) {
        return (C3206d) p296v0.m.a(lVar, p296v0.x.f44485a.g());
    }

    private final boolean h0(int i10) {
        return this.f22598p == i10;
    }

    private final boolean i0(p296v0.s sVar) {
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        return !lVarY.n(xVar.d()) && sVar.y().n(xVar.g());
    }

    private final boolean k0() {
        Boolean bool = this.f22595m;
        if (p026bb.n.c(bool, Boolean.TRUE)) {
            return true;
        }
        if (p026bb.n.c(bool, Boolean.FALSE)) {
            return false;
        }
        return AbstractC2414c.b(this.f22589g);
    }

    private final boolean l0() {
        if (this.f22590h) {
            return true;
        }
        return this.f22589g.isEnabled() && this.f22589g.isTouchExplorationEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(p198o0.I i10) {
        if (this.f22568A.add(i10)) {
            this.f22569B.d(Ma.D.f10906a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x01a7 -> B:100:0x01a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:100:0x01a8
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final boolean p0(int r13, int r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instruction units count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.C1728x.p0(int, int, android.os.Bundle):boolean");
    }

    private static final float q0(float f10, float f11) {
        if (Math.signum(f10) == Math.signum(f11)) {
            return Math.abs(f10) < Math.abs(f11) ? f10 : f11;
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0382  */
    /* JADX WARN: Code duplicated, block: B:238:0x05e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x05e4 A[LOOP:2: B:224:0x0598->B:239:0x05e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:323:0x05e9 A[EDGE_INSN: B:323:0x05e9->B:240:0x05e9 BREAK  A[LOOP:2: B:224:0x0598->B:239:0x05e4], SYNTHETIC] */
    private final void r0(int i10, p087g1.B b10, p296v0.s sVar) {
        View viewD;
        String strA;
        boolean z10;
        boolean zBooleanValue;
        p296v0.s sVarB;
        p296v0.l lVarP;
        Resources resources = this.f22586d.getContext().getResources();
        b10.u0("android.view.View");
        p296v0.l lVarY = sVar.y();
        p296v0.x xVar = p296v0.x.f44485a;
        if (lVarY.n(xVar.g())) {
            b10.u0("android.widget.EditText");
        }
        if (sVar.y().n(xVar.G())) {
            b10.u0("android.widget.TextView");
        }
        C3040g c3040g = (C3040g) p296v0.m.a(sVar.y(), xVar.A());
        if (c3040g != null) {
            c3040g.p();
            if (sVar.z() || sVar.v().isEmpty()) {
                C3040g.a aVar = C3040g.f44400b;
                if (C3040g.m(c3040g.p(), aVar.h())) {
                    b10.V0(resources.getString(T.k.f16532m));
                } else if (C3040g.m(c3040g.p(), aVar.g())) {
                    b10.V0(resources.getString(T.k.f16531l));
                } else {
                    String strE = U0.e(c3040g.p());
                    if (!C3040g.m(c3040g.p(), aVar.e()) || sVar.C() || sVar.y().B()) {
                        b10.u0(strE);
                    }
                }
            }
            Ma.D d10 = Ma.D.f10906a;
        }
        b10.P0(this.f22586d.getContext().getPackageName());
        b10.I0(p296v0.w.d(sVar));
        boolean zK0 = k0();
        List listV = sVar.v();
        int size = listV.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            p296v0.s sVar2 = (p296v0.s) listV.get(i12);
            if (b0().a(sVar2.q())) {
                android.support.v4.media.session.b.a(this.f22586d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(sVar2.s()));
                if (sVar2.q() != -1) {
                    p296v0.u uVar = (p296v0.u) b0().b(sVar2.q());
                    boolean zC = (uVar == null || (sVarB = uVar.b()) == null || (lVarP = sVarB.p()) == null) ? false : p026bb.n.c(p296v0.m.a(lVarP, p296v0.x.f44485a.r()), Boolean.TRUE);
                    if (zK0 || !zC) {
                        b10.d(this.f22586d, sVar2.q());
                    }
                    this.f22582O.p(sVar2.q(), i11);
                    i11++;
                }
            }
        }
        boolean z11 = true;
        if (i10 == this.f22598p) {
            b10.n0(true);
            b10.b(g1.B.a.f35635l);
        } else {
            b10.n0(false);
            b10.b(g1.B.a.f35634k);
        }
        J0(sVar, b10);
        H0(sVar, b10);
        b10.c1(AbstractC1730y.r(sVar, resources));
        b10.s0(AbstractC1730y.q(sVar));
        p296v0.l lVarY2 = sVar.y();
        p296v0.x xVar2 = p296v0.x.f44485a;
        p324x0.a aVar2 = (p324x0.a) p296v0.m.a(lVarY2, xVar2.J());
        if (aVar2 != null) {
            if (aVar2 == p324x0.a.On) {
                b10.t0(true);
            } else if (aVar2 == p324x0.a.Off) {
                b10.t0(false);
            }
            Ma.D d11 = Ma.D.f10906a;
        }
        Boolean bool = (Boolean) p296v0.m.a(sVar.y(), xVar2.C());
        if (bool != null) {
            boolean zBooleanValue2 = bool.booleanValue();
            if (c3040g == null ? false : C3040g.m(c3040g.p(), C3040g.f44400b.h())) {
                b10.Y0(zBooleanValue2);
            } else {
                b10.t0(zBooleanValue2);
            }
            Ma.D d12 = Ma.D.f10906a;
        }
        if (!sVar.y().B() || sVar.v().isEmpty()) {
            List list = (List) p296v0.m.a(sVar.y(), xVar2.d());
            b10.y0(list != null ? (String) AbstractC1199u.l0(list) : null);
        }
        String str = (String) p296v0.m.a(sVar.y(), xVar2.F());
        if (str != null) {
            p296v0.s sVarT = sVar;
            while (true) {
                if (sVarT == null) {
                    zBooleanValue = false;
                    break;
                }
                p296v0.l lVarY3 = sVarT.y();
                p296v0.y yVar = p296v0.y.f44525a;
                if (lVarY3.n(yVar.b())) {
                    zBooleanValue = ((Boolean) sVarT.y().q(yVar.b())).booleanValue();
                    break;
                }
                sVarT = sVarT.t();
            }
            if (zBooleanValue) {
                b10.j1(str);
            }
        }
        p296v0.l lVarY4 = sVar.y();
        p296v0.x xVar3 = p296v0.x.f44485a;
        if (((Ma.D) p296v0.m.a(lVarY4, xVar3.j())) != null) {
            b10.G0(true);
            Ma.D d13 = Ma.D.f10906a;
        }
        if (i10 != -1) {
            int iE = this.f22582O.e(sVar.q(), -1);
            if (iE != -1) {
                b10.A0(iE);
                Ma.D d14 = Ma.D.f10906a;
            } else {
                Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
            }
        }
        b10.T0(sVar.y().n(xVar3.y()));
        b10.B0(sVar.y().n(xVar3.q()));
        Integer num = (Integer) p296v0.m.a(sVar.y(), xVar3.w());
        b10.N0(num != null ? num.intValue() : -1);
        b10.C0(AbstractC1730y.n(sVar));
        b10.E0(sVar.y().n(xVar3.i()));
        if (b10.T()) {
            b10.F0(((Boolean) sVar.y().q(xVar3.i())).booleanValue());
            if (b10.U()) {
                b10.a(2);
                this.f22599q = i10;
            } else {
                b10.a(1);
            }
        }
        b10.k1(!p296v0.w.c(sVar));
        C3037d c3037d = (C3037d) p296v0.m.a(sVar.y(), xVar3.v());
        if (c3037d != null) {
            int i13 = c3037d.i();
            C3037d.a aVar3 = C3037d.f44390b;
            b10.L0((!C3037d.f(i13, aVar3.b()) && C3037d.f(i13, aVar3.a())) ? 2 : 1);
            Ma.D d15 = Ma.D.f10906a;
        }
        b10.v0(false);
        p296v0.l lVarY5 = sVar.y();
        p296v0.k kVar = p296v0.k.f44418a;
        C3034a c3034a = (C3034a) p296v0.m.a(lVarY5, kVar.k());
        if (c3034a != null) {
            boolean zC2 = p026bb.n.c(p296v0.m.a(sVar.y(), xVar3.C()), Boolean.TRUE);
            C3040g.a aVar4 = C3040g.f44400b;
            if (c3040g == null ? false : C3040g.m(c3040g.p(), aVar4.h())) {
                z10 = true;
            } else if (c3040g == null ? false : C3040g.m(c3040g.p(), aVar4.f())) {
                z10 = true;
            } else {
                z10 = false;
            }
            b10.v0(!z10 || (z10 && !zC2));
            if (AbstractC1730y.n(sVar) && b10.P()) {
                b10.b(new g1.B.a(16, c3034a.b()));
            }
            Ma.D d16 = Ma.D.f10906a;
        }
        b10.M0(false);
        C3034a c3034a2 = (C3034a) p296v0.m.a(sVar.y(), kVar.m());
        if (c3034a2 != null) {
            b10.M0(true);
            if (AbstractC1730y.n(sVar)) {
                b10.b(new g1.B.a(32, c3034a2.b()));
            }
            Ma.D d17 = Ma.D.f10906a;
        }
        C3034a c3034a3 = (C3034a) p296v0.m.a(sVar.y(), kVar.c());
        if (c3034a3 != null) {
            b10.b(new g1.B.a(16384, c3034a3.b()));
            Ma.D d18 = Ma.D.f10906a;
        }
        if (AbstractC1730y.n(sVar)) {
            C3034a c3034a4 = (C3034a) p296v0.m.a(sVar.y(), kVar.x());
            if (c3034a4 != null) {
                b10.b(new g1.B.a(2097152, c3034a4.b()));
                Ma.D d19 = Ma.D.f10906a;
            }
            C3034a c3034a5 = (C3034a) p296v0.m.a(sVar.y(), kVar.l());
            if (c3034a5 != null) {
                b10.b(new g1.B.a(R.id.accessibilityActionImeEnter, c3034a5.b()));
                Ma.D d20 = Ma.D.f10906a;
            }
            C3034a c3034a6 = (C3034a) p296v0.m.a(sVar.y(), kVar.e());
            if (c3034a6 != null) {
                b10.b(new g1.B.a(65536, c3034a6.b()));
                Ma.D d21 = Ma.D.f10906a;
            }
            C3034a c3034a7 = (C3034a) p296v0.m.a(sVar.y(), kVar.r());
            if (c3034a7 != null) {
                if (b10.U() && this.f22586d.getClipboardManager().a()) {
                    b10.b(new g1.B.a(32768, c3034a7.b()));
                }
                Ma.D d22 = Ma.D.f10906a;
            }
        }
        String strC0 = c0(sVar);
        if (!(strC0 == null || strC0.length() == 0)) {
            b10.e1(a0(sVar), Z(sVar));
            C3034a c3034a8 = (C3034a) p296v0.m.a(sVar.y(), kVar.w());
            b10.b(new g1.B.a(131072, c3034a8 != null ? c3034a8.b() : null));
            b10.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
            b10.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
            b10.O0(11);
            List list2 = (List) p296v0.m.a(sVar.y(), xVar3.d());
            if ((list2 == null || list2.isEmpty()) && sVar.y().n(kVar.i()) && !AbstractC1730y.o(sVar)) {
                b10.O0(b10.z() | 20);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("androidx.compose.ui.semantics.id");
            CharSequence charSequenceF = b10.F();
            if (!(charSequenceF == null || charSequenceF.length() == 0) && sVar.y().n(kVar.i())) {
                arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
            }
            if (sVar.y().n(xVar3.F())) {
                arrayList.add("androidx.compose.ui.semantics.testTag");
            }
            if (sVar.y().n(xVar3.D())) {
                arrayList.add("androidx.compose.ui.semantics.shapeType");
                arrayList.add("androidx.compose.ui.semantics.shapeRect");
                arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                arrayList.add("androidx.compose.ui.semantics.shapeRegion");
            }
            p225q.b0 b0VarR = sVar.y().r();
            if (b0VarR != null) {
                Object[] objArr = b0VarR.f41724b;
                long[] jArr = b0VarR.f41723a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j10 = jArr[i14];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i15 = 8 - ((~(i14 - length)) >>> 31);
                            int i16 = 0;
                            while (i16 < i15) {
                                if (((j10 & 255) < 128 ? z11 : false) && (strA = ((p296v0.B) objArr[(i14 << 3) + i16]).a()) != null) {
                                    arrayList.add(strA);
                                    Ma.D d23 = Ma.D.f10906a;
                                }
                                j10 >>= 8;
                                i16++;
                                z11 = true;
                            }
                            if (i15 != 8) {
                                break;
                            }
                            if (i14 != length) {
                                break;
                            }
                            i14++;
                            z11 = true;
                        } else if (i14 != length) {
                            break;
                            break;
                        } else {
                            i14++;
                            z11 = true;
                        }
                    }
                }
                Ma.D d24 = Ma.D.f10906a;
            }
            b10.o0(arrayList);
        }
        p296v0.l lVarY6 = sVar.y();
        p296v0.x xVar4 = p296v0.x.f44485a;
        C3039f c3039f = (C3039f) p296v0.m.a(lVarY6, xVar4.z());
        if (c3039f != null) {
            p296v0.l lVarY7 = sVar.y();
            p296v0.k kVar2 = p296v0.k.f44418a;
            if (lVarY7.n(kVar2.v())) {
                b10.u0("android.widget.SeekBar");
            } else {
                b10.u0("android.widget.ProgressBar");
            }
            if (c3039f != C3039f.f44395d.a()) {
                b10.U0(g1.B.g.d(1, ((Number) c3039f.c().b()).floatValue(), ((Number) c3039f.c().a()).floatValue(), c3039f.b()));
            }
            if (sVar.y().n(kVar2.v()) && AbstractC1730y.n(sVar)) {
                if (c3039f.b() < p111hb.g.d(((Number) c3039f.c().a()).floatValue(), ((Number) c3039f.c().b()).floatValue())) {
                    b10.b(g1.B.a.f35640q);
                }
                if (c3039f.b() > p111hb.g.h(((Number) c3039f.c().b()).floatValue(), ((Number) c3039f.c().a()).floatValue())) {
                    b10.b(g1.B.a.f35641r);
                }
            }
        }
        int i17 = Build.VERSION.SDK_INT;
        b.a(b10, sVar);
        p212p0.a.b(sVar, b10);
        p212p0.a.c(sVar, b10);
        android.support.v4.media.session.b.a(p296v0.m.a(sVar.y(), xVar4.l()));
        p296v0.l lVarY8 = sVar.y();
        p296v0.k kVar3 = p296v0.k.f44418a;
        android.support.v4.media.session.b.a(p296v0.m.a(sVar.y(), xVar4.L()));
        if (i17 >= 29) {
            c.a(b10, sVar);
        }
        b10.Q0((CharSequence) p296v0.m.a(sVar.y(), xVar4.x()));
        if (AbstractC1730y.n(sVar)) {
            C3034a c3034a9 = (C3034a) p296v0.m.a(sVar.y(), kVar3.g());
            if (c3034a9 != null) {
                b10.b(new g1.B.a(262144, c3034a9.b()));
                Ma.D d25 = Ma.D.f10906a;
            }
            C3034a c3034a10 = (C3034a) p296v0.m.a(sVar.y(), kVar3.b());
            if (c3034a10 != null) {
                b10.b(new g1.B.a(524288, c3034a10.b()));
                Ma.D d26 = Ma.D.f10906a;
            }
            C3034a c3034a11 = (C3034a) p296v0.m.a(sVar.y(), kVar3.f());
            if (c3034a11 != null) {
                b10.b(new g1.B.a(1048576, c3034a11.b()));
                Ma.D d27 = Ma.D.f10906a;
            }
            if (sVar.y().n(kVar3.d())) {
                List list3 = (List) sVar.y().q(kVar3.d());
                int size2 = list3.size();
                AbstractC2867l abstractC2867l = f22567U;
                if (size2 >= abstractC2867l.f41776b) {
                    throw new IllegalStateException("Can't have more than " + abstractC2867l.f41776b + " custom actions for one widget");
                }
                p225q.g0 g0Var = new p225q.g0(0, 1, null);
                p225q.K kB = p225q.T.b();
                if (this.f22606x.f(i10)) {
                    p225q.K k10 = (p225q.K) this.f22606x.g(i10);
                    p225q.E e10 = new p225q.E(0, 1, null);
                    int[] iArr = abstractC2867l.f41775a;
                    int i18 = abstractC2867l.f41776b;
                    for (int i19 = 0; i19 < i18; i19++) {
                        e10.f(iArr[i19]);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (list3.size() > 0) {
                        android.support.v4.media.session.b.a(list3.get(0));
                        p026bb.n.d(k10);
                        throw null;
                    }
                    if (arrayList2.size() > 0) {
                        android.support.v4.media.session.b.a(arrayList2.get(0));
                        e10.b(0);
                        throw null;
                    }
                } else if (list3.size() > 0) {
                    android.support.v4.media.session.b.a(list3.get(0));
                    abstractC2867l.b(0);
                    throw null;
                }
                this.f22605w.k(i10, g0Var);
                this.f22606x.k(i10, kB);
            }
        }
        b10.W0(AbstractC1730y.u(sVar, resources));
        int iE2 = this.f22574G.e(i10, -1);
        if (iE2 != -1) {
            View viewD2 = U0.d(this.f22586d.getAndroidViewsHandler$ui_release(), iE2);
            if (viewD2 != null) {
                b10.h1(viewD2);
            } else {
                b10.i1(this.f22586d, iE2);
            }
            L(i10, b10, this.f22576I, null);
        }
        int iE3 = this.f22575H.e(i10, -1);
        if (iE3 != -1 && (viewD = U0.d(this.f22586d.getAndroidViewsHandler$ui_release(), iE3)) != null) {
            b10.g1(viewD);
            L(i10, b10, this.f22577J, null);
        }
        String str2 = (String) p296v0.m.a(sVar.y(), p296v0.y.f44525a.a());
        if (str2 != null) {
            b10.u0(str2);
            Ma.D d28 = Ma.D.f10906a;
        }
    }

    private final boolean s0(int i10, List list) {
        boolean z10;
        S0 s0A = U0.a(list, i10);
        if (s0A != null) {
            z10 = false;
        } else {
            S0 s10 = new S0(i10, this.f22584Q, null, null, null, null);
            z10 = true;
            s0A = s10;
        }
        this.f22584Q.add(s0A);
        return z10;
    }

    private final boolean t0(int i10) {
        if (!l0() || h0(i10)) {
            return false;
        }
        int i11 = this.f22598p;
        if (i11 != Integer.MIN_VALUE) {
            A0(this, i11, 65536, null, null, 12, null);
        }
        this.f22598p = i10;
        this.f22586d.invalidate();
        A0(this, i10, 32768, null, null, 12, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u0(S0 s10) {
        if (s10.y0()) {
            this.f22586d.getSnapshotObserver().h(s10, this.f22585R, new i(s10, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(C1728x c1728x) {
        Trace.beginSection("measureAndLayout");
        try {
            p198o0.n0.y(c1728x.f22586d, false, 1, null);
            Ma.D d10 = Ma.D.f10906a;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                c1728x.Q();
                Trace.endSection();
                c1728x.f22581N = false;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int w0(int i10) {
        if (i10 == this.f22586d.getSemanticsOwner().d().q()) {
            return -1;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0094 A[LOOP:1: B:15:0x0054->B:28:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0097 A[EDGE_INSN: B:44:0x0097->B:29:0x0097 BREAK  A[LOOP:1: B:15:0x0054->B:28:0x0094], SYNTHETIC] */
    private final void x0(p296v0.s sVar, T0 t10) {
        p225q.G gB = AbstractC2872q.b();
        List listV = sVar.v();
        int size = listV.size();
        for (int i10 = 0; i10 < size; i10++) {
            p296v0.s sVar2 = (p296v0.s) listV.get(i10);
            if (b0().a(sVar2.q())) {
                if (!t10.a().a(sVar2.q())) {
                    m0(sVar.s());
                    return;
                }
                gB.g(sVar2.q());
            }
        }
        p225q.G gA = t10.a();
        int[] iArr = gA.f41785b;
        long[] jArr = gA.f41784a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128 && !gB.a(iArr[(i11 << 3) + i13])) {
                            m0(sVar.s());
                            return;
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    } else if (i11 != length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
        List listV2 = sVar.v();
        int size2 = listV2.size();
        for (int i14 = 0; i14 < size2; i14++) {
            p296v0.s sVar3 = (p296v0.s) listV2.get(i14);
            T0 t11 = (T0) this.f22579L.b(sVar3.q());
            if (t11 != null && b0().a(sVar3.q())) {
                x0(sVar3, t11);
            }
        }
    }

    private final boolean y0(AccessibilityEvent accessibilityEvent) {
        if (!j0()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f22602t = true;
        }
        try {
            return ((Boolean) this.f22588f.c(accessibilityEvent)).booleanValue();
        } finally {
            this.f22602t = false;
        }
    }

    private final boolean z0(int i10, int i11, Integer num, List list) {
        if (i10 == Integer.MIN_VALUE || !j0()) {
            return false;
        }
        AccessibilityEvent accessibilityEventS = S(i10, i11);
        if (num != null) {
            accessibilityEventS.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventS.setContentDescription(M0.a.d(list, ",", null, null, 0, null, null, 62, null));
        }
        return y0(accessibilityEventS);
    }

    public final void I0(long j10) {
        this.f22591i = j10;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[Catch: all -> 0x0036, LOOP:0: B:33:0x0084->B:34:0x0086, LOOP_END, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c2, code lost:
    
        if (p336xc.Y.a(r7, r0) == r1) goto L40;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c2 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N(Qa.e r11) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.C1728x.N(Qa.e):java.lang.Object");
    }

    public final boolean O(boolean z10, int i10, long j10) {
        if (p026bb.n.c(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return P(b0(), z10, i10, j10);
        }
        return false;
    }

    public final boolean W(MotionEvent motionEvent) {
        if (!l0()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iG0 = g0(motionEvent.getX(), motionEvent.getY());
            boolean zDispatchGenericMotionEvent = this.f22586d.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
            T0(iG0);
            if (iG0 == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.f22587e == Integer.MIN_VALUE) {
            return this.f22586d.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
        }
        T0(Integer.MIN_VALUE);
        return true;
    }

    @Override // androidx.core.view.C1734a
    public p087g1.C b(View view) {
        return this.f22597o;
    }

    public final AndroidComposeView f0() {
        return this.f22586d;
    }

    public final int g0(float f10, float f11) {
        p198o0.n0.y(this.f22586d, false, 1, null);
        C2714w c2714w = new C2714w();
        p198o0.I.J0(this.f22586d.getRoot(), Z.e.e((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32)), c2714w, 0, false, 12, null);
        for (int iN = AbstractC1199u.n(c2714w); -1 < iN; iN--) {
            p198o0.I iL = AbstractC2703k.l(c2714w.get(iN));
            android.support.v4.media.session.b.a(this.f22586d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(iL));
            if (iL.q0().p(AbstractC2695f0.a(8))) {
                int iW0 = w0(iL.w());
                p296v0.s sVarA = p296v0.t.a(iL, false);
                if (p296v0.w.d(sVarA) && !sVarA.p().n(p296v0.x.f44485a.u())) {
                    return iW0;
                }
            }
        }
        return Integer.MIN_VALUE;
    }

    public final boolean j0() {
        if (this.f22590h) {
            return true;
        }
        return this.f22589g.isEnabled() && !this.f22594l.isEmpty();
    }

    public final void n0(p198o0.I i10) {
        this.f22570C = true;
        if (j0()) {
            m0(i10);
        }
    }

    public final void o0() {
        this.f22570C = true;
        if (!j0() || this.f22581N) {
            return;
        }
        this.f22581N = true;
        this.f22596n.post(this.f22583P);
    }
}
