package p044d0;

import K0.d;
import K0.s;
import K0.t;
import Z.e;
import Z.k;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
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
import p029c0.a;

/* JADX INFO: loaded from: classes.dex */
public final class I implements InterfaceC2332d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f33896A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f33897B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f33898C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f33900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f33901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RenderNode f33902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f33903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f33904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Matrix f33905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f33907j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f33908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AbstractC1627a0 f33909l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f33910m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f33911n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f33912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f33913p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f33914q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f33915r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f33916s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f33917t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f33918u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f33919v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f33920w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f33921x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f33922y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f33923z;

    public I(long j10, T t10, a aVar) {
        this.f33899b = j10;
        this.f33900c = t10;
        this.f33901d = aVar;
        RenderNode renderNodeA = AbstractC2335g.a("graphicsLayer");
        this.f33902e = renderNodeA;
        this.f33903f = k.f19070b.b();
        renderNodeA.setClipToBounds(false);
        AbstractC2330b.a aVar2 = AbstractC2330b.f33988a;
        S(renderNodeA, aVar2.a());
        this.f33907j = 1.0f;
        this.f33908k = c.f21844a.B();
        this.f33910m = e.f19049b.b();
        this.f33911n = 1.0f;
        this.f33912o = 1.0f;
        Z.a aVar3 = Z.f19739b;
        this.f33916s = aVar3.a();
        this.f33917t = aVar3.a();
        this.f33921x = 8.0f;
        this.f33897B = aVar2.a();
        this.f33898C = true;
    }

    private final void R() {
        boolean z10 = false;
        boolean z11 = T() && !this.f33906i;
        if (T() && this.f33906i) {
            z10 = true;
        }
        if (z11 != this.f33923z) {
            this.f33923z = z11;
            this.f33902e.setClipToBounds(z11);
        }
        if (z10 != this.f33896A) {
            this.f33896A = z10;
            this.f33902e.setClipToOutline(z10);
        }
    }

    private final void S(RenderNode renderNode, int i10) {
        AbstractC2330b.a aVar = AbstractC2330b.f33988a;
        if (AbstractC2330b.e(i10, aVar.c())) {
            renderNode.setUseCompositingLayer(true, this.f33904g);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC2330b.e(i10, aVar.b())) {
            renderNode.setUseCompositingLayer(false, this.f33904g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f33904g);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint U() {
        Paint paint = this.f33904g;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f33904g = paint2;
        return paint2;
    }

    private final boolean V() {
        if (AbstractC2330b.e(y(), AbstractC2330b.f33988a.c()) || W()) {
            return true;
        }
        b();
        return false;
    }

    private final boolean W() {
        if (!c.E(o(), c.f21844a.B())) {
            return true;
        }
        g();
        return false;
    }

    private final void X() {
        if (V()) {
            S(this.f33902e, AbstractC2330b.f33988a.c());
        } else {
            S(this.f33902e, y());
        }
    }

    @Override // p044d0.InterfaceC2332d
    public float A() {
        return this.f33914q;
    }

    @Override // p044d0.InterfaceC2332d
    public boolean B() {
        return this.f33902e.hasDisplayList();
    }

    @Override // p044d0.InterfaceC2332d
    public float C() {
        return this.f33913p;
    }

    @Override // p044d0.InterfaceC2332d
    public float D() {
        return this.f33918u;
    }

    @Override // p044d0.InterfaceC2332d
    public void E(float f10) {
        this.f33913p = f10;
        this.f33902e.setTranslationX(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public float F() {
        return this.f33912o;
    }

    @Override // p044d0.InterfaceC2332d
    public void G(S s10) {
        E.c(s10).drawRenderNode(this.f33902e);
    }

    @Override // p044d0.InterfaceC2332d
    public long H() {
        return this.f33916s;
    }

    @Override // p044d0.InterfaceC2332d
    public long I() {
        return this.f33917t;
    }

    @Override // p044d0.InterfaceC2332d
    public Matrix J() {
        Matrix matrix = this.f33905h;
        if (matrix == null) {
            matrix = new Matrix();
            this.f33905h = matrix;
        }
        this.f33902e.getMatrix(matrix);
        return matrix;
    }

    @Override // p044d0.InterfaceC2332d
    public void L(boolean z10) {
        this.f33898C = z10;
    }

    @Override // p044d0.InterfaceC2332d
    public void M(Outline outline, long j10) {
        this.f33902e.setOutline(outline);
        this.f33906i = outline != null;
        R();
    }

    @Override // p044d0.InterfaceC2332d
    public void N(long j10) {
        this.f33910m = j10;
        if ((9223372034707292159L & j10) == 9205357640488583168L) {
            this.f33902e.resetPivot();
        } else {
            this.f33902e.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f33902e.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }
    }

    @Override // p044d0.InterfaceC2332d
    public void O(d dVar, t tVar, C2331c c2331c, Function1 function1) {
        RecordingCanvas recordingCanvasBeginRecording = this.f33902e.beginRecording();
        try {
            T t10 = this.f33900c;
            Canvas canvasO = t10.a().o();
            t10.a().p(recordingCanvasBeginRecording);
            D dA = t10.a();
            p029c0.d dVarT0 = this.f33901d.T0();
            dVarT0.b(dVar);
            dVarT0.C(tVar);
            dVarT0.E(c2331c);
            dVarT0.G(this.f33903f);
            dVarT0.I(dA);
            function1.c(this.f33901d);
            t10.a().p(canvasO);
            this.f33902e.endRecording();
            L(false);
        } catch (Throwable th) {
            this.f33902e.endRecording();
            throw th;
        }
    }

    @Override // p044d0.InterfaceC2332d
    public void P(int i10) {
        this.f33897B = i10;
        X();
    }

    @Override // p044d0.InterfaceC2332d
    public float Q() {
        return this.f33915r;
    }

    public boolean T() {
        return this.f33922y;
    }

    @Override // p044d0.InterfaceC2332d
    public float a() {
        return this.f33907j;
    }

    @Override // p044d0.InterfaceC2332d
    public u0 b() {
        return null;
    }

    @Override // p044d0.InterfaceC2332d
    public void c(AbstractC1627a0 abstractC1627a0) {
        this.f33909l = abstractC1627a0;
        U().setColorFilter(null);
        X();
    }

    @Override // p044d0.InterfaceC2332d
    public void d(int i10) {
        this.f33908k = i10;
        U().setBlendMode(androidx.compose.ui.graphics.a.a(i10));
        X();
    }

    @Override // p044d0.InterfaceC2332d
    public void e(float f10) {
        this.f33907j = f10;
        this.f33902e.setAlpha(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void f(float f10) {
        this.f33914q = f10;
        this.f33902e.setTranslationY(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public AbstractC1627a0 g() {
        return this.f33909l;
    }

    @Override // p044d0.InterfaceC2332d
    public float h() {
        return this.f33919v;
    }

    @Override // p044d0.InterfaceC2332d
    public float i() {
        return this.f33920w;
    }

    @Override // p044d0.InterfaceC2332d
    public void j(long j10) {
        this.f33916s = j10;
        this.f33902e.setAmbientShadowColor(AbstractC1629b0.g(j10));
    }

    @Override // p044d0.InterfaceC2332d
    public void k(float f10) {
        this.f33911n = f10;
        this.f33902e.setScaleX(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public float l() {
        return this.f33921x;
    }

    @Override // p044d0.InterfaceC2332d
    public void m(boolean z10) {
        this.f33922y = z10;
        R();
    }

    @Override // p044d0.InterfaceC2332d
    public void n(long j10) {
        this.f33917t = j10;
        this.f33902e.setSpotShadowColor(AbstractC1629b0.g(j10));
    }

    @Override // p044d0.InterfaceC2332d
    public int o() {
        return this.f33908k;
    }

    @Override // p044d0.InterfaceC2332d
    public void p(float f10) {
        this.f33921x = f10;
        this.f33902e.setCameraDistance(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void q(float f10) {
        this.f33918u = f10;
        this.f33902e.setRotationX(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void r(float f10) {
        this.f33919v = f10;
        this.f33902e.setRotationY(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public float s() {
        return this.f33911n;
    }

    @Override // p044d0.InterfaceC2332d
    public void t(float f10) {
        this.f33915r = f10;
        this.f33902e.setElevation(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void u(float f10) {
        this.f33920w = f10;
        this.f33902e.setRotationZ(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void v() {
        this.f33902e.discardDisplayList();
    }

    @Override // p044d0.InterfaceC2332d
    public void w(float f10) {
        this.f33912o = f10;
        this.f33902e.setScaleY(f10);
    }

    @Override // p044d0.InterfaceC2332d
    public void x(u0 u0Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            V.f33969a.a(this.f33902e, u0Var);
        }
    }

    @Override // p044d0.InterfaceC2332d
    public int y() {
        return this.f33897B;
    }

    @Override // p044d0.InterfaceC2332d
    public void z(int i10, int i11, long j10) {
        this.f33902e.setPosition(i10, i11, ((int) (j10 >> 32)) + i10, ((int) (4294967295L & j10)) + i11);
        this.f33903f = s.c(j10);
    }

    public /* synthetic */ I(long j10, T t10, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? new T() : t10, (i10 & 4) != 0 ? new a() : aVar);
    }
}
