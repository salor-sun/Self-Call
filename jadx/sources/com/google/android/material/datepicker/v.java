package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class v extends BaseAdapter {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f32445v = C.m().getMaximum(4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f32446w = (C.m().getMaximum(5) + C.m().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final u f32447q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final j f32448r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Collection f32449s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    C2294c f32450t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final C2292a f32451u;

    v(u uVar, j jVar, C2292a c2292a, n nVar) {
        this.f32447q = uVar;
        this.f32448r = jVar;
        this.f32451u = c2292a;
        this.f32449s = jVar.I();
    }

    private String c(Context context, long j10) {
        return k.c(context, j10, l(j10), k(j10), g(j10));
    }

    private void f(Context context) {
        if (this.f32450t == null) {
            this.f32450t = new C2294c(context);
        }
    }

    private boolean j(long j10) {
        Iterator it = this.f32448r.I().iterator();
        while (it.hasNext()) {
            if (C.a(j10) == C.a(((Long) it.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j10) {
        return C.k().getTimeInMillis() == j10;
    }

    private void o(TextView textView, long j10, int i10) {
        C2293b c2293b;
        if (textView == null) {
            return;
        }
        textView.setContentDescription(c(textView.getContext(), j10));
        if (this.f32451u.g().r(j10)) {
            textView.setEnabled(true);
            boolean zJ = j(j10);
            textView.setSelected(zJ);
            if (zJ) {
                c2293b = this.f32450t.f32310b;
            } else {
                c2293b = l(j10) ? this.f32450t.f32311c : this.f32450t.f32309a;
            }
        } else {
            textView.setEnabled(false);
            c2293b = this.f32450t.f32315g;
        }
        c2293b.d(textView);
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (u.g(j10).equals(this.f32447q)) {
            int iM = this.f32447q.m(j10);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(iM) - materialCalendarGridView.getFirstVisiblePosition()), j10, iM);
        }
    }

    int a(int i10) {
        return b() + (i10 - 1);
    }

    int b() {
        return this.f32447q.j(this.f32451u.i());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < b() || i10 > m()) {
            return null;
        }
        return Long.valueOf(this.f32447q.l(n(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(B7.g.f1510m, viewGroup, false);
        }
        int iB = i10 - b();
        if (iB >= 0) {
            u uVar = this.f32447q;
            if (iB >= uVar.f32442u) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iB + 1;
                textView.setTag(uVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        o(textView, item.longValue(), i11);
        return textView;
    }

    boolean g(long j10) {
        Iterator it = this.f32448r.B().iterator();
        while (it.hasNext()) {
            Object obj = ((p073f1.d) it.next()).f35163b;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f32446w;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f32447q.f32441t;
    }

    boolean h(int i10) {
        return i10 % this.f32447q.f32441t == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(int i10) {
        return (i10 + 1) % this.f32447q.f32441t == 0;
    }

    boolean k(long j10) {
        Iterator it = this.f32448r.B().iterator();
        while (it.hasNext()) {
            Object obj = ((p073f1.d) it.next()).f35162a;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    int m() {
        return (b() + this.f32447q.f32442u) - 1;
    }

    int n(int i10) {
        return (i10 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f32449s.iterator();
        while (it.hasNext()) {
            p(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        j jVar = this.f32448r;
        if (jVar != null) {
            Iterator it2 = jVar.I().iterator();
            while (it2.hasNext()) {
                p(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.f32449s = this.f32448r.I();
        }
    }

    boolean r(int i10) {
        return i10 >= b() && i10 <= m();
    }
}
