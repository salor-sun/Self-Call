package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends p283u1.k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Activity f24010q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Context f24011r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Handler f24012s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f24013t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final q f24014u;

    n(j jVar) {
        this(jVar, jVar, new Handler(), 0);
    }

    public abstract void A();

    Activity p() {
        return this.f24010q;
    }

    Context q() {
        return this.f24011r;
    }

    public Handler r() {
        return this.f24012s;
    }

    public abstract void s(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object v();

    public abstract LayoutInflater w();

    public void z(i iVar, Intent intent, int i10, Bundle bundle) {
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        V0.b.l(this.f24011r, intent, bundle);
    }

    n(Activity activity, Context context, Handler handler, int i10) {
        this.f24014u = new r();
        this.f24010q = activity;
        this.f24011r = (Context) p073f1.g.h(context, "context == null");
        this.f24012s = (Handler) p073f1.g.h(handler, "handler == null");
        this.f24013t = i10;
    }
}
