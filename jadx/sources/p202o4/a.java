package p202o4;

import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p132j4.p;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f40373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f40374i = TimeUnit.MINUTES.toMillis(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile File f40376b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile File f40378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f40379e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile StatFs f40375a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile StatFs f40377c = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f40381g = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lock f40380f = new ReentrantLock();

    /* JADX INFO: renamed from: o4.a$a, reason: collision with other inner class name */
    public enum EnumC0540a {
        INTERNAL,
        EXTERNAL
    }

    protected a() {
    }

    protected static StatFs a(String str) {
        return new StatFs(str);
    }

    private void b() {
        if (this.f40381g) {
            return;
        }
        this.f40380f.lock();
        try {
            if (!this.f40381g) {
                this.f40376b = Environment.getDataDirectory();
                this.f40378d = Environment.getExternalStorageDirectory();
                g();
                this.f40381g = true;
            }
        } finally {
            this.f40380f.unlock();
        }
    }

    public static synchronized a d() {
        try {
            if (f40373h == null) {
                f40373h = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f40373h;
    }

    private void e() {
        if (this.f40380f.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - this.f40379e > f40374i) {
                    g();
                }
            } finally {
                this.f40380f.unlock();
            }
        }
    }

    private void g() {
        this.f40375a = h(this.f40375a, this.f40376b);
        this.f40377c = h(this.f40377c, this.f40378d);
        this.f40379e = SystemClock.uptimeMillis();
    }

    private StatFs h(StatFs statFs, File file) {
        if (file != null && file.exists()) {
            try {
                if (statFs == null) {
                    return a(file.getAbsolutePath());
                }
                statFs.restat(file.getAbsolutePath());
                return statFs;
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                throw p.a(th);
            }
        }
        return null;
    }

    public long c(EnumC0540a enumC0540a) {
        b();
        e();
        StatFs statFs = enumC0540a == EnumC0540a.INTERNAL ? this.f40375a : this.f40377c;
        if (statFs != null) {
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        }
        return 0L;
    }

    public boolean f(EnumC0540a enumC0540a, long j10) {
        b();
        long jC = c(enumC0540a);
        return jC <= 0 || jC < j10;
    }
}
