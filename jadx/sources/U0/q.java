package U0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f17153c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Set f17154d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f17155e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f17156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f17157b;

    static class a {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    private q(Context context) {
        this.f17156a = context;
        this.f17157b = (NotificationManager) context.getSystemService("notification");
    }

    public static q b(Context context) {
        return new q(context);
    }

    public boolean a() {
        return a.a(this.f17157b);
    }
}
