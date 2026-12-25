package S3;

import M3.t;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public class o implements Handler.Callback {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final b f16153v = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile com.bumptech.glide.l f16154q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f16155r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final C2856a f16156s = new C2856a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final i f16157t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final m f16158u;

    class a implements b {
        a() {
        }

        @Override // S3.o.b
        public com.bumptech.glide.l a(com.bumptech.glide.c cVar, j jVar, p pVar, Context context) {
            return new com.bumptech.glide.l(cVar, jVar, pVar, context);
        }
    }

    public interface b {
        com.bumptech.glide.l a(com.bumptech.glide.c cVar, j jVar, p pVar, Context context);
    }

    public o(b bVar) {
        bVar = bVar == null ? f16153v : bVar;
        this.f16155r = bVar;
        this.f16158u = new m(bVar);
        this.f16157t = b();
    }

    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static i b() {
        return (t.f9607f && t.f9606e) ? new h() : new f();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private com.bumptech.glide.l f(Context context) {
        if (this.f16154q == null) {
            synchronized (this) {
                try {
                    if (this.f16154q == null) {
                        this.f16154q = this.f16155r.a(com.bumptech.glide.c.d(context.getApplicationContext()), new S3.a(), new g(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f16154q;
    }

    private static boolean g(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    public com.bumptech.glide.l d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (Z3.l.s() && !(context instanceof Application)) {
            if (context instanceof androidx.fragment.app.j) {
                return e((androidx.fragment.app.j) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return d(contextWrapper.getBaseContext());
                }
            }
        }
        return f(context);
    }

    public com.bumptech.glide.l e(androidx.fragment.app.j jVar) {
        if (Z3.l.r()) {
            return d(jVar.getApplicationContext());
        }
        a(jVar);
        this.f16157t.a(jVar);
        boolean zG = g(jVar);
        return this.f16158u.b(jVar, com.bumptech.glide.c.d(jVar.getApplicationContext()), jVar.y(), jVar.h0(), zG);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }
}
