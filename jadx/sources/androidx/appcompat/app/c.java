package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.r0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends androidx.fragment.app.j implements d, U0.y.a {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private f f20229R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private Resources f20230S;

    class a implements W2.f.b {
        a() {
        }

        @Override // W2.f.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            c.this.n0().C(bundle);
            return bundle;
        }
    }

    class b implements p057e.b {
        b() {
        }

        @Override // p057e.b
        public void a(Context context) {
            f fVarN0 = c.this.n0();
            fVarN0.u();
            fVarN0.y(c.this.j().a("androidx:appcompat"));
        }
    }

    public c() {
        p0();
    }

    private void p0() {
        j().c("androidx:appcompat", new a());
        R(new b());
    }

    private boolean w0(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // p028c.j, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        W();
        n0().e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(n0().i(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC1655a abstractC1655aO0 = o0();
        if (getWindow().hasFeature(0)) {
            if (abstractC1655aO0 == null || !abstractC1655aO0.f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // U0.j, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC1655a abstractC1655aO0 = o0();
        if (keyCode == 82 && abstractC1655aO0 != null && abstractC1655aO0.o(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // U0.y.a
    public Intent f() {
        return U0.l.a(this);
    }

    @Override // android.app.Activity
    public View findViewById(int i10) {
        return n0().l(i10);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return n0().r();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f20230S == null && r0.c()) {
            this.f20230S = new r0(this, super.getResources());
        }
        Resources resources = this.f20230S;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        n0().v();
    }

    public f n0() {
        if (this.f20229R == null) {
            this.f20229R = f.j(this, this);
        }
        return this.f20229R;
    }

    public AbstractC1655a o0() {
        return n0().t();
    }

    @Override // p028c.j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        n0().x(configuration);
        if (this.f20230S != null) {
            this.f20230S.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        u0();
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        n0().z();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (w0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // androidx.fragment.app.j, p028c.j, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        AbstractC1655a abstractC1655aO0 = o0();
        if (menuItem.getItemId() != 16908332 || abstractC1655aO0 == null || (abstractC1655aO0.i() & 4) == 0) {
            return false;
        }
        return v0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    @Override // p028c.j, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        n0().A(bundle);
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        n0().B();
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onStart() {
        super.onStart();
        n0().D();
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onStop() {
        super.onStop();
        n0().E();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        n0().P(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC1655a abstractC1655aO0 = o0();
        if (getWindow().hasFeature(0)) {
            if (abstractC1655aO0 == null || !abstractC1655aO0.p()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.appcompat.app.d
    public void p(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public void q(androidx.appcompat.view.b bVar) {
    }

    public void q0(U0.y yVar) {
        yVar.b(this);
    }

    protected void s0(int i10) {
    }

    @Override // p028c.j, android.app.Activity
    public void setContentView(int i10) {
        W();
        n0().I(i10);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        n0().O(i10);
    }

    public void u0() {
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b v(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    public boolean v0() {
        Intent intentF = f();
        if (intentF == null) {
            return false;
        }
        if (!z0(intentF)) {
            y0(intentF);
            return true;
        }
        U0.y yVarJ = U0.y.j(this);
        q0(yVarJ);
        t0(yVarJ);
        yVarJ.n();
        try {
            U0.b.o(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public void x0(Toolbar toolbar) {
        n0().N(toolbar);
    }

    public void y0(Intent intent) {
        U0.l.e(this, intent);
    }

    public boolean z0(Intent intent) {
        return U0.l.f(this, intent);
    }

    @Override // p028c.j, android.app.Activity
    public void setContentView(View view) {
        W();
        n0().J(view);
    }

    @Override // p028c.j, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        W();
        n0().K(view, layoutParams);
    }

    protected void r0(p016b1.g gVar) {
    }

    public void t0(U0.y yVar) {
    }
}
