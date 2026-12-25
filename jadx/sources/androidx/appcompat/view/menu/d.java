package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    e f20562q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f20563r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f20564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f20565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final LayoutInflater f20566u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f20567v;

    public d(e eVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f20565t = z10;
        this.f20566u = layoutInflater;
        this.f20562q = eVar;
        this.f20567v = i10;
        a();
    }

    void a() {
        g gVarX = this.f20562q.x();
        if (gVarX != null) {
            ArrayList arrayListB = this.f20562q.B();
            int size = arrayListB.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((g) arrayListB.get(i10)) == gVarX) {
                    this.f20563r = i10;
                    return;
                }
            }
        }
        this.f20563r = -1;
    }

    public e b() {
        return this.f20562q;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g getItem(int i10) {
        ArrayList arrayListB = this.f20565t ? this.f20562q.B() : this.f20562q.G();
        int i11 = this.f20563r;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return (g) arrayListB.get(i10);
    }

    public void d(boolean z10) {
        this.f20564s = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListB = this.f20565t ? this.f20562q.B() : this.f20562q.G();
        return this.f20563r < 0 ? arrayListB.size() : arrayListB.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f20566u.inflate(this.f20567v, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f20562q.I() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f20564s) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
