package p240r0;

import android.view.autofill.AutofillId;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f42290a;

    private b(AutofillId autofillId) {
        this.f42290a = autofillId;
    }

    public static b b(AutofillId autofillId) {
        return new b(autofillId);
    }

    public AutofillId a() {
        return a.a(this.f42290a);
    }
}
