package com.google.android.material.carousel;

import B7.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CarouselLayoutManager extends RecyclerView.p implements com.google.android.material.carousel.b, RecyclerView.z.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f32120A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Map f32121B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private com.google.android.material.carousel.c f32122C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final View.OnLayoutChangeListener f32123D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f32124E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f32125F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f32126G;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f32127s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f32128t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f32129u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f32130v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f32131w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.google.android.material.carousel.d f32132x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private g f32133y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private f f32134z;

    class a extends androidx.recyclerview.widget.g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.z
        public PointF a(int i10) {
            return CarouselLayoutManager.this.c(i10);
        }

        @Override // androidx.recyclerview.widget.g
        public int t(View view, int i10) {
            if (CarouselLayoutManager.this.f32133y == null || !CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.g2(carouselLayoutManager.l0(view));
        }

        @Override // androidx.recyclerview.widget.g
        public int u(View view, int i10) {
            if (CarouselLayoutManager.this.f32133y == null || CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.g2(carouselLayoutManager.l0(view));
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final View f32136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f32137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f32138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final d f32139d;

        b(View view, float f10, float f11, d dVar) {
            this.f32136a = view;
            this.f32137b = f10;
            this.f32138c = f11;
            this.f32139d = dVar;
        }
    }

    private static class c extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Paint f32140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f32141b;

        c() {
            Paint paint = new Paint();
            this.f32140a = paint;
            this.f32141b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.A a10) {
            super.i(canvas, recyclerView, a10);
            this.f32140a.setStrokeWidth(recyclerView.getResources().getDimension(B7.c.f1419v));
            for (f.c cVar : this.f32141b) {
                this.f32140a.setColor(X0.a.c(-65281, -16776961, cVar.f32172c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).f()) {
                    canvas.drawLine(cVar.f32171b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).A2(), cVar.f32171b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).v2(), this.f32140a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).x2(), cVar.f32171b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).y2(), cVar.f32171b, this.f32140a);
                }
            }
        }

        void j(List list) {
            this.f32141b = Collections.unmodifiableList(list);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f.c f32142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final f.c f32143b;

        d(f.c cVar, f.c cVar2) {
            p073f1.g.a(cVar.f32170a <= cVar2.f32170a);
            this.f32142a = cVar;
            this.f32143b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int A2() {
        return this.f32122C.j();
    }

    private int B2() {
        if (R() || !this.f32132x.f()) {
            return 0;
        }
        return u2() == 1 ? h0() : j0();
    }

    private int C2(int i10, f fVar) {
        return F2() ? (int) (((n2() - fVar.h().f32170a) - (i10 * fVar.f())) - (fVar.f() / 2.0f)) : (int) (((i10 * fVar.f()) - fVar.a().f32170a) + (fVar.f() / 2.0f));
    }

    private int D2(int i10, f fVar) {
        int i11 = Integer.MAX_VALUE;
        for (f.c cVar : fVar.e()) {
            float f10 = (i10 * fVar.f()) + (fVar.f() / 2.0f);
            int iN2 = (F2() ? (int) ((n2() - cVar.f32170a) - f10) : (int) (f10 - cVar.f32170a)) - this.f32127s;
            if (Math.abs(i11) > Math.abs(iN2)) {
                i11 = iN2;
            }
        }
        return i11;
    }

    private static d E2(List list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            f.c cVar = (f.c) list.get(i14);
            float f15 = z10 ? cVar.f32171b : cVar.f32170a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f13) {
                i12 = i14;
                f13 = fAbs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new d((f.c) list.get(i10), (f.c) list.get(i12));
    }

    private boolean G2(float f10, d dVar) {
        float fZ1 = Z1(f10, s2(f10, dVar) / 2.0f);
        if (F2()) {
            return fZ1 < 0.0f;
        }
        return fZ1 > ((float) n2());
    }

    private boolean H2(float f10, d dVar) {
        float fY1 = Y1(f10, s2(f10, dVar) / 2.0f);
        if (F2()) {
            return fY1 > ((float) n2());
        }
        return fY1 < 0.0f;
    }

    private void I2() {
        if (this.f32130v && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i10 = 0; i10 < O(); i10++) {
                View viewN = N(i10);
                Log.d("CarouselLayoutManager", "item position " + l0(viewN) + ", center:" + o2(viewN) + ", child index:" + i10);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    private b J2(RecyclerView.v vVar, float f10, int i10) {
        View viewO = vVar.o(i10);
        E0(viewO, 0, 0);
        float fY1 = Y1(f10, this.f32134z.f() / 2.0f);
        d dVarE2 = E2(this.f32134z.g(), fY1, false);
        return new b(viewO, fY1, d2(viewO, fY1, dVarE2), dVarE2);
    }

    private float K2(View view, float f10, float f11, Rect rect) {
        float fY1 = Y1(f10, f11);
        d dVarE2 = E2(this.f32134z.g(), fY1, false);
        float fD2 = d2(view, fY1, dVarE2);
        super.U(view, rect);
        U2(view, fY1, dVarE2);
        this.f32122C.l(view, rect, f11, fD2);
        return fD2;
    }

    private void L2(RecyclerView.v vVar) {
        View viewO = vVar.o(0);
        E0(viewO, 0, 0);
        f fVarG = this.f32132x.g(this, viewO);
        if (F2()) {
            fVarG = f.n(fVarG, n2());
        }
        this.f32133y = g.f(this, fVarG, p2(), r2(), B2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M2() {
        this.f32133y = null;
        x1();
    }

    private void N2(RecyclerView.v vVar) {
        while (O() > 0) {
            View viewN = N(0);
            float fO2 = o2(viewN);
            if (!H2(fO2, E2(this.f32134z.g(), fO2, true))) {
                break;
            } else {
                q1(viewN, vVar);
            }
        }
        while (O() - 1 >= 0) {
            View viewN2 = N(O() - 1);
            float fO3 = o2(viewN2);
            if (!G2(fO3, E2(this.f32134z.g(), fO3, true))) {
                return;
            } else {
                q1(viewN2, vVar);
            }
        }
    }

    private int O2(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        if (this.f32133y == null) {
            L2(vVar);
        }
        int iH2 = h2(i10, this.f32127s, this.f32128t, this.f32129u);
        this.f32127s += iH2;
        V2(this.f32133y);
        float f10 = this.f32134z.f() / 2.0f;
        float fE2 = e2(l0(N(0)));
        Rect rect = new Rect();
        float f11 = F2() ? this.f32134z.h().f32171b : this.f32134z.a().f32171b;
        float f12 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < O(); i11++) {
            View viewN = N(i11);
            float fAbs = Math.abs(f11 - K2(viewN, fE2, f10, rect));
            if (viewN != null && fAbs < f12) {
                this.f32125F = l0(viewN);
                f12 = fAbs;
            }
            fE2 = Y1(fE2, this.f32134z.f());
        }
        k2(vVar, a10);
        return iH2;
    }

    private void P2(RecyclerView recyclerView, int i10) {
        if (f()) {
            recyclerView.scrollBy(i10, 0);
        } else {
            recyclerView.scrollBy(0, i10);
        }
    }

    public static /* synthetic */ void R1(final CarouselLayoutManager carouselLayoutManager, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        carouselLayoutManager.getClass();
        if (i10 == i14 && i11 == i15 && i12 == i16 && i13 == i17) {
            return;
        }
        view.post(new Runnable() { // from class: G7.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f6399q.M2();
            }
        });
    }

    private void R2(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f1721O0);
            Q2(typedArrayObtainStyledAttributes.getInt(k.f1730P0, 0));
            T2(typedArrayObtainStyledAttributes.getInt(k.f1986q5, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void U2(View view, float f10, d dVar) {
    }

    private void V2(g gVar) {
        int i10 = this.f32129u;
        int i11 = this.f32128t;
        if (i10 <= i11) {
            this.f32134z = F2() ? gVar.h() : gVar.l();
        } else {
            this.f32134z = gVar.j(this.f32127s, i11, i10);
        }
        this.f32131w.j(this.f32134z.g());
    }

    private void W2() {
        int iE = e();
        int i10 = this.f32124E;
        if (iE == i10 || this.f32133y == null) {
            return;
        }
        if (this.f32132x.h(this, i10)) {
            M2();
        }
        this.f32124E = iE;
    }

    private void X1(View view, int i10, b bVar) {
        float f10 = this.f32134z.f() / 2.0f;
        j(view, i10);
        float f11 = bVar.f32138c;
        this.f32122C.k(view, (int) (f11 - f10), (int) (f11 + f10));
        U2(view, bVar.f32137b, bVar.f32139d);
    }

    private void X2() {
        if (!this.f32130v || O() < 1) {
            return;
        }
        int i10 = 0;
        while (i10 < O() - 1) {
            int iL0 = l0(N(i10));
            int i11 = i10 + 1;
            int iL1 = l0(N(i11));
            if (iL0 > iL1) {
                I2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + iL0 + "] and child at index [" + i11 + "] had adapter position [" + iL1 + "].");
            }
            i10 = i11;
        }
    }

    private float Y1(float f10, float f11) {
        return F2() ? f10 - f11 : f10 + f11;
    }

    private float Z1(float f10, float f11) {
        return F2() ? f10 + f11 : f10 - f11;
    }

    private void a2(RecyclerView.v vVar, int i10, int i11) {
        if (i10 < 0 || i10 >= e()) {
            return;
        }
        b bVarJ2 = J2(vVar, e2(i10), i10);
        X1(bVarJ2.f32136a, i11, bVarJ2);
    }

    private void b2(RecyclerView.v vVar, RecyclerView.A a10, int i10) {
        float fE2 = e2(i10);
        while (i10 < a10.b()) {
            b bVarJ2 = J2(vVar, fE2, i10);
            if (G2(bVarJ2.f32138c, bVarJ2.f32139d)) {
                return;
            }
            fE2 = Y1(fE2, this.f32134z.f());
            if (!H2(bVarJ2.f32138c, bVarJ2.f32139d)) {
                X1(bVarJ2.f32136a, -1, bVarJ2);
            }
            i10++;
        }
    }

    private void c2(RecyclerView.v vVar, int i10) {
        float fE2 = e2(i10);
        while (i10 >= 0) {
            b bVarJ2 = J2(vVar, fE2, i10);
            if (H2(bVarJ2.f32138c, bVarJ2.f32139d)) {
                return;
            }
            fE2 = Z1(fE2, this.f32134z.f());
            if (!G2(bVarJ2.f32138c, bVarJ2.f32139d)) {
                X1(bVarJ2.f32136a, 0, bVarJ2);
            }
            i10--;
        }
    }

    private float d2(View view, float f10, d dVar) {
        f.c cVar = dVar.f32142a;
        float f11 = cVar.f32171b;
        f.c cVar2 = dVar.f32143b;
        float fB = C7.a.b(f11, cVar2.f32171b, cVar.f32170a, cVar2.f32170a, f10);
        if (dVar.f32143b != this.f32134z.c() && dVar.f32142a != this.f32134z.j()) {
            return fB;
        }
        float fD = this.f32122C.d((RecyclerView.q) view.getLayoutParams()) / this.f32134z.f();
        f.c cVar3 = dVar.f32143b;
        return fB + ((f10 - cVar3.f32170a) * ((1.0f - cVar3.f32172c) + fD));
    }

    private float e2(int i10) {
        return Y1(z2() - this.f32127s, this.f32134z.f() * i10);
    }

    private int f2(RecyclerView.A a10, g gVar) {
        boolean zF2 = F2();
        f fVarL = zF2 ? gVar.l() : gVar.h();
        f.c cVarA = zF2 ? fVarL.a() : fVarL.h();
        int iB = (int) (((((a10.b() - 1) * fVarL.f()) * (zF2 ? -1.0f : 1.0f)) - (cVarA.f32170a - z2())) + (w2() - cVarA.f32170a) + (zF2 ? -cVarA.f32176g : cVarA.f32177h));
        return zF2 ? Math.min(0, iB) : Math.max(0, iB);
    }

    private static int h2(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        if (i14 < i12) {
            return i12 - i11;
        }
        return i14 > i13 ? i13 - i11 : i10;
    }

    private int i2(g gVar) {
        boolean zF2 = F2();
        f fVarH = zF2 ? gVar.h() : gVar.l();
        return (int) (z2() - Z1((zF2 ? fVarH.h() : fVarH.a()).f32170a, fVarH.f() / 2.0f));
    }

    private int j2(int i10) {
        int iU2 = u2();
        if (i10 == 1) {
            return -1;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 17) {
            if (iU2 == 0) {
                return F2() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return iU2 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 66) {
            if (iU2 == 0) {
                return F2() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 130) {
            return iU2 == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i10);
        return Integer.MIN_VALUE;
    }

    private void k2(RecyclerView.v vVar, RecyclerView.A a10) {
        N2(vVar);
        if (O() == 0) {
            c2(vVar, this.f32120A - 1);
            b2(vVar, a10, this.f32120A);
        } else {
            int iL0 = l0(N(0));
            int iL1 = l0(N(O() - 1));
            c2(vVar, iL0 - 1);
            b2(vVar, a10, iL1 + 1);
        }
        X2();
    }

    private View l2() {
        return N(F2() ? 0 : O() - 1);
    }

    private View m2() {
        return N(F2() ? O() - 1 : 0);
    }

    private int n2() {
        return f() ? a() : b();
    }

    private float o2(View view) {
        Rect rect = new Rect();
        super.U(view, rect);
        return f() ? rect.centerX() : rect.centerY();
    }

    private int p2() {
        int i10;
        int i11;
        if (O() <= 0) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) N(0).getLayoutParams();
        if (this.f32122C.f32152a == 0) {
            i10 = ((ViewGroup.MarginLayoutParams) qVar).leftMargin;
            i11 = ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        } else {
            i10 = ((ViewGroup.MarginLayoutParams) qVar).topMargin;
            i11 = ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }
        return i10 + i11;
    }

    private f q2(int i10) {
        f fVar;
        Map map = this.f32121B;
        return (map == null || (fVar = (f) map.get(Integer.valueOf(p002a1.a.b(i10, 0, Math.max(0, e() + (-1)))))) == null) ? this.f32133y.g() : fVar;
    }

    private int r2() {
        if (R() || !this.f32132x.f()) {
            return 0;
        }
        return u2() == 1 ? k0() : i0();
    }

    private float s2(float f10, d dVar) {
        f.c cVar = dVar.f32142a;
        float f11 = cVar.f32173d;
        f.c cVar2 = dVar.f32143b;
        return C7.a.b(f11, cVar2.f32173d, cVar.f32171b, cVar2.f32171b, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v2() {
        return this.f32122C.e();
    }

    private int w2() {
        return this.f32122C.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int x2() {
        return this.f32122C.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y2() {
        return this.f32122C.h();
    }

    private int z2() {
        return this.f32122C.i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.A a10) {
        return this.f32129u - this.f32128t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A1(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        if (p()) {
            return O2(i10, vVar, a10);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void B1(int i10) {
        this.f32125F = i10;
        if (this.f32133y == null) {
            return;
        }
        this.f32127s = C2(i10, q2(i10));
        this.f32120A = p002a1.a.b(i10, 0, Math.max(0, e() - 1));
        V2(this.f32133y);
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        if (q()) {
            return O2(i10, vVar, a10);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void E0(View view, int i10, int i11) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    boolean F2() {
        return f() && d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q I() {
        return new RecyclerView.q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void K0(RecyclerView recyclerView) {
        super.K0(recyclerView);
        this.f32132x.e(recyclerView.getContext());
        M2();
        recyclerView.addOnLayoutChangeListener(this.f32123D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.M0(recyclerView, vVar);
        recyclerView.removeOnLayoutChangeListener(this.f32123D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M1(RecyclerView recyclerView, RecyclerView.A a10, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.p(i10);
        N1(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View N0(View view, int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        int iJ2;
        if (O() == 0 || (iJ2 = j2(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iJ2 == -1) {
            if (l0(view) == 0) {
                return null;
            }
            a2(vVar, l0(N(0)) - 1, 0);
            return m2();
        }
        if (l0(view) == e() - 1) {
            return null;
        }
        a2(vVar, l0(N(O() - 1)) + 1, -1);
        return l2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(l0(N(0)));
            accessibilityEvent.setToIndex(l0(N(O() - 1)));
        }
    }

    public void Q2(int i10) {
        this.f32126G = i10;
        M2();
    }

    public void S2(com.google.android.material.carousel.d dVar) {
        this.f32132x = dVar;
        M2();
    }

    public void T2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        l(null);
        com.google.android.material.carousel.c cVar = this.f32122C;
        if (cVar == null || i10 != cVar.f32152a) {
            this.f32122C = com.google.android.material.carousel.c.b(this, i10);
            M2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void U(View view, Rect rect) {
        super.U(view, rect);
        float fCenterY = rect.centerY();
        if (f()) {
            fCenterY = rect.centerX();
        }
        float fS2 = s2(fCenterY, E2(this.f32134z.g(), fCenterY, true));
        float fWidth = f() ? (rect.width() - fS2) / 2.0f : 0.0f;
        float fHeight = f() ? 0.0f : (rect.height() - fS2) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void V0(RecyclerView recyclerView, int i10, int i11) {
        super.V0(recyclerView, i10, i11);
        W2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView recyclerView, int i10, int i11) {
        super.Y0(recyclerView, i10, i11);
        W2();
    }

    @Override // com.google.android.material.carousel.b
    public int a() {
        return s0();
    }

    @Override // com.google.android.material.carousel.b
    public int b() {
        return b0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView.v vVar, RecyclerView.A a10) {
        if (a10.b() <= 0 || n2() <= 0.0f) {
            o1(vVar);
            this.f32120A = 0;
            return;
        }
        boolean zF2 = F2();
        boolean z10 = this.f32133y == null;
        if (z10) {
            L2(vVar);
        }
        int iI2 = i2(this.f32133y);
        int iF2 = f2(a10, this.f32133y);
        this.f32128t = zF2 ? iF2 : iI2;
        if (zF2) {
            iF2 = iI2;
        }
        this.f32129u = iF2;
        if (z10) {
            this.f32127s = iI2;
            this.f32121B = this.f32133y.i(e(), this.f32128t, this.f32129u, F2());
            int i10 = this.f32125F;
            if (i10 != -1) {
                this.f32127s = C2(i10, q2(i10));
            }
        }
        int i11 = this.f32127s;
        this.f32127s = i11 + h2(0, i11, this.f32128t, this.f32129u);
        this.f32120A = p002a1.a.b(this.f32120A, 0, a10.b());
        V2(this.f32133y);
        B(vVar);
        k2(vVar, a10);
        this.f32124E = e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF c(int i10) {
        if (this.f32133y == null) {
            return null;
        }
        int iT2 = t2(i10, q2(i10));
        return f() ? new PointF(iT2, 0.0f) : new PointF(0.0f, iT2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView.A a10) {
        super.c1(a10);
        if (O() == 0) {
            this.f32120A = 0;
        } else {
            this.f32120A = l0(N(0));
        }
        X2();
    }

    @Override // com.google.android.material.carousel.b
    public int d() {
        return this.f32126G;
    }

    @Override // com.google.android.material.carousel.b
    public boolean f() {
        return this.f32122C.f32152a == 0;
    }

    int g2(int i10) {
        return (int) (this.f32127s - C2(i10, q2(i10)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean p() {
        return f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return !f();
    }

    int t2(int i10, f fVar) {
        return C2(i10, fVar) - this.f32127s;
    }

    public int u2() {
        return this.f32122C.f32152a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.A a10) {
        if (O() == 0 || this.f32133y == null || e() <= 1) {
            return 0;
        }
        return (int) (s0() * (this.f32133y.g().f() / x(a10)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.A a10) {
        return this.f32127s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        int iD2;
        if (this.f32133y == null || (iD2 = D2(l0(view), q2(l0(view)))) == 0) {
            return false;
        }
        P2(recyclerView, D2(l0(view), this.f32133y.j(this.f32127s + h2(iD2, this.f32127s, this.f32128t, this.f32129u), this.f32128t, this.f32129u)));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.A a10) {
        return this.f32129u - this.f32128t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y(RecyclerView.A a10) {
        if (O() == 0 || this.f32133y == null || e() <= 1) {
            return 0;
        }
        return (int) (b0() * (this.f32133y.g().f() / A(a10)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.A a10) {
        return this.f32127s;
    }

    public CarouselLayoutManager(com.google.android.material.carousel.d dVar) {
        this(dVar, 0);
    }

    public CarouselLayoutManager(com.google.android.material.carousel.d dVar, int i10) {
        this.f32130v = false;
        this.f32131w = new c();
        this.f32120A = 0;
        this.f32123D = new View.OnLayoutChangeListener() { // from class: G7.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                CarouselLayoutManager.R1(this.f6398q, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.f32125F = -1;
        this.f32126G = 0;
        S2(dVar);
        T2(i10);
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f32130v = false;
        this.f32131w = new c();
        this.f32120A = 0;
        this.f32123D = new View.OnLayoutChangeListener() { // from class: G7.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.R1(this.f6398q, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f32125F = -1;
        this.f32126G = 0;
        S2(new h());
        R2(context, attributeSet);
    }
}
