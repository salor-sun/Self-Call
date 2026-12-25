package com.reactcommunity.rndatetimepicker;

import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.TimePicker;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
abstract class f extends TimePickerDialog {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TimePicker f33274q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f33275r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private u f33276s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final TimePickerDialog.OnTimeSetListener f33277t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f33278u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f33279v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Context f33280w;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f33281q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ TimePicker f33282r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f33283s;

        a(int i10, TimePicker timePicker, int i11) {
            this.f33281q = i10;
            this.f33282r = timePicker;
            this.f33283s = i11;
        }

        private void a() {
            this.f33282r.setHour(this.f33283s);
            this.f33282r.setMinute(this.f33281q);
        }

        private void b() {
            View viewFindFocus = this.f33282r.findFocus();
            if (!(viewFindFocus instanceof EditText)) {
                Log.e("RN-datetimepicker", "could not set selection on time picker, this is a known issue on some Huawei devices");
            } else {
                EditText editText = (EditText) viewFindFocus;
                editText.setSelection(editText.getText().length());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!f.this.i()) {
                a();
            } else if (this.f33281q > 5) {
                a();
                b();
            }
        }
    }

    public f(Context context, TimePickerDialog.OnTimeSetListener onTimeSetListener, int i10, int i11, int i12, boolean z10, u uVar) {
        super(context, onTimeSetListener, i10, i11, z10);
        this.f33278u = new Handler();
        this.f33275r = i12;
        this.f33277t = onTimeSetListener;
        this.f33276s = uVar;
        this.f33280w = context;
    }

    private void b(String str) {
        if (f()) {
            throw new RuntimeException(str);
        }
    }

    private void c(TimePicker timePicker, int i10, int i11) {
        b("spinner never needs to be corrected because wrong values are not offered to user (both in scrolling and textInput mode)!");
        a aVar = new a(i11, timePicker, i10);
        this.f33279v = aVar;
        this.f33278u.postDelayed(aVar, 500L);
    }

    private int d() {
        return e(this.f33274q.getCurrentMinute().intValue());
    }

    private int e(int i10) {
        return f() ? i10 * this.f33275r : i10;
    }

    private boolean f() {
        return this.f33276s == u.SPINNER;
    }

    public static boolean g(int i10) {
        return i10 >= 1 && i10 <= 30 && 60 % i10 == 0;
    }

    private boolean h(int i10) {
        b("minutesNeedCorrection is not intended to be used with spinner, spinner won't allow picking invalid values");
        return m() && i10 != l(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        View viewFindViewById = findViewById(this.f33280w.getResources().getIdentifier("input_mode", "id", "android"));
        return viewFindViewById != null && viewFindViewById.hasFocus();
    }

    private void j() {
        NumberPicker numberPicker = (NumberPicker) findViewById(this.f33280w.getResources().getIdentifier("minute", "id", "android"));
        numberPicker.setMinValue(0);
        numberPicker.setMaxValue((60 / this.f33275r) - 1);
        ArrayList arrayList = new ArrayList(60 / this.f33275r);
        int i10 = 0;
        while (i10 < 60) {
            arrayList.add(String.format("%02d", Integer.valueOf(i10)));
            i10 += this.f33275r;
        }
        numberPicker.setDisplayedValues((String[]) arrayList.toArray(new String[0]));
    }

    private void k() {
        TimePicker timePicker = this.f33274q;
        if (timePicker == null) {
            Log.e("RN-datetimepicker", "time picker was null");
            return;
        }
        int iIntValue = timePicker.getCurrentMinute().intValue();
        if (!f()) {
            this.f33274q.setCurrentMinute(Integer.valueOf(l(iIntValue)));
        } else {
            j();
            this.f33274q.setCurrentMinute(Integer.valueOf(l(iIntValue) / this.f33275r));
        }
    }

    private int l(int i10) {
        int iRound = Math.round(i10 / this.f33275r);
        int i11 = this.f33275r;
        int i12 = iRound * i11;
        return i12 == 60 ? i12 - i11 : i12;
    }

    private boolean m() {
        return this.f33275r != 1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f33274q = (TimePicker) findViewById(this.f33280w.getResources().getIdentifier("timePicker", "id", "android"));
        if (m()) {
            k();
        }
    }

    @Override // android.app.TimePickerDialog, android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        boolean z10 = m() || f();
        TimePicker timePicker = this.f33274q;
        if (timePicker == null || i10 != -1 || !z10) {
            super.onClick(dialogInterface, i10);
            return;
        }
        timePicker.clearFocus();
        int iIntValue = this.f33274q.getCurrentHour().intValue();
        int iD = d();
        if (m()) {
            iD = l(iD);
        }
        TimePickerDialog.OnTimeSetListener onTimeSetListener = this.f33277t;
        if (onTimeSetListener != null) {
            onTimeSetListener.onTimeSet(this.f33274q, iIntValue, iD);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f33278u.removeCallbacks(this.f33279v);
        super.onDetachedFromWindow();
    }

    @Override // android.app.TimePickerDialog, android.widget.TimePicker.OnTimeChangedListener
    public void onTimeChanged(TimePicker timePicker, int i10, int i11) {
        int iE = e(i11);
        this.f33278u.removeCallbacks(this.f33279v);
        if (f() || !h(iE)) {
            super.onTimeChanged(timePicker, i10, i11);
        } else {
            c(timePicker, i10, l(iE));
        }
    }

    @Override // android.app.TimePickerDialog
    public void updateTime(int i10, int i11) {
        if (!m()) {
            super.updateTime(i10, i11);
        } else if (f()) {
            super.updateTime(i10, l(d()) / this.f33275r);
        } else {
            super.updateTime(i10, l(i11));
        }
    }

    public f(Context context, int i10, TimePickerDialog.OnTimeSetListener onTimeSetListener, int i11, int i12, int i13, boolean z10, u uVar) {
        super(context, i10, onTimeSetListener, i11, i12, z10);
        this.f33278u = new Handler();
        this.f33275r = i13;
        this.f33277t = onTimeSetListener;
        this.f33276s = uVar;
        this.f33280w = context;
    }
}
