package com.swmansion.rnscreens.gamma.tabs;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.AbstractC1747g0;
import androidx.core.view.AbstractC1783z;
import com.facebook.react.uimanager.J;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.view.d f33636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.material.bottomnavigation.c f33637b;

    public o(androidx.appcompat.view.d dVar, com.google.android.material.bottomnavigation.c cVar) {
        p026bb.n.g(dVar, "context");
        p026bb.n.g(cVar, "bottomNavigationView");
        this.f33636a = dVar;
        this.f33637b = cVar;
    }

    private final int a(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f33636a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.data;
    }

    public final void b(MenuItem menuItem, a aVar) {
        p026bb.n.g(menuItem, "menuItem");
        p026bb.n.g(aVar, "tabScreen");
        Menu menu = this.f33637b.getMenu();
        p026bb.n.f(menu, "getMenu(...)");
        int iE = p294uc.l.E(AbstractC1783z.a(menu), menuItem);
        String badgeValue = aVar.getBadgeValue();
        if (badgeValue == null) {
            D7.a aVarD = this.f33637b.d(iE);
            if (aVarD != null) {
                aVarD.W(false);
                return;
            }
            return;
        }
        Integer numN = p308vc.q.n(badgeValue);
        D7.a aVarE = this.f33637b.e(iE);
        p026bb.n.f(aVarE, "getOrCreateBadge(...)");
        aVarE.W(true);
        aVarE.e();
        aVarE.d();
        if (numN != null) {
            aVarE.U(numN.intValue());
        } else if (!p026bb.n.c(badgeValue, "")) {
            aVarE.V(badgeValue);
        }
        Integer tabBarItemBadgeTextColor = aVar.getTabBarItemBadgeTextColor();
        aVarE.T(tabBarItemBadgeTextColor != null ? tabBarItemBadgeTextColor.intValue() : a(B7.a.f1333k));
        Integer tabBarItemBadgeBackgroundColor = aVar.getTabBarItemBadgeBackgroundColor();
        aVarE.S(tabBarItemBadgeBackgroundColor != null ? tabBarItemBadgeBackgroundColor.intValue() : a(B7.a.f1332j));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    public final void c(m mVar) {
        int iIntValue;
        Integer numN;
        float dimension;
        float dimension2;
        p026bb.n.g(mVar, "tabsHost");
        View childAt = this.f33637b.getChildAt(0);
        p026bb.n.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        for (View view : AbstractC1747g0.a((ViewGroup) childAt)) {
            TextView textView = (TextView) view.findViewById(B7.e.f1455U);
            TextView textView2 = (TextView) view.findViewById(B7.e.f1456V);
            boolean zC = p026bb.n.c(mVar.getTabBarItemTitleFontStyle(), "italic");
            if (p026bb.n.c(mVar.getTabBarItemTitleFontWeight(), "bold")) {
                iIntValue = 700;
            } else {
                String tabBarItemTitleFontWeight = mVar.getTabBarItemTitleFontWeight();
                iIntValue = (tabBarItemTitleFontWeight == null || (numN = p308vc.q.n(tabBarItemTitleFontWeight)) == null) ? 400 : numN.intValue();
            }
            H5.a aVarC = H5.a.f6717c.c();
            String tabBarItemTitleFontFamily = mVar.getTabBarItemTitleFontFamily();
            if (tabBarItemTitleFontFamily == null) {
                tabBarItemTitleFontFamily = "";
            }
            Typeface typefaceE = aVarC.e(tabBarItemTitleFontFamily, iIntValue, zC, this.f33636a.getAssets());
            Float tabBarItemTitleFontSize = mVar.getTabBarItemTitleFontSize();
            if (tabBarItemTitleFontSize == null) {
                dimension = this.f33636a.getResources().getDimension(B7.c.f1396h);
            } else {
                if (tabBarItemTitleFontSize.floatValue() <= 0.0f) {
                    tabBarItemTitleFontSize = null;
                }
                if (tabBarItemTitleFontSize != null) {
                    dimension = J.m(tabBarItemTitleFontSize.floatValue(), 0.0f, 2, null);
                } else {
                    dimension = this.f33636a.getResources().getDimension(B7.c.f1396h);
                }
            }
            Float tabBarItemTitleFontSizeActive = mVar.getTabBarItemTitleFontSizeActive();
            if (tabBarItemTitleFontSizeActive == null) {
                dimension2 = this.f33636a.getResources().getDimension(B7.c.f1396h);
            } else {
                if (tabBarItemTitleFontSizeActive.floatValue() <= 0.0f) {
                    tabBarItemTitleFontSizeActive = null;
                }
                if (tabBarItemTitleFontSizeActive != null) {
                    dimension2 = J.m(tabBarItemTitleFontSizeActive.floatValue(), 0.0f, 2, null);
                } else {
                    dimension2 = this.f33636a.getResources().getDimension(B7.c.f1396h);
                }
            }
            textView2.setTextSize(0, dimension);
            textView2.setTypeface(typefaceE);
            textView.setTextSize(0, dimension2);
            textView.setTypeface(typefaceE);
        }
    }

    public final void d(MenuItem menuItem, a aVar) {
        p026bb.n.g(menuItem, "menuItem");
        p026bb.n.g(aVar, "tabScreen");
        menuItem.setTitle(aVar.getTabTitle());
        menuItem.setIcon(aVar.getIcon());
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    public final void e(m mVar) {
        p026bb.n.g(mVar, "tabsHost");
        int i10 = 0;
        this.f33637b.setVisibility(0);
        com.google.android.material.bottomnavigation.c cVar = this.f33637b;
        Integer tabBarBackgroundColor = mVar.getTabBarBackgroundColor();
        cVar.setBackgroundColor(tabBarBackgroundColor != null ? tabBarBackgroundColor.intValue() : a(B7.a.f1342t));
        int[][] iArr = {new int[]{-16842912}, new int[]{R.attr.state_checked}};
        Integer tabBarItemTitleFontColor = mVar.getTabBarItemTitleFontColor();
        int iIntValue = tabBarItemTitleFontColor != null ? tabBarItemTitleFontColor.intValue() : a(B7.a.f1336n);
        Integer tabBarItemTitleFontColorActive = mVar.getTabBarItemTitleFontColorActive();
        this.f33637b.setItemTextColor(new ColorStateList(iArr, new int[]{iIntValue, (tabBarItemTitleFontColorActive == null && (tabBarItemTitleFontColorActive = mVar.getTabBarItemTitleFontColor()) == null) ? a(B7.a.f1339q) : tabBarItemTitleFontColorActive.intValue()}));
        Integer tabBarItemIconColor = mVar.getTabBarItemIconColor();
        int iIntValue2 = tabBarItemIconColor != null ? tabBarItemIconColor.intValue() : a(B7.a.f1336n);
        Integer tabBarItemIconColorActive = mVar.getTabBarItemIconColorActive();
        this.f33637b.setItemIconTintList(new ColorStateList(iArr, new int[]{iIntValue2, (tabBarItemIconColorActive == null && (tabBarItemIconColorActive = mVar.getTabBarItemIconColor()) == null) ? a(B7.a.f1334l) : tabBarItemIconColorActive.intValue()}));
        String tabBarItemLabelVisibilityMode = mVar.getTabBarItemLabelVisibilityMode();
        if (tabBarItemLabelVisibilityMode == null) {
            i10 = -1;
        } else {
            int iHashCode = tabBarItemLabelVisibilityMode.hashCode();
            if (iHashCode != -63201645) {
                if (iHashCode != 1191572123) {
                    if (iHashCode == 1648599514 && tabBarItemLabelVisibilityMode.equals("unlabeled")) {
                        i10 = 2;
                    } else {
                        i10 = -1;
                    }
                } else if (!tabBarItemLabelVisibilityMode.equals("selected")) {
                    i10 = -1;
                }
            } else if (tabBarItemLabelVisibilityMode.equals("labeled")) {
                i10 = 1;
            } else {
                i10 = -1;
            }
        }
        this.f33637b.setLabelVisibilityMode(i10);
        Integer tabBarItemRippleColor = mVar.getTabBarItemRippleColor();
        this.f33637b.setItemRippleColor(ColorStateList.valueOf(tabBarItemRippleColor != null ? tabBarItemRippleColor.intValue() : a(B7.a.f1288A)));
        Integer tabBarItemActiveIndicatorColor = mVar.getTabBarItemActiveIndicatorColor();
        int iIntValue3 = tabBarItemActiveIndicatorColor != null ? tabBarItemActiveIndicatorColor.intValue() : a(B7.a.f1340r);
        this.f33637b.setItemActiveIndicatorEnabled(mVar.u());
        this.f33637b.setItemActiveIndicatorColor(ColorStateList.valueOf(iIntValue3));
    }
}
