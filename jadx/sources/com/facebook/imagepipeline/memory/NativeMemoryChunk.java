package com.facebook.imagepipeline.memory;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p132j4.k;
import p245r5.v;
import p245r5.w;

/* JADX INFO: loaded from: classes.dex */
public class NativeMemoryChunk implements v, Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f28691q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f28692r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f28693s;

    static {
        B6.a.d("imagepipeline");
    }

    public NativeMemoryChunk(int i10) {
        k.b(Boolean.valueOf(i10 > 0));
        this.f28692r = i10;
        this.f28691q = nativeAllocate(i10);
        this.f28693s = false;
    }

    private void m(int i10, v vVar, int i11, int i12) {
        if (!(vVar instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        k.i(!isClosed());
        k.i(!vVar.isClosed());
        w.b(i10, vVar.a(), i11, i12, this.f28692r);
        nativeMemcpy(vVar.n() + ((long) i11), this.f28691q + ((long) i10), i12);
    }

    private static native long nativeAllocate(int i10);

    private static native void nativeCopyFromByteArray(long j10, byte[] bArr, int i10, int i11);

    private static native void nativeCopyToByteArray(long j10, byte[] bArr, int i10, int i11);

    private static native void nativeFree(long j10);

    private static native void nativeMemcpy(long j10, long j11, int i10);

    private static native byte nativeReadByte(long j10);

    @Override // p245r5.v
    public int a() {
        return this.f28692r;
    }

    @Override // p245r5.v
    public long b() {
        return this.f28691q;
    }

    @Override // p245r5.v, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f28693s) {
            this.f28693s = true;
            nativeFree(this.f28691q);
        }
    }

    @Override // p245r5.v
    public synchronized int e(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        iA = w.a(i10, i12, this.f28692r);
        w.b(i10, bArr.length, i11, iA, this.f28692r);
        nativeCopyFromByteArray(this.f28691q + ((long) i10), bArr, i11, iA);
        return iA;
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // p245r5.v
    public synchronized int h(int i10, byte[] bArr, int i11, int i12) {
        int iA;
        k.g(bArr);
        k.i(!isClosed());
        iA = w.a(i10, i12, this.f28692r);
        w.b(i10, bArr.length, i11, iA, this.f28692r);
        nativeCopyToByteArray(this.f28691q + ((long) i10), bArr, i11, iA);
        return iA;
    }

    @Override // p245r5.v
    public ByteBuffer i() {
        return null;
    }

    @Override // p245r5.v
    public synchronized boolean isClosed() {
        return this.f28693s;
    }

    @Override // p245r5.v
    public void j(int i10, v vVar, int i11, int i12) {
        k.g(vVar);
        if (vVar.b() == b()) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(vVar)) + " which share the same address " + Long.toHexString(this.f28691q));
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
        if (i10 >= this.f28692r) {
            z10 = false;
        }
        k.b(Boolean.valueOf(z10));
        return nativeReadByte(this.f28691q + ((long) i10));
    }

    @Override // p245r5.v
    public long n() {
        return this.f28691q;
    }

    public NativeMemoryChunk() {
        this.f28692r = 0;
        this.f28691q = 0L;
        this.f28693s = true;
    }
}
