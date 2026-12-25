package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.core.view.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1765p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f23486a;

    /* JADX INFO: renamed from: androidx.core.view.p0$b */
    public static abstract class b {
        public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
        public static final int DISPATCH_MODE_STOP = 0;
        D0 mDispachedInsets;
        private final int mDispatchMode;

        public b(int i10) {
            this.mDispatchMode = i10;
        }

        public final int getDispatchMode() {
            return this.mDispatchMode;
        }

        public void onEnd(C1765p0 c1765p0) {
        }

        public void onPrepare(C1765p0 c1765p0) {
        }

        public abstract D0 onProgress(D0 d10, List list);

        public a onStart(C1765p0 c1765p0, a aVar) {
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.p0$c */
    private static class c extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f23489f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f23490g = new p325x1.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Interpolator f23491h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Interpolator f23492i = new AccelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: androidx.core.view.p0$c$a */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f23493a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private D0 f23494b;

            /* JADX INFO: renamed from: androidx.core.view.p0$c$a$a, reason: collision with other inner class name */
            class C0321a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C1765p0 f23495a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ D0 f23496b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ D0 f23497c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f23498d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f23499e;

                C0321a(C1765p0 c1765p0, D0 d10, D0 d11, int i10, View view) {
                    this.f23495a = c1765p0;
                    this.f23496b = d10;
                    this.f23497c = d11;
                    this.f23498d = i10;
                    this.f23499e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f23495a.f(valueAnimator.getAnimatedFraction());
                    c.l(this.f23499e, c.p(this.f23496b, this.f23497c, this.f23495a.c(), this.f23498d), Collections.singletonList(this.f23495a));
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.p0$c$a$b */
            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C1765p0 f23501a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f23502b;

                b(C1765p0 c1765p0, View view) {
                    this.f23501a = c1765p0;
                    this.f23502b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f23501a.f(1.0f);
                    c.j(this.f23502b, this.f23501a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.p0$c$a$c, reason: collision with other inner class name */
            class RunnableC0322c implements Runnable {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ View f23504q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ C1765p0 f23505r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ a f23506s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f23507t;

                RunnableC0322c(View view, C1765p0 c1765p0, a aVar, ValueAnimator valueAnimator) {
                    this.f23504q = view;
                    this.f23505r = c1765p0;
                    this.f23506s = aVar;
                    this.f23507t = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m(this.f23504q, this.f23505r, this.f23506s);
                    this.f23507t.start();
                }
            }

            a(View view, b bVar) {
                this.f23493a = bVar;
                D0 d0G = AbstractC1735a0.G(view);
                this.f23494b = d0G != null ? new D0.a(d0G).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f23494b = D0.z(windowInsets, view);
                    return c.n(view, windowInsets);
                }
                D0 d0Z = D0.z(windowInsets, view);
                if (this.f23494b == null) {
                    this.f23494b = AbstractC1735a0.G(view);
                }
                if (this.f23494b == null) {
                    this.f23494b = d0Z;
                    return c.n(view, windowInsets);
                }
                b bVarO = c.o(view);
                if (bVarO != null && Objects.equals(bVarO.mDispachedInsets, d0Z)) {
                    return c.n(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.f(d0Z, this.f23494b, iArr, iArr2);
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.f23494b = d0Z;
                    return c.n(view, windowInsets);
                }
                D0 d10 = this.f23494b;
                C1765p0 c1765p0 = new C1765p0(i12, c.h(i10, i11), (D0.n.c() & i12) != 0 ? 160L : 250L);
                c1765p0.f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c1765p0.b());
                a aVarG = c.g(d0Z, d10, i12);
                c.k(view, c1765p0, d0Z, false);
                duration.addUpdateListener(new C0321a(c1765p0, d0Z, d10, i12, view));
                duration.addListener(new b(c1765p0, view));
                K.a(view, new RunnableC0322c(view, c1765p0, aVarG, duration));
                this.f23494b = d0Z;
                return c.n(view, windowInsets);
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        static void f(D0 d10, D0 d11, int[] iArr, int[] iArr2) {
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                X0.b bVarF = d10.f(i10);
                X0.b bVarF2 = d11.f(i10);
                int i11 = bVarF.f18409a;
                int i12 = bVarF2.f18409a;
                boolean z10 = i11 > i12 || bVarF.f18410b > bVarF2.f18410b || bVarF.f18411c > bVarF2.f18411c || bVarF.f18412d > bVarF2.f18412d;
                if (z10 != (i11 < i12 || bVarF.f18410b < bVarF2.f18410b || bVarF.f18411c < bVarF2.f18411c || bVarF.f18412d < bVarF2.f18412d)) {
                    if (z10) {
                        iArr[0] = iArr[0] | i10;
                    } else {
                        iArr2[0] = iArr2[0] | i10;
                    }
                }
            }
        }

        static a g(D0 d10, D0 d11, int i10) {
            X0.b bVarF = d10.f(i10);
            X0.b bVarF2 = d11.f(i10);
            return new a(X0.b.c(Math.min(bVarF.f18409a, bVarF2.f18409a), Math.min(bVarF.f18410b, bVarF2.f18410b), Math.min(bVarF.f18411c, bVarF2.f18411c), Math.min(bVarF.f18412d, bVarF2.f18412d)), X0.b.c(Math.max(bVarF.f18409a, bVarF2.f18409a), Math.max(bVarF.f18410b, bVarF2.f18410b), Math.max(bVarF.f18411c, bVarF2.f18411c), Math.max(bVarF.f18412d, bVarF2.f18412d)));
        }

        static Interpolator h(int i10, int i11) {
            if ((D0.n.c() & i10) != 0) {
                return f23489f;
            }
            if ((D0.n.c() & i11) != 0) {
                return f23490g;
            }
            if ((i10 & D0.n.h()) != 0) {
                return f23491h;
            }
            if ((D0.n.h() & i11) != 0) {
                return f23492i;
            }
            return null;
        }

        private static View.OnApplyWindowInsetsListener i(View view, b bVar) {
            return new a(view, bVar);
        }

        static void j(View view, C1765p0 c1765p0) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.onEnd(c1765p0);
                if (bVarO.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    j(viewGroup.getChildAt(i10), c1765p0);
                }
            }
        }

        static void k(View view, C1765p0 c1765p0, D0 d10, boolean z10) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.mDispachedInsets = d10;
                if (!z10) {
                    bVarO.onPrepare(c1765p0);
                    z10 = bVarO.getDispatchMode() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    k(viewGroup.getChildAt(i10), c1765p0, d10, z10);
                }
            }
        }

        static void l(View view, D0 d10, List list) {
            b bVarO = o(view);
            if (bVarO != null) {
                d10 = bVarO.onProgress(d10, list);
                if (bVarO.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    l(viewGroup.getChildAt(i10), d10, list);
                }
            }
        }

        static void m(View view, C1765p0 c1765p0, a aVar) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.onStart(c1765p0, aVar);
                if (bVarO.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m(viewGroup.getChildAt(i10), c1765p0, aVar);
                }
            }
        }

        static WindowInsets n(View view, WindowInsets windowInsets) {
            return view.getTag(T0.c.f16551M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b o(View view) {
            Object tag = view.getTag(T0.c.f16558T);
            if (tag instanceof a) {
                return ((a) tag).f23493a;
            }
            return null;
        }

        static D0 p(D0 d10, D0 d11, float f10, int i10) {
            D0.a aVar = new D0.a(d10);
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    aVar.b(i11, d10.f(i11));
                } else {
                    X0.b bVarF = d10.f(i11);
                    X0.b bVarF2 = d11.f(i11);
                    float f11 = 1.0f - f10;
                    aVar.b(i11, D0.o(bVarF, (int) (((double) ((bVarF.f18409a - bVarF2.f18409a) * f11)) + 0.5d), (int) (((double) ((bVarF.f18410b - bVarF2.f18410b) * f11)) + 0.5d), (int) (((double) ((bVarF.f18411c - bVarF2.f18411c) * f11)) + 0.5d), (int) (((double) ((bVarF.f18412d - bVarF2.f18412d) * f11)) + 0.5d)));
                }
            }
            return aVar.a();
        }

        static void q(View view, b bVar) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerI = bVar != null ? i(view, bVar) : null;
            view.setTag(T0.c.f16558T, onApplyWindowInsetsListenerI);
            if (view.getTag(T0.c.f16550L) == null && view.getTag(T0.c.f16551M) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerI);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.p0$e */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f23515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f23516c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f23517d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f23518e = 1.0f;

        e(int i10, Interpolator interpolator, long j10) {
            this.f23514a = i10;
            this.f23516c = interpolator;
            this.f23517d = j10;
        }

        public float a() {
            return this.f23518e;
        }

        public long b() {
            return this.f23517d;
        }

        public float c() {
            Interpolator interpolator = this.f23516c;
            return interpolator != null ? interpolator.getInterpolation(this.f23515b) : this.f23515b;
        }

        public int d() {
            return this.f23514a;
        }

        public void e(float f10) {
            this.f23515b = f10;
        }
    }

    public C1765p0(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f23486a = new d(i10, interpolator, j10);
        } else {
            this.f23486a = new c(i10, interpolator, j10);
        }
    }

    static void e(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.i(view, bVar);
        } else {
            c.q(view, bVar);
        }
    }

    static C1765p0 g(WindowInsetsAnimation windowInsetsAnimation) {
        return new C1765p0(windowInsetsAnimation);
    }

    public float a() {
        return this.f23486a.a();
    }

    public long b() {
        return this.f23486a.b();
    }

    public float c() {
        return this.f23486a.c();
    }

    public int d() {
        return this.f23486a.d();
    }

    public void f(float f10) {
        this.f23486a.e(f10);
    }

    /* JADX INFO: renamed from: androidx.core.view.p0$d */
    private static class d extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f23509f;

        /* JADX INFO: renamed from: androidx.core.view.p0$d$a */
        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f23510a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List f23511b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList f23512c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap f23513d;

            a(b bVar) {
                super(bVar.getDispatchMode());
                this.f23513d = new HashMap();
                this.f23510a = bVar;
            }

            private C1765p0 a(WindowInsetsAnimation windowInsetsAnimation) {
                C1765p0 c1765p0 = (C1765p0) this.f23513d.get(windowInsetsAnimation);
                if (c1765p0 != null) {
                    return c1765p0;
                }
                C1765p0 c1765p0G = C1765p0.g(windowInsetsAnimation);
                this.f23513d.put(windowInsetsAnimation, c1765p0G);
                return c1765p0G;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f23510a.onEnd(a(windowInsetsAnimation));
                this.f23513d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f23510a.onPrepare(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f23512c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f23512c = arrayList2;
                    this.f23511b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = B0.a(list.get(size));
                    C1765p0 c1765p0A = a(windowInsetsAnimationA);
                    c1765p0A.f(windowInsetsAnimationA.getFraction());
                    this.f23512c.add(c1765p0A);
                }
                return this.f23510a.onProgress(D0.y(windowInsets), this.f23511b).x();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f23510a.onStart(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f23509f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds f(a aVar) {
            AbstractC1782y0.a();
            return AbstractC1780x0.a(aVar.a().f(), aVar.b().f());
        }

        public static X0.b g(WindowInsetsAnimation.Bounds bounds) {
            return X0.b.e(bounds.getUpperBound());
        }

        public static X0.b h(WindowInsetsAnimation.Bounds bounds) {
            return X0.b.e(bounds.getLowerBound());
        }

        public static void i(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // androidx.core.view.C1765p0.e
        public float a() {
            return this.f23509f.getAlpha();
        }

        @Override // androidx.core.view.C1765p0.e
        public long b() {
            return this.f23509f.getDurationMillis();
        }

        @Override // androidx.core.view.C1765p0.e
        public float c() {
            return this.f23509f.getInterpolatedFraction();
        }

        @Override // androidx.core.view.C1765p0.e
        public int d() {
            return this.f23509f.getTypeMask();
        }

        @Override // androidx.core.view.C1765p0.e
        public void e(float f10) {
            this.f23509f.setFraction(f10);
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(AbstractC1778w0.a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.p0$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X0.b f23487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final X0.b f23488b;

        public a(X0.b bVar, X0.b bVar2) {
            this.f23487a = bVar;
            this.f23488b = bVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public X0.b a() {
            return this.f23487a;
        }

        public X0.b b() {
            return this.f23488b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f23487a + " upper=" + this.f23488b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f23487a = d.h(bounds);
            this.f23488b = d.g(bounds);
        }
    }

    private C1765p0(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f23486a = new d(windowInsetsAnimation);
        }
    }
}
