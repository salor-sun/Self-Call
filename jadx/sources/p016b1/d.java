package p016b1;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f26462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f26463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f26464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26465d;

    public interface a {
        void onCancel();
    }

    private void c() {
        while (this.f26465d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f26462a) {
                    return;
                }
                this.f26462a = true;
                this.f26465d = true;
                a aVar = this.f26463b;
                Object obj = this.f26464c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f26465d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f26465d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(a aVar) {
        synchronized (this) {
            try {
                c();
                if (this.f26463b == aVar) {
                    return;
                }
                this.f26463b = aVar;
                if (this.f26462a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
