package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.J;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1759m0;
import androidx.core.view.C1755k0;
import androidx.core.view.InterfaceC1757l0;
import androidx.core.view.InterfaceC1761n0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class A extends AbstractC1655a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final Interpolator f20084D = new AccelerateInterpolator();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Interpolator f20085E = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f20089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f20090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f20091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f20092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f20093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    J f20094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f20095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f20096h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20099k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    d f20100l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    androidx.appcompat.view.b f20101m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b.a f20102n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f20103o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f20105q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f20108t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f20109u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f20110v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    androidx.appcompat.view.h f20112x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f20113y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f20114z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f20097i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f20098j = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ArrayList f20104p = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f20106r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f20107s = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f20111w = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final InterfaceC1757l0 f20086A = new a();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final InterfaceC1757l0 f20087B = new b();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final InterfaceC1761n0 f20088C = new c();

    class a extends AbstractC1759m0 {
        a() {
        }

        @Override // androidx.core.view.InterfaceC1757l0
        public void b(View view) {
            View view2;
            A a10 = A.this;
            if (a10.f20107s && (view2 = a10.f20096h) != null) {
                view2.setTranslationY(0.0f);
                A.this.f20093e.setTranslationY(0.0f);
            }
            A.this.f20093e.setVisibility(8);
            A.this.f20093e.setTransitioning(false);
            A a11 = A.this;
            a11.f20112x = null;
            a11.z();
            ActionBarOverlayLayout actionBarOverlayLayout = A.this.f20092d;
            if (actionBarOverlayLayout != null) {
                AbstractC1735a0.j0(actionBarOverlayLayout);
            }
        }
    }

    class b extends AbstractC1759m0 {
        b() {
        }

        @Override // androidx.core.view.InterfaceC1757l0
        public void b(View view) {
            A a10 = A.this;
            a10.f20112x = null;
            a10.f20093e.requestLayout();
        }
    }

    class c implements InterfaceC1761n0 {
        c() {
        }

        @Override // androidx.core.view.InterfaceC1761n0
        public void a(View view) {
            ((View) A.this.f20093e.getParent()).invalidate();
        }
    }

    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.e.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final Context f20118s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f20119t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private androidx.appcompat.view.b.a f20120u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private WeakReference f20121v;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f20118s = context;
            this.f20120u = aVar;
            androidx.appcompat.view.menu.e eVarX = new androidx.appcompat.view.menu.e(context).X(1);
            this.f20119t = eVarX;
            eVarX.W(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f20120u;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f20120u == null) {
                return;
            }
            k();
            A.this.f20095g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            A a10 = A.this;
            if (a10.f20100l != this) {
                return;
            }
            if (A.y(a10.f20108t, a10.f20109u, false)) {
                this.f20120u.a(this);
            } else {
                A a11 = A.this;
                a11.f20101m = this;
                a11.f20102n = this.f20120u;
            }
            this.f20120u = null;
            A.this.x(false);
            A.this.f20095g.g();
            A a12 = A.this;
            a12.f20092d.setHideOnContentScrollEnabled(a12.f20114z);
            A.this.f20100l = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference weakReference = this.f20121v;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f20119t;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f20118s);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return A.this.f20095g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return A.this.f20095g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (A.this.f20100l != this) {
                return;
            }
            this.f20119t.i0();
            try {
                this.f20120u.d(this, this.f20119t);
            } finally {
                this.f20119t.h0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return A.this.f20095g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            A.this.f20095g.setCustomView(view);
            this.f20121v = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i10) {
            o(A.this.f20089a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            A.this.f20095g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i10) {
            r(A.this.f20089a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            A.this.f20095g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z10) {
            super.s(z10);
            A.this.f20095g.setTitleOptional(z10);
        }

        public boolean t() {
            this.f20119t.i0();
            try {
                return this.f20120u.b(this, this.f20119t);
            } finally {
                this.f20119t.h0();
            }
        }
    }

    public A(Activity activity, boolean z10) {
        this.f20091c = activity;
        View decorView = activity.getWindow().getDecorView();
        F(decorView);
        if (z10) {
            return;
        }
        this.f20096h = decorView.findViewById(R.id.content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private J C(View view) {
        if (view instanceof J) {
            return (J) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    private void E() {
        if (this.f20110v) {
            this.f20110v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f20092d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            N(false);
        }
    }

    private void F(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(p099h.f.f36232q);
        this.f20092d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f20094f = C(view.findViewById(p099h.f.f36216a));
        this.f20095g = (ActionBarContextView) view.findViewById(p099h.f.f36222g);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(p099h.f.f36218c);
        this.f20093e = actionBarContainer;
        J j10 = this.f20094f;
        if (j10 == null || this.f20095g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f20089a = j10.a();
        boolean z10 = (this.f20094f.w() & 4) != 0;
        if (z10) {
            this.f20099k = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f20089a);
        K(aVarB.a() || z10);
        I(aVarB.e());
        TypedArray typedArrayObtainStyledAttributes = this.f20089a.obtainStyledAttributes(null, p099h.j.f36402a, p099h.a.f36108c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(p099h.j.f36452k, false)) {
            J(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(p099h.j.f36442i, 0);
        if (dimensionPixelSize != 0) {
            H(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void I(boolean z10) {
        this.f20105q = z10;
        if (z10) {
            this.f20093e.setTabContainer(null);
            this.f20094f.s(null);
        } else {
            this.f20094f.s(null);
            this.f20093e.setTabContainer(null);
        }
        boolean z11 = false;
        boolean z12 = D() == 2;
        this.f20094f.q(!this.f20105q && z12);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f20092d;
        if (!this.f20105q && z12) {
            z11 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z11);
    }

    private boolean L() {
        return this.f20093e.isLaidOut();
    }

    private void M() {
        if (this.f20110v) {
            return;
        }
        this.f20110v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f20092d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        N(false);
    }

    private void N(boolean z10) {
        if (y(this.f20108t, this.f20109u, this.f20110v)) {
            if (this.f20111w) {
                return;
            }
            this.f20111w = true;
            B(z10);
            return;
        }
        if (this.f20111w) {
            this.f20111w = false;
            A(z10);
        }
    }

    static boolean y(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    public void A(boolean z10) {
        View view;
        androidx.appcompat.view.h hVar = this.f20112x;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f20106r != 0 || (!this.f20113y && !z10)) {
            this.f20086A.b(null);
            return;
        }
        this.f20093e.setAlpha(1.0f);
        this.f20093e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f10 = -this.f20093e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f20093e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        C1755k0 c1755k0L = AbstractC1735a0.e(this.f20093e).l(f10);
        c1755k0L.j(this.f20088C);
        hVar2.c(c1755k0L);
        if (this.f20107s && (view = this.f20096h) != null) {
            hVar2.c(AbstractC1735a0.e(view).l(f10));
        }
        hVar2.f(f20084D);
        hVar2.e(250L);
        hVar2.g(this.f20086A);
        this.f20112x = hVar2;
        hVar2.h();
    }

    public void B(boolean z10) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f20112x;
        if (hVar != null) {
            hVar.a();
        }
        this.f20093e.setVisibility(0);
        if (this.f20106r == 0 && (this.f20113y || z10)) {
            this.f20093e.setTranslationY(0.0f);
            float f10 = -this.f20093e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f20093e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f20093e.setTranslationY(f10);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            C1755k0 c1755k0L = AbstractC1735a0.e(this.f20093e).l(0.0f);
            c1755k0L.j(this.f20088C);
            hVar2.c(c1755k0L);
            if (this.f20107s && (view2 = this.f20096h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(AbstractC1735a0.e(this.f20096h).l(0.0f));
            }
            hVar2.f(f20085E);
            hVar2.e(250L);
            hVar2.g(this.f20087B);
            this.f20112x = hVar2;
            hVar2.h();
        } else {
            this.f20093e.setAlpha(1.0f);
            this.f20093e.setTranslationY(0.0f);
            if (this.f20107s && (view = this.f20096h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f20087B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f20092d;
        if (actionBarOverlayLayout != null) {
            AbstractC1735a0.j0(actionBarOverlayLayout);
        }
    }

    public int D() {
        return this.f20094f.l();
    }

    public void G(int i10, int i11) {
        int iW = this.f20094f.w();
        if ((i11 & 4) != 0) {
            this.f20099k = true;
        }
        this.f20094f.j((i10 & i11) | ((~i11) & iW));
    }

    public void H(float f10) {
        AbstractC1735a0.u0(this.f20093e, f10);
    }

    public void J(boolean z10) {
        if (z10 && !this.f20092d.x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f20114z = z10;
        this.f20092d.setHideOnContentScrollEnabled(z10);
    }

    public void K(boolean z10) {
        this.f20094f.o(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f20109u) {
            this.f20109u = false;
            N(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z10) {
        this.f20107s = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f20109u) {
            return;
        }
        this.f20109u = true;
        N(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f20112x;
        if (hVar != null) {
            hVar.a();
            this.f20112x = null;
        }
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public boolean g() {
        J j10 = this.f20094f;
        if (j10 == null || !j10.i()) {
            return false;
        }
        this.f20094f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void h(boolean z10) {
        if (z10 == this.f20103o) {
            return;
        }
        this.f20103o = z10;
        if (this.f20104p.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f20104p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public int i() {
        return this.f20094f.w();
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public Context j() {
        if (this.f20090b == null) {
            TypedValue typedValue = new TypedValue();
            this.f20089a.getTheme().resolveAttribute(p099h.a.f36110e, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f20090b = new ContextThemeWrapper(this.f20089a, i10);
            } else {
                this.f20090b = this.f20089a;
            }
        }
        return this.f20090b;
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void l(Configuration configuration) {
        I(androidx.appcompat.view.a.b(this.f20089a).e());
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public boolean n(int i10, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f20100l;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i10) {
        this.f20106r = i10;
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void q(boolean z10) {
        if (this.f20099k) {
            return;
        }
        r(z10);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void r(boolean z10) {
        G(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void s(Drawable drawable) {
        this.f20094f.y(drawable);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void t(boolean z10) {
        androidx.appcompat.view.h hVar;
        this.f20113y = z10;
        if (z10 || (hVar = this.f20112x) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void u(CharSequence charSequence) {
        this.f20094f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void v(CharSequence charSequence) {
        this.f20094f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public androidx.appcompat.view.b w(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f20100l;
        if (dVar != null) {
            dVar.c();
        }
        this.f20092d.setHideOnContentScrollEnabled(false);
        this.f20095g.k();
        d dVar2 = new d(this.f20095g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f20100l = dVar2;
        dVar2.k();
        this.f20095g.h(dVar2);
        x(true);
        return dVar2;
    }

    public void x(boolean z10) {
        C1755k0 c1755k0M;
        C1755k0 c1755k0F;
        if (z10) {
            M();
        } else {
            E();
        }
        if (!L()) {
            if (z10) {
                this.f20094f.v(4);
                this.f20095g.setVisibility(0);
                return;
            } else {
                this.f20094f.v(0);
                this.f20095g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            c1755k0F = this.f20094f.m(4, 100L);
            c1755k0M = this.f20095g.f(0, 200L);
        } else {
            c1755k0M = this.f20094f.m(0, 200L);
            c1755k0F = this.f20095g.f(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(c1755k0F, c1755k0M);
        hVar.h();
    }

    void z() {
        androidx.appcompat.view.b.a aVar = this.f20102n;
        if (aVar != null) {
            aVar.a(this.f20101m);
            this.f20101m = null;
            this.f20102n = null;
        }
    }

    public A(Dialog dialog) {
        F(dialog.getWindow().getDecorView());
    }
}
