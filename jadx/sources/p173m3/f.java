package p173m3;

import V0.b;
import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final d a(Context context) {
        Context applicationContext = context.getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) b.g(applicationContext, ConnectivityManager.class);
        if (connectivityManager == null || !p187n3.f.b(applicationContext, "android.permission.ACCESS_NETWORK_STATE")) {
            return d.f39246b;
        }
        try {
            return new e(connectivityManager);
        } catch (Exception unused) {
            return d.f39246b;
        }
    }
}
