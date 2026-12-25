package p044d0;

import K0.d;
import K0.r;
import K0.s;
import K0.t;
import Z.e;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.graphics.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.AbstractC1627a0;
import p001a0.AbstractC1629b0;
import p001a0.D;
import p001a0.E;
import p001a0.S;
import p001a0.T;
import p001a0.Z;
import p001a0.u0;

/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC2332d {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final b f33924K = new b(null);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final boolean f33925L = !W.f33970a.a();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final Canvas f33926M = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private float f33927A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float f33928B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float f33929C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float f33930D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f33931E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f33932F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f33933G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private float f33934H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private float f33935I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final boolean f33936J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.compose.ui.graphics.layer.view.a f33937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f33938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T f33939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final X f33940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Resources f33941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f33942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Paint f33943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Picture f33944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p029c0.a f33945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final T f33946k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f33947l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f33948m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f33949n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f33950o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f33951p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f33952q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f33953r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f33954s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f33955t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AbstractC1627a0 f33956u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f33957v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f33958w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f33959x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f33960y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f33961z;

    public static final class a extends Canvas {
        a() {
        }

        @Override // android.graphics.Canvas
        public boolean isHardwareAccelerated() {
            return true;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public J(androidx.compose.ui.graphics.layer.view.a aVar, long j10, T t10, p029c0.a aVar2) {
        this.f33937b = aVar;
        this.f33938c = j10;
        this.f33939d = t10;
        X x10 = new X(aVar, t10, aVar2);
        this.f33940e = x10;
        this.f33941f = aVar.getResources();
        this.f33942g = new Rect();
        boolean z10 = f33925L;
        this.f33944i = z10 ? new Picture() : null;
        this.f33945j = z10 ? new p029c0.a() : null;
        this.f33946k = z10 ? new T() : null;
        aVar.addView(x10);
        x10.setClipBounds(null);
        this.f33949n = r.f8097b.a();
        this.f33951p = true;
        this.f33954s = View.generateViewId();
        this.f33955t = c.f21844a.B();
        this.f33957v = AbstractC2330b.f33988a.a();
        this.f33958w = 1.0f;
        this.f33960y = e.f19049b.c();
        this.f33961z = 1.0f;
        this.f33927A = 1.0f;
        Z.a aVar3 = Z.f19739b;
        this.f33931E = aVar3.a();
        this.f33932F = aVar3.a();
        this.f33936J = z10;
    }

    private final void R(int i10) {
        X x10 = this.f33940e;
        AbstractC2330b.a aVar = AbstractC2330b.f33988a;
        boolean z10 = true;
        if (AbstractC2330b.e(i10, aVar.c())) {
            this.f33940e.setLayerType(2, this.f33943h);
        } else if (AbstractC2330b.e(i10, aVar.b())) {
            this.f33940e.setLayerType(0, this.f33943h);
            z10 = false;
        } else {
            this.f33940e.setLayerType(0, this.f33943h);
        }
        x10.setCanUseCompositingLayer$ui_graphics_release(z10);
    }

    private final Paint T() {
        Paint paint = this.f33943h;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f33943h = paint2;
        return paint2;
    }

    private final void U() {
        try {
            T t10 = this.f33939d;
            Canvas canvas = f33926M;
            Canvas canvasO = t10.a().o();
            t10.a().p(canvas);
            D dA = t10.a();
            androidx.compose.ui.graphics.layer.view.a aVar = this.f33937b;
            X x10 = this.f33940e;
            aVar.a(dA, x10, x10.getDrawingTime());
            t10.a().p(canvasO);
        } catch (ClassCastException unused) {
        }
    }

    private final boolean V() {
        return AbstractC2330b.e(y(), AbstractC2330b.f33988a.c()) || W();
    }

    private final boolean W() {
        if (!c.E(o(), c.f21844a.B())) {
            return true;
        }
        g();
        return false;
    }

    private final void X() {
        Rect rect;
        if (this.f33950o) {
            X x10 = this.f33940e;
            if (!S() || this.f33952q) {
                rect = null;
            } else {
                rect = this.f33942g;
                rect.left = 0;
                rect.top = 0;
                rect.right = this.f33940e.getWidth();
                rect.bottom = this.f33940e.getHeight();
            }
            x10.setClipBounds(rect);
        }
    }

    private final void Y() {
        if (V()) {
            R(AbstractC2330b.f33988a.c());
        } else {
            R(y());
        }
    }

    @Override // p044d0.InterfaceC2332d
    public float A() {
        return this.f33929C;
    }

    @Override // p044d0.InterfaceC2332d
    public float C() {
        return this.f33928B;
    }

    @Override // p044d0.InterfaceC2332d
    public float D() {
        return this.f33933G;
    }

    @Override // p044d0.InterfaceC2332d
    public void E(float f10) {
        this.f33928B = f10;
        this.f33940e.setTranslationX(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public float F() {
        return this.f33927A;
    }

    @Override // p044d0.InterfaceC2332d
    public void G(S s10) {
        X();
        Canvas canvasC = E.c(s10);
        if (canvasC.isHardwareAccelerated()) {
            androidx.compose.ui.graphics.layer.view.a aVar = this.f33937b;
            X x10 = this.f33940e;
            aVar.a(s10, x10, x10.getDrawingTime());
        } else {
            Picture picture = this.f33944i;
            if (picture != null) {
                canvasC.drawPicture(picture);
            }
        }
    }

    @Override // p044d0.InterfaceC2332d
    public long H() {
        return this.f33931E;
    }

    @Override // p044d0.InterfaceC2332d
    public long I() {
        return this.f33932F;
    }

    @Override // p044d0.InterfaceC2332d
    public Matrix J() {
        return this.f33940e.getMatrix();
    }

    @Override // p044d0.InterfaceC2332d
    public boolean K() {
        return this.f33936J;
    }

    @Override // p044d0.InterfaceC2332d
    public void L(boolean z10) {
        this.f33951p = z10;
    }

    @Override // p044d0.InterfaceC2332d
    public void M(Outline outline, long j10) {
        boolean zC = this.f33940e.c(outline);
        if (S() && outline != null) {
            this.f33940e.setClipToOutline(true);
            if (this.f33953r) {
                this.f33953r = false;
                this.f33950o = true;
            }
        }
        this.f33952q = outline != null;
        if (zC) {
            return;
        }
        this.f33940e.invalidate();
        U();
    }

    @Override // p044d0.InterfaceC2332d
    public void N(long j10) {
        this.f33960y = j10;
        if ((9223372034707292159L & j10) != 9205357640488583168L) {
            this.f33959x = false;
            this.f33940e.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f33940e.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                b0.f33992a.a(this.f33940e);
                return;
            }
            this.f33959x = true;
            this.f33940e.setPivotX(((int) (this.f33949n >> 32)) / 2.0f);
            this.f33940e.setPivotY(((int) (4294967295L & this.f33949n)) / 2.0f);
        }
    }

    @Override // p044d0.InterfaceC2332d
    public void O(d dVar, t tVar, C2331c c2331c, Function1 function1) {
        if (this.f33940e.getParent() == null) {
            this.f33937b.addView(this.f33940e);
        }
        this.f33940e.b(dVar, tVar, c2331c, function1);
        if (this.f33940e.isAttachedToWindow()) {
            this.f33940e.setVisibility(4);
            this.f33940e.setVisibility(0);
            U();
            Picture picture = this.f33944i;
            if (picture != null) {
                long j10 = this.f33949n;
                Canvas canvasBeginRecording = picture.beginRecording((int) (j10 >> 32), (int) (j10 & 4294967295L));
                try {
                    T t10 = this.f33946k;
                    if (t10 != null) {
                        Canvas canvasO = t10.a().o();
                        t10.a().p(canvasBeginRecording);
                        D dA = t10.a();
                        p029c0.a aVar = this.f33945j;
                        if (aVar != null) {
                            long jC = s.c(this.f33949n);
                            d density = aVar.T0().getDensity();
                            t layoutDirection = aVar.T0().getLayoutDirection();
                            S sF = aVar.T0().F();
                            long jB = aVar.T0().B();
                            C2331c c2331cH = aVar.T0().H();
                            p029c0.d dVarT0 = aVar.T0();
                            dVarT0.b(dVar);
                            dVarT0.C(tVar);
                            dVarT0.I(dA);
                            dVarT0.G(jC);
                            dVarT0.E(c2331c);
                            dA.l();
                            try {
                                function1.c(aVar);
                                dA.g();
                                p029c0.d dVarT1 = aVar.T0();
                                dVarT1.b(density);
                                dVarT1.C(layoutDirection);
                                dVarT1.I(sF);
                                dVarT1.G(jB);
                                dVarT1.E(c2331cH);
                            } catch (Throwable th) {
                                dA.g();
                                p029c0.d dVarT2 = aVar.T0();
                                dVarT2.b(density);
                                dVarT2.C(layoutDirection);
                                dVarT2.I(sF);
                                dVarT2.G(jB);
                                dVarT2.E(c2331cH);
                                throw th;
                            }
                        }
                        t10.a().p(canvasO);
                        Ma.D d10 = Ma.D.f10906a;
                    }
                    picture.endRecording();
                } catch (Throwable th2) {
                    picture.endRecording();
                    throw th2;
                }
            }
        }
    }

    @Override // p044d0.InterfaceC2332d
    public void P(int i10) {
        this.f33957v = i10;
        Y();
    }

    @Override // p044d0.InterfaceC2332d
    public float Q() {
        return this.f33930D;
    }

    public boolean S() {
        return this.f33953r || this.f33940e.getClipToOutline();
    }

    @Override // p044d0.InterfaceC2332d
    public float a() {
        return this.f33958w;
    }

    @Override // p044d0.InterfaceC2332d
    public u0 b() {
        return null;
    }

    @Override // p044d0.InterfaceC2332d
    public void c(AbstractC1627a0 abstractC1627a0) {
        this.f33956u = abstractC1627a0;
        T().setColorFilter(null);
        Y();
    }

    @Override // p044d0.InterfaceC2332d
    public void d(int i10) {
        this.f33955t = i10;
        T().setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.a.b(i10)));
        Y();
    }

    @Override // p044d0.InterfaceC2332d
    public void e(float f10) {
        this.f33958w = f10;
        this.f33940e.setAlpha(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void f(float f10) {
        this.f33929C = f10;
        this.f33940e.setTranslationY(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public AbstractC1627a0 g() {
        return this.f33956u;
    }

    @Override // p044d0.InterfaceC2332d
    public float h() {
        return this.f33934H;
    }

    @Override // p044d0.InterfaceC2332d
    public float i() {
        return this.f33935I;
    }

    @Override // p044d0.InterfaceC2332d
    public void j(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f33931E = j10;
            b0.f33992a.b(this.f33940e, AbstractC1629b0.g(j10));
        }
    }

    @Override // p044d0.InterfaceC2332d
    public void k(float f10) {
        this.f33961z = f10;
        this.f33940e.setScaleX(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public float l() {
        return this.f33940e.getCameraDistance() / this.f33941f.getDisplayMetrics().densityDpi;
    }

    @Override // p044d0.InterfaceC2332d
    public void m(boolean z10) {
        boolean z11 = false;
        this.f33953r = z10 && !this.f33952q;
        this.f33950o = true;
        X x10 = this.f33940e;
        if (z10 && this.f33952q) {
            z11 = true;
        }
        x10.setClipToOutline(z11);
    }

    @Override // p044d0.InterfaceC2332d
    public void n(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f33932F = j10;
            b0.f33992a.c(this.f33940e, AbstractC1629b0.g(j10));
        }
    }

    @Override // p044d0.InterfaceC2332d
    public int o() {
        return this.f33955t;
    }

    @Override // p044d0.InterfaceC2332d
    public void p(float f10) {
        this.f33940e.setCameraDistance(f10 * this.f33941f.getDisplayMetrics().densityDpi);
    }

    @Override // p044d0.InterfaceC2332d
    public void q(float f10) {
        this.f33933G = f10;
        this.f33940e.setRotationX(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void r(float f10) {
        this.f33934H = f10;
        this.f33940e.setRotationY(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public float s() {
        return this.f33961z;
    }

    @Override // p044d0.InterfaceC2332d
    public void t(float f10) {
        this.f33930D = f10;
        this.f33940e.setElevation(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void u(float f10) {
        this.f33935I = f10;
        this.f33940e.setRotation(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void v() {
        this.f33937b.removeViewInLayout(this.f33940e);
    }

    @Override // p044d0.InterfaceC2332d
    public void w(float f10) {
        this.f33927A = f10;
        this.f33940e.setScaleY(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void x(u0 u0Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            d0.f34026a.a(this.f33940e, u0Var);
        }
    }

    @Override // p044d0.InterfaceC2332d
    public int y() {
        return this.f33957v;
    }

    @Override // p044d0.InterfaceC2332d
    public void z(int i10, int i11, long j10) {
        if (r.e(this.f33949n, j10)) {
            int i12 = this.f33947l;
            if (i12 != i10) {
                this.f33940e.offsetLeftAndRight(i10 - i12);
            }
            int i13 = this.f33948m;
            if (i13 != i11) {
                this.f33940e.offsetTopAndBottom(i11 - i13);
            }
        } else {
            if (S()) {
                this.f33950o = true;
            }
            int i14 = (int) (j10 >> 32);
            int i15 = (int) (4294967295L & j10);
            this.f33940e.layout(i10, i11, i10 + i14, i11 + i15);
            this.f33949n = j10;
            if (this.f33959x) {
                this.f33940e.setPivotX(i14 / 2.0f);
                this.f33940e.setPivotY(i15 / 2.0f);
            }
        }
        this.f33947l = i10;
        this.f33948m = i11;
    }

    public /* synthetic */ J(androidx.compose.ui.graphics.layer.view.a aVar, long j10, T t10, p029c0.a aVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, j10, (i10 & 4) != 0 ? new T() : t10, (i10 & 8) != 0 ? new p029c0.a() : aVar2);
    }
}
