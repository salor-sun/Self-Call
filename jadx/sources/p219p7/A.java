package p219p7;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import p205o7.InterfaceC2725h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A implements DialogInterface.OnClickListener {
    public static A b(Activity activity, Intent intent, int i10) {
        return new C2817y(intent, activity, i10);
    }

    public static A c(InterfaceC2725h interfaceC2725h, Intent intent, int i10) {
        return new C2818z(intent, interfaceC2725h, 2);
    }

    protected abstract void a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        try {
            try {
                a();
            } catch (ActivityNotFoundException e10) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e10);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
