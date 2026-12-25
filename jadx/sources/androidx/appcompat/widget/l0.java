package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1759m0;
import androidx.core.view.C1755k0;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f21281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f21283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f21284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f21285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f21286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f21287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f21289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f21290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f21291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f21292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f21293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C1658c f21294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f21295o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f21296p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f21297q;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final p169m.a f21298q;

        a() {
            this.f21298q = new p169m.a(l0.this.f21281a.getContext(), 0, R.id.home, 0, 0, l0.this.f21289i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l0 l0Var = l0.this;
            Window.Callback callback = l0Var.f21292l;
            if (callback == null || !l0Var.f21293m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f21298q);
        }
    }

    class b extends AbstractC1759m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21300a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f21301b;

        b(int i10) {
            this.f21301b = i10;
        }

        @Override // androidx.core.view.AbstractC1759m0, androidx.core.view.InterfaceC1757l0
        public void a(View view) {
            this.f21300a = true;
        }

        @Override // androidx.core.view.InterfaceC1757l0
        public void b(View view) {
            if (this.f21300a) {
                return;
            }
            l0.this.f21281a.setVisibility(this.f21301b);
        }

        @Override // androidx.core.view.AbstractC1759m0, androidx.core.view.InterfaceC1757l0
        public void c(View view) {
            l0.this.f21281a.setVisibility(0);
        }
    }

    public l0(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, p099h.h.f36262a, p099h.e.f36186n);
    }

    private void G(CharSequence charSequence) {
        this.f21289i = charSequence;
        if ((this.f21282b & 8) != 0) {
            this.f21281a.setTitle(charSequence);
            if (this.f21288h) {
                AbstractC1735a0.p0(this.f21281a.getRootView(), charSequence);
            }
        }
    }

    private void H() {
        if ((this.f21282b & 4) != 0) {
            if (TextUtils.isEmpty(this.f21291k)) {
                this.f21281a.setNavigationContentDescription(this.f21296p);
            } else {
                this.f21281a.setNavigationContentDescription(this.f21291k);
            }
        }
    }

    private void I() {
        if ((this.f21282b & 4) == 0) {
            this.f21281a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f21281a;
        Drawable drawable = this.f21287g;
        if (drawable == null) {
            drawable = this.f21297q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void J() {
        Drawable drawable;
        int i10 = this.f21282b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f21286f) == null) {
            drawable = this.f21285e;
        }
        this.f21281a.setLogo(drawable);
    }

    private int z() {
        if (this.f21281a.getNavigationIcon() == null) {
            return 11;
        }
        this.f21297q = this.f21281a.getNavigationIcon();
        return 15;
    }

    public void A(View view) {
        View view2 = this.f21284d;
        if (view2 != null && (this.f21282b & 16) != 0) {
            this.f21281a.removeView(view2);
        }
        this.f21284d = view;
        if (view == null || (this.f21282b & 16) == 0) {
            return;
        }
        this.f21281a.addView(view);
    }

    public void B(int i10) {
        if (i10 == this.f21296p) {
            return;
        }
        this.f21296p = i10;
        if (TextUtils.isEmpty(this.f21281a.getNavigationContentDescription())) {
            D(this.f21296p);
        }
    }

    public void C(Drawable drawable) {
        this.f21286f = drawable;
        J();
    }

    public void D(int i10) {
        E(i10 == 0 ? null : a().getString(i10));
    }

    public void E(CharSequence charSequence) {
        this.f21291k = charSequence;
        H();
    }

    public void F(CharSequence charSequence) {
        this.f21290j = charSequence;
        if ((this.f21282b & 8) != 0) {
            this.f21281a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.J
    public Context a() {
        return this.f21281a.getContext();
    }

    @Override // androidx.appcompat.widget.J
    public boolean b() {
        return this.f21281a.d();
    }

    @Override // androidx.appcompat.widget.J
    public boolean c() {
        return this.f21281a.y();
    }

    @Override // androidx.appcompat.widget.J
    public void collapseActionView() {
        this.f21281a.e();
    }

    @Override // androidx.appcompat.widget.J
    public boolean d() {
        return this.f21281a.S();
    }

    @Override // androidx.appcompat.widget.J
    public void e(Menu menu, androidx.appcompat.view.menu.j.a aVar) {
        if (this.f21294n == null) {
            C1658c c1658c = new C1658c(this.f21281a.getContext());
            this.f21294n = c1658c;
            c1658c.r(p099h.f.f36223h);
        }
        this.f21294n.e(aVar);
        this.f21281a.M((androidx.appcompat.view.menu.e) menu, this.f21294n);
    }

    @Override // androidx.appcompat.widget.J
    public boolean f() {
        return this.f21281a.D();
    }

    @Override // androidx.appcompat.widget.J
    public void g() {
        this.f21293m = true;
    }

    @Override // androidx.appcompat.widget.J
    public CharSequence getTitle() {
        return this.f21281a.getTitle();
    }

    @Override // androidx.appcompat.widget.J
    public boolean h() {
        return this.f21281a.C();
    }

    @Override // androidx.appcompat.widget.J
    public boolean i() {
        return this.f21281a.w();
    }

    @Override // androidx.appcompat.widget.J
    public void j(int i10) {
        View view;
        int i11 = this.f21282b ^ i10;
        this.f21282b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    H();
                }
                I();
            }
            if ((i11 & 3) != 0) {
                J();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f21281a.setTitle(this.f21289i);
                    this.f21281a.setSubtitle(this.f21290j);
                } else {
                    this.f21281a.setTitle((CharSequence) null);
                    this.f21281a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f21284d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f21281a.addView(view);
            } else {
                this.f21281a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.J
    public Menu k() {
        return this.f21281a.getMenu();
    }

    @Override // androidx.appcompat.widget.J
    public int l() {
        return this.f21295o;
    }

    @Override // androidx.appcompat.widget.J
    public C1755k0 m(int i10, long j10) {
        return AbstractC1735a0.e(this.f21281a).b(i10 == 0 ? 1.0f : 0.0f).e(j10).g(new b(i10));
    }

    @Override // androidx.appcompat.widget.J
    public ViewGroup n() {
        return this.f21281a;
    }

    @Override // androidx.appcompat.widget.J
    public void o(boolean z10) {
    }

    @Override // androidx.appcompat.widget.J
    public void p() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.J
    public void q(boolean z10) {
        this.f21281a.setCollapsible(z10);
    }

    @Override // androidx.appcompat.widget.J
    public void r() {
        this.f21281a.f();
    }

    @Override // androidx.appcompat.widget.J
    public void s(a0 a0Var) {
        View view = this.f21283c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f21281a;
            if (parent == toolbar) {
                toolbar.removeView(this.f21283c);
            }
        }
        this.f21283c = a0Var;
    }

    @Override // androidx.appcompat.widget.J
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? p113i.a.b(a(), i10) : null);
    }

    @Override // androidx.appcompat.widget.J
    public void setTitle(CharSequence charSequence) {
        this.f21288h = true;
        G(charSequence);
    }

    @Override // androidx.appcompat.widget.J
    public void setWindowCallback(Window.Callback callback) {
        this.f21292l = callback;
    }

    @Override // androidx.appcompat.widget.J
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f21288h) {
            return;
        }
        G(charSequence);
    }

    @Override // androidx.appcompat.widget.J
    public void t(int i10) {
        C(i10 != 0 ? p113i.a.b(a(), i10) : null);
    }

    @Override // androidx.appcompat.widget.J
    public void u(androidx.appcompat.view.menu.j.a aVar, androidx.appcompat.view.menu.e.a aVar2) {
        this.f21281a.N(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.J
    public void v(int i10) {
        this.f21281a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.J
    public int w() {
        return this.f21282b;
    }

    @Override // androidx.appcompat.widget.J
    public void x() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.J
    public void y(Drawable drawable) {
        this.f21287g = drawable;
        I();
    }

    public l0(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f21295o = 0;
        this.f21296p = 0;
        this.f21281a = toolbar;
        this.f21289i = toolbar.getTitle();
        this.f21290j = toolbar.getSubtitle();
        this.f21288h = this.f21289i != null;
        this.f21287g = toolbar.getNavigationIcon();
        h0 h0VarV = h0.v(toolbar.getContext(), null, p099h.j.f36402a, p099h.a.f36108c, 0);
        this.f21297q = h0VarV.g(p099h.j.f36457l);
        if (z10) {
            CharSequence charSequenceP = h0VarV.p(p099h.j.f36487r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                setTitle(charSequenceP);
            }
            CharSequence charSequenceP2 = h0VarV.p(p099h.j.f36477p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                F(charSequenceP2);
            }
            Drawable drawableG = h0VarV.g(p099h.j.f36467n);
            if (drawableG != null) {
                C(drawableG);
            }
            Drawable drawableG2 = h0VarV.g(p099h.j.f36462m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f21287g == null && (drawable = this.f21297q) != null) {
                y(drawable);
            }
            j(h0VarV.k(p099h.j.f36437h, 0));
            int iN = h0VarV.n(p099h.j.f36432g, 0);
            if (iN != 0) {
                A(LayoutInflater.from(this.f21281a.getContext()).inflate(iN, (ViewGroup) this.f21281a, false));
                j(this.f21282b | 16);
            }
            int iM = h0VarV.m(p099h.j.f36447j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f21281a.getLayoutParams();
                layoutParams.height = iM;
                this.f21281a.setLayoutParams(layoutParams);
            }
            int iE = h0VarV.e(p099h.j.f36427f, -1);
            int iE2 = h0VarV.e(p099h.j.f36422e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f21281a.L(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = h0VarV.n(p099h.j.f36492s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f21281a;
                toolbar2.P(toolbar2.getContext(), iN2);
            }
            int iN3 = h0VarV.n(p099h.j.f36482q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f21281a;
                toolbar3.O(toolbar3.getContext(), iN3);
            }
            int iN4 = h0VarV.n(p099h.j.f36472o, 0);
            if (iN4 != 0) {
                this.f21281a.setPopupTheme(iN4);
            }
        } else {
            this.f21282b = z();
        }
        h0VarV.x();
        B(i10);
        this.f21291k = this.f21281a.getNavigationContentDescription();
        this.f21281a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.J
    public void setIcon(Drawable drawable) {
        this.f21285e = drawable;
        J();
    }
}
