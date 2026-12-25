package H3;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f6684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6685c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p355z3.b f6687e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f6686d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f6683a = new j();

    protected e(File file, long j10) {
        this.f6684b = file;
        this.f6685c = j10;
    }

    public static a c(File file, long j10) {
        return new e(file, j10);
    }

    private synchronized p355z3.b d() {
        try {
            if (this.f6687e == null) {
                this.f6687e = p355z3.b.Y(this.f6684b, 1, 1, this.f6685c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f6687e;
    }

    private synchronized void e() {
        this.f6687e = null;
    }

    @Override // H3.a
    public File a(D3.f fVar) {
        String strB = this.f6683a.b(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + fVar);
        }
        try {
            z3.b.e eVarU = d().U(strB);
            if (eVarU != null) {
                return eVarU.a(0);
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // H3.a
    public void b(D3.f fVar, a.b bVar) {
        String strB = this.f6683a.b(fVar);
        this.f6686d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + fVar);
            }
            try {
                p355z3.b bVarD = d();
                if (bVarD.U(strB) == null) {
                    z3.b.c cVarP = bVarD.P(strB);
                    if (cVarP == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                    }
                    try {
                        if (bVar.a(cVarP.f(0))) {
                            cVarP.e();
                        }
                        cVarP.b();
                    } catch (Throwable th) {
                        cVarP.b();
                        throw th;
                    }
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
            this.f6686d.b(strB);
        } catch (Throwable th2) {
            this.f6686d.b(strB);
            throw th2;
        }
    }

    @Override // H3.a
    public synchronized void clear() {
        try {
            try {
                d().J();
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e10);
                }
            }
            e();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }
}
