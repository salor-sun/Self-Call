package T7;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;

/* JADX INFO: loaded from: classes2.dex */
public class g extends Drawable implements n {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final String f16706N = "g";

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final Paint f16707O;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Region f16708A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Region f16709B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private k f16710C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Paint f16711D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Paint f16712E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final S7.a f16713F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final l.b f16714G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final l f16715H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private PorterDuffColorFilter f16716I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private PorterDuffColorFilter f16717J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f16718K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final RectF f16719L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f16720M;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f16721q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m.g[] f16722r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final m.g[] f16723s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final BitSet f16724t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f16725u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Matrix f16726v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Path f16727w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Path f16728x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f16729y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f16730z;

    class a implements l.b {
        a() {
        }

        @Override // T7.l.b
        public void a(m mVar, Matrix matrix, int i10) {
            g.this.f16724t.set(i10 + 4, mVar.e());
            g.this.f16723s[i10] = mVar.f(matrix);
        }

        @Override // T7.l.b
        public void b(m mVar, Matrix matrix, int i10) {
            g.this.f16724t.set(i10, mVar.e());
            g.this.f16722r[i10] = mVar.f(matrix);
        }
    }

    class b implements k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f16732a;

        b(float f10) {
            this.f16732a = f10;
        }

        @Override // T7.k.c
        public T7.c a(T7.c cVar) {
            return cVar instanceof i ? cVar : new T7.b(this.f16732a, cVar);
        }
    }

    static {
        Paint paint = new Paint(1);
        f16707O = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    private float C() {
        if (K()) {
            return this.f16712E.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean I() {
        c cVar = this.f16721q;
        int i10 = cVar.f16750q;
        if (i10 == 1 || cVar.f16751r <= 0) {
            return false;
        }
        return i10 == 2 || S();
    }

    private boolean J() {
        Paint.Style style = this.f16721q.f16755v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean K() {
        Paint.Style style = this.f16721q.f16755v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f16712E.getStrokeWidth() > 0.0f;
    }

    private void M() {
        super.invalidateSelf();
    }

    private void P(Canvas canvas) {
        if (I()) {
            canvas.save();
            R(canvas);
            if (!this.f16720M) {
                n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f16719L.width() - getBounds().width());
            int iHeight = (int) (this.f16719L.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f16719L.width()) + (this.f16721q.f16751r * 2) + iWidth, ((int) this.f16719L.height()) + (this.f16721q.f16751r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f16721q.f16751r) - iWidth;
            float f11 = (getBounds().top - this.f16721q.f16751r) - iHeight;
            canvas2.translate(-f10, -f11);
            n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int Q(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    private void R(Canvas canvas) {
        canvas.translate(z(), A());
    }

    private boolean e0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f16721q.f16737d == null || color2 == (colorForState2 = this.f16721q.f16737d.getColorForState(iArr, (color2 = this.f16711D.getColor())))) {
            z10 = false;
        } else {
            this.f16711D.setColor(colorForState2);
            z10 = true;
        }
        if (this.f16721q.f16738e == null || color == (colorForState = this.f16721q.f16738e.getColorForState(iArr, (color = this.f16712E.getColor())))) {
            return z10;
        }
        this.f16712E.setColor(colorForState);
        return true;
    }

    private PorterDuffColorFilter f(Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iL = l(color);
        this.f16718K = iL;
        if (iL != color) {
            return new PorterDuffColorFilter(iL, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private boolean f0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f16716I;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f16717J;
        c cVar = this.f16721q;
        this.f16716I = k(cVar.f16740g, cVar.f16741h, this.f16711D, true);
        c cVar2 = this.f16721q;
        this.f16717J = k(cVar2.f16739f, cVar2.f16741h, this.f16712E, false);
        c cVar3 = this.f16721q;
        if (cVar3.f16754u) {
            this.f16713F.d(cVar3.f16740g.getColorForState(getState(), 0));
        }
        return (p073f1.c.a(porterDuffColorFilter, this.f16716I) && p073f1.c.a(porterDuffColorFilter2, this.f16717J)) ? false : true;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f16721q.f16743j != 1.0f) {
            this.f16726v.reset();
            Matrix matrix = this.f16726v;
            float f10 = this.f16721q.f16743j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f16726v);
        }
        path.computeBounds(this.f16719L, true);
    }

    private void g0() {
        float fH = H();
        this.f16721q.f16751r = (int) Math.ceil(0.75f * fH);
        this.f16721q.f16752s = (int) Math.ceil(fH * 0.25f);
        f0();
        M();
    }

    private void i() {
        k kVarY = B().y(new b(-C()));
        this.f16710C = kVarY;
        this.f16715H.e(kVarY, this.f16721q.f16744k, t(), this.f16728x);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = l(colorForState);
        }
        this.f16718K = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? f(paint, z10) : j(colorStateList, mode, z10);
    }

    public static g m(Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(J7.a.c(context, B7.a.f1341s, g.class.getSimpleName()));
        }
        g gVar = new g();
        gVar.L(context);
        gVar.W(colorStateList);
        gVar.V(f10);
        return gVar;
    }

    private void n(Canvas canvas) {
        if (this.f16724t.cardinality() > 0) {
            Log.w(f16706N, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f16721q.f16752s != 0) {
            canvas.drawPath(this.f16727w, this.f16713F.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f16722r[i10].a(this.f16713F, this.f16721q.f16751r, canvas);
            this.f16723s[i10].a(this.f16713F, this.f16721q.f16751r, canvas);
        }
        if (this.f16720M) {
            int iZ = z();
            int iA = A();
            canvas.translate(-iZ, -iA);
            canvas.drawPath(this.f16727w, f16707O);
            canvas.translate(iZ, iA);
        }
    }

    private void o(Canvas canvas) {
        p(canvas, this.f16711D, this.f16727w, this.f16721q.f16734a, s());
    }

    private void p(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.t().a(rectF) * this.f16721q.f16744k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    private RectF t() {
        this.f16730z.set(s());
        float fC = C();
        this.f16730z.inset(fC, fC);
        return this.f16730z;
    }

    public int A() {
        c cVar = this.f16721q;
        return (int) (((double) cVar.f16752s) * Math.cos(Math.toRadians(cVar.f16753t)));
    }

    public k B() {
        return this.f16721q.f16734a;
    }

    public ColorStateList D() {
        return this.f16721q.f16740g;
    }

    public float E() {
        return this.f16721q.f16734a.r().a(s());
    }

    public float F() {
        return this.f16721q.f16734a.t().a(s());
    }

    public float G() {
        return this.f16721q.f16749p;
    }

    public float H() {
        return u() + G();
    }

    public void L(Context context) {
        this.f16721q.f16735b = new L7.a(context);
        g0();
    }

    public boolean N() {
        L7.a aVar = this.f16721q.f16735b;
        return aVar != null && aVar.d();
    }

    public boolean O() {
        return this.f16721q.f16734a.u(s());
    }

    public boolean S() {
        return (O() || this.f16727w.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void T(float f10) {
        setShapeAppearanceModel(this.f16721q.f16734a.w(f10));
    }

    public void U(T7.c cVar) {
        setShapeAppearanceModel(this.f16721q.f16734a.x(cVar));
    }

    public void V(float f10) {
        c cVar = this.f16721q;
        if (cVar.f16748o != f10) {
            cVar.f16748o = f10;
            g0();
        }
    }

    public void W(ColorStateList colorStateList) {
        c cVar = this.f16721q;
        if (cVar.f16737d != colorStateList) {
            cVar.f16737d = colorStateList;
            onStateChange(getState());
        }
    }

    public void X(float f10) {
        c cVar = this.f16721q;
        if (cVar.f16744k != f10) {
            cVar.f16744k = f10;
            this.f16725u = true;
            invalidateSelf();
        }
    }

    public void Y(int i10, int i11, int i12, int i13) {
        c cVar = this.f16721q;
        if (cVar.f16742i == null) {
            cVar.f16742i = new Rect();
        }
        this.f16721q.f16742i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void Z(float f10) {
        c cVar = this.f16721q;
        if (cVar.f16747n != f10) {
            cVar.f16747n = f10;
            g0();
        }
    }

    public void a0(float f10, int i10) {
        d0(f10);
        c0(ColorStateList.valueOf(i10));
    }

    public void b0(float f10, ColorStateList colorStateList) {
        d0(f10);
        c0(colorStateList);
    }

    public void c0(ColorStateList colorStateList) {
        c cVar = this.f16721q;
        if (cVar.f16738e != colorStateList) {
            cVar.f16738e = colorStateList;
            onStateChange(getState());
        }
    }

    public void d0(float f10) {
        this.f16721q.f16745l = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f16711D.setColorFilter(this.f16716I);
        int alpha = this.f16711D.getAlpha();
        this.f16711D.setAlpha(Q(alpha, this.f16721q.f16746m));
        this.f16712E.setColorFilter(this.f16717J);
        this.f16712E.setStrokeWidth(this.f16721q.f16745l);
        int alpha2 = this.f16712E.getAlpha();
        this.f16712E.setAlpha(Q(alpha2, this.f16721q.f16746m));
        if (this.f16725u) {
            i();
            g(s(), this.f16727w);
            this.f16725u = false;
        }
        P(canvas);
        if (J()) {
            o(canvas);
        }
        if (K()) {
            r(canvas);
        }
        this.f16711D.setAlpha(alpha);
        this.f16712E.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f16721q.f16746m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f16721q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f16721q.f16750q == 2) {
            return;
        }
        if (O()) {
            outline.setRoundRect(getBounds(), E() * this.f16721q.f16744k);
        } else {
            g(s(), this.f16727w);
            com.google.android.material.drawable.d.j(outline, this.f16727w);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f16721q.f16742i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f16708A.set(getBounds());
        g(s(), this.f16727w);
        this.f16709B.setPath(this.f16727w, this.f16708A);
        this.f16708A.op(this.f16709B, Region.Op.DIFFERENCE);
        return this.f16708A;
    }

    protected final void h(RectF rectF, Path path) {
        l lVar = this.f16715H;
        c cVar = this.f16721q;
        lVar.d(cVar.f16734a, cVar.f16744k, rectF, this.f16714G, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f16725u = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f16721q.f16740g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f16721q.f16739f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f16721q.f16738e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f16721q.f16737d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    protected int l(int i10) {
        float fH = H() + x();
        L7.a aVar = this.f16721q.f16735b;
        return aVar != null ? aVar.c(i10, fH) : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f16721q = new c(this.f16721q);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f16725u = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10 = e0(iArr) || f0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    protected void q(Canvas canvas, Paint paint, Path path, RectF rectF) {
        p(canvas, paint, path, this.f16721q.f16734a, rectF);
    }

    protected void r(Canvas canvas) {
        p(canvas, this.f16712E, this.f16728x, this.f16710C, t());
    }

    protected RectF s() {
        this.f16729y.set(getBounds());
        return this.f16729y;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f16721q;
        if (cVar.f16746m != i10) {
            cVar.f16746m = i10;
            M();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f16721q.f16736c = colorFilter;
        M();
    }

    @Override // T7.n
    public void setShapeAppearanceModel(k kVar) {
        this.f16721q.f16734a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f16721q.f16740g = colorStateList;
        f0();
        M();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f16721q;
        if (cVar.f16741h != mode) {
            cVar.f16741h = mode;
            f0();
            M();
        }
    }

    public float u() {
        return this.f16721q.f16748o;
    }

    public ColorStateList v() {
        return this.f16721q.f16737d;
    }

    public float w() {
        return this.f16721q.f16744k;
    }

    public float x() {
        return this.f16721q.f16747n;
    }

    public int y() {
        return this.f16718K;
    }

    public int z() {
        c cVar = this.f16721q;
        return (int) (((double) cVar.f16752s) * Math.sin(Math.toRadians(cVar.f16753t)));
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.e(context, attributeSet, i10, i11).m());
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    protected g(c cVar) {
        l lVar;
        this.f16722r = new m.g[4];
        this.f16723s = new m.g[4];
        this.f16724t = new BitSet(8);
        this.f16726v = new Matrix();
        this.f16727w = new Path();
        this.f16728x = new Path();
        this.f16729y = new RectF();
        this.f16730z = new RectF();
        this.f16708A = new Region();
        this.f16709B = new Region();
        Paint paint = new Paint(1);
        this.f16711D = paint;
        Paint paint2 = new Paint(1);
        this.f16712E = paint2;
        this.f16713F = new S7.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = l.k();
        } else {
            lVar = new l();
        }
        this.f16715H = lVar;
        this.f16719L = new RectF();
        this.f16720M = true;
        this.f16721q = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        f0();
        e0(getState());
        this.f16714G = new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k f16734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        L7.a f16735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorFilter f16736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ColorStateList f16737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ColorStateList f16738e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ColorStateList f16739f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f16740g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f16741h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Rect f16742i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f16743j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f16744k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f16745l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f16746m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        float f16747n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f16748o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f16749p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f16750q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f16751r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f16752s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16753t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f16754u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Paint.Style f16755v;

        public c(k kVar, L7.a aVar) {
            this.f16737d = null;
            this.f16738e = null;
            this.f16739f = null;
            this.f16740g = null;
            this.f16741h = PorterDuff.Mode.SRC_IN;
            this.f16742i = null;
            this.f16743j = 1.0f;
            this.f16744k = 1.0f;
            this.f16746m = 255;
            this.f16747n = 0.0f;
            this.f16748o = 0.0f;
            this.f16749p = 0.0f;
            this.f16750q = 0;
            this.f16751r = 0;
            this.f16752s = 0;
            this.f16753t = 0;
            this.f16754u = false;
            this.f16755v = Paint.Style.FILL_AND_STROKE;
            this.f16734a = kVar;
            this.f16735b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f16725u = true;
            return gVar;
        }

        public c(c cVar) {
            this.f16737d = null;
            this.f16738e = null;
            this.f16739f = null;
            this.f16740g = null;
            this.f16741h = PorterDuff.Mode.SRC_IN;
            this.f16742i = null;
            this.f16743j = 1.0f;
            this.f16744k = 1.0f;
            this.f16746m = 255;
            this.f16747n = 0.0f;
            this.f16748o = 0.0f;
            this.f16749p = 0.0f;
            this.f16750q = 0;
            this.f16751r = 0;
            this.f16752s = 0;
            this.f16753t = 0;
            this.f16754u = false;
            this.f16755v = Paint.Style.FILL_AND_STROKE;
            this.f16734a = cVar.f16734a;
            this.f16735b = cVar.f16735b;
            this.f16745l = cVar.f16745l;
            this.f16736c = cVar.f16736c;
            this.f16737d = cVar.f16737d;
            this.f16738e = cVar.f16738e;
            this.f16741h = cVar.f16741h;
            this.f16740g = cVar.f16740g;
            this.f16746m = cVar.f16746m;
            this.f16743j = cVar.f16743j;
            this.f16752s = cVar.f16752s;
            this.f16750q = cVar.f16750q;
            this.f16754u = cVar.f16754u;
            this.f16744k = cVar.f16744k;
            this.f16747n = cVar.f16747n;
            this.f16748o = cVar.f16748o;
            this.f16749p = cVar.f16749p;
            this.f16751r = cVar.f16751r;
            this.f16753t = cVar.f16753t;
            this.f16739f = cVar.f16739f;
            this.f16755v = cVar.f16755v;
            if (cVar.f16742i != null) {
                this.f16742i = new Rect(cVar.f16742i);
            }
        }
    }
}
