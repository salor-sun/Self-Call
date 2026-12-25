package expo.modules.quickactions;

import Ea.f;
import Ea.p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import p026bb.n;
import p067e9.i;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements i {
    public b(Context context) {
        n.g(context, "activityContext");
    }

    @Override // p067e9.i
    public void a(Activity activity, Bundle bundle) {
        Intent intent;
        Context applicationContext;
        super.a(activity, bundle);
        if (Build.VERSION.SDK_INT >= 25) {
            if (activity != null && (applicationContext = activity.getApplicationContext()) != null) {
                Object systemService = applicationContext.getSystemService("shortcut");
                n.e(systemService, "null cannot be cast to non-null type android.content.pm.ShortcutManager");
                p.f4633a.d(Integer.valueOf(f.a(systemService).getMaxShortcutCountPerActivity()));
            }
            if (activity == null || (intent = activity.getIntent()) == null) {
                return;
            }
            p.f4633a.c(a.INSTANCE.a(intent));
        }
    }
}
