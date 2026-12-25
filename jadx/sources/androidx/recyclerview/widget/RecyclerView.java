package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1741d0;
import androidx.core.view.C1734a;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p087g1.AbstractC2413b;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements androidx.core.view.C {

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private static final int[] f25525R0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private static final float f25526S0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    static final boolean f25527T0 = false;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    static final boolean f25528U0 = true;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    static final boolean f25529V0 = true;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    static final boolean f25530W0 = true;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private static final boolean f25531X0 = false;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private static final boolean f25532Y0 = false;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private static final Class[] f25533Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    static final Interpolator f25534a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    static final B f25535b1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Rect f25536A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private List f25537A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final RectF f25538B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    boolean f25539B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    h f25540C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    boolean f25541C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    p f25542D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private m.a f25543D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final List f25544E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    boolean f25545E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final ArrayList f25546F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    androidx.recyclerview.widget.k f25547F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final ArrayList f25548G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private final int[] f25549G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private s f25550H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private androidx.core.view.D f25551H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f25552I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private final int[] f25553I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    boolean f25554J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private final int[] f25555J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    boolean f25556K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    final int[] f25557K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    boolean f25558L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    final List f25559L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f25560M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private Runnable f25561M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    boolean f25562N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f25563N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    boolean f25564O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f25565O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f25566P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f25567P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f25568Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private final androidx.recyclerview.widget.p.b f25569Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    boolean f25570R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final AccessibilityManager f25571S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private List f25572T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    boolean f25573U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    boolean f25574V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f25575W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f25576a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private l f25577b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private EdgeEffect f25578c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private EdgeEffect f25579d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private EdgeEffect f25580e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private EdgeEffect f25581f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    m f25582g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f25583h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f25584i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private VelocityTracker f25585j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f25586k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f25587l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f25588m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f25589n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f25590o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private r f25591p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f25592q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final int f25593q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final x f25594r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final int f25595r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final v f25596s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private float f25597s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    y f25598t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private float f25599t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    a f25600u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f25601u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    b f25602v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    final D f25603v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final androidx.recyclerview.widget.p f25604w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    e f25605w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f25606x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    e.b f25607x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final Runnable f25608y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    final A f25609y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final Rect f25610z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private t f25611z0;

    public static class A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray f25613b;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f25624m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f25625n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f25626o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f25627p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f25628q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25612a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25614c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25615d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25616e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25617f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f25618g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f25619h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f25620i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f25621j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f25622k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f25623l = false;

        void a(int i10) {
            if ((this.f25616e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f25616e));
        }

        public int b() {
            return this.f25619h ? this.f25614c - this.f25615d : this.f25617f;
        }

        public int c() {
            return this.f25612a;
        }

        public boolean d() {
            return this.f25612a != -1;
        }

        public boolean e() {
            return this.f25619h;
        }

        void f(h hVar) {
            this.f25616e = 1;
            this.f25617f = hVar.d();
            this.f25619h = false;
            this.f25620i = false;
            this.f25621j = false;
        }

        public boolean g() {
            return this.f25623l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f25612a + ", mData=" + this.f25613b + ", mItemCount=" + this.f25617f + ", mIsMeasuring=" + this.f25621j + ", mPreviousLayoutItemCount=" + this.f25614c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f25615d + ", mStructureChanged=" + this.f25618g + ", mInPreLayout=" + this.f25619h + ", mRunSimpleAnimations=" + this.f25622k + ", mRunPredictiveAnimations=" + this.f25623l + '}';
        }
    }

    static class B extends l {
        B() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class C {
    }

    class D implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f25629q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f25630r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        OverScroller f25631s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Interpolator f25632t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f25633u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f25634v;

        D() {
            Interpolator interpolator = RecyclerView.f25534a1;
            this.f25632t = interpolator;
            this.f25633u = false;
            this.f25634v = false;
            this.f25631s = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i10, int i11) {
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            AbstractC1735a0.e0(RecyclerView.this, this);
        }

        public void b(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f25630r = 0;
            this.f25629q = 0;
            Interpolator interpolator = this.f25632t;
            Interpolator interpolator2 = RecyclerView.f25534a1;
            if (interpolator != interpolator2) {
                this.f25632t = interpolator2;
                this.f25631s = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f25631s.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.f25633u) {
                this.f25634v = true;
            } else {
                c();
            }
        }

        public void e(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.f25534a1;
            }
            if (this.f25632t != interpolator) {
                this.f25632t = interpolator;
                this.f25631s = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f25630r = 0;
            this.f25629q = 0;
            RecyclerView.this.setScrollState(2);
            this.f25631s.startScroll(0, 0, i10, i11, i13);
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.f25631s.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f25542D == null) {
                f();
                return;
            }
            this.f25634v = false;
            this.f25633u = true;
            recyclerView.x();
            OverScroller overScroller = this.f25631s;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f25629q;
                int i14 = currY - this.f25630r;
                this.f25629q = currX;
                this.f25630r = currY;
                int iU = RecyclerView.this.u(i13);
                int iW = RecyclerView.this.w(i14);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f25557K0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.I(iU, iW, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f25557K0;
                    iU -= iArr2[0];
                    iW -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.t(iU, iW);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f25540C != null) {
                    int[] iArr3 = recyclerView3.f25557K0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m1(iU, iW, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f25557K0;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    iU -= i15;
                    iW -= i16;
                    z zVar = recyclerView4.f25542D.f25686g;
                    if (zVar != null && !zVar.g() && zVar.h()) {
                        int iB = RecyclerView.this.f25609y0.b();
                        if (iB == 0) {
                            zVar.r();
                        } else if (zVar.f() >= iB) {
                            zVar.p(iB - 1);
                            zVar.j(i15, i16);
                        } else {
                            zVar.j(i15, i16);
                        }
                    }
                    i11 = i16;
                    i10 = i15;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i17 = iU;
                int i18 = iW;
                if (!RecyclerView.this.f25546F.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f25557K0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.J(i10, i11, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f25557K0;
                int i19 = i17 - iArr6[0];
                int i20 = i18 - iArr6[1];
                if (i10 != 0 || i11 != 0) {
                    recyclerView6.L(i10, i11);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i20 != 0));
                z zVar2 = RecyclerView.this.f25542D.f25686g;
                if ((zVar2 == null || !zVar2.g()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i19 < 0) {
                            i12 = -currVelocity;
                        } else {
                            i12 = i19 > 0 ? currVelocity : 0;
                        }
                        if (i20 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i20 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.b(i12, currVelocity);
                    }
                    if (RecyclerView.f25530W0) {
                        RecyclerView.this.f25607x0.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    e eVar = recyclerView7.f25605w0;
                    if (eVar != null) {
                        eVar.f(recyclerView7, i10, i11);
                    }
                }
            }
            z zVar3 = RecyclerView.this.f25542D.f25686g;
            if (zVar3 != null && zVar3.g()) {
                zVar3.j(0, 0);
            }
            this.f25633u = false;
            if (this.f25634v) {
                c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.B1(1);
            }
        }
    }

    public static abstract class E {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final List f25636t = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f25637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        WeakReference f25638b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f25646j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        RecyclerView f25654r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        h f25655s;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25639c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25640d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f25641e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25642f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f25643g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        E f25644h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        E f25645i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        List f25647k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List f25648l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f25649m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        v f25650n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f25651o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f25652p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f25653q = -1;

        public E(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f25637a = view;
        }

        private void g() {
            if (this.f25647k == null) {
                ArrayList arrayList = new ArrayList();
                this.f25647k = arrayList;
                this.f25648l = Collections.unmodifiableList(arrayList);
            }
        }

        void A(int i10, boolean z10) {
            if (this.f25640d == -1) {
                this.f25640d = this.f25639c;
            }
            if (this.f25643g == -1) {
                this.f25643g = this.f25639c;
            }
            if (z10) {
                this.f25643g += i10;
            }
            this.f25639c += i10;
            if (this.f25637a.getLayoutParams() != null) {
                ((q) this.f25637a.getLayoutParams()).f25706c = true;
            }
        }

        void B(RecyclerView recyclerView) {
            int i10 = this.f25653q;
            if (i10 != -1) {
                this.f25652p = i10;
            } else {
                this.f25652p = AbstractC1735a0.x(this.f25637a);
            }
            recyclerView.p1(this, 4);
        }

        void C(RecyclerView recyclerView) {
            recyclerView.p1(this, this.f25652p);
            this.f25652p = 0;
        }

        void D() {
            this.f25646j = 0;
            this.f25639c = -1;
            this.f25640d = -1;
            this.f25641e = -1L;
            this.f25643g = -1;
            this.f25649m = 0;
            this.f25644h = null;
            this.f25645i = null;
            d();
            this.f25652p = 0;
            this.f25653q = -1;
            RecyclerView.r(this);
        }

        void E() {
            if (this.f25640d == -1) {
                this.f25640d = this.f25639c;
            }
        }

        void F(int i10, int i11) {
            this.f25646j = (i10 & i11) | (this.f25646j & (~i11));
        }

        public final void G(boolean z10) {
            int i10 = this.f25649m;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.f25649m = i11;
            if (i11 < 0) {
                this.f25649m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z10 && i11 == 1) {
                this.f25646j |= 16;
            } else if (z10 && i11 == 0) {
                this.f25646j &= -17;
            }
        }

        void H(v vVar, boolean z10) {
            this.f25650n = vVar;
            this.f25651o = z10;
        }

        boolean I() {
            return (this.f25646j & 16) != 0;
        }

        boolean J() {
            return (this.f25646j & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
        }

        void K() {
            this.f25650n.O(this);
        }

        boolean L() {
            return (this.f25646j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            } else if ((1024 & this.f25646j) == 0) {
                g();
                this.f25647k.add(obj);
            }
        }

        void b(int i10) {
            this.f25646j = i10 | this.f25646j;
        }

        void c() {
            this.f25640d = -1;
            this.f25643g = -1;
        }

        void d() {
            List list = this.f25647k;
            if (list != null) {
                list.clear();
            }
            this.f25646j &= -1025;
        }

        void e() {
            this.f25646j &= -33;
        }

        void f() {
            this.f25646j &= -257;
        }

        boolean h() {
            return (this.f25646j & 16) == 0 && AbstractC1735a0.O(this.f25637a);
        }

        void i(int i10, int i11, boolean z10) {
            b(8);
            A(i11, z10);
            this.f25639c = i10;
        }

        public final int j() {
            RecyclerView recyclerView = this.f25654r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.e0(this);
        }

        public final long k() {
            return this.f25641e;
        }

        public final int l() {
            return this.f25642f;
        }

        public final int m() {
            int i10 = this.f25643g;
            return i10 == -1 ? this.f25639c : i10;
        }

        public final int n() {
            return this.f25640d;
        }

        List o() {
            if ((this.f25646j & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0) {
                return f25636t;
            }
            List list = this.f25647k;
            return (list == null || list.size() == 0) ? f25636t : this.f25648l;
        }

        boolean p(int i10) {
            return (i10 & this.f25646j) != 0;
        }

        boolean q() {
            return (this.f25646j & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 || t();
        }

        boolean r() {
            return (this.f25637a.getParent() == null || this.f25637a.getParent() == this.f25654r) ? false : true;
        }

        boolean s() {
            return (this.f25646j & 1) != 0;
        }

        boolean t() {
            return (this.f25646j & 4) != 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f25639c + " id=" + this.f25641e + ", oldPos=" + this.f25640d + ", pLpos:" + this.f25643g);
            if (w()) {
                sb2.append(" scrap ");
                sb2.append(this.f25651o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (t()) {
                sb2.append(" invalid");
            }
            if (!s()) {
                sb2.append(" unbound");
            }
            if (z()) {
                sb2.append(" update");
            }
            if (v()) {
                sb2.append(" removed");
            }
            if (J()) {
                sb2.append(" ignored");
            }
            if (x()) {
                sb2.append(" tmpDetached");
            }
            if (!u()) {
                sb2.append(" not recyclable(" + this.f25649m + ")");
            }
            if (q()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f25637a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        public final boolean u() {
            return (this.f25646j & 16) == 0 && !AbstractC1735a0.O(this.f25637a);
        }

        boolean v() {
            return (this.f25646j & 8) != 0;
        }

        boolean w() {
            return this.f25650n != null;
        }

        boolean x() {
            return (this.f25646j & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0;
        }

        boolean y() {
            return (this.f25646j & 2) != 0;
        }

        boolean z() {
            return (this.f25646j & 2) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    class RunnableC1867a implements Runnable {
        RunnableC1867a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f25558L || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f25552I) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f25564O) {
                recyclerView2.f25562N = true;
            } else {
                recyclerView2.x();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b, reason: case insensitive filesystem */
    class RunnableC1868b implements Runnable {
        RunnableC1868b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = RecyclerView.this.f25582g0;
            if (mVar != null) {
                mVar.u();
            }
            RecyclerView.this.f25545E0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c, reason: case insensitive filesystem */
    class InterpolatorC1869c implements Interpolator {
        InterpolatorC1869c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d, reason: case insensitive filesystem */
    class C1870d implements androidx.recyclerview.widget.p.b {
        C1870d() {
        }

        @Override // androidx.recyclerview.widget.p.b
        public void a(E e10, m.b bVar, m.b bVar2) {
            RecyclerView.this.l(e10, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void b(E e10) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f25542D.q1(e10.f25637a, recyclerView.f25596s);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void c(E e10, m.b bVar, m.b bVar2) {
            RecyclerView.this.f25596s.O(e10);
            RecyclerView.this.n(e10, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void d(E e10, m.b bVar, m.b bVar2) {
            e10.G(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f25573U) {
                if (recyclerView.f25582g0.b(e10, e10, bVar, bVar2)) {
                    RecyclerView.this.Q0();
                }
            } else if (recyclerView.f25582g0.d(e10, bVar, bVar2)) {
                RecyclerView.this.Q0();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e, reason: case insensitive filesystem */
    class C1871e implements b.InterfaceC0344b {
        C1871e() {
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public View b(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public void d(View view) {
            E eI0 = RecyclerView.i0(view);
            if (eI0 != null) {
                eI0.B(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public E e(View view) {
            return RecyclerView.i0(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public void f(int i10) {
            E eI0;
            View viewB = b(i10);
            if (viewB != null && (eI0 = RecyclerView.i0(viewB)) != null) {
                if (eI0.x() && !eI0.J()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + eI0 + RecyclerView.this.S());
                }
                eI0.b(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public void g(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.B(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public void h() {
            int iC = c();
            for (int i10 = 0; i10 < iC; i10++) {
                View viewB = b(i10);
                RecyclerView.this.C(viewB);
                viewB.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public int i(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public void j(View view) {
            E eI0 = RecyclerView.i0(view);
            if (eI0 != null) {
                eI0.C(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public void k(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.C(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0344b
        public void l(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            E eI0 = RecyclerView.i0(view);
            if (eI0 != null) {
                if (!eI0.x() && !eI0.J()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + eI0 + RecyclerView.this.S());
                }
                eI0.f();
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    class f implements a.InterfaceC0343a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0343a
        public void a(int i10, int i11) {
            RecyclerView.this.G0(i10, i11);
            RecyclerView.this.f25539B0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0343a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0343a
        public void c(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0343a
        public void d(int i10, int i11) {
            RecyclerView.this.H0(i10, i11, false);
            RecyclerView.this.f25539B0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0343a
        public void e(int i10, int i11, Object obj) {
            RecyclerView.this.E1(i10, i11, obj);
            RecyclerView.this.f25541C0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0343a
        public E f(int i10) {
            E eC0 = RecyclerView.this.c0(i10, true);
            if (eC0 == null || RecyclerView.this.f25602v.n(eC0.f25637a)) {
                return null;
            }
            return eC0;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0343a
        public void g(int i10, int i11) {
            RecyclerView.this.F0(i10, i11);
            RecyclerView.this.f25539B0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0343a
        public void h(int i10, int i11) {
            RecyclerView.this.H0(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f25539B0 = true;
            recyclerView.f25609y0.f25615d += i11;
        }

        void i(a.b bVar) {
            int i10 = bVar.f25804a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f25542D.V0(recyclerView, bVar.f25805b, bVar.f25807d);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f25542D.Y0(recyclerView2, bVar.f25805b, bVar.f25807d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f25542D.a1(recyclerView3, bVar.f25805b, bVar.f25807d, bVar.f25806c);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f25542D.X0(recyclerView4, bVar.f25805b, bVar.f25807d, 1);
            }
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25661a;

        static {
            int[] iArr = new int[h.a.values().length];
            f25661a = iArr;
            try {
                iArr[h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25661a[h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f25662a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f25663b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f25664c = a.ALLOW;

        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public final void a(E e10, int i10) {
            boolean z10 = e10.f25655s == null;
            if (z10) {
                e10.f25639c = i10;
                if (h()) {
                    e10.f25641e = e(i10);
                }
                e10.F(1, 519);
                p016b1.j.a("RV OnBindView");
            }
            e10.f25655s = this;
            l(e10, i10, e10.o());
            if (z10) {
                e10.d();
                ViewGroup.LayoutParams layoutParams = e10.f25637a.getLayoutParams();
                if (layoutParams instanceof q) {
                    ((q) layoutParams).f25706c = true;
                }
                p016b1.j.b();
            }
        }

        boolean b() {
            int i10 = g.f25661a[this.f25664c.ordinal()];
            return i10 != 1 && (i10 != 2 || d() > 0);
        }

        public final E c(ViewGroup viewGroup, int i10) {
            try {
                p016b1.j.a("RV CreateView");
                E eM = m(viewGroup, i10);
                if (eM.f25637a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                eM.f25642f = i10;
                p016b1.j.b();
                return eM;
            } catch (Throwable th) {
                p016b1.j.b();
                throw th;
            }
        }

        public abstract int d();

        public long e(int i10) {
            return -1L;
        }

        public int f(int i10) {
            return 0;
        }

        public final boolean g() {
            return this.f25662a.a();
        }

        public final boolean h() {
            return this.f25663b;
        }

        public final void i() {
            this.f25662a.b();
        }

        public void j(RecyclerView recyclerView) {
        }

        public abstract void k(E e10, int i10);

        public void l(E e10, int i10, List list) {
            k(e10, i10);
        }

        public abstract E m(ViewGroup viewGroup, int i10);

        public void n(RecyclerView recyclerView) {
        }

        public boolean o(E e10) {
            return false;
        }

        public void p(E e10) {
        }

        public void q(E e10) {
        }

        public void r(E e10) {
        }

        public void s(j jVar) {
            this.f25662a.registerObserver(jVar);
        }

        public void t(boolean z10) {
            if (g()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f25663b = z10;
        }

        public void u(j jVar) {
            this.f25662a.unregisterObserver(jVar);
        }
    }

    static class i extends Observable {
        i() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).a();
            }
        }
    }

    public static abstract class j {
        public abstract void a();
    }

    public interface k {
    }

    public static class l {
        protected abstract EdgeEffect a(RecyclerView recyclerView, int i10);
    }

    public static abstract class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f25669a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList f25670b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f25671c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f25672d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f25673e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f25674f = 250;

        interface a {
            void a(E e10);
        }

        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f25675a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f25676b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f25677c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f25678d;

            public b a(E e10) {
                return b(e10, 0);
            }

            public b b(E e10, int i10) {
                View view = e10.f25637a;
                this.f25675a = view.getLeft();
                this.f25676b = view.getTop();
                this.f25677c = view.getRight();
                this.f25678d = view.getBottom();
                return this;
            }
        }

        static int e(E e10) {
            int i10 = e10.f25646j;
            int i11 = i10 & 14;
            if (e10.t()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int iN = e10.n();
                int iJ = e10.j();
                if (iN != -1 && iJ != -1 && iN != iJ) {
                    return i11 | 2048;
                }
            }
            return i11;
        }

        public abstract boolean a(E e10, b bVar, b bVar2);

        public abstract boolean b(E e10, E e11, b bVar, b bVar2);

        public abstract boolean c(E e10, b bVar, b bVar2);

        public abstract boolean d(E e10, b bVar, b bVar2);

        public abstract boolean f(E e10);

        public boolean g(E e10, List list) {
            return f(e10);
        }

        public final void h(E e10) {
            r(e10);
            a aVar = this.f25669a;
            if (aVar != null) {
                aVar.a(e10);
            }
        }

        public final void i() {
            if (this.f25670b.size() <= 0) {
                this.f25670b.clear();
            } else {
                android.support.v4.media.session.b.a(this.f25670b.get(0));
                throw null;
            }
        }

        public abstract void j(E e10);

        public abstract void k();

        public long l() {
            return this.f25671c;
        }

        public long m() {
            return this.f25674f;
        }

        public long n() {
            return this.f25673e;
        }

        public long o() {
            return this.f25672d;
        }

        public abstract boolean p();

        public b q() {
            return new b();
        }

        public void r(E e10) {
        }

        public b s(A a10, E e10) {
            return q().a(e10);
        }

        public b t(A a10, E e10, int i10, List list) {
            return q().a(e10);
        }

        public abstract void u();

        void v(a aVar) {
            this.f25669a = aVar;
        }
    }

    private class n implements m.a {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.a
        public void a(E e10) {
            e10.G(true);
            if (e10.f25644h != null && e10.f25645i == null) {
                e10.f25644h = null;
            }
            e10.f25645i = null;
            if (e10.I() || RecyclerView.this.b1(e10.f25637a) || !e10.x()) {
                return;
            }
            RecyclerView.this.removeDetachedView(e10.f25637a, false);
        }
    }

    public static abstract class o {
        public void d(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, A a10) {
            d(rect, ((q) view.getLayoutParams()).a(), recyclerView);
        }

        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        public void g(Canvas canvas, RecyclerView recyclerView, A a10) {
            f(canvas, recyclerView);
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void i(Canvas canvas, RecyclerView recyclerView, A a10) {
            h(canvas, recyclerView);
        }
    }

    public static abstract class r {
        public abstract boolean a(int i10, int i11);
    }

    public interface s {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z10);
    }

    public static abstract class t {
        public void a(RecyclerView recyclerView, int i10) {
        }

        public abstract void b(RecyclerView recyclerView, int i10, int i11);
    }

    public static class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray f25708a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25709b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Set f25710c = Collections.newSetFromMap(new IdentityHashMap());

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList f25711a = new ArrayList();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f25712b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f25713c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f25714d = 0;

            a() {
            }
        }

        private a i(int i10) {
            a aVar = (a) this.f25708a.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f25708a.put(i10, aVar2);
            return aVar2;
        }

        void a() {
            this.f25709b++;
        }

        void b(h hVar) {
            this.f25710c.add(hVar);
        }

        public void c() {
            for (int i10 = 0; i10 < this.f25708a.size(); i10++) {
                a aVar = (a) this.f25708a.valueAt(i10);
                Iterator it = aVar.f25711a.iterator();
                while (it.hasNext()) {
                    p157l1.a.b(((E) it.next()).f25637a);
                }
                aVar.f25711a.clear();
            }
        }

        void d() {
            this.f25709b--;
        }

        void e(h hVar, boolean z10) {
            this.f25710c.remove(hVar);
            if (this.f25710c.size() != 0 || z10) {
                return;
            }
            for (int i10 = 0; i10 < this.f25708a.size(); i10++) {
                SparseArray sparseArray = this.f25708a;
                ArrayList arrayList = ((a) sparseArray.get(sparseArray.keyAt(i10))).f25711a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    p157l1.a.b(((E) arrayList.get(i11)).f25637a);
                }
            }
        }

        void f(int i10, long j10) {
            a aVarI = i(i10);
            aVarI.f25714d = l(aVarI.f25714d, j10);
        }

        void g(int i10, long j10) {
            a aVarI = i(i10);
            aVarI.f25713c = l(aVarI.f25713c, j10);
        }

        public E h(int i10) {
            a aVar = (a) this.f25708a.get(i10);
            if (aVar == null || aVar.f25711a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.f25711a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((E) arrayList.get(size)).r()) {
                    return (E) arrayList.remove(size);
                }
            }
            return null;
        }

        void j(h hVar, h hVar2, boolean z10) {
            if (hVar != null) {
                d();
            }
            if (!z10 && this.f25709b == 0) {
                c();
            }
            if (hVar2 != null) {
                a();
            }
        }

        public void k(E e10) {
            int iL = e10.l();
            ArrayList arrayList = i(iL).f25711a;
            if (((a) this.f25708a.get(iL)).f25712b <= arrayList.size()) {
                p157l1.a.b(e10.f25637a);
            } else {
                e10.D();
                arrayList.add(e10);
            }
        }

        long l(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        boolean m(int i10, long j10, long j11) {
            long j12 = i(i10).f25714d;
            return j12 == 0 || j10 + j12 < j11;
        }

        boolean n(int i10, long j10, long j11) {
            long j12 = i(i10).f25713c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    public final class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList f25715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f25716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList f25717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f25718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f25719e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25720f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        u f25721g;

        public v() {
            ArrayList arrayList = new ArrayList();
            this.f25715a = arrayList;
            this.f25716b = null;
            this.f25717c = new ArrayList();
            this.f25718d = Collections.unmodifiableList(arrayList);
            this.f25719e = 2;
            this.f25720f = 2;
        }

        private void B(h hVar) {
            C(hVar, false);
        }

        private void C(h hVar, boolean z10) {
            u uVar = this.f25721g;
            if (uVar != null) {
                uVar.e(hVar, z10);
            }
        }

        private boolean M(E e10, int i10, int i11, long j10) {
            e10.f25655s = null;
            e10.f25654r = RecyclerView.this;
            int iL = e10.l();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j10 != Long.MAX_VALUE && !this.f25721g.m(iL, nanoTime, j10)) {
                return false;
            }
            RecyclerView.this.f25540C.a(e10, i10);
            this.f25721g.f(e10.l(), RecyclerView.this.getNanoTime() - nanoTime);
            b(e10);
            if (!RecyclerView.this.f25609y0.e()) {
                return true;
            }
            e10.f25643g = i11;
            return true;
        }

        private void b(E e10) {
            if (RecyclerView.this.w0()) {
                View view = e10.f25637a;
                if (AbstractC1735a0.x(view) == 0) {
                    AbstractC1735a0.v0(view, 1);
                }
                androidx.recyclerview.widget.k kVar = RecyclerView.this.f25547F0;
                if (kVar == null) {
                    return;
                }
                C1734a c1734aN = kVar.n();
                if (c1734aN instanceof androidx.recyclerview.widget.k.a) {
                    ((androidx.recyclerview.widget.k.a) c1734aN).o(view);
                }
                AbstractC1735a0.m0(view, c1734aN);
            }
        }

        private void q(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(E e10) {
            View view = e10.f25637a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        private void u() {
            if (this.f25721g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f25540C == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f25721g.b(RecyclerView.this.f25540C);
            }
        }

        void A() {
            for (int i10 = 0; i10 < this.f25717c.size(); i10++) {
                p157l1.a.b(((E) this.f25717c.get(i10)).f25637a);
            }
            B(RecyclerView.this.f25540C);
        }

        void D(View view) {
            E eI0 = RecyclerView.i0(view);
            eI0.f25650n = null;
            eI0.f25651o = false;
            eI0.e();
            H(eI0);
        }

        void E() {
            for (int size = this.f25717c.size() - 1; size >= 0; size--) {
                F(size);
            }
            this.f25717c.clear();
            if (RecyclerView.f25530W0) {
                RecyclerView.this.f25607x0.b();
            }
        }

        void F(int i10) {
            a((E) this.f25717c.get(i10), true);
            this.f25717c.remove(i10);
        }

        public void G(View view) {
            E eI0 = RecyclerView.i0(view);
            if (eI0.x()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (eI0.w()) {
                eI0.K();
            } else if (eI0.L()) {
                eI0.e();
            }
            H(eI0);
            if (RecyclerView.this.f25582g0 == null || eI0.u()) {
                return;
            }
            RecyclerView.this.f25582g0.j(eI0);
        }

        void H(E e10) {
            boolean z10;
            boolean z11 = false;
            boolean z12 = true;
            if (e10.w() || e10.f25637a.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(e10.w());
                sb2.append(" isAttached:");
                sb2.append(e10.f25637a.getParent() != null);
                sb2.append(RecyclerView.this.S());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (e10.x()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + e10 + RecyclerView.this.S());
            }
            if (e10.J()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.S());
            }
            boolean zH = e10.h();
            h hVar = RecyclerView.this.f25540C;
            if ((hVar != null && zH && hVar.o(e10)) || e10.u()) {
                if (this.f25720f <= 0 || e10.p(526)) {
                    z10 = false;
                } else {
                    int size = this.f25717c.size();
                    if (size >= this.f25720f && size > 0) {
                        F(0);
                        size--;
                    }
                    if (RecyclerView.f25530W0 && size > 0 && !RecyclerView.this.f25607x0.d(e10.f25639c)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.f25607x0.d(((E) this.f25717c.get(i10)).f25639c)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.f25717c.add(size, e10);
                    z10 = true;
                }
                if (z10) {
                    z12 = false;
                } else {
                    a(e10, true);
                }
                z11 = z10;
            } else {
                z12 = false;
            }
            RecyclerView.this.f25604w.q(e10);
            if (z11 || z12 || !zH) {
                return;
            }
            p157l1.a.b(e10.f25637a);
            e10.f25655s = null;
            e10.f25654r = null;
        }

        void I(View view) {
            E eI0 = RecyclerView.i0(view);
            if (!eI0.p(12) && eI0.y() && !RecyclerView.this.p(eI0)) {
                if (this.f25716b == null) {
                    this.f25716b = new ArrayList();
                }
                eI0.H(this, true);
                this.f25716b.add(eI0);
                return;
            }
            if (!eI0.t() || eI0.v() || RecyclerView.this.f25540C.h()) {
                eI0.H(this, false);
                this.f25715a.add(eI0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.S());
            }
        }

        void J(u uVar) {
            B(RecyclerView.this.f25540C);
            u uVar2 = this.f25721g;
            if (uVar2 != null) {
                uVar2.d();
            }
            this.f25721g = uVar;
            if (uVar != null && RecyclerView.this.getAdapter() != null) {
                this.f25721g.a();
            }
            u();
        }

        void K(C c10) {
        }

        public void L(int i10) {
            this.f25719e = i10;
            P();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:67:0x014a  */
        /* JADX WARN: Code duplicated, block: B:73:0x0176  */
        /* JADX WARN: Code duplicated, block: B:75:0x017c  */
        /* JADX WARN: Code duplicated, block: B:84:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:85:0x01af  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:88:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:91:0x01cb A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:93:0x01ce  */
        E N(int i10, boolean z10, long j10) {
            E eC;
            boolean z11;
            E e10;
            boolean z12;
            boolean zM;
            ViewGroup.LayoutParams layoutParams;
            q qVar;
            int iM;
            RecyclerView recyclerViewY;
            if (i10 < 0 || i10 >= RecyclerView.this.f25609y0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i10 + "(" + i10 + "). Item count:" + RecyclerView.this.f25609y0.b() + RecyclerView.this.S());
            }
            if (RecyclerView.this.f25609y0.e()) {
                eC = h(i10);
                if (eC != null) {
                    z11 = true;
                }
                if (eC == null && (eC = m(i10, z10)) != null) {
                    if (Q(eC)) {
                        z11 = true;
                    } else {
                        if (!z10) {
                            eC.b(4);
                            if (eC.w()) {
                                RecyclerView.this.removeDetachedView(eC.f25637a, false);
                                eC.K();
                            } else if (eC.L()) {
                                eC.e();
                            }
                            H(eC);
                        }
                        eC = null;
                    }
                }
                if (eC == null) {
                    iM = RecyclerView.this.f25600u.m(i10);
                    if (iM >= 0 || iM >= RecyclerView.this.f25540C.d()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM + ").state:" + RecyclerView.this.f25609y0.b() + RecyclerView.this.S());
                    }
                    int iF = RecyclerView.this.f25540C.f(iM);
                    if (RecyclerView.this.f25540C.h() && (eC = l(RecyclerView.this.f25540C.e(iM), iF, z10)) != null) {
                        eC.f25639c = iM;
                        z11 = true;
                    }
                    if (eC == null) {
                        E eH = i().h(iF);
                        if (eH != null) {
                            eH.D();
                            if (RecyclerView.f25527T0) {
                                r(eH);
                            }
                        }
                        eC = eH;
                    }
                    if (eC == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j10 != Long.MAX_VALUE && !this.f25721g.n(iF, nanoTime, j10)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        eC = recyclerView.f25540C.c(recyclerView, iF);
                        if (RecyclerView.f25530W0 && (recyclerViewY = RecyclerView.Y(eC.f25637a)) != null) {
                            eC.f25638b = new WeakReference(recyclerViewY);
                        }
                        this.f25721g.g(iF, RecyclerView.this.getNanoTime() - nanoTime);
                    }
                }
                e10 = eC;
                z12 = z11;
                if (z12 && !RecyclerView.this.f25609y0.e() && e10.p(8192)) {
                    e10.F(0, 8192);
                    if (RecyclerView.this.f25609y0.f25622k) {
                        int iE = m.e(e10) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.V0(e10, recyclerView2.f25582g0.t(recyclerView2.f25609y0, e10, iE, e10.o()));
                    }
                }
                if (RecyclerView.this.f25609y0.e() || !e10.s()) {
                    if (e10.s() || e10.z() || e10.t()) {
                        zM = M(e10, RecyclerView.this.f25600u.m(i10), i10, j10);
                    }
                    layoutParams = e10.f25637a.getLayoutParams();
                    if (layoutParams == null) {
                        qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                        e10.f25637a.setLayoutParams(qVar);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        qVar = (q) layoutParams;
                    } else {
                        qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                        e10.f25637a.setLayoutParams(qVar);
                    }
                    qVar.f25704a = e10;
                    qVar.f25707d = !z12 && zM;
                    return e10;
                }
                e10.f25643g = i10;
                zM = false;
                layoutParams = e10.f25637a.getLayoutParams();
                if (layoutParams == null) {
                    qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                    e10.f25637a.setLayoutParams(qVar);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                    e10.f25637a.setLayoutParams(qVar);
                } else {
                    qVar = (q) layoutParams;
                }
                qVar.f25704a = e10;
                qVar.f25707d = !z12 && zM;
                return e10;
            }
            eC = null;
            z11 = false;
            if (eC == null) {
                if (Q(eC)) {
                    if (!z10) {
                        eC.b(4);
                        if (eC.w()) {
                            RecyclerView.this.removeDetachedView(eC.f25637a, false);
                            eC.K();
                        } else if (eC.L()) {
                            eC.e();
                        }
                        H(eC);
                    }
                    eC = null;
                } else {
                    z11 = true;
                }
            }
            if (eC == null) {
                iM = RecyclerView.this.f25600u.m(i10);
                if (iM >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM + ").state:" + RecyclerView.this.f25609y0.b() + RecyclerView.this.S());
            }
            e10 = eC;
            z12 = z11;
            if (z12) {
                e10.F(0, 8192);
                if (RecyclerView.this.f25609y0.f25622k) {
                    int iE2 = m.e(e10) | 4096;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.V0(e10, recyclerView3.f25582g0.t(recyclerView3.f25609y0, e10, iE2, e10.o()));
                }
            }
            if (RecyclerView.this.f25609y0.e()) {
                if (e10.s()) {
                }
                zM = M(e10, RecyclerView.this.f25600u.m(i10), i10, j10);
            } else {
                if (e10.s()) {
                }
                zM = M(e10, RecyclerView.this.f25600u.m(i10), i10, j10);
            }
            layoutParams = e10.f25637a.getLayoutParams();
            if (layoutParams == null) {
                qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                e10.f25637a.setLayoutParams(qVar);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                e10.f25637a.setLayoutParams(qVar);
            } else {
                qVar = (q) layoutParams;
            }
            qVar.f25704a = e10;
            qVar.f25707d = !z12 && zM;
            return e10;
        }

        void O(E e10) {
            if (e10.f25651o) {
                this.f25716b.remove(e10);
            } else {
                this.f25715a.remove(e10);
            }
            e10.f25650n = null;
            e10.f25651o = false;
            e10.e();
        }

        void P() {
            p pVar = RecyclerView.this.f25542D;
            this.f25720f = this.f25719e + (pVar != null ? pVar.f25692m : 0);
            for (int size = this.f25717c.size() - 1; size >= 0 && this.f25717c.size() > this.f25720f; size--) {
                F(size);
            }
        }

        boolean Q(E e10) {
            if (e10.v()) {
                return RecyclerView.this.f25609y0.e();
            }
            int i10 = e10.f25639c;
            if (i10 >= 0 && i10 < RecyclerView.this.f25540C.d()) {
                if (RecyclerView.this.f25609y0.e() || RecyclerView.this.f25540C.f(e10.f25639c) == e10.l()) {
                    return !RecyclerView.this.f25540C.h() || e10.k() == RecyclerView.this.f25540C.e(e10.f25639c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + e10 + RecyclerView.this.S());
        }

        void R(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f25717c.size() - 1; size >= 0; size--) {
                E e10 = (E) this.f25717c.get(size);
                if (e10 != null && (i12 = e10.f25639c) >= i10 && i12 < i13) {
                    e10.b(2);
                    F(size);
                }
            }
        }

        void a(E e10, boolean z10) {
            RecyclerView.r(e10);
            View view = e10.f25637a;
            androidx.recyclerview.widget.k kVar = RecyclerView.this.f25547F0;
            if (kVar != null) {
                C1734a c1734aN = kVar.n();
                AbstractC1735a0.m0(view, c1734aN instanceof androidx.recyclerview.widget.k.a ? ((androidx.recyclerview.widget.k.a) c1734aN).n(view) : null);
            }
            if (z10) {
                g(e10);
            }
            e10.f25655s = null;
            e10.f25654r = null;
            i().k(e10);
        }

        public void c() {
            this.f25715a.clear();
            E();
        }

        void d() {
            int size = this.f25717c.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((E) this.f25717c.get(i10)).c();
            }
            int size2 = this.f25715a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((E) this.f25715a.get(i11)).c();
            }
            ArrayList arrayList = this.f25716b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ((E) this.f25716b.get(i12)).c();
                }
            }
        }

        void e() {
            this.f25715a.clear();
            ArrayList arrayList = this.f25716b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.f25609y0.b()) {
                return !RecyclerView.this.f25609y0.e() ? i10 : RecyclerView.this.f25600u.m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.f25609y0.b() + RecyclerView.this.S());
        }

        void g(E e10) {
            RecyclerView.this.getClass();
            if (RecyclerView.this.f25544E.size() > 0) {
                android.support.v4.media.session.b.a(RecyclerView.this.f25544E.get(0));
                throw null;
            }
            h hVar = RecyclerView.this.f25540C;
            if (hVar != null) {
                hVar.r(e10);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f25609y0 != null) {
                recyclerView.f25604w.q(e10);
            }
        }

        E h(int i10) {
            int size;
            int iM;
            ArrayList arrayList = this.f25716b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    E e10 = (E) this.f25716b.get(i11);
                    if (!e10.L() && e10.m() == i10) {
                        e10.b(32);
                        return e10;
                    }
                }
                if (RecyclerView.this.f25540C.h() && (iM = RecyclerView.this.f25600u.m(i10)) > 0 && iM < RecyclerView.this.f25540C.d()) {
                    long jE = RecyclerView.this.f25540C.e(iM);
                    for (int i12 = 0; i12 < size; i12++) {
                        E e11 = (E) this.f25716b.get(i12);
                        if (!e11.L() && e11.k() == jE) {
                            e11.b(32);
                            return e11;
                        }
                    }
                }
            }
            return null;
        }

        u i() {
            if (this.f25721g == null) {
                this.f25721g = new u();
                u();
            }
            return this.f25721g;
        }

        int j() {
            return this.f25715a.size();
        }

        public List k() {
            return this.f25718d;
        }

        E l(long j10, int i10, boolean z10) {
            for (int size = this.f25715a.size() - 1; size >= 0; size--) {
                E e10 = (E) this.f25715a.get(size);
                if (e10.k() == j10 && !e10.L()) {
                    if (i10 == e10.l()) {
                        e10.b(32);
                        if (e10.v() && !RecyclerView.this.f25609y0.e()) {
                            e10.F(2, 14);
                        }
                        return e10;
                    }
                    if (!z10) {
                        this.f25715a.remove(size);
                        RecyclerView.this.removeDetachedView(e10.f25637a, false);
                        D(e10.f25637a);
                    }
                }
            }
            int size2 = this.f25717c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                E e11 = (E) this.f25717c.get(size2);
                if (e11.k() == j10 && !e11.r()) {
                    if (i10 == e11.l()) {
                        if (!z10) {
                            this.f25717c.remove(size2);
                        }
                        return e11;
                    }
                    if (!z10) {
                        F(size2);
                        return null;
                    }
                }
            }
        }

        E m(int i10, boolean z10) {
            View viewE;
            int size = this.f25715a.size();
            for (int i11 = 0; i11 < size; i11++) {
                E e10 = (E) this.f25715a.get(i11);
                if (!e10.L() && e10.m() == i10 && !e10.t() && (RecyclerView.this.f25609y0.f25619h || !e10.v())) {
                    e10.b(32);
                    return e10;
                }
            }
            if (z10 || (viewE = RecyclerView.this.f25602v.e(i10)) == null) {
                int size2 = this.f25717c.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    E e11 = (E) this.f25717c.get(i12);
                    if (!e11.t() && e11.m() == i10 && !e11.r()) {
                        if (!z10) {
                            this.f25717c.remove(i12);
                        }
                        return e11;
                    }
                }
                return null;
            }
            E eI0 = RecyclerView.i0(viewE);
            RecyclerView.this.f25602v.s(viewE);
            int iM = RecyclerView.this.f25602v.m(viewE);
            if (iM != -1) {
                RecyclerView.this.f25602v.d(iM);
                I(viewE);
                eI0.b(8224);
                return eI0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + eI0 + RecyclerView.this.S());
        }

        View n(int i10) {
            return ((E) this.f25715a.get(i10)).f25637a;
        }

        public View o(int i10) {
            return p(i10, false);
        }

        View p(int i10, boolean z10) {
            return N(i10, z10, Long.MAX_VALUE).f25637a;
        }

        void s() {
            int size = this.f25717c.size();
            for (int i10 = 0; i10 < size; i10++) {
                q qVar = (q) ((E) this.f25717c.get(i10)).f25637a.getLayoutParams();
                if (qVar != null) {
                    qVar.f25706c = true;
                }
            }
        }

        void t() {
            int size = this.f25717c.size();
            for (int i10 = 0; i10 < size; i10++) {
                E e10 = (E) this.f25717c.get(i10);
                if (e10 != null) {
                    e10.b(6);
                    e10.a(null);
                }
            }
            h hVar = RecyclerView.this.f25540C;
            if (hVar == null || !hVar.h()) {
                E();
            }
        }

        void v(int i10, int i11) {
            int size = this.f25717c.size();
            for (int i12 = 0; i12 < size; i12++) {
                E e10 = (E) this.f25717c.get(i12);
                if (e10 != null && e10.f25639c >= i10) {
                    e10.A(i11, false);
                }
            }
        }

        void w(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f25717c.size();
            for (int i16 = 0; i16 < size; i16++) {
                E e10 = (E) this.f25717c.get(i16);
                if (e10 != null && (i15 = e10.f25639c) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        e10.A(i11 - i10, false);
                    } else {
                        e10.A(i12, false);
                    }
                }
            }
        }

        void x(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f25717c.size() - 1; size >= 0; size--) {
                E e10 = (E) this.f25717c.get(size);
                if (e10 != null) {
                    int i13 = e10.f25639c;
                    if (i13 >= i12) {
                        e10.A(-i11, z10);
                    } else if (i13 >= i10) {
                        e10.b(8);
                        F(size);
                    }
                }
            }
        }

        void y(h hVar, h hVar2, boolean z10) {
            c();
            C(hVar, true);
            i().j(hVar, hVar2, z10);
            u();
        }

        void z() {
            u();
        }
    }

    public interface w {
    }

    private class x extends j {
        x() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            RecyclerView.this.o(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f25609y0.f25618g = true;
            recyclerView.T0(true);
            if (RecyclerView.this.f25600u.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }
    }

    public static abstract class z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f25726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f25727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f25728d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f25729e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f25730f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f25732h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f25725a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a f25731g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f25733a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f25734b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f25735c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f25736d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f25737e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f25738f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f25739g;

            public a(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f25737e != null && this.f25735c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f25735c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f25736d >= 0;
            }

            public void b(int i10) {
                this.f25736d = i10;
            }

            void c(RecyclerView recyclerView) {
                int i10 = this.f25736d;
                if (i10 >= 0) {
                    this.f25736d = -1;
                    recyclerView.z0(i10);
                    this.f25738f = false;
                } else {
                    if (!this.f25738f) {
                        this.f25739g = 0;
                        return;
                    }
                    e();
                    recyclerView.f25603v0.e(this.f25733a, this.f25734b, this.f25735c, this.f25737e);
                    int i11 = this.f25739g + 1;
                    this.f25739g = i11;
                    if (i11 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f25738f = false;
                }
            }

            public void d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f25733a = i10;
                this.f25734b = i11;
                this.f25735c = i12;
                this.f25737e = interpolator;
                this.f25738f = true;
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f25736d = -1;
                this.f25738f = false;
                this.f25739g = 0;
                this.f25733a = i10;
                this.f25734b = i11;
                this.f25735c = i12;
                this.f25737e = interpolator;
            }
        }

        public interface b {
            PointF c(int i10);
        }

        public PointF a(int i10) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).c(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i10) {
            return this.f25726b.f25542D.H(i10);
        }

        public int c() {
            return this.f25726b.f25542D.O();
        }

        public int d(View view) {
            return this.f25726b.g0(view);
        }

        public p e() {
            return this.f25727c;
        }

        public int f() {
            return this.f25725a;
        }

        public boolean g() {
            return this.f25728d;
        }

        public boolean h() {
            return this.f25729e;
        }

        protected void i(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void j(int i10, int i11) {
            PointF pointFA;
            RecyclerView recyclerView = this.f25726b;
            if (this.f25725a == -1 || recyclerView == null) {
                r();
            }
            if (this.f25728d && this.f25730f == null && this.f25727c != null && (pointFA = a(this.f25725a)) != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.m1((int) Math.signum(f10), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f25728d = false;
            View view = this.f25730f;
            if (view != null) {
                if (d(view) == this.f25725a) {
                    o(this.f25730f, recyclerView.f25609y0, this.f25731g);
                    this.f25731g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f25730f = null;
                }
            }
            if (this.f25729e) {
                l(i10, i11, recyclerView.f25609y0, this.f25731g);
                boolean zA = this.f25731g.a();
                this.f25731g.c(recyclerView);
                if (zA && this.f25729e) {
                    this.f25728d = true;
                    recyclerView.f25603v0.d();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f25730f = view;
            }
        }

        protected abstract void l(int i10, int i11, A a10, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, A a10, a aVar);

        public void p(int i10) {
            this.f25725a = i10;
        }

        void q(RecyclerView recyclerView, p pVar) {
            recyclerView.f25603v0.f();
            if (this.f25732h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f25726b = recyclerView;
            this.f25727c = pVar;
            int i10 = this.f25725a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f25609y0.f25612a = i10;
            this.f25729e = true;
            this.f25728d = true;
            this.f25730f = b(f());
            m();
            this.f25726b.f25603v0.d();
            this.f25732h = true;
        }

        protected final void r() {
            if (this.f25729e) {
                this.f25729e = false;
                n();
                this.f25726b.f25609y0.f25612a = -1;
                this.f25730f = null;
                this.f25725a = -1;
                this.f25728d = false;
                this.f25727c.j1(this);
                this.f25727c = null;
                this.f25726b = null;
            }
        }
    }

    static {
        Class cls = Integer.TYPE;
        f25533Z0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f25534a1 = new InterpolatorC1869c();
        f25535b1 = new B();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, V2.a.f17603a);
    }

    private boolean A(int i10, int i11) {
        X(this.f25549G0);
        int[] iArr = this.f25549G0;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    private void C0(int i10, int i11, MotionEvent motionEvent, int i12) {
        p pVar = this.f25542D;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f25564O) {
            return;
        }
        int[] iArr = this.f25557K0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zP = pVar.p();
        boolean zQ = this.f25542D.q();
        int i13 = zQ ? (zP ? 1 : 0) | 2 : zP ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iY0 = i10 - Y0(i10, height);
        int iZ0 = i11 - Z0(i11, width);
        y1(i13, i12);
        if (I(zP ? iY0 : 0, zQ ? iZ0 : 0, this.f25557K0, this.f25553I0, i12)) {
            int[] iArr2 = this.f25557K0;
            iY0 -= iArr2[0];
            iZ0 -= iArr2[1];
        }
        l1(zP ? iY0 : 0, zQ ? iZ0 : 0, motionEvent, i12);
        e eVar = this.f25605w0;
        if (eVar != null && (iY0 != 0 || iZ0 != 0)) {
            eVar.f(this, iY0, iZ0);
        }
        B1(i12);
    }

    private void D() {
        int i10 = this.f25568Q;
        this.f25568Q = 0;
        if (i10 == 0 || !w0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        AbstractC2413b.c(accessibilityEventObtain, i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void D1() {
        this.f25603v0.f();
        p pVar = this.f25542D;
        if (pVar != null) {
            pVar.O1();
        }
    }

    private void F() {
        this.f25609y0.a(1);
        T(this.f25609y0);
        this.f25609y0.f25621j = false;
        x1();
        this.f25604w.f();
        K0();
        S0();
        j1();
        A a10 = this.f25609y0;
        a10.f25620i = a10.f25622k && this.f25541C0;
        this.f25541C0 = false;
        this.f25539B0 = false;
        a10.f25619h = a10.f25623l;
        a10.f25617f = this.f25540C.d();
        X(this.f25549G0);
        if (this.f25609y0.f25622k) {
            int iG = this.f25602v.g();
            for (int i10 = 0; i10 < iG; i10++) {
                E eI0 = i0(this.f25602v.f(i10));
                if (!eI0.J() && (!eI0.t() || this.f25540C.h())) {
                    this.f25604w.e(eI0, this.f25582g0.t(this.f25609y0, eI0, m.e(eI0), eI0.o()));
                    if (this.f25609y0.f25620i && eI0.y() && !eI0.v() && !eI0.J() && !eI0.t()) {
                        this.f25604w.c(f0(eI0), eI0);
                    }
                }
            }
        }
        if (this.f25609y0.f25623l) {
            k1();
            A a11 = this.f25609y0;
            boolean z10 = a11.f25618g;
            a11.f25618g = false;
            this.f25542D.b1(this.f25596s, a11);
            this.f25609y0.f25618g = z10;
            for (int i11 = 0; i11 < this.f25602v.g(); i11++) {
                E eI1 = i0(this.f25602v.f(i11));
                if (!eI1.J() && !this.f25604w.i(eI1)) {
                    int iE = m.e(eI1);
                    boolean zP = eI1.p(8192);
                    if (!zP) {
                        iE |= 4096;
                    }
                    m.b bVarT = this.f25582g0.t(this.f25609y0, eI1, iE, eI1.o());
                    if (zP) {
                        V0(eI1, bVarT);
                    } else {
                        this.f25604w.a(eI1, bVarT);
                    }
                }
            }
            s();
        } else {
            s();
        }
        L0();
        A1(false);
        this.f25609y0.f25616e = 2;
    }

    private void G() {
        x1();
        K0();
        this.f25609y0.a(6);
        this.f25600u.j();
        this.f25609y0.f25617f = this.f25540C.d();
        this.f25609y0.f25615d = 0;
        if (this.f25598t != null && this.f25540C.b()) {
            Parcelable parcelable = this.f25598t.f25724s;
            if (parcelable != null) {
                this.f25542D.g1(parcelable);
            }
            this.f25598t = null;
        }
        A a10 = this.f25609y0;
        a10.f25619h = false;
        this.f25542D.b1(this.f25596s, a10);
        A a11 = this.f25609y0;
        a11.f25618g = false;
        a11.f25622k = a11.f25622k && this.f25582g0 != null;
        a11.f25616e = 4;
        L0();
        A1(false);
    }

    private void H() {
        RecyclerView recyclerView;
        this.f25609y0.a(4);
        x1();
        K0();
        A a10 = this.f25609y0;
        a10.f25616e = 1;
        if (a10.f25622k) {
            for (int iG = this.f25602v.g() - 1; iG >= 0; iG--) {
                E eI0 = i0(this.f25602v.f(iG));
                if (!eI0.J()) {
                    long jF0 = f0(eI0);
                    m.b bVarS = this.f25582g0.s(this.f25609y0, eI0);
                    E eG = this.f25604w.g(jF0);
                    if (eG == null || eG.J()) {
                        this.f25604w.d(eI0, bVarS);
                    } else {
                        boolean zH = this.f25604w.h(eG);
                        boolean zH2 = this.f25604w.h(eI0);
                        if (zH && eG == eI0) {
                            this.f25604w.d(eI0, bVarS);
                        } else {
                            m.b bVarN = this.f25604w.n(eG);
                            this.f25604w.d(eI0, bVarS);
                            m.b bVarM = this.f25604w.m(eI0);
                            if (bVarN == null) {
                                o0(jF0, eI0, eG);
                            } else {
                                m(eG, eI0, bVarN, bVarM, zH, zH2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f25604w.o(recyclerView.f25569Q0);
        } else {
            recyclerView = this;
        }
        recyclerView.f25542D.p1(recyclerView.f25596s);
        A a11 = recyclerView.f25609y0;
        a11.f25614c = a11.f25617f;
        recyclerView.f25573U = false;
        recyclerView.f25574V = false;
        a11.f25622k = false;
        a11.f25623l = false;
        recyclerView.f25542D.f25687h = false;
        ArrayList arrayList = recyclerView.f25596s.f25716b;
        if (arrayList != null) {
            arrayList.clear();
        }
        p pVar = recyclerView.f25542D;
        if (pVar.f25693n) {
            pVar.f25692m = 0;
            pVar.f25693n = false;
            recyclerView.f25596s.P();
        }
        recyclerView.f25542D.c1(recyclerView.f25609y0);
        L0();
        A1(false);
        recyclerView.f25604w.f();
        int[] iArr = recyclerView.f25549G0;
        if (A(iArr[0], iArr[1])) {
            L(0, 0);
        }
        W0();
        h1();
    }

    private boolean N(MotionEvent motionEvent) {
        s sVar = this.f25550H;
        if (sVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return W(motionEvent);
        }
        sVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f25550H = null;
        }
        return true;
    }

    private void N0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f25584i0) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f25584i0 = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f25588m0 = x10;
            this.f25586k0 = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f25589n0 = y10;
            this.f25587l0 = y10;
        }
    }

    private boolean R0() {
        return this.f25582g0 != null && this.f25542D.P1();
    }

    private void S0() {
        boolean z10;
        if (this.f25573U) {
            this.f25600u.u();
            if (this.f25574V) {
                this.f25542D.W0(this);
            }
        }
        if (R0()) {
            this.f25600u.s();
        } else {
            this.f25600u.j();
        }
        boolean z11 = this.f25539B0 || this.f25541C0;
        this.f25609y0.f25622k = this.f25558L && this.f25582g0 != null && ((z10 = this.f25573U) || z11 || this.f25542D.f25687h) && (!z10 || this.f25540C.h());
        A a10 = this.f25609y0;
        a10.f25623l = a10.f25622k && z11 && !this.f25573U && R0();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void U0(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 >= 0.0f) {
            if (f11 > 0.0f) {
                Q();
                androidx.core.widget.d.d(this.f25580e0, f11 / getWidth(), f12 / getHeight());
            } else {
                z10 = false;
            }
            if (f13 < 0.0f) {
                R();
                androidx.core.widget.d.d(this.f25579d0, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > 0.0f) {
                O();
                androidx.core.widget.d.d(this.f25581f0, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z11 = z10;
            }
            if (z11 && f11 == 0.0f && f13 == 0.0f) {
                return;
            }
            AbstractC1735a0.d0(this);
        }
        P();
        androidx.core.widget.d.d(this.f25578c0, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        z10 = true;
        if (f13 < 0.0f) {
            R();
            androidx.core.widget.d.d(this.f25579d0, (-f13) / getHeight(), f10 / getWidth());
        } else if (f13 > 0.0f) {
            O();
            androidx.core.widget.d.d(this.f25581f0, f13 / getHeight(), 1.0f - (f10 / getWidth()));
        } else {
            z11 = z10;
        }
        if (z11) {
        }
        AbstractC1735a0.d0(this);
    }

    private boolean W(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f25548G.size();
        for (int i10 = 0; i10 < size; i10++) {
            s sVar = (s) this.f25548G.get(i10);
            if (sVar.b(this, motionEvent) && action != 3) {
                this.f25550H = sVar;
                return true;
            }
        }
        return false;
    }

    private void W0() {
        View viewFindViewById;
        if (!this.f25601u0 || this.f25540C == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f25532Y0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f25602v.n(focusedChild)) {
                    return;
                }
            } else if (this.f25602v.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewZ = null;
        E eB0 = (this.f25609y0.f25625n == -1 || !this.f25540C.h()) ? null : b0(this.f25609y0.f25625n);
        if (eB0 != null && !this.f25602v.n(eB0.f25637a) && eB0.f25637a.hasFocusable()) {
            viewZ = eB0.f25637a;
        } else if (this.f25602v.g() > 0) {
            viewZ = Z();
        }
        if (viewZ != null) {
            int i10 = this.f25609y0.f25626o;
            if (i10 != -1 && (viewFindViewById = viewZ.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewZ = viewFindViewById;
            }
            viewZ.requestFocus();
        }
    }

    private void X(int[] iArr) {
        int iG = this.f25602v.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iG; i12++) {
            E eI0 = i0(this.f25602v.f(i12));
            if (!eI0.J()) {
                int iM = eI0.m();
                if (iM < i10) {
                    i10 = iM;
                }
                if (iM > i11) {
                    i11 = iM;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    private void X0() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f25578c0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f25578c0.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f25579d0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f25579d0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f25580e0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f25580e0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f25581f0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f25581f0.isFinished();
        }
        if (zIsFinished) {
            AbstractC1735a0.d0(this);
        }
    }

    static RecyclerView Y(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewY = Y(viewGroup.getChildAt(i10));
            if (recyclerViewY != null) {
                return recyclerViewY;
            }
        }
        return null;
    }

    private int Y0(int i10, float f10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.f25578c0;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f25580e0;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f25580e0.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f25580e0, width, height);
                    if (androidx.core.widget.d.b(this.f25580e0) == 0.0f) {
                        this.f25580e0.onRelease();
                    }
                    f11 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f25578c0.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.f25578c0, -width, 1.0f - height);
                if (androidx.core.widget.d.b(this.f25578c0) == 0.0f) {
                    this.f25578c0.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    private View Z() {
        E eA0;
        A a10 = this.f25609y0;
        int i10 = a10.f25624m;
        if (i10 == -1) {
            i10 = 0;
        }
        int iB = a10.b();
        for (int i11 = i10; i11 < iB; i11++) {
            E eA1 = a0(i11);
            if (eA1 == null) {
                break;
            }
            if (eA1.f25637a.hasFocusable()) {
                return eA1.f25637a;
            }
        }
        int iMin = Math.min(iB, i10);
        do {
            iMin--;
            if (iMin < 0 || (eA0 = a0(iMin)) == null) {
                return null;
            }
        } while (!eA0.f25637a.hasFocusable());
        return eA0.f25637a;
    }

    private int Z0(int i10, float f10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.f25579d0;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f25581f0;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f25581f0.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f25581f0, height, 1.0f - width);
                    if (androidx.core.widget.d.b(this.f25581f0) == 0.0f) {
                        this.f25581f0.onRelease();
                    }
                    f11 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f25579d0.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.f25579d0, -height, width);
                if (androidx.core.widget.d.b(this.f25579d0) == 0.0f) {
                    this.f25579d0.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    private void g(E e10) {
        View view = e10.f25637a;
        boolean z10 = view.getParent() == this;
        this.f25596s.O(h0(view));
        if (e10.x()) {
            this.f25602v.c(view, -1, view.getLayoutParams(), true);
        } else if (z10) {
            this.f25602v.k(view);
        } else {
            this.f25602v.b(view, true);
        }
    }

    private void g1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f25610z.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof q) {
            q qVar = (q) layoutParams;
            if (!qVar.f25706c) {
                Rect rect = qVar.f25705b;
                Rect rect2 = this.f25610z;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f25610z);
            offsetRectIntoDescendantCoords(view, this.f25610z);
        }
        this.f25542D.w1(this, view, this.f25610z, !this.f25558L, view2 == null);
    }

    private androidx.core.view.D getScrollingChildHelper() {
        if (this.f25551H0 == null) {
            this.f25551H0 = new androidx.core.view.D(this);
        }
        return this.f25551H0;
    }

    private void h1() {
        A a10 = this.f25609y0;
        a10.f25625n = -1L;
        a10.f25624m = -1;
        a10.f25626o = -1;
    }

    static E i0(View view) {
        if (view == null) {
            return null;
        }
        return ((q) view.getLayoutParams()).f25704a;
    }

    private void i1() {
        VelocityTracker velocityTracker = this.f25585j0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        B1(0);
        X0();
    }

    static void j0(View view, Rect rect) {
        q qVar = (q) view.getLayoutParams();
        Rect rect2 = qVar.f25705b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
    }

    private void j1() {
        int iJ;
        View focusedChild = (this.f25601u0 && hasFocus() && this.f25540C != null) ? getFocusedChild() : null;
        E eV = focusedChild != null ? V(focusedChild) : null;
        if (eV == null) {
            h1();
            return;
        }
        this.f25609y0.f25625n = this.f25540C.h() ? eV.k() : -1L;
        A a10 = this.f25609y0;
        if (this.f25573U) {
            iJ = -1;
        } else {
            iJ = eV.v() ? eV.f25640d : eV.j();
        }
        a10.f25624m = iJ;
        this.f25609y0.f25626o = k0(eV.f25637a);
    }

    private int k0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private String l0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void m(E e10, E e11, m.b bVar, m.b bVar2, boolean z10, boolean z11) {
        e10.G(false);
        if (z10) {
            g(e10);
        }
        if (e10 != e11) {
            if (z11) {
                g(e11);
            }
            e10.f25644h = e11;
            g(e10);
            this.f25596s.O(e10);
            e11.G(false);
            e11.f25645i = e10;
        }
        if (this.f25582g0.b(e10, e11, bVar, bVar2)) {
            Q0();
        }
    }

    private float n0(int i10) {
        double dLog = Math.log((Math.abs(i10) * 0.35f) / (this.f25592q * 0.015f));
        float f10 = f25526S0;
        return (float) (((double) (this.f25592q * 0.015f)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog));
    }

    private void o0(long j10, E e10, E e11) {
        int iG = this.f25602v.g();
        for (int i10 = 0; i10 < iG; i10++) {
            E eI0 = i0(this.f25602v.f(i10));
            if (eI0 != e10 && f0(eI0) == j10) {
                h hVar = this.f25540C;
                if (hVar == null || !hVar.h()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + eI0 + " \n View Holder 2:" + e10 + S());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + eI0 + " \n View Holder 2:" + e10 + S());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + e11 + " cannot be found but it is necessary for " + e10 + S());
    }

    private void o1(h hVar, boolean z10, boolean z11) {
        h hVar2 = this.f25540C;
        if (hVar2 != null) {
            hVar2.u(this.f25594r);
            this.f25540C.n(this);
        }
        if (!z10 || z11) {
            a1();
        }
        this.f25600u.u();
        h hVar3 = this.f25540C;
        this.f25540C = hVar;
        if (hVar != null) {
            hVar.s(this.f25594r);
            hVar.j(this);
        }
        p pVar = this.f25542D;
        if (pVar != null) {
            pVar.I0(hVar3, this.f25540C);
        }
        this.f25596s.y(hVar3, this.f25540C, z10);
        this.f25609y0.f25618g = true;
    }

    private void q() {
        i1();
        setScrollState(0);
    }

    private boolean q0() {
        int iG = this.f25602v.g();
        for (int i10 = 0; i10 < iG; i10++) {
            E eI0 = i0(this.f25602v.f(i10));
            if (eI0 != null && !eI0.J() && eI0.y()) {
                return true;
            }
        }
        return false;
    }

    private boolean q1(EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        return n0(-i10) < androidx.core.widget.d.b(edgeEffect) * ((float) i11);
    }

    static void r(E e10) {
        WeakReference weakReference = e10.f25638b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == e10.f25637a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            e10.f25638b = null;
        }
    }

    private void s0() {
        if (AbstractC1735a0.y(this) == 0) {
            AbstractC1735a0.x0(this, 8);
        }
    }

    private void t0() {
        this.f25602v = new b(new C1871e());
    }

    private int v(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && androidx.core.widget.d.b(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i11) / 4.0f) * androidx.core.widget.d.d(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f));
            if (iRound != i10) {
                edgeEffect.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
            return i10;
        }
        float f10 = i11;
        int iRound2 = Math.round((f10 / 4.0f) * androidx.core.widget.d.d(edgeEffect2, (i10 * 4.0f) / f10, 0.5f));
        if (iRound2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - iRound2;
    }

    private void y(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strL0 = l0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strL0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(p.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f25533Z0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strL0, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((p) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strL0, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strL0, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strL0, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strL0, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strL0, e16);
            }
        }
    }

    private boolean y0(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || view2 == view || U(view2) == null) {
            return false;
        }
        if (view == null || U(view) == null) {
            return true;
        }
        this.f25610z.set(0, 0, view.getWidth(), view.getHeight());
        this.f25536A.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f25610z);
        offsetDescendantRectToMyCoords(view2, this.f25536A);
        byte b10 = -1;
        int i12 = this.f25542D.d0() == 1 ? -1 : 1;
        Rect rect = this.f25610z;
        int i13 = rect.left;
        Rect rect2 = this.f25536A;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            b10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                b10 = 0;
            }
        }
        if (i10 == 1) {
            return b10 < 0 || (b10 == 0 && i11 * i12 < 0);
        }
        if (i10 == 2) {
            return b10 > 0 || (b10 == 0 && i11 * i12 > 0);
        }
        if (i10 == 17) {
            return i11 < 0;
        }
        if (i10 == 33) {
            return b10 < 0;
        }
        if (i10 == 66) {
            return i11 > 0;
        }
        if (i10 == 130) {
            return b10 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i10 + S());
    }

    private boolean z1(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f25578c0;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z10 = false;
        } else {
            androidx.core.widget.d.d(this.f25578c0, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z10 = true;
        }
        EdgeEffect edgeEffect2 = this.f25580e0;
        if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            androidx.core.widget.d.d(this.f25580e0, 0.0f, motionEvent.getY() / getHeight());
            z10 = true;
        }
        EdgeEffect edgeEffect3 = this.f25579d0;
        if (edgeEffect3 != null && androidx.core.widget.d.b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            androidx.core.widget.d.d(this.f25579d0, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        }
        EdgeEffect edgeEffect4 = this.f25581f0;
        if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z10;
        }
        androidx.core.widget.d.d(this.f25581f0, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    void A0() {
        int iJ = this.f25602v.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((q) this.f25602v.i(i10).getLayoutParams()).f25706c = true;
        }
        this.f25596s.s();
    }

    void A1(boolean z10) {
        if (this.f25560M < 1) {
            this.f25560M = 1;
        }
        if (!z10 && !this.f25564O) {
            this.f25562N = false;
        }
        if (this.f25560M == 1) {
            if (z10 && this.f25562N && !this.f25564O && this.f25542D != null && this.f25540C != null) {
                E();
            }
            if (!this.f25564O) {
                this.f25562N = false;
            }
        }
        this.f25560M--;
    }

    void B(View view) {
        int size;
        E eI0 = i0(view);
        I0(view);
        h hVar = this.f25540C;
        if (hVar != null && eI0 != null) {
            hVar.p(eI0);
        }
        List list = this.f25572T;
        if (list == null || (size = list.size() - 1) < 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f25572T.get(size));
        throw null;
    }

    void B0() {
        int iJ = this.f25602v.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            E eI0 = i0(this.f25602v.i(i10));
            if (eI0 != null && !eI0.J()) {
                eI0.b(6);
            }
        }
        A0();
        this.f25596s.t();
    }

    public void B1(int i10) {
        getScrollingChildHelper().r(i10);
    }

    void C(View view) {
        int size;
        E eI0 = i0(view);
        J0(view);
        h hVar = this.f25540C;
        if (hVar != null && eI0 != null) {
            hVar.q(eI0);
        }
        List list = this.f25572T;
        if (list == null || (size = list.size() - 1) < 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f25572T.get(size));
        throw null;
    }

    public void C1() {
        setScrollState(0);
        D1();
    }

    public void D0(int i10) {
        int iG = this.f25602v.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f25602v.f(i11).offsetLeftAndRight(i10);
        }
    }

    void E() {
        if (this.f25540C == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f25542D == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f25609y0.f25621j = false;
        boolean z10 = this.f25563N0 && !(this.f25565O0 == getWidth() && this.f25567P0 == getHeight());
        this.f25565O0 = 0;
        this.f25567P0 = 0;
        this.f25563N0 = false;
        if (this.f25609y0.f25616e == 1) {
            F();
            this.f25542D.D1(this);
            G();
        } else if (this.f25600u.q() || z10 || this.f25542D.s0() != getWidth() || this.f25542D.b0() != getHeight()) {
            this.f25542D.D1(this);
            G();
        } else {
            this.f25542D.D1(this);
        }
        H();
    }

    public void E0(int i10) {
        int iG = this.f25602v.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f25602v.f(i11).offsetTopAndBottom(i10);
        }
    }

    void E1(int i10, int i11, Object obj) {
        int i12;
        int iJ = this.f25602v.j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iJ; i14++) {
            View viewI = this.f25602v.i(i14);
            E eI0 = i0(viewI);
            if (eI0 != null && !eI0.J() && (i12 = eI0.f25639c) >= i10 && i12 < i13) {
                eI0.b(2);
                eI0.a(obj);
                ((q) viewI.getLayoutParams()).f25706c = true;
            }
        }
        this.f25596s.R(i10, i11);
    }

    void F0(int i10, int i11) {
        int iJ = this.f25602v.j();
        for (int i12 = 0; i12 < iJ; i12++) {
            E eI0 = i0(this.f25602v.i(i12));
            if (eI0 != null && !eI0.J() && eI0.f25639c >= i10) {
                eI0.A(i11, false);
                this.f25609y0.f25618g = true;
            }
        }
        this.f25596s.v(i10, i11);
        requestLayout();
    }

    void G0(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iJ = this.f25602v.j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iJ; i16++) {
            E eI0 = i0(this.f25602v.i(i16));
            if (eI0 != null && (i15 = eI0.f25639c) >= i13 && i15 <= i12) {
                if (i15 == i10) {
                    eI0.A(i11 - i10, false);
                } else {
                    eI0.A(i14, false);
                }
                this.f25609y0.f25618g = true;
            }
        }
        this.f25596s.w(i10, i11);
        requestLayout();
    }

    void H0(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iJ = this.f25602v.j();
        for (int i13 = 0; i13 < iJ; i13++) {
            E eI0 = i0(this.f25602v.i(i13));
            if (eI0 != null && !eI0.J()) {
                int i14 = eI0.f25639c;
                if (i14 >= i12) {
                    eI0.A(-i11, z10);
                    this.f25609y0.f25618g = true;
                } else if (i14 >= i10) {
                    eI0.i(i10 - 1, -i11, z10);
                    this.f25609y0.f25618g = true;
                }
            }
        }
        this.f25596s.x(i10, i11, z10);
        requestLayout();
    }

    public boolean I(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().d(i10, i11, iArr, iArr2, i12);
    }

    public void I0(View view) {
    }

    public final void J(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public void J0(View view) {
    }

    void K(int i10) {
        p pVar = this.f25542D;
        if (pVar != null) {
            pVar.i1(i10);
        }
        O0(i10);
        t tVar = this.f25611z0;
        if (tVar != null) {
            tVar.a(this, i10);
        }
        List list = this.f25537A0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((t) this.f25537A0.get(size)).a(this, i10);
            }
        }
    }

    void K0() {
        this.f25575W++;
    }

    void L(int i10, int i11) {
        this.f25576a0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        P0(i10, i11);
        t tVar = this.f25611z0;
        if (tVar != null) {
            tVar.b(this, i10, i11);
        }
        List list = this.f25537A0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((t) this.f25537A0.get(size)).b(this, i10, i11);
            }
        }
        this.f25576a0--;
    }

    void L0() {
        M0(true);
    }

    void M() {
        int i10;
        for (int size = this.f25559L0.size() - 1; size >= 0; size--) {
            E e10 = (E) this.f25559L0.get(size);
            if (e10.f25637a.getParent() == this && !e10.J() && (i10 = e10.f25653q) != -1) {
                AbstractC1735a0.v0(e10.f25637a, i10);
                e10.f25653q = -1;
            }
        }
        this.f25559L0.clear();
    }

    void M0(boolean z10) {
        int i10 = this.f25575W - 1;
        this.f25575W = i10;
        if (i10 < 1) {
            this.f25575W = 0;
            if (z10) {
                D();
                M();
            }
        }
    }

    void O() {
        if (this.f25581f0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f25577b0.a(this, 3);
        this.f25581f0 = edgeEffectA;
        if (this.f25606x) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void O0(int i10) {
    }

    void P() {
        if (this.f25578c0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f25577b0.a(this, 0);
        this.f25578c0 = edgeEffectA;
        if (this.f25606x) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void P0(int i10, int i11) {
    }

    void Q() {
        if (this.f25580e0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f25577b0.a(this, 2);
        this.f25580e0 = edgeEffectA;
        if (this.f25606x) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void Q0() {
        if (this.f25545E0 || !this.f25552I) {
            return;
        }
        AbstractC1735a0.e0(this, this.f25561M0);
        this.f25545E0 = true;
    }

    void R() {
        if (this.f25579d0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f25577b0.a(this, 1);
        this.f25579d0 = edgeEffectA;
        if (this.f25606x) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    String S() {
        return " " + super.toString() + ", adapter:" + this.f25540C + ", layout:" + this.f25542D + ", context:" + getContext();
    }

    final void T(A a10) {
        if (getScrollState() != 2) {
            a10.f25627p = 0;
            a10.f25628q = 0;
        } else {
            OverScroller overScroller = this.f25603v0.f25631s;
            a10.f25627p = overScroller.getFinalX() - overScroller.getCurrX();
            a10.f25628q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void T0(boolean z10) {
        this.f25574V = z10 | this.f25574V;
        this.f25573U = true;
        B0();
    }

    public View U(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public E V(View view) {
        View viewU = U(view);
        if (viewU == null) {
            return null;
        }
        return h0(viewU);
    }

    void V0(E e10, m.b bVar) {
        e10.F(0, 8192);
        if (this.f25609y0.f25620i && e10.y() && !e10.v() && !e10.J()) {
            this.f25604w.c(f0(e10), e10);
        }
        this.f25604w.e(e10, bVar);
    }

    public E a0(int i10) {
        E e10 = null;
        if (this.f25573U) {
            return null;
        }
        int iJ = this.f25602v.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            E eI0 = i0(this.f25602v.i(i11));
            if (eI0 != null && !eI0.v() && e0(eI0) == i10) {
                if (!this.f25602v.n(eI0.f25637a)) {
                    return eI0;
                }
                e10 = eI0;
            }
        }
        return e10;
    }

    void a1() {
        m mVar = this.f25582g0;
        if (mVar != null) {
            mVar.k();
        }
        p pVar = this.f25542D;
        if (pVar != null) {
            pVar.o1(this.f25596s);
            this.f25542D.p1(this.f25596s);
        }
        this.f25596s.c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        p pVar = this.f25542D;
        if (pVar == null || !pVar.J0(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    void b(int i10, int i11) {
        if (i10 < 0) {
            P();
            if (this.f25578c0.isFinished()) {
                this.f25578c0.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            Q();
            if (this.f25580e0.isFinished()) {
                this.f25580e0.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            R();
            if (this.f25579d0.isFinished()) {
                this.f25579d0.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            O();
            if (this.f25581f0.isFinished()) {
                this.f25581f0.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        AbstractC1735a0.d0(this);
    }

    public E b0(long j10) {
        h hVar = this.f25540C;
        E e10 = null;
        if (hVar != null && hVar.h()) {
            int iJ = this.f25602v.j();
            for (int i10 = 0; i10 < iJ; i10++) {
                E eI0 = i0(this.f25602v.i(i10));
                if (eI0 != null && !eI0.v() && eI0.k() == j10) {
                    if (!this.f25602v.n(eI0.f25637a)) {
                        return eI0;
                    }
                    e10 = eI0;
                }
            }
        }
        return e10;
    }

    boolean b1(View view) {
        x1();
        boolean zR = this.f25602v.r(view);
        if (zR) {
            E eI0 = i0(view);
            this.f25596s.O(eI0);
            this.f25596s.H(eI0);
        }
        A1(!zR);
        return zR;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    E c0(int i10, boolean z10) {
        int iJ = this.f25602v.j();
        E e10 = null;
        for (int i11 = 0; i11 < iJ; i11++) {
            E eI0 = i0(this.f25602v.i(i11));
            if (eI0 != null && !eI0.v()) {
                if (z10) {
                    if (eI0.f25639c != i10) {
                        continue;
                    } else {
                        if (this.f25602v.n(eI0.f25637a)) {
                            return eI0;
                        }
                        e10 = eI0;
                    }
                } else if (eI0.m() != i10) {
                    continue;
                } else {
                    if (this.f25602v.n(eI0.f25637a)) {
                        return eI0;
                    }
                    e10 = eI0;
                }
            }
        }
        return e10;
    }

    public void c1(o oVar) {
        p pVar = this.f25542D;
        if (pVar != null) {
            pVar.l("Cannot remove item decoration during a scroll  or layout");
        }
        this.f25546F.remove(oVar);
        if (this.f25546F.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        A0();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof q) && this.f25542D.r((q) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        p pVar = this.f25542D;
        if (pVar != null && pVar.p()) {
            return this.f25542D.v(this.f25609y0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        p pVar = this.f25542D;
        if (pVar != null && pVar.p()) {
            return this.f25542D.w(this.f25609y0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        p pVar = this.f25542D;
        if (pVar != null && pVar.p()) {
            return this.f25542D.x(this.f25609y0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        p pVar = this.f25542D;
        if (pVar != null && pVar.q()) {
            return this.f25542D.y(this.f25609y0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        p pVar = this.f25542D;
        if (pVar != null && pVar.q()) {
            return this.f25542D.z(this.f25609y0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        p pVar = this.f25542D;
        if (pVar != null && pVar.q()) {
            return this.f25542D.A(this.f25609y0);
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean d0(int i10, int i11) {
        int iMax;
        int i12;
        p pVar = this.f25542D;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f25564O) {
            return false;
        }
        int iP = pVar.p();
        boolean zQ = this.f25542D.q();
        if (iP == 0 || Math.abs(i10) < this.f25593q0) {
            i10 = 0;
        }
        if (!zQ || Math.abs(i11) < this.f25593q0) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        if (i10 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.f25578c0;
            if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.f25580e0;
                if (edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
                    iMax = 0;
                } else if (q1(this.f25580e0, i10, getWidth())) {
                    this.f25580e0.onAbsorb(i10);
                    i10 = 0;
                }
            } else {
                int i13 = -i10;
                if (q1(this.f25578c0, i13, getWidth())) {
                    this.f25578c0.onAbsorb(i13);
                    i10 = 0;
                }
            }
            iMax = i10;
            i10 = 0;
        }
        if (i11 == 0) {
            i12 = i11;
            i11 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.f25579d0;
            if (edgeEffect3 == null || androidx.core.widget.d.b(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.f25581f0;
                if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f) {
                    i12 = i11;
                    i11 = 0;
                } else if (q1(this.f25581f0, i11, getHeight())) {
                    this.f25581f0.onAbsorb(i11);
                    i11 = 0;
                }
            } else {
                int i14 = -i11;
                if (q1(this.f25579d0, i14, getHeight())) {
                    this.f25579d0.onAbsorb(i14);
                    i11 = 0;
                }
            }
            i12 = 0;
        }
        if (iMax != 0 || i11 != 0) {
            int i15 = this.f25595r0;
            iMax = Math.max(-i15, Math.min(iMax, i15));
            int i16 = this.f25595r0;
            i11 = Math.max(-i16, Math.min(i11, i16));
            this.f25603v0.b(iMax, i11);
        }
        if (i10 == 0 && i12 == 0) {
            return (iMax == 0 && i11 == 0) ? false : true;
        }
        float f10 = i10;
        float f11 = i12;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = iP != 0 || zQ;
            dispatchNestedFling(f10, f11, z10);
            r rVar = this.f25591p0;
            if (rVar != null && rVar.a(i10, i12)) {
                return true;
            }
            if (z10) {
                if (zQ) {
                    iP = (iP == true ? 1 : 0) | 2;
                }
                y1(iP, 1);
                int i17 = this.f25595r0;
                int iMax2 = Math.max(-i17, Math.min(i10, i17));
                int i18 = this.f25595r0;
                this.f25603v0.b(iMax2, Math.max(-i18, Math.min(i12, i18)));
                return true;
            }
        }
        return false;
    }

    public void d1(s sVar) {
        this.f25548G.remove(sVar);
        if (this.f25550H == sVar) {
            this.f25550H = null;
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.f25546F.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ((o) this.f25546F.get(i10)).i(canvas, this, this.f25609y0);
        }
        EdgeEffect edgeEffect = this.f25578c0;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f25606x ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f25578c0;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f25579d0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f25606x) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f25579d0;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f25580e0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f25606x ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f25580e0;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f25581f0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f25606x) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f25581f0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f25582g0 == null || this.f25546F.size() <= 0 || !this.f25582g0.p()) ? z10 : true) {
            AbstractC1735a0.d0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    int e0(E e10) {
        if (e10.p(524) || !e10.s()) {
            return -1;
        }
        return this.f25600u.e(e10.f25639c);
    }

    public void e1(t tVar) {
        List list = this.f25537A0;
        if (list != null) {
            list.remove(tVar);
        }
    }

    long f0(E e10) {
        return this.f25540C.h() ? e10.k() : e10.f25639c;
    }

    void f1() {
        E e10;
        int iG = this.f25602v.g();
        for (int i10 = 0; i10 < iG; i10++) {
            View viewF = this.f25602v.f(i10);
            E eH0 = h0(viewF);
            if (eH0 != null && (e10 = eH0.f25645i) != null) {
                View view = e10.f25637a;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewN0;
        boolean z10;
        View viewU0 = this.f25542D.U0(view, i10);
        if (viewU0 != null) {
            return viewU0;
        }
        boolean z11 = (this.f25540C == null || this.f25542D == null || x0() || this.f25564O) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i10 == 2 || i10 == 1)) {
            if (this.f25542D.q()) {
                int i11 = i10 == 2 ? 130 : 33;
                z10 = focusFinder.findNextFocus(this, view, i11) == null;
                if (f25531X0) {
                    i10 = i11;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.f25542D.p()) {
                int i12 = (this.f25542D.d0() == 1) ^ (i10 == 2) ? 66 : 17;
                boolean z12 = focusFinder.findNextFocus(this, view, i12) == null;
                if (f25531X0) {
                    i10 = i12;
                }
                z10 = z12;
            }
            if (z10) {
                x();
                if (U(view) == null) {
                    return null;
                }
                x1();
                this.f25542D.N0(view, i10, this.f25596s, this.f25609y0);
                A1(false);
            }
            viewN0 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                x();
                if (U(view) == null) {
                    return null;
                }
                x1();
                viewN0 = this.f25542D.N0(view, i10, this.f25596s, this.f25609y0);
                A1(false);
            } else {
                viewN0 = viewFindNextFocus;
            }
        }
        if (viewN0 == null || viewN0.hasFocusable()) {
            return y0(view, viewN0, i10) ? viewN0 : super.focusSearch(view, i10);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        }
        g1(viewN0, null);
        return view;
    }

    public int g0(View view) {
        E eI0 = i0(view);
        if (eI0 != null) {
            return eI0.m();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        p pVar = this.f25542D;
        if (pVar != null) {
            return pVar.I();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + S());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        p pVar = this.f25542D;
        if (pVar != null) {
            return pVar.J(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + S());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public h getAdapter() {
        return this.f25540C;
    }

    @Override // android.view.View
    public int getBaseline() {
        p pVar = this.f25542D;
        return pVar != null ? pVar.L() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f25606x;
    }

    public androidx.recyclerview.widget.k getCompatAccessibilityDelegate() {
        return this.f25547F0;
    }

    public l getEdgeEffectFactory() {
        return this.f25577b0;
    }

    public m getItemAnimator() {
        return this.f25582g0;
    }

    public int getItemDecorationCount() {
        return this.f25546F.size();
    }

    public p getLayoutManager() {
        return this.f25542D;
    }

    public int getMaxFlingVelocity() {
        return this.f25595r0;
    }

    public int getMinFlingVelocity() {
        return this.f25593q0;
    }

    long getNanoTime() {
        if (f25530W0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public r getOnFlingListener() {
        return this.f25591p0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f25601u0;
    }

    public u getRecycledViewPool() {
        return this.f25596s.i();
    }

    public int getScrollState() {
        return this.f25583h0;
    }

    public void h(o oVar) {
        i(oVar, -1);
    }

    public E h0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return i0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(o oVar, int i10) {
        p pVar = this.f25542D;
        if (pVar != null) {
            pVar.l("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f25546F.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.f25546F.add(oVar);
        } else {
            this.f25546F.add(i10, oVar);
        }
        A0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f25552I;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f25564O;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(s sVar) {
        this.f25548G.add(sVar);
    }

    public void k(t tVar) {
        if (this.f25537A0 == null) {
            this.f25537A0 = new ArrayList();
        }
        this.f25537A0.add(tVar);
    }

    void k1() {
        int iJ = this.f25602v.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            E eI0 = i0(this.f25602v.i(i10));
            if (!eI0.J()) {
                eI0.E();
            }
        }
    }

    void l(E e10, m.b bVar, m.b bVar2) {
        e10.G(false);
        if (this.f25582g0.a(e10, bVar, bVar2)) {
            Q0();
        }
    }

    boolean l1(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        x();
        if (this.f25540C != null) {
            int[] iArr = this.f25557K0;
            iArr[0] = 0;
            iArr[1] = 0;
            m1(i10, i11, iArr);
            int[] iArr2 = this.f25557K0;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i15 = i10 - i17;
            i16 = i11 - i18;
            i14 = i18;
            i13 = i17;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f25546F.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f25557K0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        J(i13, i14, i15, i16, this.f25553I0, i12, iArr3);
        int[] iArr4 = this.f25557K0;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        boolean z10 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.f25588m0;
        int[] iArr5 = this.f25553I0;
        int i24 = iArr5[0];
        this.f25588m0 = i23 - i24;
        int i25 = this.f25589n0;
        int i26 = iArr5[1];
        this.f25589n0 = i25 - i26;
        int[] iArr6 = this.f25555J0;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !androidx.core.view.B.a(motionEvent, 8194)) {
                U0(motionEvent.getX(), i20, motionEvent.getY(), i22);
            }
            t(i10, i11);
        }
        if (i13 != 0 || i14 != 0) {
            L(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i13 == 0 && i14 == 0) ? false : true;
    }

    Rect m0(View view) {
        q qVar = (q) view.getLayoutParams();
        if (!qVar.f25706c) {
            return qVar.f25705b;
        }
        if (this.f25609y0.e() && (qVar.b() || qVar.d())) {
            return qVar.f25705b;
        }
        Rect rect = qVar.f25705b;
        rect.set(0, 0, 0, 0);
        int size = this.f25546F.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f25610z.set(0, 0, 0, 0);
            ((o) this.f25546F.get(i10)).e(this.f25610z, view, this, this.f25609y0);
            int i11 = rect.left;
            Rect rect2 = this.f25610z;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        qVar.f25706c = false;
        return rect;
    }

    void m1(int i10, int i11, int[] iArr) {
        x1();
        K0();
        p016b1.j.a("RV Scroll");
        T(this.f25609y0);
        int iA1 = i10 != 0 ? this.f25542D.A1(i10, this.f25596s, this.f25609y0) : 0;
        int iC1 = i11 != 0 ? this.f25542D.C1(i11, this.f25596s, this.f25609y0) : 0;
        p016b1.j.b();
        f1();
        L0();
        A1(false);
        if (iArr != null) {
            iArr[0] = iA1;
            iArr[1] = iC1;
        }
    }

    void n(E e10, m.b bVar, m.b bVar2) {
        g(e10);
        e10.G(false);
        if (this.f25582g0.c(e10, bVar, bVar2)) {
            Q0();
        }
    }

    public void n1(int i10) {
        if (this.f25564O) {
            return;
        }
        C1();
        p pVar = this.f25542D;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.B1(i10);
            awakenScrollBars();
        }
    }

    void o(String str) {
        if (x0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + S());
        }
        if (this.f25576a0 > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + S()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f25575W = 0;
        this.f25552I = true;
        this.f25558L = this.f25558L && !isLayoutRequested();
        this.f25596s.z();
        p pVar = this.f25542D;
        if (pVar != null) {
            pVar.E(this);
        }
        this.f25545E0 = false;
        if (f25530W0) {
            ThreadLocal threadLocal = e.f25900u;
            e eVar = (e) threadLocal.get();
            this.f25605w0 = eVar;
            if (eVar == null) {
                this.f25605w0 = new e();
                Display displayT = AbstractC1735a0.t(this);
                if (isInEditMode() || displayT == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayT.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                e eVar2 = this.f25605w0;
                eVar2.f25904s = (long) (1.0E9f / refreshRate);
                threadLocal.set(eVar2);
            }
            this.f25605w0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        e eVar;
        super.onDetachedFromWindow();
        m mVar = this.f25582g0;
        if (mVar != null) {
            mVar.k();
        }
        C1();
        this.f25552I = false;
        p pVar = this.f25542D;
        if (pVar != null) {
            pVar.F(this, this.f25596s);
        }
        this.f25559L0.clear();
        removeCallbacks(this.f25561M0);
        this.f25604w.j();
        this.f25596s.A();
        p157l1.a.c(this);
        if (!f25530W0 || (eVar = this.f25605w0) == null) {
            return;
        }
        eVar.j(this);
        this.f25605w0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f25546F.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((o) this.f25546F.get(i10)).g(canvas, this, this.f25609y0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.f25542D != null && !this.f25564O && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f25542D.q() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f25542D.p() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f25542D.q()) {
                    f10 = -axisValue2;
                } else if (this.f25542D.p()) {
                    axisValue = axisValue2;
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f10 = 0.0f;
                axisValue = 0.0f;
            }
            if (f10 != 0.0f || axisValue != 0.0f) {
                C0((int) (axisValue * this.f25597s0), (int) (f10 * this.f25599t0), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f25564O) {
            return false;
        }
        this.f25550H = null;
        if (W(motionEvent)) {
            q();
            return true;
        }
        p pVar = this.f25542D;
        if (pVar == null) {
            return false;
        }
        boolean zP = pVar.p();
        boolean zQ = this.f25542D.q();
        if (this.f25585j0 == null) {
            this.f25585j0 = VelocityTracker.obtain();
        }
        this.f25585j0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f25566P) {
                this.f25566P = false;
            }
            this.f25584i0 = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.f25588m0 = x10;
            this.f25586k0 = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.f25589n0 = y10;
            this.f25587l0 = y10;
            if (z1(motionEvent) || this.f25583h0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                B1(1);
            }
            int[] iArr = this.f25555J0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zP;
            if (zQ) {
                i10 = (zP ? 1 : 0) | 2;
            }
            y1(i10, 0);
        } else if (actionMasked == 1) {
            this.f25585j0.clear();
            B1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f25584i0);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f25584i0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f25583h0 != 1) {
                int i11 = x11 - this.f25586k0;
                int i12 = y11 - this.f25587l0;
                if (!zP || Math.abs(i11) <= this.f25590o0) {
                    z10 = false;
                } else {
                    this.f25588m0 = x11;
                    z10 = true;
                }
                if (zQ && Math.abs(i12) > this.f25590o0) {
                    this.f25589n0 = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.f25584i0 = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f25588m0 = x12;
            this.f25586k0 = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f25589n0 = y12;
            this.f25587l0 = y12;
        } else if (actionMasked == 6) {
            N0(motionEvent);
        }
        return this.f25583h0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        p016b1.j.a("RV OnLayout");
        E();
        p016b1.j.b();
        this.f25558L = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        p pVar = this.f25542D;
        if (pVar == null) {
            z(i10, i11);
            return;
        }
        boolean z10 = false;
        if (pVar.w0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f25542D.d1(this.f25596s, this.f25609y0, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f25563N0 = z10;
            if (z10 || this.f25540C == null) {
                return;
            }
            if (this.f25609y0.f25616e == 1) {
                F();
            }
            this.f25542D.E1(i10, i11);
            this.f25609y0.f25621j = true;
            G();
            this.f25542D.H1(i10, i11);
            if (this.f25542D.K1()) {
                this.f25542D.E1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f25609y0.f25621j = true;
                G();
                this.f25542D.H1(i10, i11);
            }
            this.f25565O0 = getMeasuredWidth();
            this.f25567P0 = getMeasuredHeight();
            return;
        }
        if (this.f25554J) {
            this.f25542D.d1(this.f25596s, this.f25609y0, i10, i11);
            return;
        }
        if (this.f25570R) {
            x1();
            K0();
            S0();
            L0();
            A a10 = this.f25609y0;
            if (a10.f25623l) {
                a10.f25619h = true;
            } else {
                this.f25600u.j();
                this.f25609y0.f25619h = false;
            }
            this.f25570R = false;
            A1(false);
        } else if (this.f25609y0.f25623l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        h hVar = this.f25540C;
        if (hVar != null) {
            this.f25609y0.f25617f = hVar.d();
        } else {
            this.f25609y0.f25617f = 0;
        }
        x1();
        this.f25542D.d1(this.f25596s, this.f25609y0, i10, i11);
        A1(false);
        this.f25609y0.f25619h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (x0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof y)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y yVar = (y) parcelable;
        this.f25598t = yVar;
        super.onRestoreInstanceState(yVar.a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        y yVar = new y(super.onSaveInstanceState());
        y yVar2 = this.f25598t;
        if (yVar2 != null) {
            yVar.b(yVar2);
            return yVar;
        }
        p pVar = this.f25542D;
        if (pVar != null) {
            yVar.f25724s = pVar.h1();
            return yVar;
        }
        yVar.f25724s = null;
        return yVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        v0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r1
      0x00df: PHI (r1v46 int) = (r1v26 int), (r1v50 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f25564O || this.f25566P) {
            return false;
        }
        if (N(motionEvent)) {
            q();
            return true;
        }
        p pVar = this.f25542D;
        if (pVar == null) {
            return false;
        }
        boolean zP = pVar.p();
        boolean zQ = this.f25542D.q();
        if (this.f25585j0 == null) {
            this.f25585j0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f25555J0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f25555J0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f25585j0.addMovement(motionEventObtain);
                this.f25585j0.computeCurrentVelocity(1000, this.f25595r0);
                float f10 = zP ? -this.f25585j0.getXVelocity(this.f25584i0) : 0.0f;
                float f11 = zQ ? -this.f25585j0.getYVelocity(this.f25584i0) : 0.0f;
                if ((f10 == 0.0f && f11 == 0.0f) || !d0((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                i1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f25584i0);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f25584i0 + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f25588m0 - x10;
                int iMax2 = this.f25589n0 - y10;
                if (this.f25583h0 != 1) {
                    if (zP) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f25590o0) : Math.min(0, iMax + this.f25590o0);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zQ) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f25590o0) : Math.min(0, iMax2 + this.f25590o0);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                if (this.f25583h0 == 1) {
                    int[] iArr3 = this.f25557K0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iY0 = iMax - Y0(iMax, motionEvent.getY());
                    int iZ0 = iMax2 - Z0(iMax2, motionEvent.getX());
                    if (I(zP ? iY0 : 0, zQ ? iZ0 : 0, this.f25557K0, this.f25553I0, 0)) {
                        int[] iArr4 = this.f25557K0;
                        iY0 -= iArr4[0];
                        iZ0 -= iArr4[1];
                        int[] iArr5 = this.f25555J0;
                        int i10 = iArr5[0];
                        int[] iArr6 = this.f25553I0;
                        iArr5[0] = i10 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.f25553I0;
                    this.f25588m0 = x10 - iArr7[0];
                    this.f25589n0 = y10 - iArr7[1];
                    if (l1(zP ? iY0 : 0, zQ ? iZ0 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    e eVar = this.f25605w0;
                    if (eVar != null && (iY0 != 0 || iZ0 != 0)) {
                        eVar.f(this, iY0, iZ0);
                    }
                }
            } else if (actionMasked == 3) {
                q();
            } else if (actionMasked == 5) {
                this.f25584i0 = motionEvent.getPointerId(actionIndex);
                int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f25588m0 = x11;
                this.f25586k0 = x11;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f25589n0 = y11;
                this.f25587l0 = y11;
            } else if (actionMasked == 6) {
                N0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f25584i0 = motionEvent.getPointerId(0);
        int x12 = (int) (motionEvent.getX() + 0.5f);
        this.f25588m0 = x12;
        this.f25586k0 = x12;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.f25589n0 = y12;
        this.f25587l0 = y12;
        int i11 = zP;
        if (zQ) {
            i11 = (zP ? 1 : 0) | 2;
        }
        y1(i11, 0);
        this.f25585j0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    boolean p(E e10) {
        m mVar = this.f25582g0;
        return mVar == null || mVar.g(e10, e10.o());
    }

    public boolean p0() {
        return !this.f25558L || this.f25573U || this.f25600u.p();
    }

    boolean p1(E e10, int i10) {
        if (!x0()) {
            AbstractC1735a0.v0(e10.f25637a, i10);
            return true;
        }
        e10.f25653q = i10;
        this.f25559L0.add(e10);
        return false;
    }

    void r0() {
        this.f25600u = new a(new f());
    }

    boolean r1(AccessibilityEvent accessibilityEvent) {
        if (!x0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? AbstractC2413b.a(accessibilityEvent) : 0;
        this.f25568Q |= iA != 0 ? iA : 0;
        return true;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z10) {
        E eI0 = i0(view);
        if (eI0 != null) {
            if (eI0.x()) {
                eI0.f();
            } else if (!eI0.J()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + eI0 + S());
            }
        }
        view.clearAnimation();
        C(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f25542D.f1(this, this.f25609y0, view, view2) && view2 != null) {
            g1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f25542D.v1(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.f25548G.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((s) this.f25548G.get(i10)).c(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f25560M != 0 || this.f25564O) {
            this.f25562N = true;
        } else {
            super.requestLayout();
        }
    }

    void s() {
        int iJ = this.f25602v.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            E eI0 = i0(this.f25602v.i(i10));
            if (!eI0.J()) {
                eI0.c();
            }
        }
        this.f25596s.d();
    }

    public void s1(int i10, int i11) {
        t1(i10, i11, null);
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        p pVar = this.f25542D;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f25564O) {
            return;
        }
        boolean zP = pVar.p();
        boolean zQ = this.f25542D.q();
        if (zP || zQ) {
            if (!zP) {
                i10 = 0;
            }
            if (!zQ) {
                i11 = 0;
            }
            l1(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (r1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.k kVar) {
        this.f25547F0 = kVar;
        AbstractC1735a0.m0(this, kVar);
    }

    public void setAdapter(h hVar) {
        setLayoutFrozen(false);
        o1(hVar, false, true);
        T0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(k kVar) {
        if (kVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f25606x) {
            v0();
        }
        this.f25606x = z10;
        super.setClipToPadding(z10);
        if (this.f25558L) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(l lVar) {
        p073f1.g.g(lVar);
        this.f25577b0 = lVar;
        v0();
    }

    public void setHasFixedSize(boolean z10) {
        this.f25554J = z10;
    }

    public void setItemAnimator(m mVar) {
        m mVar2 = this.f25582g0;
        if (mVar2 != null) {
            mVar2.k();
            this.f25582g0.v(null);
        }
        this.f25582g0 = mVar;
        if (mVar != null) {
            mVar.v(this.f25543D0);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.f25596s.L(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(p pVar) {
        if (pVar == this.f25542D) {
            return;
        }
        C1();
        if (this.f25542D != null) {
            m mVar = this.f25582g0;
            if (mVar != null) {
                mVar.k();
            }
            this.f25542D.o1(this.f25596s);
            this.f25542D.p1(this.f25596s);
            this.f25596s.c();
            if (this.f25552I) {
                this.f25542D.F(this, this.f25596s);
            }
            this.f25542D.I1(null);
            this.f25542D = null;
        } else {
            this.f25596s.c();
        }
        this.f25602v.o();
        this.f25542D = pVar;
        if (pVar != null) {
            if (pVar.f25681b != null) {
                throw new IllegalArgumentException("LayoutManager " + pVar + " is already attached to a RecyclerView:" + pVar.f25681b.S());
            }
            pVar.I1(this);
            if (this.f25552I) {
                this.f25542D.E(this);
            }
        }
        this.f25596s.P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().m(z10);
    }

    public void setOnFlingListener(r rVar) {
        this.f25591p0 = rVar;
    }

    @Deprecated
    public void setOnScrollListener(t tVar) {
        this.f25611z0 = tVar;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f25601u0 = z10;
    }

    public void setRecycledViewPool(u uVar) {
        this.f25596s.J(uVar);
    }

    @Deprecated
    public void setRecyclerListener(w wVar) {
    }

    void setScrollState(int i10) {
        if (i10 == this.f25583h0) {
            return;
        }
        this.f25583h0 = i10;
        if (i10 != 2) {
            D1();
        }
        K(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.f25590o0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.f25590o0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(C c10) {
        this.f25596s.K(c10);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f25564O) {
            o("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f25564O = true;
                this.f25566P = true;
                C1();
                return;
            }
            this.f25564O = false;
            if (this.f25562N && this.f25542D != null && this.f25540C != null) {
                requestLayout();
            }
            this.f25562N = false;
        }
    }

    void t(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f25578c0;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.f25578c0.onRelease();
            zIsFinished = this.f25578c0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f25580e0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f25580e0.onRelease();
            zIsFinished |= this.f25580e0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f25579d0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f25579d0.onRelease();
            zIsFinished |= this.f25579d0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f25581f0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f25581f0.onRelease();
            zIsFinished |= this.f25581f0.isFinished();
        }
        if (zIsFinished) {
            AbstractC1735a0.d0(this);
        }
    }

    public void t1(int i10, int i11, Interpolator interpolator) {
        u1(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    int u(int i10) {
        return v(i10, this.f25578c0, this.f25580e0, getWidth());
    }

    void u0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(V2.b.f17604a), resources.getDimensionPixelSize(V2.b.f17606c), resources.getDimensionPixelOffset(V2.b.f17605b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + S());
        }
    }

    public void u1(int i10, int i11, Interpolator interpolator, int i12) {
        v1(i10, i11, interpolator, i12, false);
    }

    void v0() {
        this.f25581f0 = null;
        this.f25579d0 = null;
        this.f25580e0 = null;
        this.f25578c0 = null;
    }

    void v1(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        p pVar = this.f25542D;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f25564O) {
            return;
        }
        if (!pVar.p()) {
            i10 = 0;
        }
        if (!this.f25542D.q()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            y1(i13, 1);
        }
        this.f25603v0.e(i10, i11, i12, interpolator);
    }

    int w(int i10) {
        return v(i10, this.f25579d0, this.f25581f0, getHeight());
    }

    boolean w0() {
        AccessibilityManager accessibilityManager = this.f25571S;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void w1(int i10) {
        if (this.f25564O) {
            return;
        }
        p pVar = this.f25542D;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.M1(this, this.f25609y0, i10);
        }
    }

    void x() {
        if (!this.f25558L || this.f25573U) {
            p016b1.j.a("RV FullInvalidate");
            E();
            p016b1.j.b();
            return;
        }
        if (this.f25600u.p()) {
            if (!this.f25600u.o(4) || this.f25600u.o(11)) {
                if (this.f25600u.p()) {
                    p016b1.j.a("RV FullInvalidate");
                    E();
                    p016b1.j.b();
                    return;
                }
                return;
            }
            p016b1.j.a("RV PartialInvalidate");
            x1();
            K0();
            this.f25600u.s();
            if (!this.f25562N) {
                if (q0()) {
                    E();
                } else {
                    this.f25600u.i();
                }
            }
            A1(true);
            L0();
            p016b1.j.b();
        }
    }

    public boolean x0() {
        return this.f25575W > 0;
    }

    void x1() {
        int i10 = this.f25560M + 1;
        this.f25560M = i10;
        if (i10 != 1 || this.f25564O) {
            return;
        }
        this.f25562N = false;
    }

    public boolean y1(int i10, int i11) {
        return getScrollingChildHelper().p(i10, i11);
    }

    void z(int i10, int i11) {
        setMeasuredDimension(p.s(i10, getPaddingLeft() + getPaddingRight(), AbstractC1735a0.B(this)), p.s(i11, getPaddingTop() + getPaddingBottom(), AbstractC1735a0.A(this)));
    }

    void z0(int i10) {
        if (this.f25542D == null) {
            return;
        }
        setScrollState(2);
        this.f25542D.B1(i10);
        awakenScrollBars();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25594r = new x();
        this.f25596s = new v();
        this.f25604w = new androidx.recyclerview.widget.p();
        this.f25608y = new RunnableC1867a();
        this.f25610z = new Rect();
        this.f25536A = new Rect();
        this.f25538B = new RectF();
        this.f25544E = new ArrayList();
        this.f25546F = new ArrayList();
        this.f25548G = new ArrayList();
        this.f25560M = 0;
        this.f25573U = false;
        this.f25574V = false;
        this.f25575W = 0;
        this.f25576a0 = 0;
        this.f25577b0 = f25535b1;
        this.f25582g0 = new c();
        this.f25583h0 = 0;
        this.f25584i0 = -1;
        this.f25597s0 = Float.MIN_VALUE;
        this.f25599t0 = Float.MIN_VALUE;
        this.f25601u0 = true;
        this.f25603v0 = new D();
        this.f25607x0 = f25530W0 ? new e.b() : null;
        this.f25609y0 = new A();
        this.f25539B0 = false;
        this.f25541C0 = false;
        this.f25543D0 = new n();
        this.f25545E0 = false;
        this.f25549G0 = new int[2];
        this.f25553I0 = new int[2];
        this.f25555J0 = new int[2];
        this.f25557K0 = new int[2];
        this.f25559L0 = new ArrayList();
        this.f25561M0 = new RunnableC1868b();
        this.f25565O0 = 0;
        this.f25567P0 = 0;
        this.f25569Q0 = new C1870d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f25590o0 = viewConfiguration.getScaledTouchSlop();
        this.f25597s0 = AbstractC1741d0.f(viewConfiguration, context);
        this.f25599t0 = AbstractC1741d0.j(viewConfiguration, context);
        this.f25593q0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f25595r0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f25592q = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f25582g0.v(this.f25543D0);
        r0();
        t0();
        s0();
        if (AbstractC1735a0.x(this) == 0) {
            AbstractC1735a0.v0(this, 1);
        }
        this.f25571S = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.k(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V2.c.f17607a, i10, 0);
        AbstractC1735a0.k0(this, context, V2.c.f17607a, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(V2.c.f17616j);
        if (typedArrayObtainStyledAttributes.getInt(V2.c.f17610d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f25606x = typedArrayObtainStyledAttributes.getBoolean(V2.c.f17609c, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(V2.c.f17611e, false);
        this.f25556K = z10;
        if (z10) {
            u0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(V2.c.f17614h), typedArrayObtainStyledAttributes.getDrawable(V2.c.f17615i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(V2.c.f17612f), typedArrayObtainStyledAttributes.getDrawable(V2.c.f17613g));
        }
        typedArrayObtainStyledAttributes.recycle();
        y(context, string, attributeSet, i10, 0);
        int[] iArr = f25525R0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        AbstractC1735a0.k0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
        p157l1.a.h(this, true);
    }

    public static class y extends p171m1.a {
        public static final Parcelable.Creator<y> CREATOR = new a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Parcelable f25724s;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public y createFromParcel(Parcel parcel) {
                return new y(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public y createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new y(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public y[] newArray(int i10) {
                return new y[i10];
            }
        }

        y(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f25724s = parcel.readParcelable(classLoader == null ? p.class.getClassLoader() : classLoader);
        }

        void b(y yVar) {
            this.f25724s = yVar.f25724s;
        }

        @Override // p171m1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f25724s, 0);
        }

        y(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class q extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        E f25704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f25705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f25706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f25707d;

        public q(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25705b = new Rect();
            this.f25706c = true;
            this.f25707d = false;
        }

        public int a() {
            return this.f25704a.m();
        }

        public boolean b() {
            return this.f25704a.y();
        }

        public boolean c() {
            return this.f25704a.v();
        }

        public boolean d() {
            return this.f25704a.t();
        }

        public q(int i10, int i11) {
            super(i10, i11);
            this.f25705b = new Rect();
            this.f25706c = true;
            this.f25707d = false;
        }

        public q(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f25705b = new Rect();
            this.f25706c = true;
            this.f25707d = false;
        }

        public q(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f25705b = new Rect();
            this.f25706c = true;
            this.f25707d = false;
        }

        public q(q qVar) {
            super((ViewGroup.LayoutParams) qVar);
            this.f25705b = new Rect();
            this.f25706c = true;
            this.f25707d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        p pVar = this.f25542D;
        if (pVar != null) {
            return pVar.K(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + S());
    }

    public static abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.b f25680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f25681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.recyclerview.widget.o.b f25682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.recyclerview.widget.o.b f25683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.o f25684e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.o f25685f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        z f25686g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f25687h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f25688i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f25689j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f25690k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f25691l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f25692m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f25693n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f25694o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f25695p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f25696q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f25697r;

        class a implements androidx.recyclerview.widget.o.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public int a(View view) {
                return p.this.V(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public View b(int i10) {
                return p.this.N(i10);
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c() {
                return p.this.i0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d() {
                return p.this.s0() - p.this.j0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int e(View view) {
                return p.this.Y(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).rightMargin;
            }
        }

        class b implements androidx.recyclerview.widget.o.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public int a(View view) {
                return p.this.Z(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public View b(int i10) {
                return p.this.N(i10);
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c() {
                return p.this.k0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d() {
                return p.this.b0() - p.this.h0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int e(View view) {
                return p.this.T(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).bottomMargin;
            }
        }

        public interface c {
            void a(int i10, int i11);
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f25700a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f25701b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f25702c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f25703d;
        }

        public p() {
            a aVar = new a();
            this.f25682c = aVar;
            b bVar = new b();
            this.f25683d = bVar;
            this.f25684e = new androidx.recyclerview.widget.o(aVar);
            this.f25685f = new androidx.recyclerview.widget.o(bVar);
            this.f25687h = false;
            this.f25688i = false;
            this.f25689j = false;
            this.f25690k = true;
            this.f25691l = true;
        }

        private static boolean A0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        private void D(int i10, View view) {
            this.f25680a.d(i10);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int P(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        private int[] Q(View view, Rect rect) {
            int iI0 = i0();
            int iK0 = k0();
            int iS0 = s0() - j0();
            int iB0 = b0() - h0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - iI0;
            int iMin = Math.min(0, i10);
            int i11 = top - iK0;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - iS0;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - iB0);
            if (d0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        private void k(View view, int i10, boolean z10) {
            E eI0 = RecyclerView.i0(view);
            if (z10 || eI0.v()) {
                this.f25681b.f25604w.b(eI0);
            } else {
                this.f25681b.f25604w.p(eI0);
            }
            q qVar = (q) view.getLayoutParams();
            if (eI0.L() || eI0.w()) {
                if (eI0.w()) {
                    eI0.K();
                } else {
                    eI0.e();
                }
                this.f25680a.c(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f25681b) {
                int iM = this.f25680a.m(view);
                if (i10 == -1) {
                    i10 = this.f25680a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f25681b.indexOfChild(view) + this.f25681b.S());
                }
                if (iM != i10) {
                    this.f25681b.f25542D.F0(iM, i10);
                }
            } else {
                this.f25680a.a(view, i10, false);
                qVar.f25706c = true;
                z zVar = this.f25686g;
                if (zVar != null && zVar.h()) {
                    this.f25686g.k(view);
                }
            }
            if (qVar.f25707d) {
                eI0.f25637a.invalidate();
                qVar.f25707d = false;
            }
        }

        public static d m0(Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V2.c.f17607a, i10, i11);
            dVar.f25700a = typedArrayObtainStyledAttributes.getInt(V2.c.f17608b, 1);
            dVar.f25701b = typedArrayObtainStyledAttributes.getInt(V2.c.f17618l, 1);
            dVar.f25702c = typedArrayObtainStyledAttributes.getBoolean(V2.c.f17617k, false);
            dVar.f25703d = typedArrayObtainStyledAttributes.getBoolean(V2.c.f17619m, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static int s(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        private boolean x0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iI0 = i0();
            int iK0 = k0();
            int iS0 = s0() - j0();
            int iB0 = b0() - h0();
            Rect rect = this.f25681b.f25610z;
            U(focusedChild, rect);
            return rect.left - i10 < iS0 && rect.right - i10 > iI0 && rect.top - i11 < iB0 && rect.bottom - i11 > iK0;
        }

        private void z1(v vVar, int i10, View view) {
            E eI0 = RecyclerView.i0(view);
            if (eI0.J()) {
                return;
            }
            if (eI0.t() && !eI0.v() && !this.f25681b.f25540C.h()) {
                u1(i10);
                vVar.H(eI0);
            } else {
                C(i10);
                vVar.I(view);
                this.f25681b.f25604w.k(eI0);
            }
        }

        public abstract int A(A a10);

        public abstract int A1(int i10, v vVar, A a10);

        public void B(v vVar) {
            for (int iO = O() - 1; iO >= 0; iO--) {
                z1(vVar, iO, N(iO));
            }
        }

        public boolean B0() {
            z zVar = this.f25686g;
            return zVar != null && zVar.h();
        }

        public abstract void B1(int i10);

        public void C(int i10) {
            D(i10, N(i10));
        }

        public boolean C0(View view, boolean z10, boolean z11) {
            boolean z12 = this.f25684e.b(view, 24579) && this.f25685f.b(view, 24579);
            return z10 ? z12 : !z12;
        }

        public abstract int C1(int i10, v vVar, A a10);

        public void D0(View view, int i10, int i11, int i12, int i13) {
            q qVar = (q) view.getLayoutParams();
            Rect rect = qVar.f25705b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) qVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) qVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) qVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
        }

        void D1(RecyclerView recyclerView) {
            E1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        void E(RecyclerView recyclerView) {
            this.f25688i = true;
            K0(recyclerView);
        }

        public void E0(View view, int i10, int i11) {
            q qVar = (q) view.getLayoutParams();
            Rect rectM0 = this.f25681b.m0(view);
            int i12 = i10 + rectM0.left + rectM0.right;
            int i13 = i11 + rectM0.top + rectM0.bottom;
            int iP = P(s0(), t0(), i0() + j0() + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin + i12, ((ViewGroup.MarginLayoutParams) qVar).width, p());
            int iP2 = P(b0(), c0(), k0() + h0() + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) qVar).height, q());
            if (J1(view, iP, iP2, qVar)) {
                view.measure(iP, iP2);
            }
        }

        void E1(int i10, int i11) {
            this.f25696q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f25694o = mode;
            if (mode == 0 && !RecyclerView.f25528U0) {
                this.f25696q = 0;
            }
            this.f25697r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f25695p = mode2;
            if (mode2 != 0 || RecyclerView.f25528U0) {
                return;
            }
            this.f25697r = 0;
        }

        void F(RecyclerView recyclerView, v vVar) {
            this.f25688i = false;
            M0(recyclerView, vVar);
        }

        public void F0(int i10, int i11) {
            View viewN = N(i10);
            if (viewN != null) {
                C(i10);
                m(viewN, i11);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f25681b.toString());
            }
        }

        public void F1(int i10, int i11) {
            this.f25681b.setMeasuredDimension(i10, i11);
        }

        public View G(View view) {
            View viewU;
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView == null || (viewU = recyclerView.U(view)) == null || this.f25680a.n(viewU)) {
                return null;
            }
            return viewU;
        }

        public void G0(int i10) {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView != null) {
                recyclerView.D0(i10);
            }
        }

        public void G1(Rect rect, int i10, int i11) {
            F1(s(i10, rect.width() + i0() + j0(), g0()), s(i11, rect.height() + k0() + h0(), f0()));
        }

        public View H(int i10) {
            int iO = O();
            for (int i11 = 0; i11 < iO; i11++) {
                View viewN = N(i11);
                E eI0 = RecyclerView.i0(viewN);
                if (eI0 != null && eI0.m() == i10 && !eI0.J() && (this.f25681b.f25609y0.e() || !eI0.v())) {
                    return viewN;
                }
            }
            return null;
        }

        public void H0(int i10) {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView != null) {
                recyclerView.E0(i10);
            }
        }

        void H1(int i10, int i11) {
            int iO = O();
            if (iO == 0) {
                this.f25681b.z(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iO; i16++) {
                View viewN = N(i16);
                Rect rect = this.f25681b.f25610z;
                U(viewN, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f25681b.f25610z.set(i15, i13, i12, i14);
            G1(this.f25681b.f25610z, i10, i11);
        }

        public abstract q I();

        public void I0(h hVar, h hVar2) {
        }

        void I1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f25681b = null;
                this.f25680a = null;
                this.f25696q = 0;
                this.f25697r = 0;
            } else {
                this.f25681b = recyclerView;
                this.f25680a = recyclerView.f25602v;
                this.f25696q = recyclerView.getWidth();
                this.f25697r = recyclerView.getHeight();
            }
            this.f25694o = 1073741824;
            this.f25695p = 1073741824;
        }

        public q J(Context context, AttributeSet attributeSet) {
            return new q(context, attributeSet);
        }

        public boolean J0(RecyclerView recyclerView, ArrayList arrayList, int i10, int i11) {
            return false;
        }

        boolean J1(View view, int i10, int i11, q qVar) {
            return (!view.isLayoutRequested() && this.f25690k && A0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) qVar).width) && A0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
        }

        public q K(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof q) {
                return new q((q) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new q((ViewGroup.MarginLayoutParams) layoutParams) : new q(layoutParams);
        }

        public void K0(RecyclerView recyclerView) {
        }

        boolean K1() {
            return false;
        }

        public int L() {
            return -1;
        }

        public void L0(RecyclerView recyclerView) {
        }

        boolean L1(View view, int i10, int i11, q qVar) {
            return (this.f25690k && A0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) qVar).width) && A0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
        }

        public int M(View view) {
            return ((q) view.getLayoutParams()).f25705b.bottom;
        }

        public void M0(RecyclerView recyclerView, v vVar) {
            L0(recyclerView);
        }

        public abstract void M1(RecyclerView recyclerView, A a10, int i10);

        public View N(int i10) {
            androidx.recyclerview.widget.b bVar = this.f25680a;
            if (bVar != null) {
                return bVar.f(i10);
            }
            return null;
        }

        public abstract View N0(View view, int i10, v vVar, A a10);

        public void N1(z zVar) {
            z zVar2 = this.f25686g;
            if (zVar2 != null && zVar != zVar2 && zVar2.h()) {
                this.f25686g.r();
            }
            this.f25686g = zVar;
            zVar.q(this.f25681b, this);
        }

        public int O() {
            androidx.recyclerview.widget.b bVar = this.f25680a;
            if (bVar != null) {
                return bVar.g();
            }
            return 0;
        }

        public void O0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f25681b;
            P0(recyclerView.f25596s, recyclerView.f25609y0, accessibilityEvent);
        }

        void O1() {
            z zVar = this.f25686g;
            if (zVar != null) {
                zVar.r();
            }
        }

        public void P0(v vVar, A a10, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f25681b.canScrollVertically(-1) && !this.f25681b.canScrollHorizontally(-1) && !this.f25681b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            h hVar = this.f25681b.f25540C;
            if (hVar != null) {
                accessibilityEvent.setItemCount(hVar.d());
            }
        }

        public boolean P1() {
            return false;
        }

        public void Q0(v vVar, A a10, p087g1.B b10) {
            if (this.f25681b.canScrollVertically(-1) || this.f25681b.canScrollHorizontally(-1)) {
                b10.a(8192);
                b10.X0(true);
            }
            if (this.f25681b.canScrollVertically(1) || this.f25681b.canScrollHorizontally(1)) {
                b10.a(4096);
                b10.X0(true);
            }
            b10.w0(g1.B.e.b(o0(vVar, a10), S(vVar, a10), z0(vVar, a10), p0(vVar, a10)));
        }

        public boolean R() {
            RecyclerView recyclerView = this.f25681b;
            return recyclerView != null && recyclerView.f25606x;
        }

        void R0(p087g1.B b10) {
            RecyclerView recyclerView = this.f25681b;
            Q0(recyclerView.f25596s, recyclerView.f25609y0, b10);
        }

        public int S(v vVar, A a10) {
            return -1;
        }

        void S0(View view, p087g1.B b10) {
            E eI0 = RecyclerView.i0(view);
            if (eI0 == null || eI0.v() || this.f25680a.n(eI0.f25637a)) {
                return;
            }
            RecyclerView recyclerView = this.f25681b;
            T0(recyclerView.f25596s, recyclerView.f25609y0, view, b10);
        }

        public int T(View view) {
            return view.getBottom() + M(view);
        }

        public void U(View view, Rect rect) {
            RecyclerView.j0(view, rect);
        }

        public View U0(View view, int i10) {
            return null;
        }

        public int V(View view) {
            return view.getLeft() - e0(view);
        }

        public void V0(RecyclerView recyclerView, int i10, int i11) {
        }

        public int W(View view) {
            Rect rect = ((q) view.getLayoutParams()).f25705b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void W0(RecyclerView recyclerView) {
        }

        public int X(View view) {
            Rect rect = ((q) view.getLayoutParams()).f25705b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        public int Y(View view) {
            return view.getRight() + n0(view);
        }

        public void Y0(RecyclerView recyclerView, int i10, int i11) {
        }

        public int Z(View view) {
            return view.getTop() - q0(view);
        }

        public void Z0(RecyclerView recyclerView, int i10, int i11) {
        }

        public View a0() {
            View focusedChild;
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f25680a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
            Z0(recyclerView, i10, i11);
        }

        public int b0() {
            return this.f25697r;
        }

        public abstract void b1(v vVar, A a10);

        public int c0() {
            return this.f25695p;
        }

        public void c1(A a10) {
        }

        public int d0() {
            return AbstractC1735a0.z(this.f25681b);
        }

        public void d1(v vVar, A a10, int i10, int i11) {
            this.f25681b.z(i10, i11);
        }

        public int e() {
            RecyclerView recyclerView = this.f25681b;
            h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.d();
            }
            return 0;
        }

        public int e0(View view) {
            return ((q) view.getLayoutParams()).f25705b.left;
        }

        public boolean e1(RecyclerView recyclerView, View view, View view2) {
            return B0() || recyclerView.x0();
        }

        public int f0() {
            return AbstractC1735a0.A(this.f25681b);
        }

        public boolean f1(RecyclerView recyclerView, A a10, View view, View view2) {
            return e1(recyclerView, view, view2);
        }

        public void g(View view) {
            h(view, -1);
        }

        public int g0() {
            return AbstractC1735a0.B(this.f25681b);
        }

        public void g1(Parcelable parcelable) {
        }

        public void h(View view, int i10) {
            k(view, i10, true);
        }

        public int h0() {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public Parcelable h1() {
            return null;
        }

        public void i(View view) {
            j(view, -1);
        }

        public int i0() {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void i1(int i10) {
        }

        public void j(View view, int i10) {
            k(view, i10, false);
        }

        public int j0() {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        void j1(z zVar) {
            if (this.f25686g == zVar) {
                this.f25686g = null;
            }
        }

        public int k0() {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        boolean k1(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f25681b;
            return l1(recyclerView.f25596s, recyclerView.f25609y0, i10, bundle);
        }

        public void l(String str) {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView != null) {
                recyclerView.o(str);
            }
        }

        public int l0(View view) {
            return ((q) view.getLayoutParams()).a();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r9
          0x0067: PHI (r9v8 int) = (r9v5 int), (r9v11 int) binds: [B:29:0x0084, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean l1(v vVar, A a10, int i10, Bundle bundle) {
            int iK0;
            int iI0;
            int i11;
            int i12;
            if (this.f25681b == null) {
                return false;
            }
            int iB0 = b0();
            int iS0 = s0();
            Rect rect = new Rect();
            if (this.f25681b.getMatrix().isIdentity() && this.f25681b.getGlobalVisibleRect(rect)) {
                iB0 = rect.height();
                iS0 = rect.width();
            }
            if (i10 == 4096) {
                iK0 = this.f25681b.canScrollVertically(1) ? (iB0 - k0()) - h0() : 0;
                if (this.f25681b.canScrollHorizontally(1)) {
                    iI0 = (iS0 - i0()) - j0();
                    i11 = iK0;
                    i12 = iI0;
                } else {
                    i11 = iK0;
                    i12 = 0;
                }
            } else if (i10 != 8192) {
                i12 = 0;
                i11 = 0;
            } else {
                iK0 = this.f25681b.canScrollVertically(-1) ? -((iB0 - k0()) - h0()) : 0;
                if (this.f25681b.canScrollHorizontally(-1)) {
                    iI0 = -((iS0 - i0()) - j0());
                    i11 = iK0;
                    i12 = iI0;
                } else {
                    i11 = iK0;
                    i12 = 0;
                }
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            this.f25681b.v1(i12, i11, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void m(View view, int i10) {
            n(view, i10, (q) view.getLayoutParams());
        }

        boolean m1(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f25681b;
            return n1(recyclerView.f25596s, recyclerView.f25609y0, view, i10, bundle);
        }

        public void n(View view, int i10, q qVar) {
            E eI0 = RecyclerView.i0(view);
            if (eI0.v()) {
                this.f25681b.f25604w.b(eI0);
            } else {
                this.f25681b.f25604w.p(eI0);
            }
            this.f25680a.c(view, i10, qVar, eI0.v());
        }

        public int n0(View view) {
            return ((q) view.getLayoutParams()).f25705b.right;
        }

        public boolean n1(v vVar, A a10, View view, int i10, Bundle bundle) {
            return false;
        }

        public void o(View view, Rect rect) {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m0(view));
            }
        }

        public int o0(v vVar, A a10) {
            return -1;
        }

        public void o1(v vVar) {
            for (int iO = O() - 1; iO >= 0; iO--) {
                if (!RecyclerView.i0(N(iO)).J()) {
                    r1(iO, vVar);
                }
            }
        }

        public abstract boolean p();

        public int p0(v vVar, A a10) {
            return 0;
        }

        void p1(v vVar) {
            int iJ = vVar.j();
            for (int i10 = iJ - 1; i10 >= 0; i10--) {
                View viewN = vVar.n(i10);
                E eI0 = RecyclerView.i0(viewN);
                if (!eI0.J()) {
                    eI0.G(false);
                    if (eI0.x()) {
                        this.f25681b.removeDetachedView(viewN, false);
                    }
                    m mVar = this.f25681b.f25582g0;
                    if (mVar != null) {
                        mVar.j(eI0);
                    }
                    eI0.G(true);
                    vVar.D(viewN);
                }
            }
            vVar.e();
            if (iJ > 0) {
                this.f25681b.invalidate();
            }
        }

        public abstract boolean q();

        public int q0(View view) {
            return ((q) view.getLayoutParams()).f25705b.top;
        }

        public void q1(View view, v vVar) {
            t1(view);
            vVar.G(view);
        }

        public boolean r(q qVar) {
            return qVar != null;
        }

        public void r0(View view, boolean z10, Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((q) view.getLayoutParams()).f25705b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f25681b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f25681b.f25538B;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void r1(int i10, v vVar) {
            View viewN = N(i10);
            u1(i10);
            vVar.G(viewN);
        }

        public int s0() {
            return this.f25696q;
        }

        public boolean s1(Runnable runnable) {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void t(int i10, int i11, A a10, c cVar) {
        }

        public int t0() {
            return this.f25694o;
        }

        public void t1(View view) {
            this.f25680a.p(view);
        }

        public void u(int i10, c cVar) {
        }

        boolean u0() {
            int iO = O();
            for (int i10 = 0; i10 < iO; i10++) {
                ViewGroup.LayoutParams layoutParams = N(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void u1(int i10) {
            if (N(i10) != null) {
                this.f25680a.q(i10);
            }
        }

        public abstract int v(A a10);

        public boolean v0() {
            return this.f25688i;
        }

        public boolean v1(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
            return w1(recyclerView, view, rect, z10, false);
        }

        public abstract int w(A a10);

        public abstract boolean w0();

        public boolean w1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int[] iArrQ = Q(view, rect);
            int i10 = iArrQ[0];
            int i11 = iArrQ[1];
            if ((z11 && !x0(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.s1(i10, i11);
            }
            return true;
        }

        public abstract int x(A a10);

        public void x1() {
            RecyclerView recyclerView = this.f25681b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public abstract int y(A a10);

        public final boolean y0() {
            return this.f25691l;
        }

        public void y1() {
            this.f25687h = true;
        }

        public abstract int z(A a10);

        public boolean z0(v vVar, A a10) {
            return false;
        }

        public void T0(v vVar, A a10, View view, p087g1.B b10) {
        }
    }
}
