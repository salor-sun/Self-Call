package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f23329a = (IconCompat) aVar.v(remoteActionCompat.f23329a, 1);
        remoteActionCompat.f23330b = aVar.l(remoteActionCompat.f23330b, 2);
        remoteActionCompat.f23331c = aVar.l(remoteActionCompat.f23331c, 3);
        remoteActionCompat.f23332d = (PendingIntent) aVar.r(remoteActionCompat.f23332d, 4);
        remoteActionCompat.f23333e = aVar.h(remoteActionCompat.f23333e, 5);
        remoteActionCompat.f23334f = aVar.h(remoteActionCompat.f23334f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f23329a, 1);
        aVar.D(remoteActionCompat.f23330b, 2);
        aVar.D(remoteActionCompat.f23331c, 3);
        aVar.H(remoteActionCompat.f23332d, 4);
        aVar.z(remoteActionCompat.f23333e, 5);
        aVar.z(remoteActionCompat.f23334f, 6);
    }
}
