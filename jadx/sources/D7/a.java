package D7;

import B7.e;
import B7.i;
import Q7.d;
import T7.g;
import T7.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC1735a0;
import com.google.android.material.internal.j;
import com.google.android.material.internal.m;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes2.dex */
public class a extends Drawable implements j.b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int f3621D = B7.j.f1582n;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int f3622E = B7.a.f1318c;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private float f3623A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private WeakReference f3624B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private WeakReference f3625C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference f3626q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g f3627r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final j f3628s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Rect f3629t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f3630u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f3631v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f3632w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f3633x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f3634y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f3635z;

    /* JADX INFO: renamed from: D7.a$a, reason: collision with other inner class name */
    class RunnableC0032a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f3636q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ FrameLayout f3637r;

        RunnableC0032a(View view, FrameLayout frameLayout) {
            this.f3636q = view;
            this.f3637r = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.Z(this.f3636q, this.f3637r);
        }
    }

    private a(Context context, int i10, int i11, int i12, b.a aVar) {
        this.f3626q = new WeakReference(context);
        m.c(context);
        this.f3629t = new Rect();
        j jVar = new j(this);
        this.f3628s = jVar;
        jVar.g().setTextAlign(Paint.Align.CENTER);
        b bVar = new b(context, i10, i11, i12, aVar);
        this.f3630u = bVar;
        this.f3627r = new g(k.b(context, C() ? bVar.o() : bVar.k(), C() ? bVar.n() : bVar.j()).m());
        R();
    }

    private int A() {
        int iT = C() ? this.f3630u.t() : this.f3630u.u();
        if (this.f3630u.f3649k == 1) {
            iT += C() ? this.f3630u.f3648j : this.f3630u.f3647i;
        }
        return iT + this.f3630u.d();
    }

    private int B() {
        int iE = this.f3630u.E();
        if (C()) {
            iE = this.f3630u.D();
            Context context = (Context) this.f3626q.get();
            if (context != null) {
                iE = C7.a.c(iE, iE - this.f3630u.v(), C7.a.b(0.0f, 1.0f, 0.3f, 1.0f, Q7.c.f(context) - 1.0f));
            }
        }
        if (this.f3630u.f3649k == 0) {
            iE -= Math.round(this.f3623A);
        }
        return iE + this.f3630u.e();
    }

    private boolean C() {
        return E() || D();
    }

    private boolean F() {
        FrameLayout frameLayoutL = l();
        return frameLayoutL != null && frameLayoutL.getId() == e.f1440F;
    }

    private void G() {
        this.f3628s.g().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void H() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f3630u.g());
        if (this.f3627r.v() != colorStateListValueOf) {
            this.f3627r.W(colorStateListValueOf);
            invalidateSelf();
        }
    }

    private void I() {
        this.f3628s.l(true);
        K();
        a0();
        invalidateSelf();
    }

    private void J() {
        WeakReference weakReference = this.f3624B;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f3624B.get();
        WeakReference weakReference2 = this.f3625C;
        Z(view, weakReference2 != null ? (FrameLayout) weakReference2.get() : null);
    }

    private void K() {
        Context context = (Context) this.f3626q.get();
        if (context == null) {
            return;
        }
        this.f3627r.setShapeAppearanceModel(k.b(context, C() ? this.f3630u.o() : this.f3630u.k(), C() ? this.f3630u.n() : this.f3630u.j()).m());
        invalidateSelf();
    }

    private void L() {
        d dVar;
        Context context = (Context) this.f3626q.get();
        if (context == null || this.f3628s.e() == (dVar = new d(context, this.f3630u.C()))) {
            return;
        }
        this.f3628s.k(dVar, context);
        M();
        a0();
        invalidateSelf();
    }

    private void M() {
        this.f3628s.g().setColor(this.f3630u.l());
        invalidateSelf();
    }

    private void N() {
        b0();
        this.f3628s.l(true);
        a0();
        invalidateSelf();
    }

    private void O() {
        if (E()) {
            return;
        }
        I();
    }

    private void P() {
        I();
    }

    private void Q() {
        boolean zI = this.f3630u.I();
        setVisible(zI, false);
        if (!c.f3680a || l() == null || zI) {
            return;
        }
        ((ViewGroup) l().getParent()).invalidate();
    }

    private void R() {
        K();
        L();
        N();
        I();
        G();
        H();
        M();
        J();
        a0();
        Q();
    }

    private void X(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != e.f1440F) {
            WeakReference weakReference = this.f3625C;
            if (weakReference == null || weakReference.get() != viewGroup) {
                Y(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(e.f1440F);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.f3625C = new WeakReference(frameLayout);
                frameLayout.post(new RunnableC0032a(view, frameLayout));
            }
        }
    }

    private static void Y(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void a0() {
        Context context = (Context) this.f3626q.get();
        WeakReference weakReference = this.f3624B;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f3629t);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference weakReference2 = this.f3625C;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup != null || c.f3680a) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        c(rect2, view);
        c.f(this.f3629t, this.f3631v, this.f3632w, this.f3635z, this.f3623A);
        float f10 = this.f3634y;
        if (f10 != -1.0f) {
            this.f3627r.T(f10);
        }
        if (rect.equals(this.f3629t)) {
            return;
        }
        this.f3627r.setBounds(this.f3629t);
    }

    private void b(View view) {
        float y10;
        float x10;
        View viewL = l();
        if (viewL == null) {
            if (!(view.getParent() instanceof View)) {
                return;
            }
            float y11 = view.getY();
            x10 = view.getX();
            viewL = (View) view.getParent();
            y10 = y11;
        } else if (!F()) {
            y10 = 0.0f;
            x10 = 0.0f;
        } else {
            if (!(viewL.getParent() instanceof View)) {
                return;
            }
            y10 = viewL.getY();
            x10 = viewL.getX();
            viewL = (View) viewL.getParent();
        }
        float fZ = z(viewL, y10);
        float fO = o(viewL, x10);
        float fJ = j(viewL, y10);
        float fU = u(viewL, x10);
        if (fZ < 0.0f) {
            this.f3632w += Math.abs(fZ);
        }
        if (fO < 0.0f) {
            this.f3631v += Math.abs(fO);
        }
        if (fJ > 0.0f) {
            this.f3632w -= Math.abs(fJ);
        }
        if (fU > 0.0f) {
            this.f3631v -= Math.abs(fU);
        }
    }

    private void b0() {
        if (p() != -2) {
            this.f3633x = ((int) Math.pow(10.0d, ((double) p()) - 1.0d)) - 1;
        } else {
            this.f3633x = q();
        }
    }

    private void c(Rect rect, View view) {
        float f10 = C() ? this.f3630u.f3642d : this.f3630u.f3641c;
        this.f3634y = f10;
        if (f10 != -1.0f) {
            this.f3635z = f10;
            this.f3623A = f10;
        } else {
            this.f3635z = Math.round((C() ? this.f3630u.f3645g : this.f3630u.f3643e) / 2.0f);
            this.f3623A = Math.round((C() ? this.f3630u.f3646h : this.f3630u.f3644f) / 2.0f);
        }
        if (C()) {
            String strI = i();
            this.f3635z = Math.max(this.f3635z, (this.f3628s.h(strI) / 2.0f) + this.f3630u.i());
            float fMax = Math.max(this.f3623A, (this.f3628s.f(strI) / 2.0f) + this.f3630u.m());
            this.f3623A = fMax;
            this.f3635z = Math.max(this.f3635z, fMax);
        }
        int iB = B();
        int iH = this.f3630u.h();
        if (iH == 8388691 || iH == 8388693) {
            this.f3632w = rect.bottom - iB;
        } else {
            this.f3632w = rect.top + iB;
        }
        int iA = A();
        int iH2 = this.f3630u.h();
        if (iH2 == 8388659 || iH2 == 8388691) {
            this.f3631v = AbstractC1735a0.z(view) == 0 ? (rect.left - this.f3635z) + iA : (rect.right + this.f3635z) - iA;
        } else {
            this.f3631v = AbstractC1735a0.z(view) == 0 ? (rect.right + this.f3635z) - iA : (rect.left - this.f3635z) + iA;
        }
        if (this.f3630u.H()) {
            b(view);
        }
    }

    public static a f(Context context) {
        return new a(context, 0, f3622E, f3621D, null);
    }

    static a g(Context context, b.a aVar) {
        return new a(context, 0, f3622E, f3621D, aVar);
    }

    private void h(Canvas canvas) {
        String strI = i();
        if (strI != null) {
            Rect rect = new Rect();
            this.f3628s.g().getTextBounds(strI, 0, strI.length(), rect);
            float fExactCenterY = this.f3632w - rect.exactCenterY();
            canvas.drawText(strI, this.f3631v, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.f3628s.g());
        }
    }

    private String i() {
        if (E()) {
            return x();
        }
        if (D()) {
            return s();
        }
        return null;
    }

    private float j(View view, float f10) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.f3632w + this.f3623A) - (((View) view.getParent()).getHeight() - view.getY())) + f10;
    }

    private CharSequence m() {
        return this.f3630u.r();
    }

    private float o(View view, float f10) {
        return (this.f3631v - this.f3635z) + view.getX() + f10;
    }

    private String s() {
        if (this.f3633x == -2 || r() <= this.f3633x) {
            return NumberFormat.getInstance(this.f3630u.z()).format(r());
        }
        Context context = (Context) this.f3626q.get();
        return context == null ? "" : String.format(this.f3630u.z(), context.getString(i.f1567y), Integer.valueOf(this.f3633x), "+");
    }

    private String t() {
        Context context;
        if (this.f3630u.s() == 0 || (context = (Context) this.f3626q.get()) == null) {
            return null;
        }
        return (this.f3633x == -2 || r() <= this.f3633x) ? context.getResources().getQuantityString(this.f3630u.s(), r(), Integer.valueOf(r())) : context.getString(this.f3630u.p(), Integer.valueOf(this.f3633x));
    }

    private float u(View view, float f10) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.f3631v + this.f3635z) - (((View) view.getParent()).getWidth() - view.getX())) + f10;
    }

    private String x() {
        String strW = w();
        int iP = p();
        if (iP == -2 || strW == null || strW.length() <= iP) {
            return strW;
        }
        Context context = (Context) this.f3626q.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(i.f1551i), strW.substring(0, iP - 1), "…");
    }

    private CharSequence y() {
        CharSequence charSequenceQ = this.f3630u.q();
        return charSequenceQ != null ? charSequenceQ : w();
    }

    private float z(View view, float f10) {
        return (this.f3632w - this.f3623A) + view.getY() + f10;
    }

    public boolean D() {
        return !this.f3630u.G() && this.f3630u.F();
    }

    public boolean E() {
        return this.f3630u.G();
    }

    public void S(int i10) {
        this.f3630u.L(i10);
        H();
    }

    public void T(int i10) {
        if (this.f3628s.g().getColor() != i10) {
            this.f3630u.M(i10);
            M();
        }
    }

    public void U(int i10) {
        int iMax = Math.max(0, i10);
        if (this.f3630u.y() != iMax) {
            this.f3630u.N(iMax);
            O();
        }
    }

    public void V(String str) {
        if (TextUtils.equals(this.f3630u.B(), str)) {
            return;
        }
        this.f3630u.O(str);
        P();
    }

    public void W(boolean z10) {
        this.f3630u.P(z10);
        Q();
    }

    public void Z(View view, FrameLayout frameLayout) {
        this.f3624B = new WeakReference(view);
        boolean z10 = c.f3680a;
        if (z10 && frameLayout == null) {
            X(view);
        } else {
            this.f3625C = new WeakReference(frameLayout);
        }
        if (!z10) {
            Y(view);
        }
        a0();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.j.b
    public void a() {
        invalidateSelf();
    }

    public void d() {
        if (this.f3630u.F()) {
            this.f3630u.a();
            O();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f3627r.draw(canvas);
        if (C()) {
            h(canvas);
        }
    }

    public void e() {
        if (this.f3630u.G()) {
            this.f3630u.b();
            P();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3630u.f();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3629t.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3629t.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public CharSequence k() {
        if (!isVisible()) {
            return null;
        }
        if (E()) {
            return y();
        }
        return D() ? t() : m();
    }

    public FrameLayout l() {
        WeakReference weakReference = this.f3625C;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public int n() {
        return this.f3630u.u();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.j.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public int p() {
        return this.f3630u.w();
    }

    public int q() {
        return this.f3630u.x();
    }

    public int r() {
        if (this.f3630u.F()) {
            return this.f3630u.y();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f3630u.K(i10);
        G();
    }

    b.a v() {
        return this.f3630u.A();
    }

    public String w() {
        return this.f3630u.B();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
