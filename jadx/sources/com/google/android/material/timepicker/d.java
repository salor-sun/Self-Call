package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h;
import com.google.android.material.button.MaterialButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends DialogInterfaceOnCancelListenerC1792h implements TimePickerView.d {

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private TimePickerView f33060N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private ViewStub f33061O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private i f33062P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private m f33063Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private j f33064R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private int f33065S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private int f33066T0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private CharSequence f33068V0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private CharSequence f33070X0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private CharSequence f33072Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private MaterialButton f33073a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private Button f33074b1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private h f33076d1;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private final Set f33056J0 = new LinkedHashSet();

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private final Set f33057K0 = new LinkedHashSet();

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private final Set f33058L0 = new LinkedHashSet();

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private final Set f33059M0 = new LinkedHashSet();

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private int f33067U0 = 0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private int f33069W0 = 0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private int f33071Y0 = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f33075c1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private int f33077e1 = 0;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = d.this.f33056J0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            d.this.Z1();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = d.this.f33057K0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            d.this.Z1();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = d.this;
            dVar.f33075c1 = dVar.f33075c1 == 0 ? 1 : 0;
            d dVar2 = d.this;
            dVar2.F2(dVar2.f33073a1);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.d$d, reason: collision with other inner class name */
    public static final class C0429d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f33082b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f33084d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CharSequence f33086f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f33088h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private h f33081a = new h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f33083c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f33085e = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f33087g = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f33089i = 0;

        public d j() {
            return d.C2(this);
        }

        public C0429d k(int i10) {
            this.f33081a.i(i10);
            return this;
        }

        public C0429d l(int i10) {
            this.f33082b = Integer.valueOf(i10);
            return this;
        }

        public C0429d m(int i10) {
            this.f33081a.j(i10);
            return this;
        }

        public C0429d n(CharSequence charSequence) {
            this.f33088h = charSequence;
            return this;
        }

        public C0429d o(CharSequence charSequence) {
            this.f33086f = charSequence;
            return this;
        }

        public C0429d p(int i10) {
            h hVar = this.f33081a;
            int i11 = hVar.f33098t;
            int i12 = hVar.f33099u;
            h hVar2 = new h(i10);
            this.f33081a = hVar2;
            hVar2.j(i12);
            this.f33081a.i(i11);
            return this;
        }

        public C0429d q(CharSequence charSequence) {
            this.f33084d = charSequence;
            return this;
        }
    }

    private int A2() {
        int i10 = this.f33077e1;
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValueA = Q7.b.a(H1(), B7.a.f1297J);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    private j B2(int i10, TimePickerView timePickerView, ViewStub viewStub) {
        if (i10 != 0) {
            if (this.f33063Q0 == null) {
                this.f33063Q0 = new m((LinearLayout) viewStub.inflate(), this.f33076d1);
            }
            this.f33063Q0.g();
            return this.f33063Q0;
        }
        i iVar = this.f33062P0;
        if (iVar == null) {
            iVar = new i(timePickerView, this.f33076d1);
        }
        this.f33062P0 = iVar;
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d C2(C0429d c0429d) {
        d dVar = new d();
        Bundle bundle = new Bundle();
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", c0429d.f33081a);
        if (c0429d.f33082b != null) {
            bundle.putInt("TIME_PICKER_INPUT_MODE", c0429d.f33082b.intValue());
        }
        bundle.putInt("TIME_PICKER_TITLE_RES", c0429d.f33083c);
        if (c0429d.f33084d != null) {
            bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", c0429d.f33084d);
        }
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", c0429d.f33085e);
        if (c0429d.f33086f != null) {
            bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", c0429d.f33086f);
        }
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", c0429d.f33087g);
        if (c0429d.f33088h != null) {
            bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", c0429d.f33088h);
        }
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", c0429d.f33089i);
        dVar.N1(bundle);
        return dVar;
    }

    private void D2(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        h hVar = (h) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.f33076d1 = hVar;
        if (hVar == null) {
            this.f33076d1 = new h();
        }
        this.f33075c1 = bundle.getInt("TIME_PICKER_INPUT_MODE", this.f33076d1.f33097s != 1 ? 0 : 1);
        this.f33067U0 = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.f33068V0 = bundle.getCharSequence("TIME_PICKER_TITLE_TEXT");
        this.f33069W0 = bundle.getInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
        this.f33070X0 = bundle.getCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT");
        this.f33071Y0 = bundle.getInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
        this.f33072Z0 = bundle.getCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT");
        this.f33077e1 = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
    }

    private void E2() {
        Button button = this.f33074b1;
        if (button != null) {
            button.setVisibility(d2() ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F2(MaterialButton materialButton) {
        if (materialButton == null || this.f33060N0 == null || this.f33061O0 == null) {
            return;
        }
        j jVar = this.f33064R0;
        if (jVar != null) {
            jVar.c();
        }
        j jVarB2 = B2(this.f33075c1, this.f33060N0, this.f33061O0);
        this.f33064R0 = jVarB2;
        jVarB2.b();
        this.f33064R0.invalidate();
        Pair pairX2 = x2(this.f33075c1);
        materialButton.setIconResource(((Integer) pairX2.first).intValue());
        materialButton.setContentDescription(b0().getString(((Integer) pairX2.second).intValue()));
        materialButton.sendAccessibilityEvent(4);
    }

    public static /* synthetic */ void n2(d dVar) {
        j jVar = dVar.f33064R0;
        if (jVar instanceof m) {
            ((m) jVar).j();
        }
    }

    private Pair x2(int i10) {
        if (i10 == 0) {
            return new Pair(Integer.valueOf(this.f33065S0), Integer.valueOf(B7.i.f1560r));
        }
        if (i10 == 1) {
            return new Pair(Integer.valueOf(this.f33066T0), Integer.valueOf(B7.i.f1557o));
        }
        throw new IllegalArgumentException("no icon for mode: " + i10);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, androidx.fragment.app.i
    public void E0(Bundle bundle) {
        super.E0(bundle);
        if (bundle == null) {
            bundle = F();
        }
        D2(bundle);
    }

    @Override // androidx.fragment.app.i
    public final View I0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(B7.g.f1508k, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(B7.e.f1493y);
        this.f33060N0 = timePickerView;
        timePickerView.F(this);
        this.f33061O0 = (ViewStub) viewGroup2.findViewById(B7.e.f1489u);
        this.f33073a1 = (MaterialButton) viewGroup2.findViewById(B7.e.f1491w);
        TextView textView = (TextView) viewGroup2.findViewById(B7.e.f1475h);
        int i10 = this.f33067U0;
        if (i10 != 0) {
            textView.setText(i10);
        } else if (!TextUtils.isEmpty(this.f33068V0)) {
            textView.setText(this.f33068V0);
        }
        F2(this.f33073a1);
        Button button = (Button) viewGroup2.findViewById(B7.e.f1492x);
        button.setOnClickListener(new a());
        int i11 = this.f33069W0;
        if (i11 != 0) {
            button.setText(i11);
        } else if (!TextUtils.isEmpty(this.f33070X0)) {
            button.setText(this.f33070X0);
        }
        Button button2 = (Button) viewGroup2.findViewById(B7.e.f1490v);
        this.f33074b1 = button2;
        button2.setOnClickListener(new b());
        int i12 = this.f33071Y0;
        if (i12 != 0) {
            this.f33074b1.setText(i12);
        } else if (!TextUtils.isEmpty(this.f33072Z0)) {
            this.f33074b1.setText(this.f33072Z0);
        }
        E2();
        this.f33073a1.setOnClickListener(new c());
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, androidx.fragment.app.i
    public void L0() {
        super.L0();
        this.f33064R0 = null;
        this.f33062P0 = null;
        this.f33063Q0 = null;
        TimePickerView timePickerView = this.f33060N0;
        if (timePickerView != null) {
            timePickerView.F(null);
            this.f33060N0 = null;
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, androidx.fragment.app.i
    public void a1(Bundle bundle) {
        super.a1(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.f33076d1);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.f33075c1);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f33067U0);
        bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", this.f33068V0);
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", this.f33069W0);
        bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", this.f33070X0);
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", this.f33071Y0);
        bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", this.f33072Z0);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.f33077e1);
    }

    @Override // androidx.fragment.app.i
    public void d1(View view, Bundle bundle) {
        super.d1(view, bundle);
        if (this.f33064R0 instanceof m) {
            view.postDelayed(new Runnable() { // from class: com.google.android.material.timepicker.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.n2(this.f33055q);
                }
            }, 100L);
        }
    }

    @Override // com.google.android.material.timepicker.TimePickerView.d
    public void e() {
        this.f33075c1 = 1;
        F2(this.f33073a1);
        this.f33063Q0.j();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h
    public final Dialog e2(Bundle bundle) {
        Dialog dialog = new Dialog(H1(), A2());
        Context context = dialog.getContext();
        T7.g gVar = new T7.g(context, null, B7.a.f1296I, B7.j.f1591w);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, B7.k.f1967o4, B7.a.f1296I, B7.j.f1591w);
        this.f33066T0 = typedArrayObtainStyledAttributes.getResourceId(B7.k.f1985q4, 0);
        this.f33065S0 = typedArrayObtainStyledAttributes.getResourceId(B7.k.f1994r4, 0);
        int color = typedArrayObtainStyledAttributes.getColor(B7.k.f1976p4, 0);
        typedArrayObtainStyledAttributes.recycle();
        gVar.L(context);
        gVar.W(ColorStateList.valueOf(color));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(gVar);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        gVar.V(AbstractC1735a0.u(window.getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f33058L0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f33059M0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    public boolean v2(DialogInterface.OnDismissListener onDismissListener) {
        return this.f33059M0.add(onDismissListener);
    }

    public boolean w2(View.OnClickListener onClickListener) {
        return this.f33056J0.add(onClickListener);
    }

    public int y2() {
        return this.f33076d1.f33098t % 24;
    }

    public int z2() {
        return this.f33076d1.f33099u;
    }
}
