package G1;

/* JADX INFO: renamed from: G1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0890l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0887i f6178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6179b;

    public C0890l() {
        this(InterfaceC0887i.f6170a);
    }

    public synchronized void a() {
        while (!this.f6179b) {
            this.f6178a.f();
            wait();
        }
    }

    public synchronized void b() {
        boolean z10 = false;
        while (!this.f6179b) {
            try {
                this.f6178a.f();
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c(long j10) {
        try {
            if (j10 <= 0) {
                return this.f6179b;
            }
            long jE = this.f6178a.e();
            long j11 = j10 + jE;
            if (j11 < jE) {
                b();
            } else {
                boolean z10 = false;
                while (!this.f6179b && jE < j11) {
                    try {
                        this.f6178a.f();
                        wait(j11 - jE);
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                    jE = this.f6178a.e();
                }
                if (z10) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.f6179b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean d() {
        boolean z10;
        z10 = this.f6179b;
        this.f6179b = false;
        return z10;
    }

    public synchronized boolean e() {
        return this.f6179b;
    }

    public synchronized boolean f() {
        if (this.f6179b) {
            return false;
        }
        this.f6179b = true;
        notifyAll();
        return true;
    }

    public C0890l(InterfaceC0887i interfaceC0887i) {
        this.f6178a = interfaceC0887i;
    }
}
