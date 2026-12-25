package K4;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class c extends K4.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p230q4.b f8258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ScheduledExecutorService f8259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f8261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f8262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f8263k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f8264l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f8265m;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.this) {
                try {
                    c.this.f8260h = false;
                    if (!c.this.t()) {
                        c.this.u();
                    } else if (c.this.f8264l != null) {
                        c.this.f8264l.i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface b {
        void i();
    }

    private c(K4.a aVar, b bVar, p230q4.b bVar2, ScheduledExecutorService scheduledExecutorService) {
        super(aVar);
        this.f8260h = false;
        this.f8262j = 2000L;
        this.f8263k = 1000L;
        this.f8265m = new a();
        this.f8264l = bVar;
        this.f8258f = bVar2;
        this.f8259g = scheduledExecutorService;
    }

    public static K4.b r(K4.a aVar, b bVar, p230q4.b bVar2, ScheduledExecutorService scheduledExecutorService) {
        return new c(aVar, bVar, bVar2, scheduledExecutorService);
    }

    public static K4.b s(K4.a aVar, p230q4.b bVar, ScheduledExecutorService scheduledExecutorService) {
        return r(aVar, (b) aVar, bVar, scheduledExecutorService);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t() {
        return this.f8258f.now() - this.f8261i > this.f8262j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u() {
        if (!this.f8260h) {
            this.f8260h = true;
            this.f8259g.schedule(this.f8265m, this.f8263k, TimeUnit.MILLISECONDS);
        }
    }

    @Override // K4.b, K4.a
    public boolean h(Drawable drawable, Canvas canvas, int i10) {
        this.f8261i = this.f8258f.now();
        boolean zH = super.h(drawable, canvas, i10);
        u();
        return zH;
    }
}
