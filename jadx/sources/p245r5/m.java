package p245r5;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class m implements v, Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f42390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f42391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f42392s = System.identityHashCode(this);

    public m(int i10) {
        this.f42390q = ByteBuffer.allocateDirect(i10);
        this.f42391r = i10;
    }

    private void m(int i10, v vVar, int i11, int i12) {
        if (!(vVar instanceof m)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        k.i(!isClosed());
        k.i(!vVar.isClosed());
        k.g(this.f42390q);
        w.b(i10, vVar.a(), i11, i12, this.f42391r);
        this.f42390q.position(i10);
        ByteBuffer byteBuffer = (ByteBuffer) k.g(vVar.i());
        byteBuffer.position(i11);
        byte[] bArr = new byte[i12];
        this.f42390q.get(bArr, 0, i12);
        byteBuffer.put(bArr, 0, i12);
    }

    @Override // p245r5.v
    public int a() {
        return this.f42391r;
    }

    @Override // p245r5.v
    public long b() {
        return this.f42392s;
    }

    @Override // p245r5.v, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f42390q = null;
    }

    @Override // p245r5.v
    public synchronized int e(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        k.g(this.f42390q);
        iA = w.a(i10, i12, this.f42391r);
        w.b(i10, bArr.length, i11, iA, this.f42391r);
        this.f42390q.position(i10);
        this.f42390q.put(bArr, i11, iA);
        return iA;
    }

    @Override // p245r5.v
    public synchronized int h(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        k.g(this.f42390q);
        iA = w.a(i10, i12, this.f42391r);
        w.b(i10, bArr.length, i11, iA, this.f42391r);
        this.f42390q.position(i10);
        this.f42390q.get(bArr, i11, iA);
        return iA;
    }

    @Override // p245r5.v
    public synchronized ByteBuffer i() {
        return this.f42390q;
    }

    @Override // p245r5.v
    public synchronized boolean isClosed() {
        return this.f42390q == null;
    }

    @Override // p245r5.v
    public void j(int i10, v vVar, int i11, int i12) {
        k.g(vVar);
        if (vVar.b() == b()) {
            Log.w("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(b()) + " to BufferMemoryChunk " + Long.toHexString(vVar.b()) + " which are the same ");
            k.b(Boolean.FALSE);
        }
        if (vVar.b() < b()) {
            synchronized (vVar) {
                synchronized (this) {
                    m(i10, vVar, i11, i12);
                }
            }
        } else {
            synchronized (this) {
                synchronized (vVar) {
                    m(i10, vVar, i11, i12);
                }
            }
        }
    }

    @Override // p245r5.v
    public synchronized byte l(int i10) {
        boolean z10 = true;
        k.i(!isClosed());
        k.b(Boolean.valueOf(i10 >= 0));
        if (i10 >= this.f42391r) {
            z10 = false;
        }
        k.b(Boolean.valueOf(z10));
        k.g(this.f42390q);
        return this.f42390q.get(i10);
    }

    @Override // p245r5.v
    public long n() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }
}
