package p245r5;

import java.nio.ByteBuffer;
import p132j4.k;
import p174m4.h;
import p188n4.a;

/* JADX INFO: loaded from: classes.dex */
public class x implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f42408q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    a f42409r;

    public x(a aVar, int i10) {
        k.g(aVar);
        k.b(Boolean.valueOf(i10 >= 0 && i10 <= ((v) aVar.M()).a()));
        this.f42409r = aVar.clone();
        this.f42408q = i10;
    }

    synchronized void a() {
        if (isClosed()) {
            throw new h.a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        a.E(this.f42409r);
        this.f42409r = null;
    }

    @Override // p174m4.h
    public synchronized int h(int i10, byte[] bArr, int i11, int i12) {
        a();
        k.b(Boolean.valueOf(i10 + i12 <= this.f42408q));
        k.g(this.f42409r);
        return ((v) this.f42409r.M()).h(i10, bArr, i11, i12);
    }

    @Override // p174m4.h
    public synchronized ByteBuffer i() {
        k.g(this.f42409r);
        return ((v) this.f42409r.M()).i();
    }

    @Override // p174m4.h
    public synchronized boolean isClosed() {
        return !a.U(this.f42409r);
    }

    @Override // p174m4.h
    public synchronized byte l(int i10) {
        a();
        k.b(Boolean.valueOf(i10 >= 0));
        k.b(Boolean.valueOf(i10 < this.f42408q));
        k.g(this.f42409r);
        return ((v) this.f42409r.M()).l(i10);
    }

    @Override // p174m4.h
    public synchronized long n() {
        a();
        k.g(this.f42409r);
        return ((v) this.f42409r.M()).n();
    }

    @Override // p174m4.h
    public synchronized int size() {
        a();
        return this.f42408q;
    }
}
