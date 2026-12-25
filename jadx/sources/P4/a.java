package P4;

import java.io.Closeable;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f12785q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p188n4.a f12786r;

    public a(int i10, p188n4.a aVar) {
        n.g(aVar, "bitmap");
        this.f12785q = i10;
        this.f12786r = aVar;
    }

    public final p188n4.a a() {
        return this.f12786r;
    }

    public final int b() {
        return this.f12785q;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12786r.close();
    }
}
