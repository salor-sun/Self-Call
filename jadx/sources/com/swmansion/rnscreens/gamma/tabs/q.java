package com.swmansion.rnscreens.gamma.tabs;

import android.view.Menu;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    /* JADX INFO: Access modifiers changed from: private */
    public static final MenuItem b(Menu menu, int i10, a aVar) {
        MenuItem menuItemFindItem = menu.findItem(i10);
        if (menuItemFindItem != null) {
            return menuItemFindItem;
        }
        MenuItem menuItemAdd = menu.add(0, i10, 0, aVar.getTabTitle());
        p026bb.n.f(menuItemAdd, "add(...)");
        return menuItemAdd;
    }
}
