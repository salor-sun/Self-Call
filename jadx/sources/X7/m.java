package X7;

import Y7.t;
import Y7.w;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Y7.i f18616c = new Y7.i("ReviewService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    t f18617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18618b;

    public m(Context context) {
        this.f18618b = context.getPackageName();
        if (w.a(context)) {
            this.f18617a = new t(context, f18616c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), i.f18609a, null, null);
        }
    }

    public final A7.f a() {
        Y7.i iVar = f18616c;
        iVar.d("requestInAppReview (%s)", this.f18618b);
        if (this.f18617a == null) {
            iVar.b("Play Store app is either not installed or not the official version", new Object[0]);
            return A7.i.a(new a(-1));
        }
        A7.g gVar = new A7.g();
        this.f18617a.p(new j(this, gVar, gVar), gVar);
        return gVar.a();
    }
}
