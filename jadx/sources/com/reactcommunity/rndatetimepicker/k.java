package com.reactcommunity.rndatetimepicker;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class k extends DialogInterfaceOnCancelListenerC1792h {

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private DatePickerDialog f33292J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private DatePickerDialog.OnDateSetListener f33293K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private DialogInterface.OnDismissListener f33294L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private DialogInterface.OnClickListener f33295M0;

    public static /* synthetic */ void n2(Bundle bundle, long j10, long j11, DatePicker datePicker, DatePicker datePicker2, int i10, int i11, int i12) {
        Calendar calendar = Calendar.getInstance(b.j(bundle));
        calendar.set(i10, i11, i12, 0, 0, 0);
        calendar.setTimeInMillis(Math.min(Math.max(calendar.getTimeInMillis(), j10), j11));
        if (datePicker.getYear() == calendar.get(1) && datePicker.getMonth() == calendar.get(2) && datePicker.getDayOfMonth() == calendar.get(5)) {
            return;
        }
        datePicker.updateDate(calendar.get(1), calendar.get(2), calendar.get(5));
    }

    private DatePickerDialog o2(Bundle bundle) {
        final Bundle bundle2;
        androidx.fragment.app.j jVarB = B();
        DatePickerDialog datePickerDialogP2 = p2(bundle, jVarB, this.f33293K0);
        if (bundle != null) {
            b.o(bundle, datePickerDialogP2, this.f33295M0);
            if (jVarB != null) {
                datePickerDialogP2.setOnShowListener(b.n(jVarB, datePickerDialogP2, bundle, b.h(bundle) == l.SPINNER));
            }
        }
        final DatePicker datePicker = datePickerDialogP2.getDatePicker();
        final long jL = b.l(bundle);
        final long jK = b.k(bundle);
        if (bundle.containsKey("minimumDate")) {
            datePicker.setMinDate(jL);
        } else {
            datePicker.setMinDate(-2208988800001L);
        }
        if (bundle.containsKey("maximumDate")) {
            datePicker.setMaxDate(jK);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (bundle.containsKey("firstDayOfWeek")) {
            datePicker.setFirstDayOfWeek(bundle.getInt("firstDayOfWeek"));
        }
        if (i10 < 26 || !(bundle.containsKey("maximumDate") || bundle.containsKey("minimumDate"))) {
            bundle2 = bundle;
        } else {
            bundle2 = bundle;
            datePicker.setOnDateChangedListener(new DatePicker.OnDateChangedListener() { // from class: com.reactcommunity.rndatetimepicker.j
                @Override // android.widget.DatePicker.OnDateChangedListener
                public final void onDateChanged(DatePicker datePicker2, int i11, int i12, int i13) {
                    k.n2(bundle2, jL, jK, datePicker, datePicker2, i11, i12, i13);
                }
            });
        }
        if (bundle2.containsKey("testID")) {
            datePicker.setTag(bundle2.getString("testID"));
        }
        return datePickerDialogP2;
    }

    static DatePickerDialog p2(Bundle bundle, Context context, DatePickerDialog.OnDateSetListener onDateSetListener) {
        h hVar = new h(bundle);
        int iF = hVar.f();
        int iD = hVar.d();
        int iA = hVar.a();
        l lVarH = b.h(bundle);
        if (bundle != null && bundle.getString("display", null) != null) {
            lVarH = l.valueOf(bundle.getString("display").toUpperCase(Locale.US));
        }
        l lVar = lVarH;
        return lVar == l.SPINNER ? new o(context, g.f33285a, onDateSetListener, iF, iD, iA, lVar) : new o(context, onDateSetListener, iF, iD, iA, lVar);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h
    public Dialog e2(Bundle bundle) {
        DatePickerDialog datePickerDialogO2 = o2(F());
        this.f33292J0 = datePickerDialogO2;
        return datePickerDialogO2;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f33294L0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    void q2(DatePickerDialog.OnDateSetListener onDateSetListener) {
        this.f33293K0 = onDateSetListener;
    }

    void r2(DialogInterface.OnDismissListener onDismissListener) {
        this.f33294L0 = onDismissListener;
    }

    void s2(DialogInterface.OnClickListener onClickListener) {
        this.f33295M0 = onClickListener;
    }

    public void t2(Bundle bundle) {
        h hVar = new h(bundle);
        this.f33292J0.updateDate(hVar.f(), hVar.d(), hVar.a());
    }
}
