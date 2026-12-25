package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.V;
import androidx.appcompat.widget.W;
import androidx.core.view.AbstractC1769s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class b extends h implements j, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final int f20513R = p099h.g.f36246e;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private View f20518E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    View f20519F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f20521H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f20522I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f20523J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f20524K;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f20526M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private j.a f20527N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    ViewTreeObserver f20528O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private PopupWindow.OnDismissListener f20529P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    boolean f20530Q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Context f20531r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f20532s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f20533t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f20534u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f20535v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Handler f20536w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List f20537x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final List f20538y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f20539z = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f20514A = new ViewOnAttachStateChangeListenerC0294b();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final V f20515B = new c();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f20516C = 0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f20517D = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f20525L = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f20520G = F();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.a() || b.this.f20538y.size() <= 0 || ((d) b.this.f20538y.get(0)).f20547a.B()) {
                return;
            }
            View view = b.this.f20519F;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator it = b.this.f20538y.iterator();
            while (it.hasNext()) {
                ((d) it.next()).f20547a.b();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    class ViewOnAttachStateChangeListenerC0294b implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0294b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.f20528O;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.f20528O = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.f20528O.removeGlobalOnLayoutListener(bVar.f20539z);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class c implements V {

        class a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ d f20543q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ MenuItem f20544r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ e f20545s;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f20543q = dVar;
                this.f20544r = menuItem;
                this.f20545s = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f20543q;
                if (dVar != null) {
                    b.this.f20530Q = true;
                    dVar.f20548b.e(false);
                    b.this.f20530Q = false;
                }
                if (this.f20544r.isEnabled() && this.f20544r.hasSubMenu()) {
                    this.f20545s.O(this.f20544r, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.V
        public void d(e eVar, MenuItem menuItem) {
            b.this.f20536w.removeCallbacksAndMessages(null);
            int size = b.this.f20538y.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (eVar == ((d) b.this.f20538y.get(i10)).f20548b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            b.this.f20536w.postAtTime(new a(i11 < b.this.f20538y.size() ? (d) b.this.f20538y.get(i11) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.V
        public void n(e eVar, MenuItem menuItem) {
            b.this.f20536w.removeCallbacksAndMessages(eVar);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final W f20547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f20548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f20549c;

        public d(W w10, e eVar, int i10) {
            this.f20547a = w10;
            this.f20548b = eVar;
            this.f20549c = i10;
        }

        public ListView a() {
            return this.f20547a.o();
        }
    }

    public b(Context context, View view, int i10, int i11, boolean z10) {
        this.f20531r = context;
        this.f20518E = view;
        this.f20533t = i10;
        this.f20534u = i11;
        this.f20535v = z10;
        Resources resources = context.getResources();
        this.f20532s = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(p099h.d.f36142b));
        this.f20536w = new Handler();
    }

    private W B() {
        W w10 = new W(this.f20531r, null, this.f20533t, this.f20534u);
        w10.U(this.f20515B);
        w10.L(this);
        w10.K(this);
        w10.D(this.f20518E);
        w10.G(this.f20517D);
        w10.J(true);
        w10.I(2);
        return w10;
    }

    private int C(e eVar) {
        int size = this.f20538y.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (eVar == ((d) this.f20538y.get(i10)).f20548b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem D(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = eVar.getItem(i10);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View E(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemD = D(dVar.f20548b, eVar);
        if (menuItemD == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            headersCount = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemD == dVar2.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int F() {
        return this.f20518E.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int G(int i10) {
        List list = this.f20538y;
        ListView listViewA = ((d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f20519F.getWindowVisibleDisplayFrame(rect);
        if (this.f20520G == 1) {
            return (iArr[0] + listViewA.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    private void H(e eVar) {
        d dVar;
        View viewE;
        int i10;
        int i11;
        int i12;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f20531r);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f20535v, f20513R);
        if (!a() && this.f20525L) {
            dVar2.d(true);
        } else if (a()) {
            dVar2.d(h.z(eVar));
        }
        int iQ = h.q(dVar2, null, this.f20531r, this.f20532s);
        W wB = B();
        wB.m(dVar2);
        wB.F(iQ);
        wB.G(this.f20517D);
        if (this.f20538y.size() > 0) {
            List list = this.f20538y;
            dVar = (d) list.get(list.size() - 1);
            viewE = E(dVar, eVar);
        } else {
            dVar = null;
            viewE = null;
        }
        if (viewE != null) {
            wB.V(false);
            wB.S(null);
            int iG = G(iQ);
            boolean z10 = iG == 1;
            this.f20520G = iG;
            if (Build.VERSION.SDK_INT >= 26) {
                wB.D(viewE);
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr = new int[2];
                this.f20518E.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewE.getLocationOnScreen(iArr2);
                if ((this.f20517D & 7) == 5) {
                    iArr[0] = iArr[0] + this.f20518E.getWidth();
                    iArr2[0] = iArr2[0] + viewE.getWidth();
                }
                i10 = iArr2[0] - iArr[0];
                i11 = iArr2[1] - iArr[1];
            }
            if ((this.f20517D & 5) == 5) {
                if (z10) {
                    i12 = i10 + iQ;
                } else {
                    iQ = viewE.getWidth();
                    i12 = i10 - iQ;
                }
            } else if (z10) {
                iQ = viewE.getWidth();
                i12 = i10 + iQ;
            } else {
                i12 = i10 - iQ;
            }
            wB.e(i12);
            wB.N(true);
            wB.i(i11);
        } else {
            if (this.f20521H) {
                wB.e(this.f20523J);
            }
            if (this.f20522I) {
                wB.i(this.f20524K);
            }
            wB.H(p());
        }
        this.f20538y.add(new d(wB, eVar, this.f20520G));
        wB.b();
        ListView listViewO = wB.o();
        listViewO.setOnKeyListener(this);
        if (dVar == null && this.f20526M && eVar.z() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(p099h.g.f36253l, (ViewGroup) listViewO, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.z());
            listViewO.addHeaderView(frameLayout, null, false);
            wB.b();
        }
    }

    @Override // p169m.e
    public boolean a() {
        return this.f20538y.size() > 0 && ((d) this.f20538y.get(0)).f20547a.a();
    }

    @Override // p169m.e
    public void b() {
        if (a()) {
            return;
        }
        Iterator it = this.f20537x.iterator();
        while (it.hasNext()) {
            H((e) it.next());
        }
        this.f20537x.clear();
        View view = this.f20518E;
        this.f20519F = view;
        if (view != null) {
            boolean z10 = this.f20528O == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f20528O = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f20539z);
            }
            this.f20519F.addOnAttachStateChangeListener(this.f20514A);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(e eVar, boolean z10) {
        int iC = C(eVar);
        if (iC < 0) {
            return;
        }
        int i10 = iC + 1;
        if (i10 < this.f20538y.size()) {
            ((d) this.f20538y.get(i10)).f20548b.e(false);
        }
        d dVar = (d) this.f20538y.remove(iC);
        dVar.f20548b.R(this);
        if (this.f20530Q) {
            dVar.f20547a.T(null);
            dVar.f20547a.E(0);
        }
        dVar.f20547a.dismiss();
        int size = this.f20538y.size();
        if (size > 0) {
            this.f20520G = ((d) this.f20538y.get(size - 1)).f20549c;
        } else {
            this.f20520G = F();
        }
        if (size != 0) {
            if (z10) {
                ((d) this.f20538y.get(0)).f20548b.e(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f20527N;
        if (aVar != null) {
            aVar.c(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f20528O;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f20528O.removeGlobalOnLayoutListener(this.f20539z);
            }
            this.f20528O = null;
        }
        this.f20519F.removeOnAttachStateChangeListener(this.f20514A);
        this.f20529P.onDismiss();
    }

    @Override // p169m.e
    public void dismiss() {
        int size = this.f20538y.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f20538y.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f20547a.a()) {
                    dVar.f20547a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void e(j.a aVar) {
        this.f20527N = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g(m mVar) {
        for (d dVar : this.f20538y) {
            if (mVar == dVar.f20548b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        m(mVar);
        j.a aVar = this.f20527N;
        if (aVar != null) {
            aVar.d(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(boolean z10) {
        Iterator it = this.f20538y.iterator();
        while (it.hasNext()) {
            h.A(((d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void m(e eVar) {
        eVar.c(this, this.f20531r);
        if (a()) {
            H(eVar);
        } else {
            this.f20537x.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean n() {
        return false;
    }

    @Override // p169m.e
    public ListView o() {
        if (this.f20538y.isEmpty()) {
            return null;
        }
        List list = this.f20538y;
        return ((d) list.get(list.size() - 1)).a();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f20538y.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) this.f20538y.get(i10);
            if (!dVar.f20547a.a()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f20548b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(View view) {
        if (this.f20518E != view) {
            this.f20518E = view;
            this.f20517D = AbstractC1769s.b(this.f20516C, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(boolean z10) {
        this.f20525L = z10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(int i10) {
        if (this.f20516C != i10) {
            this.f20516C = i10;
            this.f20517D = AbstractC1769s.b(i10, this.f20518E.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(int i10) {
        this.f20521H = true;
        this.f20523J = i10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.f20529P = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void x(boolean z10) {
        this.f20526M = z10;
    }

    @Override // androidx.appcompat.view.menu.h
    public void y(int i10) {
        this.f20522I = true;
        this.f20524K = i10;
    }
}
