package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.core.view.AbstractC1736b;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1658c extends androidx.appcompat.view.menu.a implements AbstractC1736b.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    d f21130A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Drawable f21131B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f21132C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f21133D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f21134E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f21135F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f21136G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f21137H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f21138I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f21139J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f21140K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f21141L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f21142M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final SparseBooleanArray f21143N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    e f21144O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    a f21145P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    RunnableC0296c f21146Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private b f21147R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    final f f21148S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    int f21149T;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    private class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, p099h.a.f36114i);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = C1658c.this.f21130A;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) C1658c.this).f20511y : view2);
            }
            j(C1658c.this.f21148S);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            C1658c c1658c = C1658c.this;
            c1658c.f21145P = null;
            c1658c.f21149T = 0;
            super.e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$b */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public p169m.e a() {
            a aVar = C1658c.this.f21145P;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    private class RunnableC0296c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private e f21152q;

        public RunnableC0296c(e eVar) {
            this.f21152q = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) C1658c.this).f20505s != null) {
                ((androidx.appcompat.view.menu.a) C1658c.this).f20505s.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) C1658c.this).f20511y;
            if (view != null && view.getWindowToken() != null && this.f21152q.m()) {
                C1658c.this.f21144O = this.f21152q;
            }
            C1658c.this.f21146Q = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$d */
    private class d extends r implements ActionMenuView.a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.c$d$a */
        class a extends S {

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ C1658c f21156z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, C1658c c1658c) {
                super(view);
                this.f21156z = c1658c;
            }

            @Override // androidx.appcompat.widget.S
            public p169m.e b() {
                e eVar = C1658c.this.f21144O;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.S
            public boolean c() {
                C1658c.this.M();
                return true;
            }

            @Override // androidx.appcompat.widget.S
            public boolean d() {
                C1658c c1658c = C1658c.this;
                if (c1658c.f21146Q != null) {
                    return false;
                }
                c1658c.D();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, p099h.a.f36113h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            m0.a(this, getContentDescription());
            setOnTouchListener(new a(this, C1658c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C1658c.this.M();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                Y0.a.l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$e */
    private class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z10) {
            super(context, eVar, view, z10, p099h.a.f36114i);
            h(8388613);
            j(C1658c.this.f21148S);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) C1658c.this).f20505s != null) {
                ((androidx.appcompat.view.menu.a) C1658c.this).f20505s.close();
            }
            C1658c.this.f21144O = null;
            super.e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$f */
    private class f implements androidx.appcompat.view.menu.j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.F().e(false);
            }
            androidx.appcompat.view.menu.j.a aVarO = C1658c.this.o();
            if (aVarO != null) {
                aVarO.c(eVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean d(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) C1658c.this).f20505s) {
                return false;
            }
            C1658c.this.f21149T = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            androidx.appcompat.view.menu.j.a aVarO = C1658c.this.o();
            if (aVarO != null) {
                return aVarO.d(eVar);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$g */
    private static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f21159q;

        /* JADX INFO: renamed from: androidx.appcompat.widget.c$g$a */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        g() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f21159q);
        }

        g(Parcel parcel) {
            this.f21159q = parcel.readInt();
        }
    }

    public C1658c(Context context) {
        super(context, p099h.g.f36244c, p099h.g.f36243b);
        this.f21143N = new SparseBooleanArray();
        this.f21148S = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View B(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f20511y;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof androidx.appcompat.view.menu.k.a) && ((androidx.appcompat.view.menu.k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean A() {
        return D() | E();
    }

    public Drawable C() {
        d dVar = this.f21130A;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f21132C) {
            return this.f21131B;
        }
        return null;
    }

    public boolean D() {
        Object obj;
        RunnableC0296c runnableC0296c = this.f21146Q;
        if (runnableC0296c != null && (obj = this.f20511y) != null) {
            ((View) obj).removeCallbacks(runnableC0296c);
            this.f21146Q = null;
            return true;
        }
        e eVar = this.f21144O;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean E() {
        a aVar = this.f21145P;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean F() {
        return this.f21146Q != null || G();
    }

    public boolean G() {
        e eVar = this.f21144O;
        return eVar != null && eVar.d();
    }

    public void H(Configuration configuration) {
        if (!this.f21138I) {
            this.f21137H = androidx.appcompat.view.a.b(this.f20504r).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f20505s;
        if (eVar != null) {
            eVar.N(true);
        }
    }

    public void I(boolean z10) {
        this.f21141L = z10;
    }

    public void J(ActionMenuView actionMenuView) {
        this.f20511y = actionMenuView;
        actionMenuView.a(this.f20505s);
    }

    public void K(Drawable drawable) {
        d dVar = this.f21130A;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f21132C = true;
            this.f21131B = drawable;
        }
    }

    public void L(boolean z10) {
        this.f21133D = z10;
        this.f21134E = true;
    }

    public boolean M() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f21133D || G() || (eVar = this.f20505s) == null || this.f20511y == null || this.f21146Q != null || eVar.B().isEmpty()) {
            return false;
        }
        RunnableC0296c runnableC0296c = new RunnableC0296c(new e(this.f20504r, this.f20505s, this.f21130A, true));
        this.f21146Q = runnableC0296c;
        ((View) this.f20511y).post(runnableC0296c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public void b(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.k.a aVar) {
        aVar.c(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f20511y);
        if (this.f21147R == null) {
            this.f21147R = new b();
        }
        actionMenuItemView.setPopupCallback(this.f21147R);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
        A();
        super.c(eVar, z10);
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(Parcelable parcelable) {
        int i10;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof g) && (i10 = ((g) parcelable).f21159q) > 0 && (menuItemFindItem = this.f20505s.findItem(i10)) != null) {
            g((androidx.appcompat.view.menu.m) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean g(androidx.appcompat.view.menu.m mVar) {
        boolean z10 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.j0() != this.f20505s) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.j0();
        }
        View viewB = B(mVar2.getItem());
        if (viewB == null) {
            return false;
        }
        this.f21149T = mVar.getItem().getItemId();
        int size = mVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = mVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        a aVar = new a(this.f20504r, mVar, viewB);
        this.f21145P = aVar;
        aVar.g(z10);
        this.f21145P.k();
        super.g(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable h() {
        g gVar = new g();
        gVar.f21159q = this.f21149T;
        return gVar;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void i(boolean z10) {
        super.i(z10);
        ((View) this.f20511y).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f20505s;
        boolean z11 = false;
        if (eVar != null) {
            ArrayList arrayListU = eVar.u();
            int size = arrayListU.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC1736b abstractC1736bA = ((androidx.appcompat.view.menu.g) arrayListU.get(i10)).a();
                if (abstractC1736bA != null) {
                    abstractC1736bA.h(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f20505s;
        ArrayList arrayListB = eVar2 != null ? eVar2.B() : null;
        if (this.f21133D && arrayListB != null) {
            int size2 = arrayListB.size();
            if (size2 == 1) {
                z11 = !((androidx.appcompat.view.menu.g) arrayListB.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f21130A == null) {
                this.f21130A = new d(this.f20503q);
            }
            ViewGroup viewGroup = (ViewGroup) this.f21130A.getParent();
            if (viewGroup != this.f20511y) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f21130A);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f20511y;
                actionMenuView.addView(this.f21130A, actionMenuView.D());
            }
        } else {
            d dVar = this.f21130A;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f20511y;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f21130A);
                }
            }
        }
        ((ActionMenuView) this.f20511y).setOverflowReserved(this.f21133D);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.c] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.g] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.j
    public boolean j() {
        ArrayList arrayListG;
        int size;
        int i10;
        int iJ;
        ?? r10;
        C1658c c1658c = this;
        androidx.appcompat.view.menu.e eVar = c1658c.f20505s;
        View view = null;
        ?? r11 = 0;
        if (eVar != null) {
            arrayListG = eVar.G();
            size = arrayListG.size();
        } else {
            arrayListG = null;
            size = 0;
        }
        int i11 = c1658c.f21137H;
        int i12 = c1658c.f21136G;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c1658c.f20511y;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) arrayListG.get(i15);
            if (gVar.o()) {
                i13++;
            } else if (gVar.n()) {
                i14++;
            } else {
                z10 = true;
            }
            if (c1658c.f21141L && gVar.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (c1658c.f21133D && (z10 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = c1658c.f21143N;
        sparseBooleanArray.clear();
        if (c1658c.f21139J) {
            int i17 = c1658c.f21142M;
            iJ = i12 / i17;
            i10 = i17 + ((i12 % i17) / iJ);
        } else {
            i10 = 0;
            iJ = 0;
        }
        int i18 = 0;
        int i19 = 0;
        ?? r12 = c1658c;
        while (i18 < size) {
            ?? r15 = (androidx.appcompat.view.menu.g) arrayListG.get(i18);
            if (r15.o()) {
                View viewP = r12.p(r15, view, viewGroup);
                if (r12.f21139J) {
                    iJ -= ActionMenuView.J(viewP, i10, iJ, iMakeMeasureSpec, r11);
                } else {
                    viewP.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewP.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = r15.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                r15.u(true);
                r10 = r11;
            } else if (r15.n()) {
                int groupId2 = r15.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i16 > 0 || z11) && i12 > 0 && (!r12.f21139J || iJ > 0);
                boolean z13 = z12;
                if (z12) {
                    View viewP2 = r12.p(r15, null, viewGroup);
                    if (r12.f21139J) {
                        int iJ2 = ActionMenuView.J(viewP2, i10, iJ, iMakeMeasureSpec, 0);
                        iJ -= iJ2;
                        if (iJ2 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewP2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewP2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 = z14 & (!r12.f21139J ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) arrayListG.get(i20);
                        if (gVar2.getGroupId() == groupId2) {
                            if (gVar2.l()) {
                                i16++;
                            }
                            gVar2.u(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                r15.u(z12);
                r10 = 0;
            } else {
                r10 = r11;
                r15.u(r10);
            }
            i18++;
            r11 = r10;
            size = size;
            view = null;
            r12 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void l(Context context, androidx.appcompat.view.menu.e eVar) {
        super.l(context, eVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f21134E) {
            this.f21133D = aVarB.f();
        }
        if (!this.f21140K) {
            this.f21135F = aVarB.c();
        }
        if (!this.f21138I) {
            this.f21137H = aVarB.d();
        }
        int measuredWidth = this.f21135F;
        if (this.f21133D) {
            if (this.f21130A == null) {
                d dVar = new d(this.f20503q);
                this.f21130A = dVar;
                if (this.f21132C) {
                    dVar.setImageDrawable(this.f21131B);
                    this.f21131B = null;
                    this.f21132C = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f21130A.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f21130A.getMeasuredWidth();
        } else {
            this.f21130A = null;
        }
        this.f21136G = measuredWidth;
        this.f21142M = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean n(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f21130A) {
            return false;
        }
        return super.n(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.a
    public View p(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.p(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k q(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.f20511y;
        androidx.appcompat.view.menu.k kVarQ = super.q(viewGroup);
        if (kVar != kVarQ) {
            ((ActionMenuView) kVarQ).setPresenter(this);
        }
        return kVarQ;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean s(int i10, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }
}
