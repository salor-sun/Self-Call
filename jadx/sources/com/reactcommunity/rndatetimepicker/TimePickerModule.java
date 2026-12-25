package com.reactcommunity.rndatetimepicker;

import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.TimePicker;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = "RNCTimePicker")
public class TimePickerModule extends NativeModuleTimePickerSpec {
    public static final String NAME = "RNCTimePicker";

    private class a implements TimePickerDialog.OnTimeSetListener, DialogInterface.OnDismissListener, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Promise f33254q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Bundle f33255r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f33256s = false;

        public a(Promise promise, Bundle bundle) {
            this.f33254q = promise;
            this.f33255r = bundle;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f33256s || !TimePickerModule.this.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "neutralButtonAction");
            this.f33254q.resolve(writableNativeMap);
            this.f33256s = true;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (this.f33256s || !TimePickerModule.this.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "dismissedAction");
            this.f33254q.resolve(writableNativeMap);
            this.f33256s = true;
        }

        @Override // android.app.TimePickerDialog.OnTimeSetListener
        public void onTimeSet(TimePicker timePicker, int i10, int i11) {
            if (this.f33256s || !TimePickerModule.this.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            h hVar = new h(this.f33255r);
            Calendar calendar = Calendar.getInstance(b.j(this.f33255r));
            calendar.set(hVar.f(), hVar.d(), hVar.a(), i10, i11, 0);
            calendar.set(14, 0);
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "timeSetAction");
            writableNativeMap.putDouble("timestamp", calendar.getTimeInMillis());
            writableNativeMap.putDouble("utcOffset", (calendar.getTimeZone().getOffset(calendar.getTimeInMillis()) / 1000) / 60);
            this.f33254q.resolve(writableNativeMap);
            this.f33256s = true;
        }
    }

    public TimePickerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$open$0(androidx.fragment.app.q qVar, ReadableMap readableMap, Promise promise) {
        t tVar = (t) qVar.h0("RNCTimePicker");
        Bundle bundleD = b.d(readableMap);
        if (tVar != null) {
            tVar.s2(bundleD);
            return;
        }
        t tVar2 = new t();
        tVar2.N1(bundleD);
        a aVar = new a(promise, bundleD);
        tVar2.p2(aVar);
        tVar2.r2(aVar);
        tVar2.q2(aVar);
        tVar2.m2(qVar, "RNCTimePicker");
    }

    @Override // com.reactcommunity.rndatetimepicker.NativeModuleTimePickerSpec
    @ReactMethod
    public void dismiss(Promise promise) {
        b.e((androidx.fragment.app.j) getCurrentActivity(), "RNCTimePicker", promise);
    }

    @Override // com.reactcommunity.rndatetimepicker.NativeModuleTimePickerSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCTimePicker";
    }

    @Override // com.reactcommunity.rndatetimepicker.NativeModuleTimePickerSpec
    @ReactMethod
    public void open(final ReadableMap readableMap, final Promise promise) {
        androidx.fragment.app.j jVar = (androidx.fragment.app.j) getCurrentActivity();
        if (jVar == null) {
            promise.reject("E_NO_ACTIVITY", "Tried to open a TimePicker dialog while not attached to an Activity");
        } else {
            final androidx.fragment.app.q qVarH0 = jVar.h0();
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.reactcommunity.rndatetimepicker.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f33325q.lambda$open$0(qVarH0, readableMap, promise);
                }
            });
        }
    }
}
