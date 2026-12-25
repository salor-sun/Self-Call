package p245r5;

import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p132j4.k;

/* JADX INFO: renamed from: r5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2926f implements v, Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SharedMemory f42369q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ByteBuffer f42370r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f42371s;

    public C2926f(int i10) {
        k.b(Boolean.valueOf(i10 > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i10);
            this.f42369q = sharedMemoryCreate;
            this.f42370r = sharedMemoryCreate.mapReadWrite();
            this.f42371s = System.identityHashCode(this);
        } catch (ErrnoException e10) {
            throw new RuntimeException("Fail to create AshmemMemory", e10);
        }
    }

    private void m(int i10, v vVar, int i11, int i12) {
        if (!(vVar instanceof C2926f)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        k.i(!isClosed());
        k.i(!vVar.isClosed());
        k.g(this.f42370r);
        k.g(vVar.i());
        w.b(i10, vVar.a(), i11, i12, a());
        this.f42370r.position(i10);
        vVar.i().position(i11);
        byte[] bArr = new byte[i12];
        this.f42370r.get(bArr, 0, i12);
        vVar.i().put(bArr, 0, i12);
    }

    @Override // p245r5.v
    public int a() {
        k.g(this.f42369q);
        return this.f42369q.getSize();
    }

    @Override // p245r5.v
    public long b() {
        return this.f42371s;
    }

    @Override // p245r5.v, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.f42369q;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.f42370r;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.f42370r = null;
                this.f42369q = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p245r5.v
    public synchronized int e(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.g(this.f42370r);
        iA = w.a(i10, i12, a());
        w.b(i10, bArr.length, i11, iA, a());
        this.f42370r.position(i10);
        this.f42370r.put(bArr, i11, iA);
        return iA;
    }

    @Override // p245r5.v
    public synchronized int h(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.g(this.f42370r);
        iA = w.a(i10, i12, a());
        w.b(i10, bArr.length, i11, iA, a());
        this.f42370r.position(i10);
        this.f42370r.get(bArr, i11, iA);
        return iA;
    }

    @Override // p245r5.v
    public ByteBuffer i() {
        return this.f42370r;
    }

    @Override // p245r5.v
    public synchronized boolean isClosed() {
        return this.f42370r == null || this.f42369q == null;
    }

    @Override // p245r5.v
    public void j(int i10, v vVar, int i11, int i12) {
        k.g(vVar);
        if (vVar.b() == b()) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(b()) + " to AshmemMemoryChunk " + Long.toHexString(vVar.b()) + " which are the same ");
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
        if (i10 >= a()) {
            z10 = false;
        }
        k.b(Boolean.valueOf(z10));
        k.g(this.f42370r);
        return this.f42370r.get(i10);
    }

    @Override // p245r5.v
    public long n() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }
}
