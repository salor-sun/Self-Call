package com.google.android.material.timepicker;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final Chip f33040N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final Chip f33041O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final ClockHandView f33042P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final ClockFaceView f33043Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final MaterialButtonToggleGroup f33044R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final View.OnClickListener f33045S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private e f33046T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private f f33047U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private d f33048V;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.f33047U != null) {
                TimePickerView.this.f33047U.e(((Integer) view.getTag(B7.e.f1457W)).intValue());
            }
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            d dVar = TimePickerView.this.f33048V;
            if (dVar == null) {
                return false;
            }
            dVar.e();
            return true;
        }
    }

    class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ GestureDetector f33051q;

        c(GestureDetector gestureDetector) {
            this.f33051q = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f33051q.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface d {
        void e();
    }

    interface e {
        void d(int i10);
    }

    interface f {
        void e(int i10);
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void I() {
        this.f33040N.setTag(B7.e.f1457W, 12);
        this.f33041O.setTag(B7.e.f1457W, 10);
        this.f33040N.setOnClickListener(this.f33045S);
        this.f33041O.setOnClickListener(this.f33045S);
        this.f33040N.setAccessibilityClassName("android.view.View");
        this.f33041O.setAccessibilityClassName("android.view.View");
    }

    private void K() {
        c cVar = new c(new GestureDetector(getContext(), new b()));
        this.f33040N.setOnTouchListener(cVar);
        this.f33041O.setOnTouchListener(cVar);
    }

    private void M(Chip chip, boolean z10) {
        chip.setChecked(z10);
        AbstractC1735a0.o0(chip, z10 ? 2 : 0);
    }

    public static /* synthetic */ void t(TimePickerView timePickerView, MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
        if (!z10) {
            timePickerView.getClass();
            return;
        }
        e eVar = timePickerView.f33046T;
        if (eVar != null) {
            eVar.d(i10 == B7.e.f1482n ? 1 : 0);
        }
    }

    void A(int i10) {
        this.f33043Q.K(i10);
    }

    public void B(float f10, boolean z10) {
        this.f33042P.q(f10, z10);
    }

    public void C(C1734a c1734a) {
        AbstractC1735a0.m0(this.f33040N, c1734a);
    }

    public void D(C1734a c1734a) {
        AbstractC1735a0.m0(this.f33041O, c1734a);
    }

    public void E(ClockHandView.b bVar) {
        this.f33042P.t(bVar);
    }

    void F(d dVar) {
        this.f33048V = dVar;
    }

    void G(e eVar) {
        this.f33046T = eVar;
    }

    void H(f fVar) {
        this.f33047U = fVar;
    }

    public void J(String[] strArr, int i10) {
        this.f33043Q.L(strArr, i10);
    }

    public void L() {
        this.f33044R.setVisibility(0);
    }

    public void N(int i10, int i11, int i12) {
        this.f33044R.e(i10 == 1 ? B7.e.f1482n : B7.e.f1481m);
        Locale locale = getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(i12));
        String str2 = String.format(locale, "%02d", Integer.valueOf(i11));
        if (!TextUtils.equals(this.f33040N.getText(), str)) {
            this.f33040N.setText(str);
        }
        if (TextUtils.equals(this.f33041O.getText(), str2)) {
            return;
        }
        this.f33041O.setText(str2);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.f33041O.sendAccessibilityEvent(8);
        }
    }

    public void w(ClockHandView.c cVar) {
        this.f33042P.b(cVar);
    }

    int x() {
        return this.f33043Q.G();
    }

    public void y(int i10) {
        M(this.f33040N, i10 == 12);
        M(this.f33041O, i10 == 10);
    }

    public void z(boolean z10) {
        this.f33042P.m(z10);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f33045S = new a();
        LayoutInflater.from(context).inflate(B7.g.f1507j, this);
        this.f33043Q = (ClockFaceView) findViewById(B7.e.f1478j);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(B7.e.f1483o);
        this.f33044R = materialButtonToggleGroup;
        materialButtonToggleGroup.b(new MaterialButtonToggleGroup.d() { // from class: com.google.android.material.timepicker.n
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.d
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i11, boolean z10) {
                TimePickerView.t(this.f33134a, materialButtonToggleGroup2, i11, z10);
            }
        });
        this.f33040N = (Chip) findViewById(B7.e.f1488t);
        this.f33041O = (Chip) findViewById(B7.e.f1485q);
        this.f33042P = (ClockHandView) findViewById(B7.e.f1479k);
        K();
        I();
    }
}
