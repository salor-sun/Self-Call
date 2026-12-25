package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
class i implements ClockHandView.c, TimePickerView.f, TimePickerView.e, ClockHandView.b, j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String[] f33102v = {"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f33103w = {"00", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String[] f33104x = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TimePickerView f33105q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h f33106r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f33107s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f33108t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f33109u = false;

    class a extends com.google.android.material.timepicker.a {
        a(Context context, int i10) {
            super(context, i10);
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.C1734a
        public void g(View view, B b10) {
            super.g(view, b10);
            b10.y0(view.getResources().getString(i.this.f33106r.c(), String.valueOf(i.this.f33106r.d())));
        }
    }

    class b extends com.google.android.material.timepicker.a {
        b(Context context, int i10) {
            super(context, i10);
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.C1734a
        public void g(View view, B b10) {
            super.g(view, b10);
            b10.y0(view.getResources().getString(B7.i.f1556n, String.valueOf(i.this.f33106r.f33099u)));
        }
    }

    public i(TimePickerView timePickerView, h hVar) {
        this.f33105q = timePickerView;
        this.f33106r = hVar;
        j();
    }

    private String[] h() {
        return this.f33106r.f33097s == 1 ? f33103w : f33102v;
    }

    private int i() {
        return (this.f33106r.d() * 30) % 360;
    }

    private void k(int i10, int i11) {
        h hVar = this.f33106r;
        if (hVar.f33099u == i11 && hVar.f33098t == i10) {
            return;
        }
        this.f33105q.performHapticFeedback(4);
    }

    private void m() {
        h hVar = this.f33106r;
        int i10 = 1;
        if (hVar.f33100v == 10 && hVar.f33097s == 1 && hVar.f33098t >= 12) {
            i10 = 2;
        }
        this.f33105q.A(i10);
    }

    private void n() {
        TimePickerView timePickerView = this.f33105q;
        h hVar = this.f33106r;
        timePickerView.N(hVar.f33101w, hVar.d(), this.f33106r.f33099u);
    }

    private void o() {
        p(f33102v, "%d");
        p(f33104x, "%02d");
    }

    private void p(String[] strArr, String str) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            strArr[i10] = h.b(this.f33105q.getResources(), strArr[i10], str);
        }
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void a(float f10, boolean z10) {
        this.f33109u = true;
        h hVar = this.f33106r;
        int i10 = hVar.f33099u;
        int i11 = hVar.f33098t;
        if (hVar.f33100v == 10) {
            this.f33105q.B(this.f33108t, false);
            AccessibilityManager accessibilityManager = (AccessibilityManager) V0.b.g(this.f33105q.getContext(), AccessibilityManager.class);
            if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                l(12, true);
            }
        } else {
            int iRound = Math.round(f10);
            if (!z10) {
                this.f33106r.j(((iRound + 15) / 30) * 5);
                this.f33107s = this.f33106r.f33099u * 6;
            }
            this.f33105q.B(this.f33107s, z10);
        }
        this.f33109u = false;
        n();
        k(i11, i10);
    }

    @Override // com.google.android.material.timepicker.j
    public void b() {
        this.f33105q.setVisibility(0);
    }

    @Override // com.google.android.material.timepicker.j
    public void c() {
        this.f33105q.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.e
    public void d(int i10) {
        this.f33106r.k(i10);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void e(int i10) {
        l(i10, true);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void f(float f10, boolean z10) {
        if (this.f33109u) {
            return;
        }
        h hVar = this.f33106r;
        int i10 = hVar.f33098t;
        int i11 = hVar.f33099u;
        int iRound = Math.round(f10);
        h hVar2 = this.f33106r;
        if (hVar2.f33100v == 12) {
            hVar2.j((iRound + 3) / 6);
            this.f33107s = (float) Math.floor(this.f33106r.f33099u * 6);
        } else {
            int i12 = (iRound + 15) / 30;
            if (hVar2.f33097s == 1) {
                i12 %= 12;
                if (this.f33105q.x() == 2) {
                    i12 += 12;
                }
            }
            this.f33106r.h(i12);
            this.f33108t = i();
        }
        if (z10) {
            return;
        }
        n();
        k(i10, i11);
    }

    @Override // com.google.android.material.timepicker.j
    public void invalidate() {
        this.f33108t = i();
        h hVar = this.f33106r;
        this.f33107s = hVar.f33099u * 6;
        l(hVar.f33100v, false);
        n();
    }

    public void j() {
        if (this.f33106r.f33097s == 0) {
            this.f33105q.L();
        }
        this.f33105q.w(this);
        this.f33105q.H(this);
        this.f33105q.G(this);
        this.f33105q.E(this);
        o();
        invalidate();
    }

    void l(int i10, boolean z10) {
        boolean z11 = i10 == 12;
        this.f33105q.z(z11);
        this.f33106r.f33100v = i10;
        this.f33105q.J(z11 ? f33104x : h(), z11 ? B7.i.f1556n : this.f33106r.c());
        m();
        this.f33105q.B(z11 ? this.f33107s : this.f33108t, z10);
        this.f33105q.y(i10);
        this.f33105q.D(new a(this.f33105q.getContext(), B7.i.f1553k));
        this.f33105q.C(new b(this.f33105q.getContext(), B7.i.f1555m));
    }
}
