package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
class w extends RecyclerView.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2292a f32452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f32453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p.m f32454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f32455g;

    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f32456q;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f32456q = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            if (this.f32456q.getAdapter().r(i10)) {
                w.this.f32454f.a(this.f32456q.getAdapter().getItem(i10).longValue());
            }
        }
    }

    public static class b extends RecyclerView.E {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f32458u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final MaterialCalendarGridView f32459v;

        b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(B7.e.f1439E);
            this.f32458u = textView;
            AbstractC1735a0.n0(textView, true);
            this.f32459v = (MaterialCalendarGridView) linearLayout.findViewById(B7.e.f1435A);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    w(Context context, j jVar, C2292a c2292a, n nVar, p.m mVar) {
        u uVarL = c2292a.l();
        u uVarH = c2292a.h();
        u uVarK = c2292a.k();
        if (uVarL.compareTo(uVarK) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (uVarK.compareTo(uVarH) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f32455g = (v.f32445v * p.l2(context)) + (r.E2(context) ? p.l2(context) : 0);
        this.f32452d = c2292a;
        this.f32453e = jVar;
        this.f32454f = mVar;
        t(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b m(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(B7.g.f1513p, viewGroup, false);
        if (!r.E2(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.q(-1, this.f32455g));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int d() {
        return this.f32452d.j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long e(int i10) {
        return this.f32452d.l().x(i10).w();
    }

    u w(int i10) {
        return this.f32452d.l().x(i10);
    }

    CharSequence x(int i10) {
        return w(i10).s();
    }

    int y(u uVar) {
        return this.f32452d.l().z(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void k(b bVar, int i10) {
        u uVarX = this.f32452d.l().x(i10);
        bVar.f32458u.setText(uVarX.s());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f32459v.findViewById(B7.e.f1435A);
        if (materialCalendarGridView.getAdapter() == null || !uVarX.equals(materialCalendarGridView.getAdapter().f32447q)) {
            v vVar = new v(uVarX, this.f32453e, this.f32452d, null);
            materialCalendarGridView.setNumColumns(uVarX.f32441t);
            materialCalendarGridView.setAdapter((ListAdapter) vVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }
}
