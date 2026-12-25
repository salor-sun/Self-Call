package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.J;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.l0;
import androidx.core.view.AbstractC1735a0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class x extends AbstractC1655a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final J f20373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Window.Callback f20374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final h.f f20375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f20376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f20378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f20379g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f20380h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Toolbar.h f20381i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x.this.y();
        }
    }

    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return x.this.f20374b.onMenuItemSelected(0, menuItem);
        }
    }

    private final class c implements androidx.appcompat.view.menu.j.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f20384q;

        c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
            if (this.f20384q) {
                return;
            }
            this.f20384q = true;
            x.this.f20373a.r();
            x.this.f20374b.onPanelClosed(108, eVar);
            this.f20384q = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean d(androidx.appcompat.view.menu.e eVar) {
            x.this.f20374b.onMenuOpened(108, eVar);
            return true;
        }
    }

    private final class d implements androidx.appcompat.view.menu.e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (x.this.f20373a.f()) {
                x.this.f20374b.onPanelClosed(108, eVar);
            } else if (x.this.f20374b.onPreparePanel(0, null, eVar)) {
                x.this.f20374b.onMenuOpened(108, eVar);
            }
        }
    }

    private class e implements h.f {
        e() {
        }

        @Override // androidx.appcompat.app.h.f
        public boolean a(int i10) {
            if (i10 != 0) {
                return false;
            }
            x xVar = x.this;
            if (xVar.f20376d) {
                return false;
            }
            xVar.f20373a.g();
            x.this.f20376d = true;
            return false;
        }

        @Override // androidx.appcompat.app.h.f
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(x.this.f20373a.a());
            }
            return null;
        }
    }

    x(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f20381i = bVar;
        p073f1.g.g(toolbar);
        l0 l0Var = new l0(toolbar, false);
        this.f20373a = l0Var;
        this.f20374b = (Window.Callback) p073f1.g.g(callback);
        l0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        l0Var.setWindowTitle(charSequence);
        this.f20375c = new e();
    }

    private Menu x() {
        if (!this.f20377e) {
            this.f20373a.u(new c(), new d());
            this.f20377e = true;
        }
        return this.f20373a.k();
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public boolean f() {
        return this.f20373a.c();
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public boolean g() {
        if (!this.f20373a.i()) {
            return false;
        }
        this.f20373a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void h(boolean z10) {
        if (z10 == this.f20378f) {
            return;
        }
        this.f20378f = z10;
        if (this.f20379g.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f20379g.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public int i() {
        return this.f20373a.w();
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public Context j() {
        return this.f20373a.a();
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public boolean k() {
        this.f20373a.n().removeCallbacks(this.f20380h);
        AbstractC1735a0.e0(this.f20373a.n(), this.f20380h);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void l(Configuration configuration) {
        super.l(configuration);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    void m() {
        this.f20373a.n().removeCallbacks(this.f20380h);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public boolean n(int i10, KeyEvent keyEvent) {
        Menu menuX = x();
        if (menuX == null) {
            return false;
        }
        menuX.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuX.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public boolean o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            p();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public boolean p() {
        return this.f20373a.d();
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void q(boolean z10) {
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void r(boolean z10) {
        z(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void s(Drawable drawable) {
        this.f20373a.y(drawable);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void t(boolean z10) {
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void u(CharSequence charSequence) {
        this.f20373a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC1655a
    public void v(CharSequence charSequence) {
        this.f20373a.setWindowTitle(charSequence);
    }

    void y() {
        Menu menuX = x();
        androidx.appcompat.view.menu.e eVar = menuX instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menuX : null;
        if (eVar != null) {
            eVar.i0();
        }
        try {
            menuX.clear();
            if (!this.f20374b.onCreatePanelMenu(0, menuX) || !this.f20374b.onPreparePanel(0, null, menuX)) {
                menuX.clear();
            }
        } finally {
            if (eVar != null) {
                eVar.h0();
            }
        }
    }

    public void z(int i10, int i11) {
        this.f20373a.j((i10 & i11) | ((~i11) & this.f20373a.w()));
    }
}
