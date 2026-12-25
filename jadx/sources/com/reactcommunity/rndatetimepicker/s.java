package com.reactcommunity.rndatetimepicker;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.View;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f33310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Promise f33311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.fragment.app.q f33312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReactApplicationContext f33313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.material.timepicker.d f33315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.material.timepicker.d.C0429d f33316g;

    private final class a implements View.OnClickListener, DialogInterface.OnDismissListener {
        public a() {
        }

        private final Calendar a() {
            h hVar = new h(s.this.f33310a);
            Calendar calendar = Calendar.getInstance(b.j(s.this.f33310a));
            int iF = hVar.f();
            int iD = hVar.d();
            int iA = hVar.a();
            com.google.android.material.timepicker.d dVar = s.this.f33315f;
            p026bb.n.d(dVar);
            int iY2 = dVar.y2();
            com.google.android.material.timepicker.d dVar2 = s.this.f33315f;
            p026bb.n.d(dVar2);
            calendar.set(iF, iD, iA, iY2, dVar2.z2(), 0);
            calendar.set(14, 0);
            p026bb.n.d(calendar);
            return calendar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p026bb.n.g(view, "v");
            if (s.this.f33314e || !s.this.f33313d.hasActiveReactInstance()) {
                return;
            }
            Calendar calendarA = a();
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "dateSetAction");
            writableNativeMap.putDouble("timestamp", calendarA.getTimeInMillis());
            writableNativeMap.putDouble("utcOffset", (((double) calendarA.getTimeZone().getOffset(calendarA.getTimeInMillis())) / ((double) 1000)) / ((double) 60));
            s.this.f33311b.resolve(writableNativeMap);
            s.this.f33314e = true;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            p026bb.n.g(dialogInterface, "dialog");
            if (s.this.f33314e || !s.this.f33313d.hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "dismissedAction");
            s.this.f33311b.resolve(writableNativeMap);
            s.this.f33314e = true;
        }
    }

    public s(Bundle bundle, Promise promise, androidx.fragment.app.q qVar, ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(bundle, "args");
        p026bb.n.g(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        p026bb.n.g(qVar, "fragmentManager");
        p026bb.n.g(reactApplicationContext, "reactContext");
        this.f33310a = bundle;
        this.f33311b = promise;
        this.f33312c = qVar;
        this.f33313d = reactApplicationContext;
        this.f33316g = new com.google.android.material.timepicker.d.C0429d();
    }

    private final void g() {
        a aVar = new a();
        com.google.android.material.timepicker.d dVar = this.f33315f;
        p026bb.n.d(dVar);
        dVar.w2(aVar);
        com.google.android.material.timepicker.d dVar2 = this.f33315f;
        p026bb.n.d(dVar2);
        dVar2.v2(aVar);
    }

    private final void h() {
        k();
        n();
        l();
        j();
        m();
        this.f33315f = this.f33316g.j();
    }

    private final void j() {
        Bundle bundle = this.f33310a.getBundle("dialogButtons");
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("negative");
        Bundle bundle3 = bundle.getBundle("positive");
        if (bundle2 != null) {
            this.f33316g.n(bundle2.getString("label"));
        }
        if (bundle3 != null) {
            this.f33316g.o(bundle3.getString("label"));
        }
    }

    private final void k() {
        h hVar = new h(this.f33310a);
        this.f33316g.k(hVar.b()).m(hVar.c());
    }

    private final void l() {
        String string = this.f33310a.getString("initialInputMode");
        if (string == null || string.length() == 0) {
            this.f33316g.l(0);
            return;
        }
        String string2 = this.f33310a.getString("initialInputMode");
        p026bb.n.d(string2);
        String upperCase = string2.toUpperCase(Locale.ROOT);
        p026bb.n.f(upperCase, "toUpperCase(...)");
        if (r.valueOf(upperCase) == r.KEYBOARD) {
            this.f33316g.l(1);
        } else {
            this.f33316g.l(0);
        }
    }

    private final void m() {
        if (this.f33310a.getBoolean("is24Hour")) {
            this.f33316g.p(1);
        } else if (DateFormat.is24HourFormat(this.f33313d)) {
            this.f33316g.p(1);
        } else {
            this.f33316g.p(0);
        }
    }

    private final void n() {
        String string = this.f33310a.getString("title");
        if (string == null || string.length() == 0) {
            return;
        }
        this.f33316g.q(this.f33310a.getString("title"));
    }

    private final void o() {
        com.google.android.material.timepicker.d dVar = this.f33315f;
        p026bb.n.d(dVar);
        dVar.m2(this.f33312c, "RNCMaterialTimePicker");
    }

    public final void i() {
        h();
        g();
        o();
    }
}
