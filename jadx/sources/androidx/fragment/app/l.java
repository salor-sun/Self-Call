package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f24008a;

    private l(n nVar) {
        this.f24008a = nVar;
    }

    public static l b(n nVar) {
        return new l((n) p073f1.g.h(nVar, "callbacks == null"));
    }

    public void a(i iVar) {
        n nVar = this.f24008a;
        nVar.f24014u.k(nVar, nVar, iVar);
    }

    public void c() {
        this.f24008a.f24014u.v();
    }

    public boolean d(MenuItem menuItem) {
        return this.f24008a.f24014u.y(menuItem);
    }

    public void e() {
        this.f24008a.f24014u.z();
    }

    public void f() {
        this.f24008a.f24014u.B();
    }

    public void g() {
        this.f24008a.f24014u.K();
    }

    public void h() {
        this.f24008a.f24014u.O();
    }

    public void i() {
        this.f24008a.f24014u.P();
    }

    public void j() {
        this.f24008a.f24014u.R();
    }

    public boolean k() {
        return this.f24008a.f24014u.Y(true);
    }

    public q l() {
        return this.f24008a.f24014u;
    }

    public void m() {
        this.f24008a.f24014u.R0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f24008a.f24014u.v0().onCreateView(view, str, context, attributeSet);
    }
}
