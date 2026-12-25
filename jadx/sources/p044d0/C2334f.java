package p044d0;

import K0.d;
import K0.r;
import K0.s;
import K0.t;
import Z.e;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import androidx.compose.ui.graphics.c;
import java.util.concurrent.atomic.AtomicBoolean;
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
import p026bb.n;

/* JADX INFO: renamed from: d0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2334f implements InterfaceC2332d {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static boolean f34028G;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private float f34030A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f34031B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f34032C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f34033D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f34034E;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f34036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p029c0.a f34037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RenderNode f34038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f34039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f34040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Matrix f34041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f34042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f34043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f34044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f34045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AbstractC1627a0 f34046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f34047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f34048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34049p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f34050q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f34051r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f34052s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f34053t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f34054u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f34055v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f34056w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f34057x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f34058y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f34059z;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final a f34027F = new a(null);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final AtomicBoolean f34029H = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d0.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2334f(View view, long j10, T t10, p029c0.a aVar) {
        this.f34035b = j10;
        this.f34036c = t10;
        this.f34037d = aVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.f34038e = renderNodeCreate;
        r.a aVar2 = r.f8097b;
        this.f34039f = aVar2.a();
        this.f34043j = aVar2.a();
        if (f34029H.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            Y(renderNodeCreate);
            T();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        if (f34028G) {
            throw new NoClassDefFoundError();
        }
        renderNodeCreate.setClipToBounds(false);
        AbstractC2330b.a aVar3 = AbstractC2330b.f33988a;
        S(aVar3.a());
        this.f34044k = aVar3.a();
        this.f34045l = c.f21844a.B();
        this.f34047n = 1.0f;
        this.f34049p = e.f19049b.b();
        this.f34050q = 1.0f;
        this.f34051r = 1.0f;
        Z.a aVar4 = Z.f19739b;
        this.f34055v = aVar4.a();
        this.f34056w = aVar4.a();
        this.f34030A = 8.0f;
        this.f34034E = true;
    }

    private final void R() {
        boolean z10 = false;
        boolean z11 = U() && !this.f34042i;
        if (U() && this.f34042i) {
            z10 = true;
        }
        if (z11 != this.f34032C) {
            this.f34032C = z11;
            this.f34038e.setClipToBounds(z11);
        }
        if (z10 != this.f34033D) {
            this.f34033D = z10;
            this.f34038e.setClipToOutline(z10);
        }
    }

    private final void S(int i10) {
        RenderNode renderNode = this.f34038e;
        AbstractC2330b.a aVar = AbstractC2330b.f33988a;
        if (AbstractC2330b.e(i10, aVar.c())) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f34040g);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC2330b.e(i10, aVar.b())) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f34040g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f34040g);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint V() {
        Paint paint = this.f34040g;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f34040g = paint2;
        return paint2;
    }

    private final boolean W() {
        if (AbstractC2330b.e(y(), AbstractC2330b.f33988a.c()) || !c.E(o(), c.f21844a.B())) {
            return true;
        }
        g();
        return false;
    }

    private final void X() {
        if (W()) {
            S(AbstractC2330b.f33988a.c());
        } else {
            S(y());
        }
    }

    private final void Y(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            U u10 = U.f33968a;
            u10.c(renderNode, u10.a(renderNode));
            u10.d(renderNode, u10.b(renderNode));
        }
    }

    @Override // p044d0.InterfaceC2332d
    public float A() {
        return this.f34053t;
    }

    @Override // p044d0.InterfaceC2332d
    public boolean B() {
        return this.f34038e.isValid();
    }

    @Override // p044d0.InterfaceC2332d
    public float C() {
        return this.f34052s;
    }

    @Override // p044d0.InterfaceC2332d
    public float D() {
        return this.f34057x;
    }

    @Override // p044d0.InterfaceC2332d
    public void E(float f10) {
        this.f34052s = f10;
        this.f34038e.setTranslationX(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public float F() {
        return this.f34051r;
    }

    @Override // p044d0.InterfaceC2332d
    public void G(S s10) {
        DisplayListCanvas displayListCanvasC = E.c(s10);
        n.e(displayListCanvasC, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasC.drawRenderNode(this.f34038e);
    }

    @Override // p044d0.InterfaceC2332d
    public long H() {
        return this.f34055v;
    }

    @Override // p044d0.InterfaceC2332d
    public long I() {
        return this.f34056w;
    }

    @Override // p044d0.InterfaceC2332d
    public Matrix J() {
        Matrix matrix = this.f34041h;
        if (matrix == null) {
            matrix = new Matrix();
            this.f34041h = matrix;
        }
        this.f34038e.getMatrix(matrix);
        return matrix;
    }

    @Override // p044d0.InterfaceC2332d
    public void L(boolean z10) {
        this.f34034E = z10;
    }

    @Override // p044d0.InterfaceC2332d
    public void M(Outline outline, long j10) {
        this.f34043j = j10;
        this.f34038e.setOutline(outline);
        this.f34042i = outline != null;
        R();
    }

    @Override // p044d0.InterfaceC2332d
    public void N(long j10) {
        this.f34049p = j10;
        if ((9223372034707292159L & j10) == 9205357640488583168L) {
            this.f34048o = true;
            this.f34038e.setPivotX(((int) (this.f34039f >> 32)) / 2.0f);
            this.f34038e.setPivotY(((int) (4294967295L & this.f34039f)) / 2.0f);
        } else {
            this.f34048o = false;
            this.f34038e.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f34038e.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }
    }

    @Override // p044d0.InterfaceC2332d
    public void O(d dVar, t tVar, C2331c c2331c, Function1 function1) {
        Canvas canvasStart = this.f34038e.start(Math.max((int) (this.f34039f >> 32), (int) (this.f34043j >> 32)), Math.max((int) (this.f34039f & 4294967295L), (int) (this.f34043j & 4294967295L)));
        try {
            T t10 = this.f34036c;
            Canvas canvasO = t10.a().o();
            t10.a().p(canvasStart);
            D dA = t10.a();
            p029c0.a aVar = this.f34037d;
            long jC = s.c(this.f34039f);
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
                t10.a().p(canvasO);
                this.f34038e.end(canvasStart);
                L(false);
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
        } catch (Throwable th2) {
            this.f34038e.end(canvasStart);
            throw th2;
        }
    }

    @Override // p044d0.InterfaceC2332d
    public void P(int i10) {
        this.f34044k = i10;
        X();
    }

    @Override // p044d0.InterfaceC2332d
    public float Q() {
        return this.f34054u;
    }

    public final void T() {
        T.f33967a.a(this.f34038e);
    }

    public boolean U() {
        return this.f34031B;
    }

    @Override // p044d0.InterfaceC2332d
    public float a() {
        return this.f34047n;
    }

    @Override // p044d0.InterfaceC2332d
    public u0 b() {
        return null;
    }

    @Override // p044d0.InterfaceC2332d
    public void c(AbstractC1627a0 abstractC1627a0) {
        this.f34046m = abstractC1627a0;
        X();
    }

    @Override // p044d0.InterfaceC2332d
    public void d(int i10) {
        if (c.E(this.f34045l, i10)) {
            return;
        }
        this.f34045l = i10;
        V().setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.a.b(i10)));
        X();
    }

    @Override // p044d0.InterfaceC2332d
    public void e(float f10) {
        this.f34047n = f10;
        this.f34038e.setAlpha(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void f(float f10) {
        this.f34053t = f10;
        this.f34038e.setTranslationY(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public AbstractC1627a0 g() {
        return this.f34046m;
    }

    @Override // p044d0.InterfaceC2332d
    public float h() {
        return this.f34058y;
    }

    @Override // p044d0.InterfaceC2332d
    public float i() {
        return this.f34059z;
    }

    @Override // p044d0.InterfaceC2332d
    public void j(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f34055v = j10;
            U.f33968a.c(this.f34038e, AbstractC1629b0.g(j10));
        }
    }

    @Override // p044d0.InterfaceC2332d
    public void k(float f10) {
        this.f34050q = f10;
        this.f34038e.setScaleX(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public float l() {
        return this.f34030A;
    }

    @Override // p044d0.InterfaceC2332d
    public void m(boolean z10) {
        this.f34031B = z10;
        R();
    }

    @Override // p044d0.InterfaceC2332d
    public void n(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f34056w = j10;
            U.f33968a.d(this.f34038e, AbstractC1629b0.g(j10));
        }
    }

    @Override // p044d0.InterfaceC2332d
    public int o() {
        return this.f34045l;
    }

    @Override // p044d0.InterfaceC2332d
    public void p(float f10) {
        this.f34030A = f10;
        this.f34038e.setCameraDistance(-f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void q(float f10) {
        this.f34057x = f10;
        this.f34038e.setRotationX(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void r(float f10) {
        this.f34058y = f10;
        this.f34038e.setRotationY(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public float s() {
        return this.f34050q;
    }

    @Override // p044d0.InterfaceC2332d
    public void t(float f10) {
        this.f34054u = f10;
        this.f34038e.setElevation(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void u(float f10) {
        this.f34059z = f10;
        this.f34038e.setRotation(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void v() {
        T();
    }

    @Override // p044d0.InterfaceC2332d
    public void w(float f10) {
        this.f34051r = f10;
        this.f34038e.setScaleY(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public int y() {
        return this.f34044k;
    }

    @Override // p044d0.InterfaceC2332d
    public void z(int i10, int i11, long j10) {
        int i12 = (int) (j10 >> 32);
        int i13 = (int) (4294967295L & j10);
        this.f34038e.setLeftTopRightBottom(i10, i11, i10 + i12, i11 + i13);
        if (r.e(this.f34039f, j10)) {
            return;
        }
        if (this.f34048o) {
            this.f34038e.setPivotX(i12 / 2.0f);
            this.f34038e.setPivotY(i13 / 2.0f);
        }
        this.f34039f = j10;
    }

    @Override // p044d0.InterfaceC2332d
    public void x(u0 u0Var) {
    }

    public /* synthetic */ C2334f(View view, long j10, T t10, p029c0.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, j10, (i10 & 4) != 0 ? new T() : t10, (i10 & 8) != 0 ? new p029c0.a() : aVar);
    }
}
