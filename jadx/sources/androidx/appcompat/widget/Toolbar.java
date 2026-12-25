package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AbstractC1655a;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1769s;
import androidx.core.view.C1779x;
import androidx.core.view.InterfaceC1777w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC1777w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f20973A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f20974B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f20975C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f20976D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f20977E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f20978F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f20979G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f20980H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f20981I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Z f20982J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f20983K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f20984L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f20985M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private CharSequence f20986N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private CharSequence f20987O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ColorStateList f20988P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private ColorStateList f20989Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f20990R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f20991S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final ArrayList f20992T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final ArrayList f20993U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final int[] f20994V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    final C1779x f20995W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private ArrayList f20996a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    h f20997b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final ActionMenuView.e f20998c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private l0 f20999d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private C1658c f21000e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private f f21001f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private androidx.appcompat.view.menu.j.a f21002g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    androidx.appcompat.view.menu.e.a f21003h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f21004i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private OnBackInvokedCallback f21005j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private OnBackInvokedDispatcher f21006k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f21007l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final Runnable f21008m0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ActionMenuView f21009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f21010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f21011s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageButton f21012t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f21013u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f21014v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f21015w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    ImageButton f21016x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    View f21017y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Context f21018z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f20995W.d(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.f20997b0;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.S();
        }
    }

    class c implements androidx.appcompat.view.menu.e.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            androidx.appcompat.view.menu.e.a aVar = Toolbar.this.f21003h0;
            return aVar != null && aVar.a(eVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (!Toolbar.this.f21009q.H()) {
                Toolbar.this.f20995W.e(eVar);
            }
            androidx.appcompat.view.menu.e.a aVar = Toolbar.this.f21003h0;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    static class e {
        static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.k0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class f implements androidx.appcompat.view.menu.j {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        androidx.appcompat.view.menu.e f21023q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        androidx.appcompat.view.menu.g f21024r;

        f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean d(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f21016x.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f21016x);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f21016x);
            }
            Toolbar.this.f21017y = gVar.getActionView();
            this.f21024r = gVar;
            ViewParent parent2 = Toolbar.this.f21017y.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f21017y);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f20225a = (toolbar4.f20976D & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.f21026b = 2;
                toolbar4.f21017y.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f21017y);
            }
            Toolbar.this.K();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f21017y;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).onActionViewExpanded();
            }
            Toolbar.this.T();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public void f(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean g(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.j
        public Parcelable h() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.j
        public void i(boolean z10) {
            if (this.f21024r != null) {
                androidx.appcompat.view.menu.e eVar = this.f21023q;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f21023q.getItem(i10) == this.f21024r) {
                            return;
                        }
                    }
                }
                k(this.f21023q, this.f21024r);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean j() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean k(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f21017y;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f21017y);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f21016x);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f21017y = null;
            toolbar3.a();
            this.f21024r = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            Toolbar.this.T();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public void l(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f21023q;
            if (eVar2 != null && (gVar = this.f21024r) != null) {
                eVar2.f(gVar);
            }
            this.f21023q = eVar;
        }
    }

    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    private boolean B(View view) {
        return view.getParent() == this || this.f20993U.contains(view);
    }

    private int E(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int iR = r(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iR, iMax + measuredWidth, view.getMeasuredHeight() + iR);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int F(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iR = r(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iR, iMax, view.getMeasuredHeight() + iR);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int G(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void H(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void I() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f20995W.b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f20996a0 = currentMenuItems2;
    }

    private void J() {
        removeCallbacks(this.f21008m0);
        post(this.f21008m0);
    }

    private boolean Q() {
        if (!this.f21004i0) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (R(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean R(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List list, int i10) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iB = AbstractC1769s.b(i10, getLayoutDirection());
        list.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f21026b == 0 && R(childAt) && q(gVar.f20225a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f21026b == 0 && R(childAt2) && q(gVar2.f20225a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z10) {
        g gVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            gVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        }
        gVarGenerateLayoutParams.f21026b = 1;
        if (!z10 || this.f21017y == null) {
            addView(view, gVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateLayoutParams);
            this.f20993U.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f20982J == null) {
            this.f20982J = new Z();
        }
    }

    private void i() {
        if (this.f21013u == null) {
            this.f21013u = new r(getContext());
        }
    }

    private void j() {
        k();
        if (this.f21009q.L() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f21009q.getMenu();
            if (this.f21001f0 == null) {
                this.f21001f0 = new f();
            }
            this.f21009q.setExpandedActionViewsExclusive(true);
            eVar.c(this.f21001f0, this.f21018z);
            T();
        }
    }

    private void k() {
        if (this.f21009q == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f21009q = actionMenuView;
            actionMenuView.setPopupTheme(this.f20973A);
            this.f21009q.setOnMenuItemClickListener(this.f20998c0);
            this.f21009q.M(this.f21002g0, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f20225a = (this.f20976D & 112) | 8388613;
            this.f21009q.setLayoutParams(gVarGenerateDefaultLayoutParams);
            c(this.f21009q, false);
        }
    }

    private void l() {
        if (this.f21012t == null) {
            this.f21012t = new C1671p(getContext(), null, p099h.a.f36104L);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f20225a = (this.f20976D & 112) | 8388611;
            this.f21012t.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int q(int i10) {
        int layoutDirection = getLayoutDirection();
        int iB = AbstractC1769s.b(i10, layoutDirection) & 7;
        if (iB == 1 || iB == 3 || iB == 5) {
            return iB;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    private int r(View view, int i10) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int iS = s(gVar.f20225a);
        if (iS == 48) {
            return getPaddingTop() - i11;
        }
        if (iS == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    private int s(int i10) {
        int i11 = i10 & 112;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.f20985M & 112;
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private int u(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int v(List list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int measuredWidth = 0;
        while (i12 < size) {
            View view = (View) list.get(i12);
            g gVar = (g) view.getLayoutParams();
            int i13 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i10;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i11;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, i14);
            int iMax3 = Math.max(0, -i13);
            int iMax4 = Math.max(0, -i14);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i12++;
            i11 = iMax4;
            i10 = iMax3;
        }
        return measuredWidth;
    }

    public void A() {
        Iterator it = this.f20996a0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        I();
    }

    public boolean C() {
        ActionMenuView actionMenuView = this.f21009q;
        return actionMenuView != null && actionMenuView.G();
    }

    public boolean D() {
        ActionMenuView actionMenuView = this.f21009q;
        return actionMenuView != null && actionMenuView.H();
    }

    void K() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f21026b != 2 && childAt != this.f21009q) {
                removeViewAt(childCount);
                this.f20993U.add(childAt);
            }
        }
    }

    public void L(int i10, int i11) {
        h();
        this.f20982J.g(i10, i11);
    }

    public void M(androidx.appcompat.view.menu.e eVar, C1658c c1658c) {
        if (eVar == null && this.f21009q == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e eVarL = this.f21009q.L();
        if (eVarL == eVar) {
            return;
        }
        if (eVarL != null) {
            eVarL.R(this.f21000e0);
            eVarL.R(this.f21001f0);
        }
        if (this.f21001f0 == null) {
            this.f21001f0 = new f();
        }
        c1658c.I(true);
        if (eVar != null) {
            eVar.c(c1658c, this.f21018z);
            eVar.c(this.f21001f0, this.f21018z);
        } else {
            c1658c.l(this.f21018z, null);
            this.f21001f0.l(this.f21018z, null);
            c1658c.i(true);
            this.f21001f0.i(true);
        }
        this.f21009q.setPopupTheme(this.f20973A);
        this.f21009q.setPresenter(c1658c);
        this.f21000e0 = c1658c;
        T();
    }

    public void N(androidx.appcompat.view.menu.j.a aVar, androidx.appcompat.view.menu.e.a aVar2) {
        this.f21002g0 = aVar;
        this.f21003h0 = aVar2;
        ActionMenuView actionMenuView = this.f21009q;
        if (actionMenuView != null) {
            actionMenuView.M(aVar, aVar2);
        }
    }

    public void O(Context context, int i10) {
        this.f20975C = i10;
        TextView textView = this.f21011s;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public void P(Context context, int i10) {
        this.f20974B = i10;
        TextView textView = this.f21010r;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public boolean S() {
        ActionMenuView actionMenuView = this.f21009q;
        return actionMenuView != null && actionMenuView.N();
    }

    void T() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z10 = w() && onBackInvokedDispatcherA != null && isAttachedToWindow() && this.f21007l0;
            if (z10 && this.f21006k0 == null) {
                if (this.f21005j0 == null) {
                    this.f21005j0 = e.b(new Runnable() { // from class: androidx.appcompat.widget.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f21256q.e();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f21005j0);
                this.f21006k0 = onBackInvokedDispatcherA;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f21006k0) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f21005j0);
            this.f21006k0 = null;
        }
    }

    void a() {
        for (int size = this.f20993U.size() - 1; size >= 0; size--) {
            addView((View) this.f20993U.get(size));
        }
        this.f20993U.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f21009q) != null && actionMenuView.I();
    }

    public void e() {
        f fVar = this.f21001f0;
        androidx.appcompat.view.menu.g gVar = fVar == null ? null : fVar.f21024r;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f21009q;
        if (actionMenuView != null) {
            actionMenuView.z();
        }
    }

    void g() {
        if (this.f21016x == null) {
            C1671p c1671p = new C1671p(getContext(), null, p099h.a.f36104L);
            this.f21016x = c1671p;
            c1671p.setImageDrawable(this.f21014v);
            this.f21016x.setContentDescription(this.f21015w);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f20225a = (this.f20976D & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.f21026b = 2;
            this.f21016x.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f21016x.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f21016x;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f21016x;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        Z z10 = this.f20982J;
        if (z10 != null) {
            return z10.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f20984L;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        Z z10 = this.f20982J;
        if (z10 != null) {
            return z10.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        Z z10 = this.f20982J;
        if (z10 != null) {
            return z10.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        Z z10 = this.f20982J;
        if (z10 != null) {
            return z10.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f20983K;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarL;
        ActionMenuView actionMenuView = this.f21009q;
        return (actionMenuView == null || (eVarL = actionMenuView.L()) == null || !eVarL.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f20984L, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f20983K, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f21013u;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f21013u;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f21009q.getMenu();
    }

    View getNavButtonView() {
        return this.f21012t;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f21012t;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f21012t;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C1658c getOuterActionMenuPresenter() {
        return this.f21000e0;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f21009q.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f21018z;
    }

    public int getPopupTheme() {
        return this.f20973A;
    }

    public CharSequence getSubtitle() {
        return this.f20987O;
    }

    final TextView getSubtitleTextView() {
        return this.f21011s;
    }

    public CharSequence getTitle() {
        return this.f20986N;
    }

    public int getTitleMarginBottom() {
        return this.f20981I;
    }

    public int getTitleMarginEnd() {
        return this.f20979G;
    }

    public int getTitleMarginStart() {
        return this.f20978F;
    }

    public int getTitleMarginTop() {
        return this.f20980H;
    }

    final TextView getTitleTextView() {
        return this.f21010r;
    }

    public J getWrapper() {
        if (this.f20999d0 == null) {
            this.f20999d0 = new l0(this, true);
        }
        return this.f20999d0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    @Override // androidx.core.view.InterfaceC1777w
    public void o(androidx.core.view.A a10) {
        this.f20995W.f(a10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        T();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f21008m0);
        T();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f20991S = false;
        }
        if (!this.f20991S) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f20991S = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f20991S = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:102:0x0283  */
    /* JADX WARN: Code duplicated, block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02df  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ec A[LOOP:2: B:116:0x02ea->B:117:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0215  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0224  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x025b  */
    /* JADX WARN: Code duplicated, block: B:99:0x025e  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iE;
        int iF;
        int iMax;
        int iMin;
        boolean zR;
        boolean zR2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        g gVar;
        g gVar2;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int paddingTop;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int iMax2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int size;
        int iE2;
        int i29;
        int size2;
        int i30;
        int i31;
        int i32;
        int size3;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i33 = width - paddingRight;
        int[] iArr = this.f20994V;
        iArr[1] = 0;
        iArr[0] = 0;
        int iA = AbstractC1735a0.A(this);
        int iMin2 = iA >= 0 ? Math.min(iA, i13 - i11) : 0;
        if (R(this.f21012t)) {
            if (z12) {
                iF = F(this.f21012t, i33, iArr, iMin2);
                iE = paddingLeft;
            } else {
                iE = E(this.f21012t, paddingLeft, iArr, iMin2);
            }
            if (R(this.f21016x)) {
                if (z12) {
                    iF = F(this.f21016x, iF, iArr, iMin2);
                } else {
                    iE = E(this.f21016x, iE, iArr, iMin2);
                }
            }
            if (R(this.f21009q)) {
                if (z12) {
                    iE = E(this.f21009q, iE, iArr, iMin2);
                } else {
                    iF = F(this.f21009q, iF, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iE);
            iArr[1] = Math.max(0, currentContentInsetRight - (i33 - iF));
            iMax = Math.max(iE, currentContentInsetLeft);
            iMin = Math.min(iF, i33 - currentContentInsetRight);
            if (R(this.f21017y)) {
                if (z12) {
                    iMin = F(this.f21017y, iMin, iArr, iMin2);
                } else {
                    iMax = E(this.f21017y, iMax, iArr, iMin2);
                }
            }
            if (R(this.f21013u)) {
                if (z12) {
                    iMin = F(this.f21013u, iMin, iArr, iMin2);
                } else {
                    iMax = E(this.f21013u, iMax, iArr, iMin2);
                }
            }
            zR = R(this.f21010r);
            zR2 = R(this.f21011s);
            if (zR) {
                g gVar3 = (g) this.f21010r.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f21010r.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zR2) {
                g gVar4 = (g) this.f21011s.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) gVar4).topMargin + this.f21011s.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin;
            }
            if (!zR || zR2) {
                if (zR) {
                    textView = this.f21010r;
                } else {
                    textView = this.f21011s;
                }
                if (zR2) {
                    textView2 = this.f21011s;
                } else {
                    textView2 = this.f21010r;
                }
                gVar = (g) textView.getLayoutParams();
                gVar2 = (g) textView2.getLayoutParams();
                i14 = measuredHeight;
                z11 = (!zR && this.f21010r.getMeasuredWidth() > 0) || (zR2 && this.f21011s.getMeasuredWidth() > 0);
                i15 = this.f20985M & 112;
                i16 = iMax;
                if (i15 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f20980H;
                } else if (i15 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                    i24 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                    i25 = this.f20980H;
                    if (iMax2 < i24 + i25) {
                        iMax2 = i24 + i25;
                    } else {
                        i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                        i27 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i28 = this.f20981I;
                        if (i26 < i27 + i28) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i28) - i26));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f20981I) - i14;
                }
                if (z12) {
                    if (z11) {
                        i21 = this.f20978F;
                    } else {
                        i21 = 0;
                    }
                    int i34 = i21 - iArr[1];
                    iMin -= Math.max(0, i34);
                    iArr[1] = Math.max(0, -i34);
                    if (zR) {
                        g gVar5 = (g) this.f21010r.getLayoutParams();
                        int measuredWidth = iMin - this.f21010r.getMeasuredWidth();
                        int measuredHeight2 = this.f21010r.getMeasuredHeight() + paddingTop;
                        this.f21010r.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i22 = measuredWidth - this.f20979G;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i22 = iMin;
                    }
                    if (zR2) {
                        int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f21011s.getLayoutParams())).topMargin;
                        this.f21011s.layout(iMin - this.f21011s.getMeasuredWidth(), i35, iMin, this.f21011s.getMeasuredHeight() + i35);
                        i23 = iMin - this.f20979G;
                    } else {
                        i23 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i22, i23);
                    }
                    iMax = i16;
                    i18 = 0;
                } else {
                    if (z11) {
                        i17 = this.f20978F;
                    } else {
                        i17 = 0;
                    }
                    i18 = 0;
                    int i36 = i17 - iArr[0];
                    iMax = i16 + Math.max(0, i36);
                    iArr[0] = Math.max(0, -i36);
                    if (zR) {
                        g gVar6 = (g) this.f21010r.getLayoutParams();
                        int measuredWidth2 = this.f21010r.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f21010r.getMeasuredHeight() + paddingTop;
                        this.f21010r.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i19 = measuredWidth2 + this.f20979G;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i19 = iMax;
                    }
                    if (zR2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f21011s.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f21011s.getMeasuredWidth() + iMax;
                        this.f21011s.layout(iMax, i37, measuredWidth3, this.f21011s.getMeasuredHeight() + i37);
                        i20 = measuredWidth3 + this.f20979G;
                    } else {
                        i20 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i19, i20);
                    }
                }
            } else {
                i18 = 0;
            }
            b(this.f20992T, 3);
            size = this.f20992T.size();
            iE2 = iMax;
            for (i29 = i18; i29 < size; i29++) {
                iE2 = E((View) this.f20992T.get(i29), iE2, iArr, iMin2);
            }
            b(this.f20992T, 5);
            size2 = this.f20992T.size();
            for (i30 = i18; i30 < size2; i30++) {
                iMin = F((View) this.f20992T.get(i30), iMin, iArr, iMin2);
            }
            b(this.f20992T, 1);
            int iV = v(this.f20992T, iArr);
            i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iV / 2);
            i32 = iV + i31;
            if (i31 >= iE2) {
                if (i32 > iMin) {
                    iE2 = i31 - (i32 - iMin);
                } else {
                    iE2 = i31;
                }
            }
            size3 = this.f20992T.size();
            while (i18 < size3) {
                iE2 = E((View) this.f20992T.get(i18), iE2, iArr, iMin2);
                i18++;
            }
            this.f20992T.clear();
        }
        iE = paddingLeft;
        iF = i33;
        if (R(this.f21016x)) {
            if (z12) {
                iF = F(this.f21016x, iF, iArr, iMin2);
            } else {
                iE = E(this.f21016x, iE, iArr, iMin2);
            }
        }
        if (R(this.f21009q)) {
            if (z12) {
                iE = E(this.f21009q, iE, iArr, iMin2);
            } else {
                iF = F(this.f21009q, iF, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iE);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i33 - iF));
        iMax = Math.max(iE, currentContentInsetLeft2);
        iMin = Math.min(iF, i33 - currentContentInsetRight2);
        if (R(this.f21017y)) {
            if (z12) {
                iMin = F(this.f21017y, iMin, iArr, iMin2);
            } else {
                iMax = E(this.f21017y, iMax, iArr, iMin2);
            }
        }
        if (R(this.f21013u)) {
            if (z12) {
                iMin = F(this.f21013u, iMin, iArr, iMin2);
            } else {
                iMax = E(this.f21013u, iMax, iArr, iMin2);
            }
        }
        zR = R(this.f21010r);
        zR2 = R(this.f21011s);
        if (zR) {
            g gVar7 = (g) this.f21010r.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) gVar7).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar7).topMargin + this.f21010r.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zR2) {
            g gVar8 = (g) this.f21011s.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) gVar8).topMargin + this.f21011s.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin;
        }
        if (zR) {
            if (zR) {
                textView = this.f21010r;
            } else {
                textView = this.f21011s;
            }
            if (zR2) {
                textView2 = this.f21011s;
            } else {
                textView2 = this.f21010r;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zR) {
            }
            i15 = this.f20985M & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f20980H;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i25 = this.f20980H;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i28 = this.f20981I;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f20981I) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f20978F;
                } else {
                    i21 = 0;
                }
                int i38 = i21 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zR) {
                    g gVar9 = (g) this.f21010r.getLayoutParams();
                    int measuredWidth4 = iMin - this.f21010r.getMeasuredWidth();
                    int measuredHeight4 = this.f21010r.getMeasuredHeight() + paddingTop;
                    this.f21010r.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i22 = measuredWidth4 - this.f20979G;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zR2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f21011s.getLayoutParams())).topMargin;
                    this.f21011s.layout(iMin - this.f21011s.getMeasuredWidth(), i39, iMin, this.f21011s.getMeasuredHeight() + i39);
                    i23 = iMin - this.f20979G;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f20978F;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i310 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i310);
                iArr[0] = Math.max(0, -i310);
                if (zR) {
                    g gVar10 = (g) this.f21010r.getLayoutParams();
                    int measuredWidth5 = this.f21010r.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f21010r.getMeasuredHeight() + paddingTop;
                    this.f21010r.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i19 = measuredWidth5 + this.f20979G;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zR2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f21011s.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f21011s.getMeasuredWidth() + iMax;
                    this.f21011s.layout(iMax, i311, measuredWidth6, this.f21011s.getMeasuredHeight() + i311);
                    i20 = measuredWidth6 + this.f20979G;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        } else {
            if (zR) {
                textView = this.f21010r;
            } else {
                textView = this.f21011s;
            }
            if (zR2) {
                textView2 = this.f21011s;
            } else {
                textView2 = this.f21010r;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zR) {
            }
            i15 = this.f20985M & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f20980H;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i25 = this.f20980H;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i28 = this.f20981I;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f20981I) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f20978F;
                } else {
                    i21 = 0;
                }
                int i312 = i21 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zR) {
                    g gVar11 = (g) this.f21010r.getLayoutParams();
                    int measuredWidth7 = iMin - this.f21010r.getMeasuredWidth();
                    int measuredHeight6 = this.f21010r.getMeasuredHeight() + paddingTop;
                    this.f21010r.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i22 = measuredWidth7 - this.f20979G;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zR2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f21011s.getLayoutParams())).topMargin;
                    this.f21011s.layout(iMin - this.f21011s.getMeasuredWidth(), i313, iMin, this.f21011s.getMeasuredHeight() + i313);
                    i23 = iMin - this.f20979G;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f20978F;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i314 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i314);
                iArr[0] = Math.max(0, -i314);
                if (zR) {
                    g gVar12 = (g) this.f21010r.getLayoutParams();
                    int measuredWidth8 = this.f21010r.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f21010r.getMeasuredHeight() + paddingTop;
                    this.f21010r.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i19 = measuredWidth8 + this.f20979G;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zR2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f21011s.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f21011s.getMeasuredWidth() + iMax;
                    this.f21011s.layout(iMax, i315, measuredWidth9, this.f21011s.getMeasuredHeight() + i315);
                    i20 = measuredWidth9 + this.f20979G;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        }
        b(this.f20992T, 3);
        size = this.f20992T.size();
        iE2 = iMax;
        while (i29 < size) {
            iE2 = E((View) this.f20992T.get(i29), iE2, iArr, iMin2);
        }
        b(this.f20992T, 5);
        size2 = this.f20992T.size();
        while (i30 < size2) {
            iMin = F((View) this.f20992T.get(i30), iMin, iArr, iMin2);
        }
        b(this.f20992T, 1);
        int iV2 = v(this.f20992T, iArr);
        i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iV2 / 2);
        i32 = iV2 + i31;
        if (i31 >= iE2) {
            if (i32 > iMin) {
                iE2 = i31 - (i32 - iMin);
            } else {
                iE2 = i31;
            }
        }
        size3 = this.f20992T.size();
        while (i18 < size3) {
            iE2 = E((View) this.f20992T.get(i18), iE2, iArr, iMin2);
            i18++;
        }
        this.f20992T.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f20994V;
        boolean zB = s0.b(this);
        int i12 = !zB ? 1 : 0;
        if (R(this.f21012t)) {
            H(this.f21012t, i10, 0, i11, 0, this.f20977E);
            measuredWidth = this.f21012t.getMeasuredWidth() + t(this.f21012t);
            iMax = Math.max(0, this.f21012t.getMeasuredHeight() + u(this.f21012t));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f21012t.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (R(this.f21016x)) {
            H(this.f21016x, i10, 0, i11, 0, this.f20977E);
            measuredWidth = this.f21016x.getMeasuredWidth() + t(this.f21016x);
            iMax = Math.max(iMax, this.f21016x.getMeasuredHeight() + u(this.f21016x));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f21016x.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (R(this.f21009q)) {
            H(this.f21009q, i10, iMax3, i11, 0, this.f20977E);
            measuredWidth2 = this.f21009q.getMeasuredWidth() + t(this.f21009q);
            iMax = Math.max(iMax, this.f21009q.getMeasuredHeight() + u(this.f21009q));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f21009q.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i12] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (R(this.f21017y)) {
            iArr = iArr2;
            iMax4 += G(this.f21017y, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f21017y.getMeasuredHeight() + u(this.f21017y));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f21017y.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (R(this.f21013u)) {
            iMax4 += G(this.f21013u, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f21013u.getMeasuredHeight() + u(this.f21013u));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f21013u.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((g) childAt.getLayoutParams()).f21026b == 0 && R(childAt)) {
                iMax4 += G(childAt, i10, iMax4, i11, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + u(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i14 = iMax4;
        int i15 = this.f20980H + this.f20981I;
        int i16 = this.f20978F + this.f20979G;
        if (R(this.f21010r)) {
            G(this.f21010r, i10, i14 + i16, i11, i15, iArr);
            int measuredWidth3 = this.f21010r.getMeasuredWidth() + t(this.f21010r);
            int measuredHeight2 = this.f21010r.getMeasuredHeight() + u(this.f21010r);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f21010r.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (R(this.f21011s)) {
            iMax2 = Math.max(iMax2, G(this.f21011s, i10, i14 + i16, i11, i15 + measuredHeight, iArr));
            measuredHeight += this.f21011s.getMeasuredHeight() + u(this.f21011s);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f21011s.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i14 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2), Q() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        ActionMenuView actionMenuView = this.f21009q;
        androidx.appcompat.view.menu.e eVarL = actionMenuView != null ? actionMenuView.L() : null;
        int i10 = iVar.f21027s;
        if (i10 != 0 && this.f21001f0 != null && eVarL != null && (menuItemFindItem = eVarL.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f21028t) {
            J();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        h();
        this.f20982J.f(i10 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        i iVar = new i(super.onSaveInstanceState());
        f fVar = this.f21001f0;
        if (fVar != null && (gVar = fVar.f21024r) != null) {
            iVar.f21027s = gVar.getItemId();
        }
        iVar.f21028t = D();
        return iVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f20990R = false;
        }
        if (!this.f20990R) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f20990R = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f20990R = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof AbstractC1655a.C0292a) {
            return new g((AbstractC1655a.C0292a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f21007l0 != z10) {
            this.f21007l0 = z10;
            T();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(p113i.a.b(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f21004i0 = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f20984L) {
            this.f20984L = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f20983K) {
            this.f20983K = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(p113i.a.b(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(p113i.a.b(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f21012t.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.f20997b0 = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f21009q.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f20973A != i10) {
            this.f20973A = i10;
            if (i10 == 0) {
                this.f21018z = getContext();
            } else {
                this.f21018z = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.f20981I = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f20979G = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f20978F = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f20980H = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    public boolean w() {
        f fVar = this.f21001f0;
        return (fVar == null || fVar.f21024r == null) ? false : true;
    }

    @Override // androidx.core.view.InterfaceC1777w
    public void x(androidx.core.view.A a10) {
        this.f20995W.a(a10);
    }

    public boolean y() {
        ActionMenuView actionMenuView = this.f21009q;
        return actionMenuView != null && actionMenuView.F();
    }

    public void z(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    public static class g extends AbstractC1655a.C0292a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21026b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f21026b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i10, int i11) {
            super(i10, i11);
            this.f21026b = 0;
            this.f20225a = 8388627;
        }

        public g(g gVar) {
            super((AbstractC1655a.C0292a) gVar);
            this.f21026b = 0;
            this.f21026b = gVar.f21026b;
        }

        public g(AbstractC1655a.C0292a c0292a) {
            super(c0292a);
            this.f21026b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f21026b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f21026b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p099h.a.f36105M);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f21016x;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f21016x.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f21016x;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f21014v);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!B(this.f21013u)) {
                c(this.f21013u, true);
            }
        } else {
            ImageView imageView = this.f21013u;
            if (imageView != null && B(imageView)) {
                removeView(this.f21013u);
                this.f20993U.remove(this.f21013u);
            }
        }
        ImageView imageView2 = this.f21013u;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f21013u;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f21012t;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            m0.a(this.f21012t, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!B(this.f21012t)) {
                c(this.f21012t, true);
            }
        } else {
            ImageButton imageButton = this.f21012t;
            if (imageButton != null && B(imageButton)) {
                removeView(this.f21012t);
                this.f20993U.remove(this.f21012t);
            }
        }
        ImageButton imageButton2 = this.f21012t;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f21011s;
            if (textView != null && B(textView)) {
                removeView(this.f21011s);
                this.f20993U.remove(this.f21011s);
            }
        } else {
            if (this.f21011s == null) {
                Context context = getContext();
                D d10 = new D(context);
                this.f21011s = d10;
                d10.setSingleLine();
                this.f21011s.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f20975C;
                if (i10 != 0) {
                    this.f21011s.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f20989Q;
                if (colorStateList != null) {
                    this.f21011s.setTextColor(colorStateList);
                }
            }
            if (!B(this.f21011s)) {
                c(this.f21011s, true);
            }
        }
        TextView textView2 = this.f21011s;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f20987O = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f20989Q = colorStateList;
        TextView textView = this.f21011s;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f21010r;
            if (textView != null && B(textView)) {
                removeView(this.f21010r);
                this.f20993U.remove(this.f21010r);
            }
        } else {
            if (this.f21010r == null) {
                Context context = getContext();
                D d10 = new D(context);
                this.f21010r = d10;
                d10.setSingleLine();
                this.f21010r.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f20974B;
                if (i10 != 0) {
                    this.f21010r.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f20988P;
                if (colorStateList != null) {
                    this.f21010r.setTextColor(colorStateList);
                }
            }
            if (!B(this.f21010r)) {
                c(this.f21010r, true);
            }
        }
        TextView textView2 = this.f21010r;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f20986N = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f20988P = colorStateList;
        TextView textView = this.f21010r;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class i extends p171m1.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f21027s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f21028t;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f21027s = parcel.readInt();
            this.f21028t = parcel.readInt() != 0;
        }

        @Override // p171m1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f21027s);
            parcel.writeInt(this.f21028t ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f20985M = 8388627;
        this.f20992T = new ArrayList();
        this.f20993U = new ArrayList();
        this.f20994V = new int[2];
        this.f20995W = new C1779x(new Runnable() { // from class: androidx.appcompat.widget.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f21263q.A();
            }
        });
        this.f20996a0 = new ArrayList();
        this.f20998c0 = new a();
        this.f21008m0 = new b();
        h0 h0VarV = h0.v(getContext(), attributeSet, p099h.j.f36421d3, i10, 0);
        AbstractC1735a0.k0(this, context, p099h.j.f36421d3, attributeSet, h0VarV.r(), i10, 0);
        this.f20974B = h0VarV.n(p099h.j.f36309F3, 0);
        this.f20975C = h0VarV.n(p099h.j.f36516w3, 0);
        this.f20985M = h0VarV.l(p099h.j.f36426e3, this.f20985M);
        this.f20976D = h0VarV.l(p099h.j.f36431f3, 48);
        int iE = h0VarV.e(p099h.j.f36531z3, 0);
        iE = h0VarV.s(p099h.j.f36304E3) ? h0VarV.e(p099h.j.f36304E3, iE) : iE;
        this.f20981I = iE;
        this.f20980H = iE;
        this.f20979G = iE;
        this.f20978F = iE;
        int iE2 = h0VarV.e(p099h.j.f36294C3, -1);
        if (iE2 >= 0) {
            this.f20978F = iE2;
        }
        int iE3 = h0VarV.e(p099h.j.f36289B3, -1);
        if (iE3 >= 0) {
            this.f20979G = iE3;
        }
        int iE4 = h0VarV.e(p099h.j.f36299D3, -1);
        if (iE4 >= 0) {
            this.f20980H = iE4;
        }
        int iE5 = h0VarV.e(p099h.j.f36284A3, -1);
        if (iE5 >= 0) {
            this.f20981I = iE5;
        }
        this.f20977E = h0VarV.f(p099h.j.f36486q3, -1);
        int iE6 = h0VarV.e(p099h.j.f36466m3, Integer.MIN_VALUE);
        int iE7 = h0VarV.e(p099h.j.f36446i3, Integer.MIN_VALUE);
        int iF = h0VarV.f(p099h.j.f36456k3, 0);
        int iF2 = h0VarV.f(p099h.j.f36461l3, 0);
        h();
        this.f20982J.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.f20982J.g(iE6, iE7);
        }
        this.f20983K = h0VarV.e(p099h.j.f36471n3, Integer.MIN_VALUE);
        this.f20984L = h0VarV.e(p099h.j.f36451j3, Integer.MIN_VALUE);
        this.f21014v = h0VarV.g(p099h.j.f36441h3);
        this.f21015w = h0VarV.p(p099h.j.f36436g3);
        CharSequence charSequenceP = h0VarV.p(p099h.j.f36526y3);
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = h0VarV.p(p099h.j.f36511v3);
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f21018z = getContext();
        setPopupTheme(h0VarV.n(p099h.j.f36506u3, 0));
        Drawable drawableG = h0VarV.g(p099h.j.f36501t3);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceP3 = h0VarV.p(p099h.j.f36496s3);
        if (!TextUtils.isEmpty(charSequenceP3)) {
            setNavigationContentDescription(charSequenceP3);
        }
        Drawable drawableG2 = h0VarV.g(p099h.j.f36476o3);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceP4 = h0VarV.p(p099h.j.f36481p3);
        if (!TextUtils.isEmpty(charSequenceP4)) {
            setLogoDescription(charSequenceP4);
        }
        if (h0VarV.s(p099h.j.f36314G3)) {
            setTitleTextColor(h0VarV.c(p099h.j.f36314G3));
        }
        if (h0VarV.s(p099h.j.f36521x3)) {
            setSubtitleTextColor(h0VarV.c(p099h.j.f36521x3));
        }
        if (h0VarV.s(p099h.j.f36491r3)) {
            z(h0VarV.n(p099h.j.f36491r3, 0));
        }
        h0VarV.x();
    }
}
