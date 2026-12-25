package com.reactcommunity.rndatetimepicker;

import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.format.DateFormat;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h;

/* JADX INFO: loaded from: classes2.dex */
public class t extends DialogInterfaceOnCancelListenerC1792h {

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private TimePickerDialog f33318J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private TimePickerDialog.OnTimeSetListener f33319K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private DialogInterface.OnDismissListener f33320L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private DialogInterface.OnClickListener f33321M0;

    private TimePickerDialog n2(Bundle bundle) {
        androidx.fragment.app.j jVarB = B();
        TimePickerDialog timePickerDialogO2 = o2(bundle, jVarB, this.f33319K0);
        if (bundle != null) {
            b.o(bundle, timePickerDialogO2, this.f33321M0);
            if (jVarB != null) {
                timePickerDialogO2.setOnShowListener(b.n(jVarB, timePickerDialogO2, bundle, b.i(bundle) == u.SPINNER));
            }
        }
        return timePickerDialogO2;
    }

    static TimePickerDialog o2(Bundle bundle, Context context, TimePickerDialog.OnTimeSetListener onTimeSetListener) {
        h hVar = new h(bundle);
        int iB = hVar.b();
        int iC = hVar.c();
        boolean zIs24HourFormat = DateFormat.is24HourFormat(context);
        if (bundle != null) {
            zIs24HourFormat = bundle.getBoolean("is24Hour", DateFormat.is24HourFormat(context));
        }
        boolean z10 = zIs24HourFormat;
        int i10 = (bundle == null || !f.g(bundle.getInt("minuteInterval"))) ? 1 : bundle.getInt("minuteInterval");
        u uVarI = b.i(bundle);
        return uVarI == u.SPINNER ? new p(context, g.f33286b, onTimeSetListener, iB, iC, i10, z10, uVarI) : new p(context, onTimeSetListener, iB, iC, i10, z10, uVarI);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h
    public Dialog e2(Bundle bundle) {
        TimePickerDialog timePickerDialogN2 = n2(F());
        this.f33318J0 = timePickerDialogN2;
        return timePickerDialogN2;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f33320L0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public void p2(DialogInterface.OnDismissListener onDismissListener) {
        this.f33320L0 = onDismissListener;
    }

    void q2(DialogInterface.OnClickListener onClickListener) {
        this.f33321M0 = onClickListener;
    }

    public void r2(TimePickerDialog.OnTimeSetListener onTimeSetListener) {
        this.f33319K0 = onTimeSetListener;
    }

    public void s2(Bundle bundle) {
        h hVar = new h(bundle);
        this.f33318J0.updateTime(hVar.b(), hVar.c());
    }
}
