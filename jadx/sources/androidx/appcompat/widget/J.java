package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.C1755k0;

/* JADX INFO: loaded from: classes.dex */
public interface J {
    Context a();

    boolean b();

    boolean c();

    void collapseActionView();

    boolean d();

    void e(Menu menu, androidx.appcompat.view.menu.j.a aVar);

    boolean f();

    void g();

    CharSequence getTitle();

    boolean h();

    boolean i();

    void j(int i10);

    Menu k();

    int l();

    C1755k0 m(int i10, long j10);

    ViewGroup n();

    void o(boolean z10);

    void p();

    void q(boolean z10);

    void r();

    void s(a0 a0Var);

    void setIcon(int i10);

    void setIcon(Drawable drawable);

    void setTitle(CharSequence charSequence);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    void t(int i10);

    void u(androidx.appcompat.view.menu.j.a aVar, androidx.appcompat.view.menu.e.a aVar2);

    void v(int i10);

    int w();

    void x();

    void y(Drawable drawable);
}
