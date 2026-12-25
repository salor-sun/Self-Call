package p064e6;

import Hc.C0919c;
import Hc.z;
import android.content.Context;
import java.io.File;
import java.util.concurrent.TimeUnit;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f34587a = new e();

    private e() {
    }

    public static final z a() {
        return c().c();
    }

    public static final z b(Context context) {
        n.g(context, "context");
        return d(context).c();
    }

    public static final z.a c() {
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return aVar.f(0L, timeUnit).P(0L, timeUnit).Q(0L, timeUnit).g(new j());
    }

    public static final z.a d(Context context) {
        n.g(context, "context");
        return e(context, 10485760);
    }

    public static final z.a e(Context context, int i10) {
        n.g(context, "context");
        z.a aVarC = c();
        return i10 == 0 ? aVarC : aVarC.d(new C0919c(new File(context.getCacheDir(), "http-cache"), i10));
    }
}
