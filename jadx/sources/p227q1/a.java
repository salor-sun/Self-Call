package p227q1;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1769s;
import androidx.core.view.C1734a;
import androidx.core.view.D0;
import java.util.ArrayList;
import java.util.List;
import p087g1.B;
import p087g1.E;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final int[] f41836e0 = {R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static final int[] f41837f0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    static final boolean f41838g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final boolean f41839h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static boolean f41840i0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f41841A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f41842B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f41843C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f41844D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f41845E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f41846F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f41847G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f41848H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private e f41849I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private List f41850J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private float f41851K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private float f41852L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Drawable f41853M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private Drawable f41854N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Drawable f41855O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private CharSequence f41856P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private CharSequence f41857Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Object f41858R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f41859S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Drawable f41860T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private Drawable f41861U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Drawable f41862V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Drawable f41863W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final ArrayList f41864a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Rect f41865b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Matrix f41866c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final E f41867d0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f41868q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f41869r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f41870s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f41871t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f41872u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f41873v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p185n1.c f41874w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p185n1.c f41875x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final h f41876y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final h f41877z;

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    class C0555a implements E {
        C0555a() {
        }

        @Override // p087g1.E
        public boolean a(View view, E.a aVar) {
            if (!a.this.C(view) || a.this.r(view) == 2) {
                return false;
            }
            a.this.f(view);
            return true;
        }
    }

    class b implements View.OnApplyWindowInsetsListener {
        b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((a) view).Q(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    class c extends C1734a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f41880d = new Rect();

        c() {
        }

        private void n(B b10, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (a.A(childAt)) {
                    b10.c(childAt);
                }
            }
        }

        private void o(B b10, B b11) {
            Rect rect = this.f41880d;
            b11.n(rect);
            b10.r0(rect);
            b10.k1(b11.e0());
            b10.P0(b11.B());
            b10.u0(b11.q());
            b10.y0(b11.u());
            b10.C0(b11.R());
            b10.F0(b11.U());
            b10.n0(b11.M());
            b10.Y0(b11.b0());
            b10.a(b11.k());
        }

        @Override // androidx.core.view.C1734a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.a(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewP = a.this.p();
            if (viewP == null) {
                return true;
            }
            CharSequence charSequenceS = a.this.s(a.this.t(viewP));
            if (charSequenceS == null) {
                return true;
            }
            text.add(charSequenceS);
            return true;
        }

        @Override // androidx.core.view.C1734a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, B b10) {
            if (a.f41838g0) {
                super.g(view, b10);
            } else {
                B bH0 = B.h0(b10);
                super.g(view, bH0);
                b10.a1(view);
                Object objF = AbstractC1735a0.F(view);
                if (objF instanceof View) {
                    b10.R0((View) objF);
                }
                o(b10, bH0);
                bH0.j0();
                n(b10, (ViewGroup) view);
            }
            b10.u0("androidx.drawerlayout.widget.DrawerLayout");
            b10.E0(false);
            b10.F0(false);
            b10.k0(B.a.f35628e);
            b10.k0(B.a.f35629f);
        }

        @Override // androidx.core.view.C1734a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (a.f41838g0 || a.A(view)) {
                return super.i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    static final class d extends C1734a {
        d() {
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, B b10) {
            super.g(view, b10);
            if (a.A(view)) {
                return;
            }
            b10.R0(null);
        }
    }

    public interface e {
        void a(View view);

        void b(View view);

        void c(int i10);

        void d(View view, float f10);
    }

    private class h extends p185n1.c.AbstractC0525c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f41891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p185n1.c f41892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f41893c = new RunnableC0557a();

        /* JADX INFO: renamed from: q1.a$h$a, reason: collision with other inner class name */
        class RunnableC0557a implements Runnable {
            RunnableC0557a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.o();
            }
        }

        h(int i10) {
            this.f41891a = i10;
        }

        private void n() {
            View viewN = a.this.n(this.f41891a == 3 ? 5 : 3);
            if (viewN != null) {
                a.this.f(viewN);
            }
        }

        @Override // p185n1.c.AbstractC0525c
        public int a(View view, int i10, int i11) {
            if (a.this.c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = a.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // p185n1.c.AbstractC0525c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p185n1.c.AbstractC0525c
        public int d(View view) {
            if (a.this.D(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p185n1.c.AbstractC0525c
        public void f(int i10, int i11) {
            View viewN = (i10 & 1) == 1 ? a.this.n(3) : a.this.n(5);
            if (viewN == null || a.this.r(viewN) != 0) {
                return;
            }
            this.f41892b.b(viewN, i11);
        }

        @Override // p185n1.c.AbstractC0525c
        public boolean g(int i10) {
            return false;
        }

        @Override // p185n1.c.AbstractC0525c
        public void h(int i10, int i11) {
            a.this.postDelayed(this.f41893c, 160L);
        }

        @Override // p185n1.c.AbstractC0525c
        public void i(View view, int i10) {
            ((f) view.getLayoutParams()).f41884c = false;
            n();
        }

        @Override // p185n1.c.AbstractC0525c
        public void j(int i10) {
            a.this.V(i10, this.f41892b.v());
        }

        @Override // p185n1.c.AbstractC0525c
        public void k(View view, int i10, int i11, int i12, int i13) {
            int width = view.getWidth();
            float width2 = (a.this.c(view, 3) ? i10 + width : a.this.getWidth() - i10) / width;
            a.this.S(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            a.this.invalidate();
        }

        @Override // p185n1.c.AbstractC0525c
        public void l(View view, float f10, float f11) {
            int i10;
            float fU = a.this.u(view);
            int width = view.getWidth();
            if (a.this.c(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && fU > 0.5f)) ? 0 : -width;
            } else {
                int width2 = a.this.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && fU > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f41892b.O(i10, view.getTop());
            a.this.invalidate();
        }

        @Override // p185n1.c.AbstractC0525c
        public boolean m(View view, int i10) {
            return a.this.D(view) && a.this.c(view, this.f41891a) && a.this.r(view) == 0;
        }

        void o() {
            View viewN;
            int width;
            int iX = this.f41892b.x();
            boolean z10 = this.f41891a == 3;
            if (z10) {
                viewN = a.this.n(3);
                width = (viewN != null ? -viewN.getWidth() : 0) + iX;
            } else {
                viewN = a.this.n(5);
                width = a.this.getWidth() - iX;
            }
            if (viewN != null) {
                if (((!z10 || viewN.getLeft() >= width) && (z10 || viewN.getLeft() <= width)) || a.this.r(viewN) != 0) {
                    return;
                }
                f fVar = (f) viewN.getLayoutParams();
                this.f41892b.Q(viewN, width, viewN.getTop());
                fVar.f41884c = true;
                a.this.invalidate();
                n();
                a.this.b();
            }
        }

        public void p() {
            a.this.removeCallbacks(this.f41893c);
        }

        public void q(p185n1.c cVar) {
            this.f41892b = cVar;
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f41838g0 = true;
        f41839h0 = true;
        f41840i0 = i10 >= 29;
    }

    public a(Context context) {
        this(context, null);
    }

    static boolean A(View view) {
        return (AbstractC1735a0.x(view) == 4 || AbstractC1735a0.x(view) == 2) ? false : true;
    }

    private boolean F(float f10, float f11, View view) {
        if (this.f41865b0 == null) {
            this.f41865b0 = new Rect();
        }
        view.getHitRect(this.f41865b0);
        return this.f41865b0.contains((int) f10, (int) f11);
    }

    private void G(Drawable drawable, int i10) {
        if (drawable == null || !Y0.a.h(drawable)) {
            return;
        }
        Y0.a.m(drawable, i10);
    }

    private Drawable N() {
        int iZ = AbstractC1735a0.z(this);
        if (iZ == 0) {
            Drawable drawable = this.f41860T;
            if (drawable != null) {
                G(drawable, iZ);
                return this.f41860T;
            }
        } else {
            Drawable drawable2 = this.f41861U;
            if (drawable2 != null) {
                G(drawable2, iZ);
                return this.f41861U;
            }
        }
        return this.f41862V;
    }

    private Drawable O() {
        int iZ = AbstractC1735a0.z(this);
        if (iZ == 0) {
            Drawable drawable = this.f41861U;
            if (drawable != null) {
                G(drawable, iZ);
                return this.f41861U;
            }
        } else {
            Drawable drawable2 = this.f41860T;
            if (drawable2 != null) {
                G(drawable2, iZ);
                return this.f41860T;
            }
        }
        return this.f41863W;
    }

    private void P() {
        if (f41839h0) {
            return;
        }
        this.f41854N = N();
        this.f41855O = O();
    }

    private void T(View view) {
        B.a aVar = B.a.f35648y;
        AbstractC1735a0.g0(view, aVar.b());
        if (!C(view) || r(view) == 2) {
            return;
        }
        AbstractC1735a0.i0(view, aVar, null, this.f41867d0);
    }

    private void U(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || D(childAt)) && !(z10 && childAt == view)) {
                AbstractC1735a0.v0(childAt, 4);
            } else {
                AbstractC1735a0.v0(childAt, 1);
            }
        }
    }

    private boolean m(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventV = v(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventV);
            motionEventV.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    private MotionEvent v(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f41866c0 == null) {
                this.f41866c0 = new Matrix();
            }
            matrix.invert(this.f41866c0);
            motionEventObtain.transform(this.f41866c0);
        }
        return motionEventObtain;
    }

    static String w(int i10) {
        if ((i10 & 3) == 3) {
            return "LEFT";
        }
        return (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    private static boolean x(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean y() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((f) getChildAt(i10).getLayoutParams()).f41884c) {
                return true;
            }
        }
        return false;
    }

    private boolean z() {
        return p() != null;
    }

    boolean B(View view) {
        return ((f) view.getLayoutParams()).f41882a == 0;
    }

    public boolean C(View view) {
        if (D(view)) {
            return (((f) view.getLayoutParams()).f41885d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean D(View view) {
        int iB = AbstractC1769s.b(((f) view.getLayoutParams()).f41882a, AbstractC1735a0.z(view));
        return ((iB & 3) == 0 && (iB & 5) == 0) ? false : true;
    }

    public boolean E(View view) {
        if (D(view)) {
            return ((f) view.getLayoutParams()).f41883b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void H(View view, float f10) {
        float fU = u(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (fU * width));
        if (!c(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        S(view, f10);
    }

    public void I(int i10) {
        J(i10, true);
    }

    public void J(int i10, boolean z10) {
        View viewN = n(i10);
        if (viewN != null) {
            L(viewN, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void K(View view) {
        L(view, true);
    }

    public void L(View view, boolean z10) {
        if (!D(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f41843C) {
            fVar.f41883b = 1.0f;
            fVar.f41885d = 1;
            U(view, true);
            T(view);
        } else if (z10) {
            fVar.f41885d |= 2;
            if (c(view, 3)) {
                this.f41874w.Q(view, 0, view.getTop());
            } else {
                this.f41875x.Q(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            H(view, 1.0f);
            V(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void M(e eVar) {
        List list;
        if (eVar == null || (list = this.f41850J) == null) {
            return;
        }
        list.remove(eVar);
    }

    public void Q(Object obj, boolean z10) {
        this.f41858R = obj;
        this.f41859S = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    public void R(int i10, int i11) {
        View viewN;
        int iB = AbstractC1769s.b(i11, AbstractC1735a0.z(this));
        if (i11 == 3) {
            this.f41844D = i10;
        } else if (i11 == 5) {
            this.f41845E = i10;
        } else if (i11 == 8388611) {
            this.f41846F = i10;
        } else if (i11 == 8388613) {
            this.f41847G = i10;
        }
        if (i10 != 0) {
            (iB == 3 ? this.f41874w : this.f41875x).a();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewN = n(iB)) != null) {
                K(viewN);
                return;
            }
            return;
        }
        View viewN2 = n(iB);
        if (viewN2 != null) {
            f(viewN2);
        }
    }

    void S(View view, float f10) {
        f fVar = (f) view.getLayoutParams();
        if (f10 == fVar.f41883b) {
            return;
        }
        fVar.f41883b = f10;
        l(view, f10);
    }

    void V(int i10, View view) {
        int i11;
        int iA = this.f41874w.A();
        int iA2 = this.f41875x.A();
        if (iA == 1 || iA2 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (iA != 2 && iA2 != 2) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((f) view.getLayoutParams()).f41883b;
            if (f10 == 0.0f) {
                j(view);
            } else if (f10 == 1.0f) {
                k(view);
            }
        }
        if (i11 != this.f41841A) {
            this.f41841A = i11;
            List list = this.f41850J;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.f41850J.get(size)).c(i11);
                }
            }
        }
    }

    public void a(e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f41850J == null) {
            this.f41850J = new ArrayList();
        }
        this.f41850J.add(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (!D(childAt)) {
                this.f41864a0.add(childAt);
            } else if (C(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
        }
        if (!z10) {
            int size = this.f41864a0.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = (View) this.f41864a0.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        this.f41864a0.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (o() != null || D(view)) {
            AbstractC1735a0.v0(view, 4);
        } else {
            AbstractC1735a0.v0(view, 1);
        }
        if (f41838g0) {
            return;
        }
        AbstractC1735a0.m0(view, this.f41868q);
    }

    void b() {
        if (this.f41848H) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f41848H = true;
    }

    boolean c(View view, int i10) {
        return (t(view) & i10) == i10;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((f) getChildAt(i10).getLayoutParams()).f41883b);
        }
        this.f41872u = fMax;
        boolean zM = this.f41874w.m(true);
        boolean zM2 = this.f41875x.m(true);
        if (zM || zM2) {
            AbstractC1735a0.d0(this);
        }
    }

    public void d(int i10) {
        e(i10, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f41872u <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (F(x10, y10, childAt) && !B(childAt) && m(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        int height = getHeight();
        boolean zB = B(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zB) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && x(childAt) && D(childAt) && childAt.getHeight() >= height) {
                    if (c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.f41872u;
        if (f10 > 0.0f && zB) {
            int i13 = this.f41871t;
            this.f41873v.setColor((i13 & 16777215) | (((int) ((((-16777216) & i13) >>> 24) * f10)) << 24));
            canvas.drawRect(i10, 0.0f, width, getHeight(), this.f41873v);
            return zDrawChild;
        }
        if (this.f41854N != null && c(view, 3)) {
            int intrinsicWidth = this.f41854N.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f41874w.x(), 1.0f));
            this.f41854N.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f41854N.setAlpha((int) (fMax * 255.0f));
            this.f41854N.draw(canvas);
            return zDrawChild;
        }
        if (this.f41855O != null && c(view, 5)) {
            int intrinsicWidth2 = this.f41855O.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f41875x.x(), 1.0f));
            this.f41855O.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f41855O.setAlpha((int) (fMax2 * 255.0f));
            this.f41855O.draw(canvas);
        }
        return zDrawChild;
    }

    public void e(int i10, boolean z10) {
        View viewN = n(i10);
        if (viewN != null) {
            g(viewN, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void f(View view) {
        g(view, true);
    }

    public void g(View view, boolean z10) {
        if (!D(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f41843C) {
            fVar.f41883b = 0.0f;
            fVar.f41885d = 0;
        } else if (z10) {
            fVar.f41885d |= 4;
            if (c(view, 3)) {
                this.f41874w.Q(view, -view.getWidth(), view.getTop());
            } else {
                this.f41875x.Q(view, getWidth(), view.getTop());
            }
        } else {
            H(view, 0.0f);
            V(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public float getDrawerElevation() {
        if (f41839h0) {
            return this.f41869r;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f41853M;
    }

    public void h() {
        i(false);
    }

    void i(boolean z10) {
        int childCount = getChildCount();
        boolean zQ = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            if (D(childAt) && (!z10 || fVar.f41884c)) {
                zQ |= c(childAt, 3) ? this.f41874w.Q(childAt, -childAt.getWidth(), childAt.getTop()) : this.f41875x.Q(childAt, getWidth(), childAt.getTop());
                fVar.f41884c = false;
            }
        }
        this.f41876y.p();
        this.f41877z.p();
        if (zQ) {
            invalidate();
        }
    }

    void j(View view) {
        View rootView;
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f41885d & 1) == 1) {
            fVar.f41885d = 0;
            List list = this.f41850J;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.f41850J.get(size)).b(view);
                }
            }
            U(view, false);
            T(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    void k(View view) {
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f41885d & 1) == 0) {
            fVar.f41885d = 1;
            List list = this.f41850J;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.f41850J.get(size)).a(view);
                }
            }
            U(view, true);
            T(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void l(View view, float f10) {
        List list = this.f41850J;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((e) this.f41850J.get(size)).d(view, f10);
            }
        }
    }

    View n(int i10) {
        int iB = AbstractC1769s.b(i10, AbstractC1735a0.z(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((t(childAt) & 7) == iB) {
                return childAt;
            }
        }
        return null;
    }

    View o() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((f) childAt.getLayoutParams()).f41885d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f41843C = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f41843C = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f41859S || this.f41853M == null) {
            return;
        }
        Object obj = this.f41858R;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f41853M.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f41853M.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewT;
        int actionMasked = motionEvent.getActionMasked();
        boolean zP = this.f41874w.P(motionEvent) | this.f41875x.P(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i(true);
                this.f41848H = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    i(true);
                    this.f41848H = false;
                }
            } else if (this.f41874w.d(3)) {
                this.f41876y.p();
                this.f41877z.p();
            }
            z10 = false;
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f41851K = x10;
            this.f41852L = y10;
            z10 = this.f41872u > 0.0f && (viewT = this.f41874w.t((int) x10, (int) y10)) != null && B(viewT);
            this.f41848H = false;
        }
        return zP || z10 || y() || this.f41848H;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !z()) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewP = p();
        if (viewP != null && r(viewP) == 0) {
            h();
        }
        return viewP != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WindowInsets rootWindowInsets;
        float f10;
        int i14;
        boolean z11 = true;
        this.f41842B = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (B(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) fVar).topMargin, childAt.getMeasuredWidth() + i17, ((ViewGroup.MarginLayoutParams) fVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (c(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (fVar.f41883b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i18 = i15 - ((int) (fVar.f41883b * f12));
                        f10 = (i15 - i18) / f12;
                        i14 = i18;
                    }
                    boolean z12 = f10 != fVar.f41883b ? z11 : false;
                    int i19 = fVar.f41882a & 112;
                    if (i19 == 16) {
                        int i20 = i13 - i11;
                        int i21 = (i20 - measuredHeight) / 2;
                        int i22 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        if (i21 < i22) {
                            i21 = i22;
                        } else {
                            int i23 = i21 + measuredHeight;
                            int i24 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                            if (i23 > i20 - i24) {
                                i21 = (i20 - i24) - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i21, measuredWidth + i14, measuredHeight + i21);
                    } else if (i19 != 80) {
                        int i25 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        childAt.layout(i14, i25, measuredWidth + i14, measuredHeight + i25);
                    } else {
                        int i26 = i13 - i11;
                        childAt.layout(i14, (i26 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i26 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    }
                    if (z12) {
                        S(childAt, f10);
                    }
                    int i27 = fVar.f41883b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i27) {
                        childAt.setVisibility(i27);
                    }
                }
            }
            i16++;
            z11 = true;
        }
        if (f41840i0 && (rootWindowInsets = getRootWindowInsets()) != null) {
            X0.b bVarI = D0.y(rootWindowInsets).i();
            p185n1.c cVar = this.f41874w;
            cVar.L(Math.max(cVar.w(), bVarI.f18409a));
            p185n1.c cVar2 = this.f41875x;
            cVar2.L(Math.max(cVar2.w(), bVarI.f18411c));
        }
        this.f41842B = false;
        this.f41843C = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z10 = this.f41858R != null && AbstractC1735a0.w(this);
        int iZ = AbstractC1735a0.z(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z10) {
                    int iB = AbstractC1769s.b(fVar.f41882a, iZ);
                    if (AbstractC1735a0.w(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f41858R;
                        if (iB == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iB == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f41858R;
                        if (iB == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iB == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) fVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (B(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, 1073741824));
                } else {
                    if (!D(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f41839h0) {
                        float fU = AbstractC1735a0.u(childAt);
                        float f10 = this.f41869r;
                        if (fU != f10) {
                            AbstractC1735a0.u0(childAt, f10);
                        }
                    }
                    int iT = t(childAt) & 7;
                    boolean z13 = iT == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + w(iT) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f41870s + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((ViewGroup.MarginLayoutParams) fVar).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, ((ViewGroup.MarginLayoutParams) fVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewN;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.a());
        int i10 = gVar.f41886s;
        if (i10 != 0 && (viewN = n(i10)) != null) {
            K(viewN);
        }
        int i11 = gVar.f41887t;
        if (i11 != 3) {
            R(i11, 3);
        }
        int i12 = gVar.f41888u;
        if (i12 != 3) {
            R(i12, 5);
        }
        int i13 = gVar.f41889v;
        if (i13 != 3) {
            R(i13, 8388611);
        }
        int i14 = gVar.f41890w;
        if (i14 != 3) {
            R(i14, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        P();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            f fVar = (f) getChildAt(i10).getLayoutParams();
            int i11 = fVar.f41885d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                gVar.f41886s = fVar.f41882a;
                break;
            }
        }
        gVar.f41887t = this.f41844D;
        gVar.f41888u = this.f41845E;
        gVar.f41889v = this.f41846F;
        gVar.f41890w = this.f41847G;
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewO;
        this.f41874w.F(motionEvent);
        this.f41875x.F(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f41851K = x10;
            this.f41852L = y10;
            this.f41848H = false;
        } else if (action == 1) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            View viewT = this.f41874w.t((int) x11, (int) y11);
            if (viewT != null && B(viewT)) {
                float f10 = x11 - this.f41851K;
                float f11 = y11 - this.f41852L;
                int iZ = this.f41874w.z();
                z10 = (f10 * f10) + (f11 * f11) >= ((float) (iZ * iZ)) || (viewO = o()) == null || r(viewO) == 2;
            }
            i(z10);
        } else if (action == 3) {
            i(true);
            this.f41848H = false;
        }
        return true;
    }

    View p() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (D(childAt) && E(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int q(int i10) {
        int iZ = AbstractC1735a0.z(this);
        if (i10 == 3) {
            int i11 = this.f41844D;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iZ == 0 ? this.f41846F : this.f41847G;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f41845E;
            if (i13 != 3) {
                return i13;
            }
            int i14 = iZ == 0 ? this.f41847G : this.f41846F;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f41846F;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iZ == 0 ? this.f41844D : this.f41845E;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f41847G;
        if (i17 != 3) {
            return i17;
        }
        int i18 = iZ == 0 ? this.f41845E : this.f41844D;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    public int r(View view) {
        if (D(view)) {
            return q(((f) view.getLayoutParams()).f41882a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            i(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f41842B) {
            return;
        }
        super.requestLayout();
    }

    public CharSequence s(int i10) {
        int iB = AbstractC1769s.b(i10, AbstractC1735a0.z(this));
        if (iB == 3) {
            return this.f41856P;
        }
        if (iB == 5) {
            return this.f41857Q;
        }
        return null;
    }

    public void setDrawerElevation(float f10) {
        this.f41869r = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (D(childAt)) {
                AbstractC1735a0.u0(childAt, this.f41869r);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        e eVar2 = this.f41849I;
        if (eVar2 != null) {
            M(eVar2);
        }
        if (eVar != null) {
            a(eVar);
        }
        this.f41849I = eVar;
    }

    public void setDrawerLockMode(int i10) {
        R(i10, 3);
        R(i10, 5);
    }

    public void setScrimColor(int i10) {
        this.f41871t = i10;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f41853M = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f41853M = new ColorDrawable(i10);
        invalidate();
    }

    int t(View view) {
        return AbstractC1769s.b(((f) view.getLayoutParams()).f41882a, AbstractC1735a0.z(this));
    }

    float u(View view) {
        return ((f) view.getLayoutParams()).f41883b;
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p213p1.a.f41018a);
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41868q = new d();
        this.f41871t = -1728053248;
        this.f41873v = new Paint();
        this.f41843C = true;
        this.f41844D = 3;
        this.f41845E = 3;
        this.f41846F = 3;
        this.f41847G = 3;
        this.f41860T = null;
        this.f41861U = null;
        this.f41862V = null;
        this.f41863W = null;
        this.f41867d0 = new C0555a();
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f41870s = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        h hVar = new h(3);
        this.f41876y = hVar;
        h hVar2 = new h(5);
        this.f41877z = hVar2;
        p185n1.c cVarN = p185n1.c.n(this, 1.0f, hVar);
        this.f41874w = cVarN;
        cVarN.M(1);
        cVarN.N(f11);
        hVar.q(cVarN);
        p185n1.c cVarN2 = p185n1.c.n(this, 1.0f, hVar2);
        this.f41875x = cVarN2;
        cVarN2.M(2);
        cVarN2.N(f11);
        hVar2.q(cVarN2);
        setFocusableInTouchMode(true);
        AbstractC1735a0.v0(this, 1);
        AbstractC1735a0.m0(this, new c());
        setMotionEventSplittingEnabled(false);
        if (AbstractC1735a0.w(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f41836e0);
            try {
                this.f41853M = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p213p1.c.f41021b, i10, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(p213p1.c.f41022c)) {
                this.f41869r = typedArrayObtainStyledAttributes2.getDimension(p213p1.c.f41022c, 0.0f);
            } else {
                this.f41869r = getResources().getDimension(p213p1.b.f41019a);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f41864a0 = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setStatusBarBackground(int i10) {
        this.f41853M = i10 != 0 ? V0.b.d(getContext(), i10) : null;
        invalidate();
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f41883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f41884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f41885d;

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f41882a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f41837f0);
            this.f41882a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public f(int i10, int i11) {
            super(i10, i11);
            this.f41882a = 0;
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f41882a = 0;
            this.f41882a = fVar.f41882a;
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f41882a = 0;
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f41882a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    protected static class g extends p171m1.a {
        public static final Parcelable.Creator<g> CREATOR = new C0556a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f41886s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f41887t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f41888u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f41889v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f41890w;

        /* JADX INFO: renamed from: q1.a$g$a, reason: collision with other inner class name */
        class C0556a implements Parcelable.ClassLoaderCreator {
            C0556a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f41886s = 0;
            this.f41886s = parcel.readInt();
            this.f41887t = parcel.readInt();
            this.f41888u = parcel.readInt();
            this.f41889v = parcel.readInt();
            this.f41890w = parcel.readInt();
        }

        @Override // p171m1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f41886s);
            parcel.writeInt(this.f41887t);
            parcel.writeInt(this.f41888u);
            parcel.writeInt(this.f41889v);
            parcel.writeInt(this.f41890w);
        }

        public g(Parcelable parcelable) {
            super(parcelable);
            this.f41886s = 0;
        }
    }
}
