package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class D0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D0 f23353b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f23354a;

    private static class d extends c {
        d() {
        }

        @Override // androidx.core.view.D0.f
        void c(int i10, X0.b bVar) {
            this.f23362c.setInsets(o.a(i10), bVar.f());
        }

        d(D0 d10) {
            super(d10);
        }
    }

    private static class e extends d {
        e() {
        }

        @Override // androidx.core.view.D0.d, androidx.core.view.D0.f
        void c(int i10, X0.b bVar) {
            this.f23362c.setInsets(p.a(i10), bVar.f());
        }

        e(D0 d10) {
            super(d10);
        }
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D0 f23363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        X0.b[] f23364b;

        f() {
            this(new D0((D0) null));
        }

        protected final void a() {
            X0.b[] bVarArr = this.f23364b;
            if (bVarArr != null) {
                X0.b bVarF = bVarArr[n.d(1)];
                X0.b bVarF2 = this.f23364b[n.d(2)];
                if (bVarF2 == null) {
                    bVarF2 = this.f23363a.f(2);
                }
                if (bVarF == null) {
                    bVarF = this.f23363a.f(1);
                }
                g(X0.b.b(bVarF, bVarF2));
                X0.b bVar = this.f23364b[n.d(16)];
                if (bVar != null) {
                    f(bVar);
                }
                X0.b bVar2 = this.f23364b[n.d(32)];
                if (bVar2 != null) {
                    d(bVar2);
                }
                X0.b bVar3 = this.f23364b[n.d(64)];
                if (bVar3 != null) {
                    h(bVar3);
                }
            }
        }

        abstract D0 b();

        void c(int i10, X0.b bVar) {
            if (this.f23364b == null) {
                this.f23364b = new X0.b[10];
            }
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f23364b[n.d(i11)] = bVar;
                }
            }
        }

        abstract void e(X0.b bVar);

        abstract void g(X0.b bVar);

        f(D0 d10) {
            this.f23363a = d10;
        }

        void d(X0.b bVar) {
        }

        void f(X0.b bVar) {
        }

        void h(X0.b bVar) {
        }
    }

    private static class i extends h {
        i(D0 d10, WindowInsets windowInsets) {
            super(d10, windowInsets);
        }

        @Override // androidx.core.view.D0.m
        D0 a() {
            return D0.y(this.f23370c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.D0.g, androidx.core.view.D0.m
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f23370c, iVar.f23370c) && Objects.equals(this.f23374g, iVar.f23374g) && g.C(this.f23375h, iVar.f23375h);
        }

        @Override // androidx.core.view.D0.m
        r f() {
            return r.g(this.f23370c.getDisplayCutout());
        }

        @Override // androidx.core.view.D0.m
        public int hashCode() {
            return this.f23370c.hashCode();
        }

        i(D0 d10, i iVar) {
            super(d10, iVar);
        }
    }

    private static class k extends j {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final D0 f23380r = D0.y(WindowInsets.CONSUMED);

        k(D0 d10, WindowInsets windowInsets) {
            super(d10, windowInsets);
        }

        @Override // androidx.core.view.D0.g, androidx.core.view.D0.m
        final void d(View view) {
        }

        @Override // androidx.core.view.D0.g, androidx.core.view.D0.m
        public X0.b g(int i10) {
            return X0.b.e(this.f23370c.getInsets(o.a(i10)));
        }

        @Override // androidx.core.view.D0.g, androidx.core.view.D0.m
        public X0.b h(int i10) {
            return X0.b.e(this.f23370c.getInsetsIgnoringVisibility(o.a(i10)));
        }

        @Override // androidx.core.view.D0.g, androidx.core.view.D0.m
        public boolean q(int i10) {
            return this.f23370c.isVisible(o.a(i10));
        }

        k(D0 d10, k kVar) {
            super(d10, kVar);
        }
    }

    private static class l extends k {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final D0 f23381s = D0.y(WindowInsets.CONSUMED);

        l(D0 d10, WindowInsets windowInsets) {
            super(d10, windowInsets);
        }

        @Override // androidx.core.view.D0.k, androidx.core.view.D0.g, androidx.core.view.D0.m
        public X0.b g(int i10) {
            return X0.b.e(this.f23370c.getInsets(p.a(i10)));
        }

        @Override // androidx.core.view.D0.k, androidx.core.view.D0.g, androidx.core.view.D0.m
        public X0.b h(int i10) {
            return X0.b.e(this.f23370c.getInsetsIgnoringVisibility(p.a(i10)));
        }

        @Override // androidx.core.view.D0.k, androidx.core.view.D0.g, androidx.core.view.D0.m
        public boolean q(int i10) {
            return this.f23370c.isVisible(p.a(i10));
        }

        l(D0 d10, l lVar) {
            super(d10, lVar);
        }
    }

    public static final class n {
        public static int a() {
            return 4;
        }

        public static int b() {
            return IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }

        public static int c() {
            return 8;
        }

        static int d(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            if (i10 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        public static int e() {
            return 32;
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 1;
        }

        public static int h() {
            return 519;
        }

        public static int i() {
            return 16;
        }

        public static int j() {
            return 64;
        }
    }

    private static final class o {
        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    private static final class p {
        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i12 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            f23353b = l.f23381s;
        } else if (i10 >= 30) {
            f23353b = k.f23380r;
        } else {
            f23353b = m.f23382b;
        }
    }

    private D0(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            this.f23354a = new l(this, windowInsets);
            return;
        }
        if (i10 >= 30) {
            this.f23354a = new k(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f23354a = new j(this, windowInsets);
        } else if (i10 >= 28) {
            this.f23354a = new i(this, windowInsets);
        } else {
            this.f23354a = new h(this, windowInsets);
        }
    }

    static X0.b o(X0.b bVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, bVar.f18409a - i10);
        int iMax2 = Math.max(0, bVar.f18410b - i11);
        int iMax3 = Math.max(0, bVar.f18411c - i12);
        int iMax4 = Math.max(0, bVar.f18412d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? bVar : X0.b.c(iMax, iMax2, iMax3, iMax4);
    }

    public static D0 y(WindowInsets windowInsets) {
        return z(windowInsets, null);
    }

    public static D0 z(WindowInsets windowInsets, View view) {
        D0 d10 = new D0((WindowInsets) p073f1.g.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            d10.u(AbstractC1735a0.G(view));
            d10.d(view.getRootView());
            d10.w(view.getWindowSystemUiVisibility());
        }
        return d10;
    }

    public D0 a() {
        return this.f23354a.a();
    }

    public D0 b() {
        return this.f23354a.b();
    }

    public D0 c() {
        return this.f23354a.c();
    }

    void d(View view) {
        this.f23354a.d(view);
    }

    public r e() {
        return this.f23354a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D0) {
            return p073f1.c.a(this.f23354a, ((D0) obj).f23354a);
        }
        return false;
    }

    public X0.b f(int i10) {
        return this.f23354a.g(i10);
    }

    public X0.b g(int i10) {
        return this.f23354a.h(i10);
    }

    public X0.b h() {
        return this.f23354a.j();
    }

    public int hashCode() {
        m mVar = this.f23354a;
        if (mVar == null) {
            return 0;
        }
        return mVar.hashCode();
    }

    public X0.b i() {
        return this.f23354a.k();
    }

    public int j() {
        return this.f23354a.l().f18412d;
    }

    public int k() {
        return this.f23354a.l().f18409a;
    }

    public int l() {
        return this.f23354a.l().f18411c;
    }

    public int m() {
        return this.f23354a.l().f18410b;
    }

    public D0 n(int i10, int i11, int i12, int i13) {
        return this.f23354a.n(i10, i11, i12, i13);
    }

    public boolean p() {
        return this.f23354a.o();
    }

    public boolean q(int i10) {
        return this.f23354a.q(i10);
    }

    public D0 r(int i10, int i11, int i12, int i13) {
        return new a(this).d(X0.b.c(i10, i11, i12, i13)).a();
    }

    void s(X0.b[] bVarArr) {
        this.f23354a.r(bVarArr);
    }

    void t(X0.b bVar) {
        this.f23354a.s(bVar);
    }

    void u(D0 d10) {
        this.f23354a.t(d10);
    }

    void v(X0.b bVar) {
        this.f23354a.u(bVar);
    }

    void w(int i10) {
        this.f23354a.v(i10);
    }

    public WindowInsets x() {
        m mVar = this.f23354a;
        if (mVar instanceof g) {
            return ((g) mVar).f23370c;
        }
        return null;
    }

    private static class b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Field f23356e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f23357f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static Constructor f23358g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f23359h = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsets f23360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private X0.b f23361d;

        b() {
            this.f23360c = i();
        }

        private static WindowInsets i() {
            if (!f23357f) {
                try {
                    f23356e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f23357f = true;
            }
            Field field = f23356e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f23359h) {
                try {
                    f23358g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f23359h = true;
            }
            Constructor constructor = f23358g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // androidx.core.view.D0.f
        D0 b() {
            a();
            D0 d0Y = D0.y(this.f23360c);
            d0Y.s(this.f23364b);
            d0Y.v(this.f23361d);
            return d0Y;
        }

        @Override // androidx.core.view.D0.f
        void e(X0.b bVar) {
            this.f23361d = bVar;
        }

        @Override // androidx.core.view.D0.f
        void g(X0.b bVar) {
            WindowInsets windowInsets = this.f23360c;
            if (windowInsets != null) {
                this.f23360c = windowInsets.replaceSystemWindowInsets(bVar.f18409a, bVar.f18410b, bVar.f18411c, bVar.f18412d);
            }
        }

        b(D0 d10) {
            super(d10);
            this.f23360c = d10.x();
        }
    }

    private static class c extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f23362c;

        c() {
            this.f23362c = p045d1.j.a();
        }

        @Override // androidx.core.view.D0.f
        D0 b() {
            a();
            D0 d0Y = D0.y(this.f23362c.build());
            d0Y.s(this.f23364b);
            return d0Y;
        }

        @Override // androidx.core.view.D0.f
        void d(X0.b bVar) {
            this.f23362c.setMandatorySystemGestureInsets(bVar.f());
        }

        @Override // androidx.core.view.D0.f
        void e(X0.b bVar) {
            this.f23362c.setStableInsets(bVar.f());
        }

        @Override // androidx.core.view.D0.f
        void f(X0.b bVar) {
            this.f23362c.setSystemGestureInsets(bVar.f());
        }

        @Override // androidx.core.view.D0.f
        void g(X0.b bVar) {
            this.f23362c.setSystemWindowInsets(bVar.f());
        }

        @Override // androidx.core.view.D0.f
        void h(X0.b bVar) {
            this.f23362c.setTappableElementInsets(bVar.f());
        }

        c(D0 d10) {
            WindowInsets.Builder builderA;
            super(d10);
            WindowInsets windowInsetsX = d10.x();
            if (windowInsetsX != null) {
                builderA = J0.a(windowInsetsX);
            } else {
                builderA = p045d1.j.a();
            }
            this.f23362c = builderA;
        }
    }

    private static class h extends g {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private X0.b f23376n;

        h(D0 d10, WindowInsets windowInsets) {
            super(d10, windowInsets);
            this.f23376n = null;
        }

        @Override // androidx.core.view.D0.m
        D0 b() {
            return D0.y(this.f23370c.consumeStableInsets());
        }

        @Override // androidx.core.view.D0.m
        D0 c() {
            return D0.y(this.f23370c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.D0.m
        final X0.b j() {
            if (this.f23376n == null) {
                this.f23376n = X0.b.c(this.f23370c.getStableInsetLeft(), this.f23370c.getStableInsetTop(), this.f23370c.getStableInsetRight(), this.f23370c.getStableInsetBottom());
            }
            return this.f23376n;
        }

        @Override // androidx.core.view.D0.m
        boolean o() {
            return this.f23370c.isConsumed();
        }

        @Override // androidx.core.view.D0.m
        public void u(X0.b bVar) {
            this.f23376n = bVar;
        }

        h(D0 d10, h hVar) {
            super(d10, hVar);
            this.f23376n = null;
            this.f23376n = hVar.f23376n;
        }
    }

    private static class g extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static boolean f23365i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static Method f23366j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static Class f23367k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static Field f23368l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static Field f23369m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f23370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private X0.b[] f23371d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private X0.b f23372e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private D0 f23373f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        X0.b f23374g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f23375h;

        g(D0 d10, WindowInsets windowInsets) {
            super(d10);
            this.f23372e = null;
            this.f23370c = windowInsets;
        }

        private static void B() {
            try {
                f23366j = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f23367k = cls;
                f23368l = cls.getDeclaredField("mVisibleInsets");
                f23369m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f23368l.setAccessible(true);
                f23369m.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f23365i = true;
        }

        static boolean C(int i10, int i11) {
            return (i10 & 6) == (i11 & 6);
        }

        private X0.b w(int i10, boolean z10) {
            X0.b bVarB = X0.b.f18408e;
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    bVarB = X0.b.b(bVarB, x(i11, z10));
                }
            }
            return bVarB;
        }

        private X0.b y() {
            D0 d10 = this.f23373f;
            return d10 != null ? d10.h() : X0.b.f18408e;
        }

        private X0.b z(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f23365i) {
                B();
            }
            Method method = f23366j;
            if (method != null && f23367k != null && f23368l != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f23368l.get(f23369m.get(objInvoke));
                    if (rect != null) {
                        return X0.b.d(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                }
            }
            return null;
        }

        protected boolean A(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !x(i10, false).equals(X0.b.f18408e);
        }

        @Override // androidx.core.view.D0.m
        void d(View view) {
            X0.b bVarZ = z(view);
            if (bVarZ == null) {
                bVarZ = X0.b.f18408e;
            }
            s(bVarZ);
        }

        @Override // androidx.core.view.D0.m
        void e(D0 d10) {
            d10.u(this.f23373f);
            d10.t(this.f23374g);
            d10.w(this.f23375h);
        }

        @Override // androidx.core.view.D0.m
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            g gVar = (g) obj;
            return Objects.equals(this.f23374g, gVar.f23374g) && C(this.f23375h, gVar.f23375h);
        }

        @Override // androidx.core.view.D0.m
        public X0.b g(int i10) {
            return w(i10, false);
        }

        @Override // androidx.core.view.D0.m
        public X0.b h(int i10) {
            return w(i10, true);
        }

        @Override // androidx.core.view.D0.m
        final X0.b l() {
            if (this.f23372e == null) {
                this.f23372e = X0.b.c(this.f23370c.getSystemWindowInsetLeft(), this.f23370c.getSystemWindowInsetTop(), this.f23370c.getSystemWindowInsetRight(), this.f23370c.getSystemWindowInsetBottom());
            }
            return this.f23372e;
        }

        @Override // androidx.core.view.D0.m
        D0 n(int i10, int i11, int i12, int i13) {
            a aVar = new a(D0.y(this.f23370c));
            aVar.d(D0.o(l(), i10, i11, i12, i13));
            aVar.c(D0.o(j(), i10, i11, i12, i13));
            return aVar.a();
        }

        @Override // androidx.core.view.D0.m
        boolean p() {
            return this.f23370c.isRound();
        }

        @Override // androidx.core.view.D0.m
        boolean q(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0 && !A(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.D0.m
        public void r(X0.b[] bVarArr) {
            this.f23371d = bVarArr;
        }

        @Override // androidx.core.view.D0.m
        void s(X0.b bVar) {
            this.f23374g = bVar;
        }

        @Override // androidx.core.view.D0.m
        void t(D0 d10) {
            this.f23373f = d10;
        }

        @Override // androidx.core.view.D0.m
        void v(int i10) {
            this.f23375h = i10;
        }

        protected X0.b x(int i10, boolean z10) {
            X0.b bVarH;
            int i11;
            if (i10 == 1) {
                if (z10) {
                    return X0.b.c(0, Math.max(y().f18410b, l().f18410b), 0, 0);
                }
                return (this.f23375h & 4) != 0 ? X0.b.f18408e : X0.b.c(0, l().f18410b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    X0.b bVarY = y();
                    X0.b bVarJ = j();
                    return X0.b.c(Math.max(bVarY.f18409a, bVarJ.f18409a), 0, Math.max(bVarY.f18411c, bVarJ.f18411c), Math.max(bVarY.f18412d, bVarJ.f18412d));
                }
                if ((this.f23375h & 2) != 0) {
                    return X0.b.f18408e;
                }
                X0.b bVarL = l();
                D0 d10 = this.f23373f;
                bVarH = d10 != null ? d10.h() : null;
                int iMin = bVarL.f18412d;
                if (bVarH != null) {
                    iMin = Math.min(iMin, bVarH.f18412d);
                }
                return X0.b.c(bVarL.f18409a, 0, bVarL.f18411c, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return k();
                }
                if (i10 == 32) {
                    return i();
                }
                if (i10 == 64) {
                    return m();
                }
                if (i10 != 128) {
                    return X0.b.f18408e;
                }
                D0 d11 = this.f23373f;
                r rVarE = d11 != null ? d11.e() : f();
                return rVarE != null ? X0.b.c(rVarE.c(), rVarE.e(), rVarE.d(), rVarE.b()) : X0.b.f18408e;
            }
            X0.b[] bVarArr = this.f23371d;
            bVarH = bVarArr != null ? bVarArr[n.d(8)] : null;
            if (bVarH != null) {
                return bVarH;
            }
            X0.b bVarL2 = l();
            X0.b bVarY2 = y();
            int i12 = bVarL2.f18412d;
            if (i12 > bVarY2.f18412d) {
                return X0.b.c(0, 0, 0, i12);
            }
            X0.b bVar = this.f23374g;
            return (bVar == null || bVar.equals(X0.b.f18408e) || (i11 = this.f23374g.f18412d) <= bVarY2.f18412d) ? X0.b.f18408e : X0.b.c(0, 0, 0, i11);
        }

        g(D0 d10, g gVar) {
            this(d10, new WindowInsets(gVar.f23370c));
        }
    }

    private static class j extends i {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private X0.b f23377o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private X0.b f23378p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private X0.b f23379q;

        j(D0 d10, WindowInsets windowInsets) {
            super(d10, windowInsets);
            this.f23377o = null;
            this.f23378p = null;
            this.f23379q = null;
        }

        @Override // androidx.core.view.D0.m
        X0.b i() {
            if (this.f23378p == null) {
                this.f23378p = X0.b.e(this.f23370c.getMandatorySystemGestureInsets());
            }
            return this.f23378p;
        }

        @Override // androidx.core.view.D0.m
        X0.b k() {
            if (this.f23377o == null) {
                this.f23377o = X0.b.e(this.f23370c.getSystemGestureInsets());
            }
            return this.f23377o;
        }

        @Override // androidx.core.view.D0.m
        X0.b m() {
            if (this.f23379q == null) {
                this.f23379q = X0.b.e(this.f23370c.getTappableElementInsets());
            }
            return this.f23379q;
        }

        @Override // androidx.core.view.D0.g, androidx.core.view.D0.m
        D0 n(int i10, int i11, int i12, int i13) {
            return D0.y(this.f23370c.inset(i10, i11, i12, i13));
        }

        j(D0 d10, j jVar) {
            super(d10, jVar);
            this.f23377o = null;
            this.f23378p = null;
            this.f23379q = null;
        }

        @Override // androidx.core.view.D0.h, androidx.core.view.D0.m
        public void u(X0.b bVar) {
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f23355a;

        public a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f23355a = new e();
                return;
            }
            if (i10 >= 30) {
                this.f23355a = new d();
            } else if (i10 >= 29) {
                this.f23355a = new c();
            } else {
                this.f23355a = new b();
            }
        }

        public D0 a() {
            return this.f23355a.b();
        }

        public a b(int i10, X0.b bVar) {
            this.f23355a.c(i10, bVar);
            return this;
        }

        public a c(X0.b bVar) {
            this.f23355a.e(bVar);
            return this;
        }

        public a d(X0.b bVar) {
            this.f23355a.g(bVar);
            return this;
        }

        public a(D0 d10) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f23355a = new e(d10);
                return;
            }
            if (i10 >= 30) {
                this.f23355a = new d(d10);
            } else if (i10 >= 29) {
                this.f23355a = new c(d10);
            } else {
                this.f23355a = new b(d10);
            }
        }
    }

    public D0(D0 d10) {
        if (d10 != null) {
            m mVar = d10.f23354a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34 && (mVar instanceof l)) {
                this.f23354a = new l(this, (l) mVar);
            } else if (i10 >= 30 && (mVar instanceof k)) {
                this.f23354a = new k(this, (k) mVar);
            } else if (i10 >= 29 && (mVar instanceof j)) {
                this.f23354a = new j(this, (j) mVar);
            } else if (i10 >= 28 && (mVar instanceof i)) {
                this.f23354a = new i(this, (i) mVar);
            } else if (mVar instanceof h) {
                this.f23354a = new h(this, (h) mVar);
            } else if (mVar instanceof g) {
                this.f23354a = new g(this, (g) mVar);
            } else {
                this.f23354a = new m(this);
            }
            mVar.e(this);
            return;
        }
        this.f23354a = new m(this);
    }

    private static class m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final D0 f23382b = new a().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final D0 f23383a;

        m(D0 d10) {
            this.f23383a = d10;
        }

        D0 a() {
            return this.f23383a;
        }

        D0 b() {
            return this.f23383a;
        }

        D0 c() {
            return this.f23383a;
        }

        void d(View view) {
        }

        void e(D0 d10) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return p() == mVar.p() && o() == mVar.o() && p073f1.c.a(l(), mVar.l()) && p073f1.c.a(j(), mVar.j()) && p073f1.c.a(f(), mVar.f());
        }

        r f() {
            return null;
        }

        X0.b g(int i10) {
            return X0.b.f18408e;
        }

        X0.b h(int i10) {
            if ((i10 & 8) == 0) {
                return X0.b.f18408e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return p073f1.c.b(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        X0.b i() {
            return l();
        }

        X0.b j() {
            return X0.b.f18408e;
        }

        X0.b k() {
            return l();
        }

        X0.b l() {
            return X0.b.f18408e;
        }

        X0.b m() {
            return l();
        }

        D0 n(int i10, int i11, int i12, int i13) {
            return f23382b;
        }

        boolean o() {
            return false;
        }

        boolean p() {
            return false;
        }

        boolean q(int i10) {
            return true;
        }

        void t(D0 d10) {
        }

        void v(int i10) {
        }

        public void r(X0.b[] bVarArr) {
        }

        void s(X0.b bVar) {
        }

        public void u(X0.b bVar) {
        }
    }
}
