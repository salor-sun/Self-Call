package R2;

import android.app.Notification;
import android.app.PendingIntent;

/* JADX INFO: loaded from: classes.dex */
abstract class E6 {
    public static Notification.MediaStyle a(Notification.MediaStyle mediaStyle, CharSequence charSequence, int i10, PendingIntent pendingIntent) {
        mediaStyle.setRemotePlaybackInfo(charSequence, i10, pendingIntent);
        return mediaStyle;
    }
}
