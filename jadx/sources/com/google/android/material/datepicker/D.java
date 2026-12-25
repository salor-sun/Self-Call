package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class D extends RecyclerView.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f32282d;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f32283q;

        a(int i10) {
            this.f32283q = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            D.this.f32282d.q2(D.this.f32282d.h2().f(u.f(this.f32283q, D.this.f32282d.j2().f32439r)));
            D.this.f32282d.r2(p.l.DAY);
        }
    }

    public static class b extends RecyclerView.E {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f32285u;

        b(TextView textView) {
            super(textView);
            this.f32285u = textView;
        }
    }

    D(p pVar) {
        this.f32282d = pVar;
    }

    private View.OnClickListener w(int i10) {
        return new a(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b m(ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(B7.g.f1515r, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int d() {
        return this.f32282d.h2().m();
    }

    int x(int i10) {
        return i10 - this.f32282d.h2().l().f32440s;
    }

    int y(int i10) {
        return this.f32282d.h2().l().f32440s + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void k(b bVar, int i10) {
        int iY = y(i10);
        bVar.f32285u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iY)));
        TextView textView = bVar.f32285u;
        textView.setContentDescription(k.i(textView.getContext(), iY));
        C2294c c2294cI2 = this.f32282d.i2();
        Calendar calendarK = C.k();
        C2293b c2293b = calendarK.get(1) == iY ? c2294cI2.f32314f : c2294cI2.f32312d;
        Iterator it = this.f32282d.k2().I().iterator();
        while (it.hasNext()) {
            calendarK.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarK.get(1) == iY) {
                c2293b = c2294cI2.f32313e;
            }
        }
        c2293b.d(bVar.f32285u);
        bVar.f32285u.setOnClickListener(w(iY));
    }
}
