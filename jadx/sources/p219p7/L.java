package p219p7;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p275t7.d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f41203a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f41204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f41205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f41206d;

    public static int a(Context context) {
        b(context);
        return f41206d;
    }

    private static void b(Context context) {
        synchronized (f41203a) {
            try {
                if (f41204b) {
                    return;
                }
                f41204b = true;
                try {
                    Bundle bundle = d.a(context).a(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f41205c = bundle.getString("com.google.app.id");
                    f41206d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
