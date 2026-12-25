package p044d0;

import K0.d;
import K0.t;
import Z.k;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.D;
import p001a0.S;
import p001a0.T;
import p029c0.e;

/* JADX INFO: loaded from: classes.dex */
public final class X extends View {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final b f33971A = new b(null);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewOutlineProvider f33972B = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f33973q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final T f33974r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p029c0.a f33975s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f33976t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Outline f33977u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f33978v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private d f33979w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private t f33980x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Function1 f33981y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C2331c f33982z;

    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Outline outline2;
            if (!(view instanceof X) || (outline2 = ((X) view).f33977u) == null) {
                return;
            }
            outline.set(outline2);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public X(View view, T t10, p029c0.a aVar) {
        super(view.getContext());
        this.f33973q = view;
        this.f33974r = t10;
        this.f33975s = aVar;
        setOutlineProvider(f33972B);
        this.f33978v = true;
        this.f33979w = e.a();
        this.f33980x = t.Ltr;
        this.f33981y = InterfaceC2332d.f34022a.a();
        setWillNotDraw(false);
        setClipBounds(null);
    }

    public final void b(d dVar, t tVar, C2331c c2331c, Function1 function1) {
        this.f33979w = dVar;
        this.f33980x = tVar;
        this.f33981y = function1;
        this.f33982z = c2331c;
    }

    public final boolean c(Outline outline) {
        this.f33977u = outline;
        return O.f33965a.a(this);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        T t10 = this.f33974r;
        Canvas canvasO = t10.a().o();
        t10.a().p(canvas);
        D dA = t10.a();
        p029c0.a aVar = this.f33975s;
        d dVar = this.f33979w;
        t tVar = this.f33980x;
        float width = getWidth();
        long jD = k.d((((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32));
        C2331c c2331c = this.f33982z;
        Function1 function1 = this.f33981y;
        d density = aVar.T0().getDensity();
        t layoutDirection = aVar.T0().getLayoutDirection();
        S sF = aVar.T0().F();
        long jB = aVar.T0().B();
        C2331c c2331cH = aVar.T0().H();
        p029c0.d dVarT0 = aVar.T0();
        dVarT0.b(dVar);
        dVarT0.C(tVar);
        dVarT0.I(dA);
        dVarT0.G(jD);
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
            this.f33976t = false;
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

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f33978v;
    }

    public final T getCanvasHolder() {
        return this.f33974r;
    }

    public final View getOwnerView() {
        return this.f33973q;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f33978v;
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.f33976t) {
            return;
        }
        this.f33976t = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z10) {
        if (this.f33978v != z10) {
            this.f33978v = z10;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z10) {
        this.f33976t = z10;
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
