package p275t7;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f43250b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f43251a = null;

    public static c a(Context context) {
        return f43250b.b(context);
    }

    public final synchronized c b(Context context) {
        try {
            if (this.f43251a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f43251a = new c(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f43251a;
    }
}
