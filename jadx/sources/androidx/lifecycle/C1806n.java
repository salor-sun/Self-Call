package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1806n f24257a = new C1806n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f24258b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: androidx.lifecycle.n$a */
    public static final class a extends AbstractC1799g {
        @Override // androidx.lifecycle.AbstractC1799g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            p026bb.n.g(activity, "activity");
            F.INSTANCE.c(activity);
        }
    }

    private C1806n() {
    }

    public static final void a(Context context) {
        p026bb.n.g(context, "context");
        if (f24258b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        p026bb.n.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
