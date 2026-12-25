package p275t7;

import android.content.Context;
import com.google.android.gms.common.util.f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f43247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f43248b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f43247a;
        if (context2 != null && (bool = f43248b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f43248b = null;
        if (f.c()) {
            f43248b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f43248b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f43248b = Boolean.FALSE;
            }
        }
        f43247a = applicationContext;
        return f43248b.booleanValue();
    }
}
