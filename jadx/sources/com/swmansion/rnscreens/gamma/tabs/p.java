package com.swmansion.rnscreens.gamma.tabs;

import Na.AbstractC1199u;
import android.view.Menu;
import android.view.MenuItem;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.material.bottomnavigation.c f33638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f33639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f33640c;

    public p(androidx.appcompat.view.d dVar, com.google.android.material.bottomnavigation.c cVar, List list) {
        p026bb.n.g(dVar, "context");
        p026bb.n.g(cVar, "bottomNavigationView");
        p026bb.n.g(list, "tabScreenFragments");
        this.f33638a = cVar;
        this.f33639b = list;
        this.f33640c = new o(dVar, cVar);
    }

    private final void b() {
        Menu menu = this.f33638a.getMenu();
        p026bb.n.f(menu, "getMenu(...)");
        if (menu.size() != this.f33639b.size()) {
            this.f33638a.getMenu().clear();
        }
        int i10 = 0;
        for (Object obj : this.f33639b) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            e eVar = (e) obj;
            Menu menu2 = this.f33638a.getMenu();
            p026bb.n.f(menu2, "getMenu(...)");
            MenuItem menuItemB = q.b(menu2, i10, eVar.W1());
            if (menuItemB.getItemId() != i10) {
                throw new IllegalStateException("[RNScreens] Illegal state: menu items are shuffled");
            }
            a(menuItemB, eVar.W1());
            i10 = i11;
        }
    }

    public final void a(MenuItem menuItem, a aVar) {
        p026bb.n.g(menuItem, "menuItem");
        p026bb.n.g(aVar, "tabScreen");
        this.f33640c.d(menuItem, aVar);
        this.f33640c.b(menuItem, aVar);
    }

    public final void c(m mVar) {
        p026bb.n.g(mVar, "tabsHost");
        this.f33640c.e(mVar);
        b();
        this.f33640c.c(mVar);
    }
}
