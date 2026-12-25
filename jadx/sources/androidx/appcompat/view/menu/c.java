package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Context f20550q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LayoutInflater f20551r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    e f20552s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ExpandedMenuView f20553t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f20554u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f20555v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f20556w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private j.a f20557x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    a f20558y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f20559z;

    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f20560q = -1;

        public a() {
            a();
        }

        void a() {
            g gVarX = c.this.f20552s.x();
            if (gVarX != null) {
                ArrayList arrayListB = c.this.f20552s.B();
                int size = arrayListB.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((g) arrayListB.get(i10)) == gVarX) {
                        this.f20560q = i10;
                        return;
                    }
                }
            }
            this.f20560q = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i10) {
            ArrayList arrayListB = c.this.f20552s.B();
            int i11 = i10 + c.this.f20554u;
            int i12 = this.f20560q;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return (g) arrayListB.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f20552s.B().size() - c.this.f20554u;
            return this.f20560q < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f20551r.inflate(cVar.f20556w, viewGroup, false);
            }
            ((k.a) view).c(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(Context context, int i10) {
        this(i10, 0);
        this.f20550q = context;
        this.f20551r = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f20558y == null) {
            this.f20558y = new a();
        }
        return this.f20558y;
    }

    public k b(ViewGroup viewGroup) {
        if (this.f20553t == null) {
            this.f20553t = (ExpandedMenuView) this.f20551r.inflate(p099h.g.f36248g, viewGroup, false);
            if (this.f20558y == null) {
                this.f20558y = new a();
            }
            this.f20553t.setAdapter((ListAdapter) this.f20558y);
            this.f20553t.setOnItemClickListener(this);
        }
        return this.f20553t;
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(e eVar, boolean z10) {
        j.a aVar = this.f20557x;
        if (aVar != null) {
            aVar.c(eVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void e(j.a aVar) {
        this.f20557x = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(Parcelable parcelable) {
        m((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).b(null);
        j.a aVar = this.f20557x;
        if (aVar == null) {
            return true;
        }
        aVar.d(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public int getId() {
        return this.f20559z;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable h() {
        if (this.f20553t == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        n(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(boolean z10) {
        a aVar = this.f20558y;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean k(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void l(Context context, e eVar) {
        if (this.f20555v != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f20555v);
            this.f20550q = contextThemeWrapper;
            this.f20551r = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f20550q != null) {
            this.f20550q = context;
            if (this.f20551r == null) {
                this.f20551r = LayoutInflater.from(context);
            }
        }
        this.f20552s = eVar;
        a aVar = this.f20558y;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public void m(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f20553t.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public void n(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f20553t;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f20552s.P(this.f20558y.getItem(i10), this, 0);
    }

    public c(int i10, int i11) {
        this.f20556w = i10;
        this.f20555v = i11;
    }
}
