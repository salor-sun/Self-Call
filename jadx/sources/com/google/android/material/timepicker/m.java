package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.p;
import java.util.Locale;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
class m implements TimePickerView.f, j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final LinearLayout f33117q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h f33118r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final TextWatcher f33119s = new a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final TextWatcher f33120t = new b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ChipTextInputComboView f33121u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ChipTextInputComboView f33122v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final k f33123w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final EditText f33124x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final EditText f33125y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MaterialButtonToggleGroup f33126z;

    class a extends com.google.android.material.internal.l {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    m.this.f33118r.j(0);
                } else {
                    m.this.f33118r.j(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    class b extends com.google.android.material.internal.l {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    m.this.f33118r.h(0);
                } else {
                    m.this.f33118r.h(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m.this.e(((Integer) view.getTag(B7.e.f1457W)).intValue());
        }
    }

    class d extends com.google.android.material.timepicker.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h f33130e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, h hVar) {
            super(context, i10);
            this.f33130e = hVar;
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.C1734a
        public void g(View view, B b10) {
            super.g(view, b10);
            b10.y0(view.getResources().getString(this.f33130e.c(), String.valueOf(this.f33130e.d())));
        }
    }

    class e extends com.google.android.material.timepicker.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h f33132e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, int i10, h hVar) {
            super(context, i10);
            this.f33132e = hVar;
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.C1734a
        public void g(View view, B b10) {
            super.g(view, b10);
            b10.y0(view.getResources().getString(B7.i.f1556n, String.valueOf(this.f33132e.f33099u)));
        }
    }

    public m(LinearLayout linearLayout, h hVar) {
        this.f33117q = linearLayout;
        this.f33118r = hVar;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(B7.e.f1487s);
        this.f33121u = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(B7.e.f1484p);
        this.f33122v = chipTextInputComboView2;
        TextView textView = (TextView) chipTextInputComboView.findViewById(B7.e.f1486r);
        TextView textView2 = (TextView) chipTextInputComboView2.findViewById(B7.e.f1486r);
        textView.setText(resources.getString(B7.i.f1559q));
        textView2.setText(resources.getString(B7.i.f1558p));
        chipTextInputComboView.setTag(B7.e.f1457W, 12);
        chipTextInputComboView2.setTag(B7.e.f1457W, 10);
        if (hVar.f33097s == 0) {
            l();
        }
        c cVar = new c();
        chipTextInputComboView2.setOnClickListener(cVar);
        chipTextInputComboView.setOnClickListener(cVar);
        chipTextInputComboView2.c(hVar.e());
        chipTextInputComboView.c(hVar.f());
        this.f33124x = chipTextInputComboView2.e().getEditText();
        this.f33125y = chipTextInputComboView.e().getEditText();
        this.f33123w = new k(chipTextInputComboView2, chipTextInputComboView, hVar);
        chipTextInputComboView2.f(new d(linearLayout.getContext(), B7.i.f1553k, hVar));
        chipTextInputComboView.f(new e(linearLayout.getContext(), B7.i.f1555m, hVar));
        h();
    }

    public static /* synthetic */ void a(m mVar, MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
        mVar.getClass();
        if (z10) {
            mVar.f33118r.k(i10 == B7.e.f1482n ? 1 : 0);
        }
    }

    private void f() {
        this.f33124x.addTextChangedListener(this.f33120t);
        this.f33125y.addTextChangedListener(this.f33119s);
    }

    private void i() {
        this.f33124x.removeTextChangedListener(this.f33120t);
        this.f33125y.removeTextChangedListener(this.f33119s);
    }

    private void k(h hVar) {
        i();
        Locale locale = this.f33117q.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(hVar.f33099u));
        String str2 = String.format(locale, "%02d", Integer.valueOf(hVar.d()));
        this.f33121u.g(str);
        this.f33122v.g(str2);
        f();
        m();
    }

    private void l() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f33117q.findViewById(B7.e.f1483o);
        this.f33126z = materialButtonToggleGroup;
        materialButtonToggleGroup.b(new MaterialButtonToggleGroup.d() { // from class: com.google.android.material.timepicker.l
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.d
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i10, boolean z10) {
                m.a(this.f33116a, materialButtonToggleGroup2, i10, z10);
            }
        });
        this.f33126z.setVisibility(0);
        m();
    }

    private void m() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f33126z;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.e(this.f33118r.f33101w == 0 ? B7.e.f1481m : B7.e.f1482n);
    }

    @Override // com.google.android.material.timepicker.j
    public void b() {
        this.f33117q.setVisibility(0);
        e(this.f33118r.f33100v);
    }

    @Override // com.google.android.material.timepicker.j
    public void c() {
        View focusedChild = this.f33117q.getFocusedChild();
        if (focusedChild != null) {
            p.g(focusedChild, false);
        }
        this.f33117q.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void e(int i10) {
        this.f33118r.f33100v = i10;
        this.f33121u.setChecked(i10 == 12);
        this.f33122v.setChecked(i10 == 10);
        m();
    }

    public void g() {
        this.f33121u.setChecked(false);
        this.f33122v.setChecked(false);
    }

    public void h() {
        f();
        k(this.f33118r);
        this.f33123w.a();
    }

    @Override // com.google.android.material.timepicker.j
    public void invalidate() {
        k(this.f33118r);
    }

    public void j() {
        this.f33121u.setChecked(this.f33118r.f33100v == 12);
        this.f33122v.setChecked(this.f33118r.f33100v == 10);
    }
}
