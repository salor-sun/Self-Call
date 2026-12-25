package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.W;

/* JADX INFO: loaded from: classes.dex */
final class l extends h implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, j, View.OnKeyListener {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final int f20645L = p099h.g.f36254m;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private PopupWindow.OnDismissListener f20647B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private View f20648C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    View f20649D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private j.a f20650E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    ViewTreeObserver f20651F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f20652G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f20653H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f20654I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f20656K;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Context f20657r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final e f20658s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final d f20659t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f20660u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f20661v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f20662w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f20663x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final W f20664y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f20665z = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f20646A = new b();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f20655J = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!l.this.a() || l.this.f20664y.B()) {
                return;
            }
            View view = l.this.f20649D;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.f20664y.b();
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.f20651F;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.f20651F = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.f20651F.removeGlobalOnLayoutListener(lVar.f20665z);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(Context context, e eVar, View view, int i10, int i11, boolean z10) {
        this.f20657r = context;
        this.f20658s = eVar;
        this.f20660u = z10;
        this.f20659t = new d(eVar, LayoutInflater.from(context), z10, f20645L);
        this.f20662w = i10;
        this.f20663x = i11;
        Resources resources = context.getResources();
        this.f20661v = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(p099h.d.f36142b));
        this.f20648C = view;
        this.f20664y = new W(context, null, i10, i11);
        eVar.c(this, context);
    }

    private boolean B() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f20652G || (view = this.f20648C) == null) {
            return false;
        }
        this.f20649D = view;
        this.f20664y.K(this);
        this.f20664y.L(this);
        this.f20664y.J(true);
        View view2 = this.f20649D;
        boolean z10 = this.f20651F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f20651F = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f20665z);
        }
        view2.addOnAttachStateChangeListener(this.f20646A);
        this.f20664y.D(view2);
        this.f20664y.G(this.f20655J);
        if (!this.f20653H) {
            this.f20654I = h.q(this.f20659t, null, this.f20657r, this.f20661v);
            this.f20653H = true;
        }
        this.f20664y.F(this.f20654I);
        this.f20664y.I(2);
        this.f20664y.H(p());
        this.f20664y.b();
        ListView listViewO = this.f20664y.o();
        listViewO.setOnKeyListener(this);
        if (this.f20656K && this.f20658s.z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f20657r).inflate(p099h.g.f36253l, (ViewGroup) listViewO, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f20658s.z());
            }
            frameLayout.setEnabled(false);
            listViewO.addHeaderView(frameLayout, null, false);
        }
        this.f20664y.m(this.f20659t);
        this.f20664y.b();
        return true;
    }

    @Override // p169m.e
    public boolean a() {
        return !this.f20652G && this.f20664y.a();
    }

    @Override // p169m.e
    public void b() {
        if (!B()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(e eVar, boolean z10) {
        if (eVar != this.f20658s) {
            return;
        }
        dismiss();
        j.a aVar = this.f20650E;
        if (aVar != null) {
            aVar.c(eVar, z10);
        }
    }

    @Override // p169m.e
    public void dismiss() {
        if (a()) {
            this.f20664y.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void e(j.a aVar) {
        this.f20650E = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f20657r, mVar, this.f20649D, this.f20660u, this.f20662w, this.f20663x);
            iVar.j(this.f20650E);
            iVar.g(h.z(mVar));
            iVar.i(this.f20647B);
            this.f20647B = null;
            this.f20658s.e(false);
            int iC = this.f20664y.c();
            int iL = this.f20664y.l();
            if ((Gravity.getAbsoluteGravity(this.f20655J, this.f20648C.getLayoutDirection()) & 7) == 5) {
                iC += this.f20648C.getWidth();
            }
            if (iVar.n(iC, iL)) {
                j.a aVar = this.f20650E;
                if (aVar == null) {
                    return true;
                }
                aVar.d(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(boolean z10) {
        this.f20653H = false;
        d dVar = this.f20659t;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void m(e eVar) {
    }

    @Override // p169m.e
    public ListView o() {
        return this.f20664y.o();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f20652G = true;
        this.f20658s.close();
        ViewTreeObserver viewTreeObserver = this.f20651F;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f20651F = this.f20649D.getViewTreeObserver();
            }
            this.f20651F.removeGlobalOnLayoutListener(this.f20665z);
            this.f20651F = null;
        }
        this.f20649D.removeOnAttachStateChangeListener(this.f20646A);
        PopupWindow.OnDismissListener onDismissListener = this.f20647B;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(View view) {
        this.f20648C = view;
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(boolean z10) {
        this.f20659t.d(z10);
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(int i10) {
        this.f20655J = i10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(int i10) {
        this.f20664y.e(i10);
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.f20647B = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void x(boolean z10) {
        this.f20656K = z10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void y(int i10) {
        this.f20664y.i(i10);
    }
}
