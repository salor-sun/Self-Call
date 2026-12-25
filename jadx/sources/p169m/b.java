package p169m;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p225q.f0;

/* JADX INFO: loaded from: classes.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f39172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f39173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f39174c;

    b(Context context) {
        this.f39172a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof Z0.b)) {
            return menuItem;
        }
        Z0.b bVar = (Z0.b) menuItem;
        if (this.f39173b == null) {
            this.f39173b = new f0();
        }
        MenuItem menuItem2 = (MenuItem) this.f39173b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.f39172a, bVar);
        this.f39173b.put(bVar, cVar);
        return cVar;
    }

    final void e() {
        f0 f0Var = this.f39173b;
        if (f0Var != null) {
            f0Var.clear();
        }
        f0 f0Var2 = this.f39174c;
        if (f0Var2 != null) {
            f0Var2.clear();
        }
    }

    final void f(int i10) {
        if (this.f39173b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f39173b.size()) {
            if (((Z0.b) this.f39173b.g(i11)).getGroupId() == i10) {
                this.f39173b.i(i11);
                i11--;
            }
            i11++;
        }
    }

    final void g(int i10) {
        if (this.f39173b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f39173b.size(); i11++) {
            if (((Z0.b) this.f39173b.g(i11)).getItemId() == i10) {
                this.f39173b.i(i11);
                return;
            }
        }
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}
