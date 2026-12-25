package com.reactcommunity.rndatetimepicker;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.DatePicker;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = "RNCDatePicker")
public class DatePickerModule extends NativeModuleDatePickerSpec {
    public static final String NAME = "RNCDatePicker";

    private class a implements DatePickerDialog.OnDateSetListener, DialogInterface.OnDismissListener, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Promise f33250q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Bundle f33251r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f33252s = false;

        public a(Promise promise, Bundle bundle) {
            this.f33250q = promise;
            this.f33251r = bundle;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f33252s || !DatePickerModule.this.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "neutralButtonAction");
            this.f33250q.resolve(writableNativeMap);
            this.f33252s = true;
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
            if (this.f33252s || !DatePickerModule.this.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            h hVar = new h(this.f33251r);
            Calendar calendar = Calendar.getInstance(b.j(this.f33251r));
            calendar.set(i10, i11, i12, hVar.b(), hVar.c(), 0);
            calendar.set(14, 0);
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "dateSetAction");
            writableNativeMap.putDouble("timestamp", calendar.getTimeInMillis());
            writableNativeMap.putDouble("utcOffset", (calendar.getTimeZone().getOffset(calendar.getTimeInMillis()) / 1000) / 60);
            this.f33250q.resolve(writableNativeMap);
            this.f33252s = true;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (this.f33252s || !DatePickerModule.this.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "dismissedAction");
            this.f33250q.resolve(writableNativeMap);
            this.f33252s = true;
        }
    }

    public DatePickerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$open$0(androidx.fragment.app.q qVar, ReadableMap readableMap, Promise promise) {
        k kVar = (k) qVar.h0("RNCDatePicker");
        Bundle bundleB = b.b(readableMap);
        if (kVar != null) {
            kVar.t2(bundleB);
            return;
        }
        k kVar2 = new k();
        kVar2.N1(bundleB);
        a aVar = new a(promise, bundleB);
        kVar2.r2(aVar);
        kVar2.q2(aVar);
        kVar2.s2(aVar);
        kVar2.m2(qVar, "RNCDatePicker");
    }

    @Override // com.reactcommunity.rndatetimepicker.NativeModuleDatePickerSpec
    @ReactMethod
    public void dismiss(Promise promise) {
        b.e((androidx.fragment.app.j) getCurrentActivity(), "RNCDatePicker", promise);
    }

    @Override // com.reactcommunity.rndatetimepicker.NativeModuleDatePickerSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCDatePicker";
    }

    @Override // com.reactcommunity.rndatetimepicker.NativeModuleDatePickerSpec
    @ReactMethod
    public void open(final ReadableMap readableMap, final Promise promise) {
        androidx.fragment.app.j jVar = (androidx.fragment.app.j) getCurrentActivity();
        if (jVar == null) {
            promise.reject("E_NO_ACTIVITY", "Tried to open a DatePicker dialog while not attached to an Activity");
        } else {
            final androidx.fragment.app.q qVarH0 = jVar.h0();
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.reactcommunity.rndatetimepicker.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f33262q.lambda$open$0(qVarH0, readableMap, promise);
                }
            });
        }
    }
}
