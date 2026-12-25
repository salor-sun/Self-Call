package R2;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class F6 extends U0.n.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final C1281c3 f14228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f14229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    CharSequence f14230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f14231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    PendingIntent f14232i;

    public F6(C1281c3 c1281c3) {
        this.f14228e = c1281c3;
    }

    @Override // U0.n.e
    public void b(U0.m mVar) {
        CharSequence charSequence;
        Notification.MediaStyle mediaSession = new Notification.MediaStyle().setMediaSession(this.f14228e.i());
        int[] iArr = this.f14229f;
        if (iArr != null) {
            mediaSession.setShowActionsInCompactView(iArr);
        }
        if (Build.VERSION.SDK_INT >= 34 && (charSequence = this.f14230g) != null) {
            E6.a(mediaSession, charSequence, this.f14231h, this.f14232i);
            mVar.a().setStyle(mediaSession);
        } else {
            mVar.a().setStyle(mediaSession);
            Bundle bundle = new Bundle();
            bundle.putBundle("androidx.media3.session", this.f14228e.l().k());
            mVar.a().addExtras(bundle);
        }
    }
}
