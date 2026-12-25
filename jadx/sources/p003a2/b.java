package p003a2;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f19804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f19805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f19806d;

    public b(long j10, long j11) {
        this.f19804b = j10;
        this.f19805c = j11;
        f();
    }

    protected final void c() {
        long j10 = this.f19806d;
        if (j10 < this.f19804b || j10 > this.f19805c) {
            throw new NoSuchElementException();
        }
    }

    protected final long d() {
        return this.f19806d;
    }

    public boolean e() {
        return this.f19806d > this.f19805c;
    }

    public void f() {
        this.f19806d = this.f19804b - 1;
    }

    @Override // p003a2.n
    public boolean next() {
        this.f19806d++;
        return !e();
    }
}
