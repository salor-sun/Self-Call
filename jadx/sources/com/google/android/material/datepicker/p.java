package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class p<S> extends y {

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    static final Object f32341G0 = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    static final Object f32342H0 = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    static final Object f32343I0 = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    static final Object f32344J0 = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private RecyclerView f32345A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private RecyclerView f32346B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private View f32347C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private View f32348D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private View f32349E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private View f32350F0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f32351u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private com.google.android.material.datepicker.j f32352v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private C2292a f32353w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private u f32354x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private l f32355y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private C2294c f32356z0;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ w f32357q;

        a(w wVar) {
            this.f32357q = wVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iE2 = p.this.n2().e2() - 1;
            if (iE2 >= 0) {
                p.this.q2(this.f32357q.w(iE2));
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f32359q;

        b(int i10) {
            this.f32359q = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.f32346B0.w1(this.f32359q);
        }
    }

    class c extends C1734a {
        c() {
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, p087g1.B b10) {
            super.g(view, b10);
            b10.w0(null);
        }
    }

    class d extends A {

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        final /* synthetic */ int f32362I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.f32362I = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void Q1(RecyclerView.A a10, int[] iArr) {
            if (this.f32362I == 0) {
                iArr[0] = p.this.f32346B0.getWidth();
                iArr[1] = p.this.f32346B0.getWidth();
            } else {
                iArr[0] = p.this.f32346B0.getHeight();
                iArr[1] = p.this.f32346B0.getHeight();
            }
        }
    }

    class e implements m {
        e() {
        }

        @Override // com.google.android.material.datepicker.p.m
        public void a(long j10) {
            if (p.this.f32353w0.g().r(j10)) {
                p.this.f32352v0.M(j10);
                Iterator it = p.this.f32460t0.iterator();
                while (it.hasNext()) {
                    ((x) it.next()).b(p.this.f32352v0.L());
                }
                p.this.f32346B0.getAdapter().i();
                if (p.this.f32345A0 != null) {
                    p.this.f32345A0.getAdapter().i();
                }
            }
        }
    }

    class f extends C1734a {
        f() {
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, p087g1.B b10) {
            super.g(view, b10);
            b10.X0(false);
        }
    }

    class g extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f32366a = C.m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f32367b = C.m();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.A a10) {
            if ((recyclerView.getAdapter() instanceof D) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                D d10 = (D) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (p073f1.d dVar : p.this.f32352v0.B()) {
                    Object obj = dVar.f35162a;
                    if (obj != null && dVar.f35163b != null) {
                        this.f32366a.setTimeInMillis(((Long) obj).longValue());
                        this.f32367b.setTimeInMillis(((Long) dVar.f35163b).longValue());
                        int iX = d10.x(this.f32366a.get(1));
                        int iX2 = d10.x(this.f32367b.get(1));
                        View viewH = gridLayoutManager.H(iX);
                        View viewH2 = gridLayoutManager.H(iX2);
                        int iX3 = iX / gridLayoutManager.X2();
                        int iX4 = iX2 / gridLayoutManager.X2();
                        int i10 = iX3;
                        while (i10 <= iX4) {
                            View viewH3 = gridLayoutManager.H(gridLayoutManager.X2() * i10);
                            if (viewH3 != null) {
                                canvas.drawRect((i10 != iX3 || viewH == null) ? 0 : viewH.getLeft() + (viewH.getWidth() / 2), viewH3.getTop() + p.this.f32356z0.f32312d.c(), (i10 != iX4 || viewH2 == null) ? recyclerView.getWidth() : viewH2.getLeft() + (viewH2.getWidth() / 2), viewH3.getBottom() - p.this.f32356z0.f32312d.b(), p.this.f32356z0.f32316h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    class h extends C1734a {
        h() {
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, p087g1.B b10) {
            super.g(view, b10);
            b10.H0(p.this.f32350F0.getVisibility() == 0 ? p.this.h0(B7.i.f1540U) : p.this.h0(B7.i.f1538S));
        }
    }

    class i extends RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f32370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f32371b;

        i(w wVar, MaterialButton materialButton) {
            this.f32370a = wVar;
            this.f32371b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f32371b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            int iC2 = i10 < 0 ? p.this.n2().c2() : p.this.n2().e2();
            p.this.f32354x0 = this.f32370a.w(iC2);
            this.f32371b.setText(this.f32370a.x(iC2));
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p.this.t2();
        }
    }

    class k implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ w f32374q;

        k(w wVar) {
            this.f32374q = wVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iC2 = p.this.n2().c2() + 1;
            if (iC2 < p.this.f32346B0.getAdapter().d()) {
                p.this.q2(this.f32374q.w(iC2));
            }
        }
    }

    enum l {
        DAY,
        YEAR
    }

    interface m {
        void a(long j10);
    }

    private void f2(View view, w wVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(B7.e.f1436B);
        materialButton.setTag(f32344J0);
        AbstractC1735a0.m0(materialButton, new h());
        View viewFindViewById = view.findViewById(B7.e.f1438D);
        this.f32347C0 = viewFindViewById;
        viewFindViewById.setTag(f32342H0);
        View viewFindViewById2 = view.findViewById(B7.e.f1437C);
        this.f32348D0 = viewFindViewById2;
        viewFindViewById2.setTag(f32343I0);
        this.f32349E0 = view.findViewById(B7.e.f1446L);
        this.f32350F0 = view.findViewById(B7.e.f1441G);
        r2(l.DAY);
        materialButton.setText(this.f32354x0.s());
        this.f32346B0.k(new i(wVar, materialButton));
        materialButton.setOnClickListener(new j());
        this.f32348D0.setOnClickListener(new k(wVar));
        this.f32347C0.setOnClickListener(new a(wVar));
    }

    private RecyclerView.o g2() {
        return new g();
    }

    static int l2(Context context) {
        return context.getResources().getDimensionPixelSize(B7.c.f1378W);
    }

    private static int m2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(B7.c.f1389d0) + resources.getDimensionPixelOffset(B7.c.f1391e0) + resources.getDimensionPixelOffset(B7.c.f1387c0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(B7.c.f1380Y);
        int i10 = v.f32445v;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(B7.c.f1378W) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(B7.c.f1385b0)) + resources.getDimensionPixelOffset(B7.c.f1376U);
    }

    public static p o2(com.google.android.material.datepicker.j jVar, int i10, C2292a c2292a, n nVar) {
        p pVar = new p();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", jVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c2292a);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", nVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", c2292a.k());
        pVar.N1(bundle);
        return pVar;
    }

    private void p2(int i10) {
        this.f32346B0.post(new b(i10));
    }

    private void s2() {
        AbstractC1735a0.m0(this.f32346B0, new f());
    }

    @Override // androidx.fragment.app.i
    public void E0(Bundle bundle) {
        super.E0(bundle);
        if (bundle == null) {
            bundle = F();
        }
        this.f32351u0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f32352v0 = (com.google.android.material.datepicker.j) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f32353w0 = (C2292a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        android.support.v4.media.session.b.a(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f32354x0 = (u) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.i
    public View I0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(H(), this.f32351u0);
        this.f32356z0 = new C2294c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        u uVarL = this.f32353w0.l();
        if (r.E2(contextThemeWrapper)) {
            i10 = B7.g.f1514q;
            i11 = 1;
        } else {
            i10 = B7.g.f1512o;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(m2(H1()));
        GridView gridView = (GridView) viewInflate.findViewById(B7.e.f1442H);
        AbstractC1735a0.m0(gridView, new c());
        int i12 = this.f32353w0.i();
        gridView.setAdapter((ListAdapter) (i12 > 0 ? new o(i12) : new o()));
        gridView.setNumColumns(uVarL.f32441t);
        gridView.setEnabled(false);
        this.f32346B0 = (RecyclerView) viewInflate.findViewById(B7.e.f1445K);
        this.f32346B0.setLayoutManager(new d(H(), i11, false, i11));
        this.f32346B0.setTag(f32341G0);
        w wVar = new w(contextThemeWrapper, this.f32352v0, this.f32353w0, null, new e());
        this.f32346B0.setAdapter(wVar);
        int integer = contextThemeWrapper.getResources().getInteger(B7.f.f1497c);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(B7.e.f1446L);
        this.f32345A0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f32345A0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f32345A0.setAdapter(new D(this));
            this.f32345A0.h(g2());
        }
        if (viewInflate.findViewById(B7.e.f1436B) != null) {
            f2(viewInflate, wVar);
        }
        if (!r.E2(contextThemeWrapper)) {
            new androidx.recyclerview.widget.j().b(this.f32346B0);
        }
        this.f32346B0.n1(wVar.y(this.f32354x0));
        s2();
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.y
    public boolean W1(x xVar) {
        return super.W1(xVar);
    }

    @Override // androidx.fragment.app.i
    public void a1(Bundle bundle) {
        super.a1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f32351u0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f32352v0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f32353w0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f32354x0);
    }

    C2292a h2() {
        return this.f32353w0;
    }

    C2294c i2() {
        return this.f32356z0;
    }

    u j2() {
        return this.f32354x0;
    }

    public com.google.android.material.datepicker.j k2() {
        return this.f32352v0;
    }

    LinearLayoutManager n2() {
        return (LinearLayoutManager) this.f32346B0.getLayoutManager();
    }

    void q2(u uVar) {
        w wVar = (w) this.f32346B0.getAdapter();
        int iY = wVar.y(uVar);
        int iY2 = iY - wVar.y(this.f32354x0);
        boolean z10 = Math.abs(iY2) > 3;
        boolean z11 = iY2 > 0;
        this.f32354x0 = uVar;
        if (z10 && z11) {
            this.f32346B0.n1(iY - 3);
            p2(iY);
        } else if (!z10) {
            p2(iY);
        } else {
            this.f32346B0.n1(iY + 3);
            p2(iY);
        }
    }

    void r2(l lVar) {
        this.f32355y0 = lVar;
        if (lVar == l.YEAR) {
            this.f32345A0.getLayoutManager().B1(((D) this.f32345A0.getAdapter()).x(this.f32354x0.f32440s));
            this.f32349E0.setVisibility(0);
            this.f32350F0.setVisibility(8);
            this.f32347C0.setVisibility(8);
            this.f32348D0.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.f32349E0.setVisibility(8);
            this.f32350F0.setVisibility(0);
            this.f32347C0.setVisibility(0);
            this.f32348D0.setVisibility(0);
            q2(this.f32354x0);
        }
    }

    void t2() {
        l lVar = this.f32355y0;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            r2(l.DAY);
        } else if (lVar == l.DAY) {
            r2(lVar2);
        }
    }
}
