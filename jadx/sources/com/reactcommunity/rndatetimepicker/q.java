package com.reactcommunity.rndatetimepicker;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.material.datepicker.C2292a;
import com.google.android.material.datepicker.C2295d;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f33299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Promise f33300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.fragment.app.q f33301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReactApplicationContext f33302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.material.datepicker.r f33304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.material.datepicker.r.e f33305g;

    private final class a implements com.google.android.material.datepicker.s, DialogInterface.OnDismissListener {
        public a() {
        }

        private final Calendar b(long j10) {
            h hVar = new h(q.this.f33299a);
            Calendar calendar = Calendar.getInstance(b.j(q.this.f33299a));
            calendar.setTimeInMillis(j10);
            calendar.set(11, hVar.b());
            calendar.set(12, hVar.c());
            calendar.set(13, 0);
            calendar.set(14, 0);
            p026bb.n.d(calendar);
            return calendar;
        }

        @Override // com.google.android.material.datepicker.s
        public /* bridge */ /* synthetic */ void a(Object obj) {
            c(((Number) obj).longValue());
        }

        public void c(long j10) {
            if (q.this.f33303e || !q.this.f33302d.hasActiveReactInstance()) {
                return;
            }
            Calendar calendarB = b(j10);
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "dateSetAction");
            writableNativeMap.putDouble("timestamp", calendarB.getTimeInMillis());
            writableNativeMap.putDouble("utcOffset", (((double) calendarB.getTimeZone().getOffset(calendarB.getTimeInMillis())) / ((double) 1000)) / ((double) 60));
            q.this.f33300b.resolve(writableNativeMap);
            q.this.f33303e = true;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            p026bb.n.g(dialogInterface, "dialog");
            if (q.this.f33303e || !q.this.f33302d.hasActiveReactInstance()) {
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("action", "dismissedAction");
            q.this.f33300b.resolve(writableNativeMap);
            q.this.f33303e = true;
        }
    }

    public q(Bundle bundle, Promise promise, androidx.fragment.app.q qVar, ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(bundle, "args");
        p026bb.n.g(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        p026bb.n.g(qVar, "fragmentManager");
        p026bb.n.g(reactApplicationContext, "reactContext");
        this.f33299a = bundle;
        this.f33300b = promise;
        this.f33301c = qVar;
        this.f33302d = reactApplicationContext;
        com.google.android.material.datepicker.r.e eVarC = com.google.android.material.datepicker.r.e.c();
        p026bb.n.f(eVarC, "datePicker(...)");
        this.f33305g = eVarC;
    }

    private final void f() {
        a aVar = new a();
        com.google.android.material.datepicker.r rVar = this.f33304f;
        p026bb.n.d(rVar);
        rVar.t2(aVar);
        com.google.android.material.datepicker.r rVar2 = this.f33304f;
        p026bb.n.d(rVar2);
        rVar2.s2(aVar);
    }

    private final void g() {
        m();
        o();
        n();
        j();
        k();
        l();
        this.f33304f = this.f33305g.a();
    }

    private final int h(int i10) {
        Resources.Theme theme;
        Activity currentActivity = this.f33302d.getCurrentActivity();
        if (currentActivity == null || (theme = currentActivity.getTheme()) == null) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    private final void j() {
        Bundle bundle = this.f33299a.getBundle("dialogButtons");
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("negative");
        Bundle bundle3 = bundle.getBundle("positive");
        if (bundle2 != null) {
            this.f33305g.g(bundle2.getString("label"));
        }
        if (bundle3 != null) {
            this.f33305g.h(bundle3.getString("label"));
        }
    }

    private final void k() {
        C2292a.b bVar = new C2292a.b();
        if (this.f33299a.containsKey("firstDayOfWeek")) {
            bVar.b(this.f33299a.getInt("firstDayOfWeek"));
        }
        ArrayList arrayList = new ArrayList();
        if (this.f33299a.containsKey("minimumDate")) {
            com.google.android.material.datepicker.m mVarA = com.google.android.material.datepicker.m.a(b.l(this.f33299a));
            p026bb.n.f(mVarA, "from(...)");
            arrayList.add(mVarA);
        }
        if (this.f33299a.containsKey("maximumDate")) {
            com.google.android.material.datepicker.l lVarA = com.google.android.material.datepicker.l.a(b.k(this.f33299a));
            p026bb.n.f(lVarA, "before(...)");
            arrayList.add(lVarA);
        }
        bVar.d(C2295d.c(arrayList));
        this.f33305g.e(bVar.a());
    }

    private final void l() {
        if (this.f33299a.getBoolean("fullscreen")) {
            this.f33305g.j(h(B7.a.f1291D));
        } else {
            this.f33305g.j(h(B7.a.f1293F));
        }
    }

    private final void m() {
        this.f33305g.i(new h(this.f33299a).e());
    }

    private final void n() {
        String string = this.f33299a.getString("initialInputMode");
        if (string == null || string.length() == 0) {
            this.f33305g.f(0);
            return;
        }
        String string2 = this.f33299a.getString("initialInputMode");
        p026bb.n.d(string2);
        String upperCase = string2.toUpperCase(Locale.ROOT);
        p026bb.n.f(upperCase, "toUpperCase(...)");
        if (r.valueOf(upperCase) == r.KEYBOARD) {
            this.f33305g.f(1);
        } else {
            this.f33305g.f(0);
        }
    }

    private final void o() {
        String string = this.f33299a.getString("title");
        if (string == null || string.length() == 0) {
            return;
        }
        this.f33305g.k(this.f33299a.getString("title"));
    }

    private final void p() {
        com.google.android.material.datepicker.r rVar = this.f33304f;
        p026bb.n.d(rVar);
        rVar.m2(this.f33301c, "RNCMaterialDatePicker");
    }

    public final void i() {
        g();
        f();
        p();
    }
}
