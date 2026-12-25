package p062e4;

import java.io.IOException;
import p048d4.b;
import p048d4.c;
import p048d4.d;

/* JADX INFO: loaded from: classes.dex */
public class l implements b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f34572i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static l f34573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f34574k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f34575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f34576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f34577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f34578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f34579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IOException f34580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c.a f34581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f34582h;

    private l() {
    }

    public static l a() {
        synchronized (f34572i) {
            try {
                l lVar = f34573j;
                if (lVar == null) {
                    return new l();
                }
                f34573j = lVar.f34582h;
                lVar.f34582h = null;
                f34574k--;
                return lVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void c() {
        this.f34575a = null;
        this.f34576b = null;
        this.f34577c = 0L;
        this.f34578d = 0L;
        this.f34579e = 0L;
        this.f34580f = null;
        this.f34581g = null;
    }

    public void b() {
        synchronized (f34572i) {
            try {
                if (f34574k < 5) {
                    c();
                    f34574k++;
                    l lVar = f34573j;
                    if (lVar != null) {
                        this.f34582h = lVar;
                    }
                    f34573j = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l d(d dVar) {
        this.f34575a = dVar;
        return this;
    }

    public l e(long j10) {
        this.f34578d = j10;
        return this;
    }

    public l f(long j10) {
        this.f34579e = j10;
        return this;
    }

    public l g(c.a aVar) {
        this.f34581g = aVar;
        return this;
    }

    public l h(IOException iOException) {
        this.f34580f = iOException;
        return this;
    }

    public l i(long j10) {
        this.f34577c = j10;
        return this;
    }

    public l j(String str) {
        this.f34576b = str;
        return this;
    }
}
