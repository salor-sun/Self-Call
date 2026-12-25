package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.D0;
import androidx.core.view.H;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class r<S> extends DialogInterfaceOnCancelListenerC1792h {

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    static final Object f32380m1 = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    static final Object f32381n1 = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    static final Object f32382o1 = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private final LinkedHashSet f32383J0 = new LinkedHashSet();

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private final LinkedHashSet f32384K0 = new LinkedHashSet();

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private final LinkedHashSet f32385L0 = new LinkedHashSet();

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private final LinkedHashSet f32386M0 = new LinkedHashSet();

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private int f32387N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private j f32388O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private y f32389P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private C2292a f32390Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private p f32391R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private int f32392S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private CharSequence f32393T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private boolean f32394U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private int f32395V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private int f32396W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private CharSequence f32397X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private int f32398Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private CharSequence f32399Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f32400a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private CharSequence f32401b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f32402c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private CharSequence f32403d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private TextView f32404e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private TextView f32405f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private CheckableImageButton f32406g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private T7.g f32407h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Button f32408i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private boolean f32409j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private CharSequence f32410k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private CharSequence f32411l1;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = r.this.f32383J0.iterator();
            while (it.hasNext()) {
                ((s) it.next()).a(r.this.B2());
            }
            r.this.Z1();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = r.this.f32384K0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            r.this.Z1();
        }
    }

    class c implements H {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f32414q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ View f32415r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f32416s;

        c(int i10, View view, int i11) {
            this.f32414q = i10;
            this.f32415r = view;
            this.f32416s = i11;
        }

        @Override // androidx.core.view.H
        public D0 a(View view, D0 d10) {
            int i10 = d10.f(D0.n.h()).f18410b;
            if (this.f32414q >= 0) {
                this.f32415r.getLayoutParams().height = this.f32414q + i10;
                View view2 = this.f32415r;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f32415r;
            view3.setPadding(view3.getPaddingLeft(), this.f32416s + i10, this.f32415r.getPaddingRight(), this.f32415r.getPaddingBottom());
            return d10;
        }
    }

    class d extends x {
        d() {
        }

        @Override // com.google.android.material.datepicker.x
        public void a() {
            r.this.f32408i1.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.x
        public void b(Object obj) {
            r rVar = r.this;
            rVar.K2(rVar.z2());
            r.this.f32408i1.setEnabled(r.this.w2().H());
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j f32419a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        C2292a f32421c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f32420b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f32422d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f32423e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f32424f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        CharSequence f32425g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f32426h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        CharSequence f32427i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f32428j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f32429k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f32430l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        CharSequence f32431m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f32432n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f32433o = 0;

        private e(j jVar) {
            this.f32419a = jVar;
        }

        private u b() {
            if (!this.f32419a.I().isEmpty()) {
                u uVarG = u.g(((Long) this.f32419a.I().iterator().next()).longValue());
                if (d(uVarG, this.f32421c)) {
                    return uVarG;
                }
            }
            u uVarH = u.h();
            return d(uVarH, this.f32421c) ? uVarH : this.f32421c.l();
        }

        public static e c() {
            return new e(new z());
        }

        private static boolean d(u uVar, C2292a c2292a) {
            return uVar.compareTo(c2292a.l()) >= 0 && uVar.compareTo(c2292a.h()) <= 0;
        }

        public r a() {
            if (this.f32421c == null) {
                this.f32421c = new C2292a.b().a();
            }
            if (this.f32422d == 0) {
                this.f32422d = this.f32419a.n();
            }
            Object obj = this.f32432n;
            if (obj != null) {
                this.f32419a.C(obj);
            }
            if (this.f32421c.k() == null) {
                this.f32421c.t(b());
            }
            return r.H2(this);
        }

        public e e(C2292a c2292a) {
            this.f32421c = c2292a;
            return this;
        }

        public e f(int i10) {
            this.f32433o = i10;
            return this;
        }

        public e g(CharSequence charSequence) {
            this.f32429k = charSequence;
            this.f32428j = 0;
            return this;
        }

        public e h(CharSequence charSequence) {
            this.f32425g = charSequence;
            this.f32424f = 0;
            return this;
        }

        public e i(Object obj) {
            this.f32432n = obj;
            return this;
        }

        public e j(int i10) {
            this.f32420b = i10;
            return this;
        }

        public e k(CharSequence charSequence) {
            this.f32423e = charSequence;
            this.f32422d = 0;
            return this;
        }
    }

    private static int A2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(B7.c.f1377V);
        int i10 = u.h().f32441t;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(B7.c.f1379X) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(B7.c.f1383a0));
    }

    private int C2(Context context) {
        int i10 = this.f32387N0;
        return i10 != 0 ? i10 : w2().q(context);
    }

    private void D2(Context context) {
        this.f32406g1.setTag(f32382o1);
        this.f32406g1.setImageDrawable(u2(context));
        this.f32406g1.setChecked(this.f32395V0 != 0);
        AbstractC1735a0.m0(this.f32406g1, null);
        M2(this.f32406g1);
        this.f32406g1.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.n2(this.f32379q, view);
            }
        });
    }

    static boolean E2(Context context) {
        return I2(context, R.attr.windowFullscreen);
    }

    private boolean F2() {
        return b0().getConfiguration().orientation == 2;
    }

    static boolean G2(Context context) {
        return I2(context, B7.a.f1310W);
    }

    static r H2(e eVar) {
        r rVar = new r();
        Bundle bundle = new Bundle();
        bundle.putInt("OVERRIDE_THEME_RES_ID", eVar.f32420b);
        bundle.putParcelable("DATE_SELECTOR_KEY", eVar.f32419a);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", eVar.f32421c);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", eVar.f32422d);
        bundle.putCharSequence("TITLE_TEXT_KEY", eVar.f32423e);
        bundle.putInt("INPUT_MODE_KEY", eVar.f32433o);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", eVar.f32424f);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", eVar.f32425g);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", eVar.f32426h);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", eVar.f32427i);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", eVar.f32428j);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", eVar.f32429k);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", eVar.f32430l);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", eVar.f32431m);
        rVar.N1(bundle);
        return rVar;
    }

    static boolean I2(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Q7.b.d(context, B7.a.f1292E, p.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    private void J2() {
        int iC2 = C2(H1());
        p pVarO2 = p.o2(w2(), iC2, this.f32390Q0, null);
        this.f32391R0 = pVarO2;
        y yVarY1 = pVarO2;
        if (this.f32395V0 == 1) {
            yVarY1 = t.Y1(w2(), iC2, this.f32390Q0);
        }
        this.f32389P0 = yVarY1;
        L2();
        K2(z2());
        androidx.fragment.app.x xVarM = G().m();
        xVarM.n(B7.e.f1443I, this.f32389P0);
        xVarM.i();
        this.f32389P0.W1(new d());
    }

    private void L2() {
        this.f32404e1.setText((this.f32395V0 == 1 && F2()) ? this.f32411l1 : this.f32410k1);
    }

    private void M2(CheckableImageButton checkableImageButton) {
        this.f32406g1.setContentDescription(this.f32395V0 == 1 ? checkableImageButton.getContext().getString(B7.i.f1537R) : checkableImageButton.getContext().getString(B7.i.f1539T));
    }

    public static /* synthetic */ void n2(r rVar, View view) {
        rVar.f32408i1.setEnabled(rVar.w2().H());
        rVar.f32406g1.toggle();
        rVar.f32395V0 = rVar.f32395V0 == 1 ? 0 : 1;
        rVar.M2(rVar.f32406g1);
        rVar.J2();
    }

    private static Drawable u2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, p113i.a.b(context, B7.d.f1425b));
        stateListDrawable.addState(new int[0], p113i.a.b(context, B7.d.f1426c));
        return stateListDrawable;
    }

    private void v2(Window window) {
        if (this.f32409j1) {
            return;
        }
        View viewFindViewById = I1().findViewById(B7.e.f1473g);
        com.google.android.material.internal.c.a(window, true, com.google.android.material.internal.p.d(viewFindViewById), null);
        AbstractC1735a0.A0(viewFindViewById, new c(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.f32409j1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j w2() {
        if (this.f32388O0 == null) {
            this.f32388O0 = (j) F().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f32388O0;
    }

    private static CharSequence x2(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    private String y2() {
        return w2().p(H1());
    }

    public final Object B2() {
        return w2().L();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, androidx.fragment.app.i
    public final void E0(Bundle bundle) {
        super.E0(bundle);
        if (bundle == null) {
            bundle = F();
        }
        this.f32387N0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f32388O0 = (j) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f32390Q0 = (C2292a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        android.support.v4.media.session.b.a(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f32392S0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f32393T0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f32395V0 = bundle.getInt("INPUT_MODE_KEY");
        this.f32396W0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f32397X0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f32398Y0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f32399Z0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f32400a1 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f32401b1 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f32402c1 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f32403d1 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f32393T0;
        if (text == null) {
            text = H1().getResources().getText(this.f32392S0);
        }
        this.f32410k1 = text;
        this.f32411l1 = x2(text);
    }

    @Override // androidx.fragment.app.i
    public final View I0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f32394U0 ? B7.g.f1517t : B7.g.f1516s, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f32394U0) {
            viewInflate.findViewById(B7.e.f1443I).setLayoutParams(new LinearLayout.LayoutParams(A2(context), -2));
        } else {
            viewInflate.findViewById(B7.e.f1444J).setLayoutParams(new LinearLayout.LayoutParams(A2(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(B7.e.f1447M);
        this.f32405f1 = textView;
        AbstractC1735a0.o0(textView, 1);
        this.f32406g1 = (CheckableImageButton) viewInflate.findViewById(B7.e.f1448N);
        this.f32404e1 = (TextView) viewInflate.findViewById(B7.e.f1450P);
        D2(context);
        this.f32408i1 = (Button) viewInflate.findViewById(B7.e.f1467d);
        if (w2().H()) {
            this.f32408i1.setEnabled(true);
        } else {
            this.f32408i1.setEnabled(false);
        }
        this.f32408i1.setTag(f32380m1);
        CharSequence charSequence = this.f32397X0;
        if (charSequence != null) {
            this.f32408i1.setText(charSequence);
        } else {
            int i10 = this.f32396W0;
            if (i10 != 0) {
                this.f32408i1.setText(i10);
            }
        }
        CharSequence charSequence2 = this.f32399Z0;
        if (charSequence2 != null) {
            this.f32408i1.setContentDescription(charSequence2);
        } else if (this.f32398Y0 != 0) {
            this.f32408i1.setContentDescription(H().getResources().getText(this.f32398Y0));
        }
        this.f32408i1.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(B7.e.f1461a);
        button.setTag(f32381n1);
        CharSequence charSequence3 = this.f32401b1;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.f32400a1;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.f32403d1;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f32402c1 != 0) {
            button.setContentDescription(H().getResources().getText(this.f32402c1));
        }
        button.setOnClickListener(new b());
        return viewInflate;
    }

    void K2(String str) {
        this.f32405f1.setContentDescription(y2());
        this.f32405f1.setText(str);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, androidx.fragment.app.i
    public final void a1(Bundle bundle) {
        super.a1(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f32387N0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f32388O0);
        C2292a.b bVar = new C2292a.b(this.f32390Q0);
        p pVar = this.f32391R0;
        u uVarJ2 = pVar == null ? null : pVar.j2();
        if (uVarJ2 != null) {
            bVar.c(uVarJ2.f32443v);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f32392S0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f32393T0);
        bundle.putInt("INPUT_MODE_KEY", this.f32395V0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f32396W0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f32397X0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f32398Y0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f32399Z0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f32400a1);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f32401b1);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f32402c1);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f32403d1);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, androidx.fragment.app.i
    public void b1() {
        super.b1();
        Window window = i2().getWindow();
        if (this.f32394U0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f32407h1);
            v2(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = b0().getDimensionPixelOffset(B7.c.f1381Z);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f32407h1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new K7.a(i2(), rect));
        }
        J2();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, androidx.fragment.app.i
    public void c1() {
        this.f32389P0.X1();
        super.c1();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h
    public final Dialog e2(Bundle bundle) {
        Dialog dialog = new Dialog(H1(), C2(H1()));
        Context context = dialog.getContext();
        this.f32394U0 = E2(context);
        this.f32407h1 = new T7.g(context, null, B7.a.f1292E, B7.j.f1590v);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, B7.k.f1984q3, B7.a.f1292E, B7.j.f1590v);
        int color = typedArrayObtainStyledAttributes.getColor(B7.k.f1993r3, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f32407h1.L(context);
        this.f32407h1.W(ColorStateList.valueOf(color));
        this.f32407h1.V(AbstractC1735a0.u(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f32385L0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f32386M0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) j0();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    public boolean s2(DialogInterface.OnDismissListener onDismissListener) {
        return this.f32386M0.add(onDismissListener);
    }

    public boolean t2(s sVar) {
        return this.f32383J0.add(sVar);
    }

    public String z2() {
        return w2().y(H());
    }
}
