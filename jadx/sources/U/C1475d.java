package U;

import android.view.View;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* JADX INFO: renamed from: U.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1475d implements InterfaceC1482k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f17033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f17034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AutofillManager f17035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AutofillId f17036d;

    public C1475d(View view, H h10) {
        this.f17033a = view;
        this.f17034b = h10;
        AutofillManager autofillManagerA = AbstractC1473b.a(view.getContext().getSystemService(AbstractC1472a.a()));
        if (autofillManagerA == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f17035c = autofillManagerA;
        view.setImportantForAutofill(1);
        p240r0.b bVarA = p240r0.e.a(view);
        AutofillId autofillIdA = bVarA != null ? bVarA.a() : null;
        if (autofillIdA != null) {
            this.f17036d = autofillIdA;
        } else {
            p156l0.a.c("Required value was null.");
            throw new Ma.g();
        }
    }

    public final AutofillManager a() {
        return this.f17035c;
    }

    public final H b() {
        return this.f17034b;
    }

    public final AutofillId c() {
        return this.f17036d;
    }

    public final View d() {
        return this.f17033a;
    }
}
