package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class e extends b implements androidx.appcompat.view.menu.e.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Context f20407s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ActionBarContextView f20408t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b.a f20409u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WeakReference f20410v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f20411w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f20412x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f20413y;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f20407s = context;
        this.f20408t = actionBarContextView;
        this.f20409u = aVar;
        androidx.appcompat.view.menu.e eVarX = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).X(1);
        this.f20413y = eVarX;
        eVarX.W(this);
        this.f20412x = z10;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f20409u.c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f20408t.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f20411w) {
            return;
        }
        this.f20411w = true;
        this.f20409u.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference weakReference = this.f20410v;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f20413y;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f20408t.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f20408t.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f20408t.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f20409u.d(this, this.f20413y);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f20408t.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f20408t.setCustomView(view);
        this.f20410v = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i10) {
        o(this.f20407s.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f20408t.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i10) {
        r(this.f20407s.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f20408t.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z10) {
        super.s(z10);
        this.f20408t.setTitleOptional(z10);
    }
}
