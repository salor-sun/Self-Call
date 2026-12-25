package com.facebook.animated.gif;

import B6.a;
import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import p020b5.b;
import p020b5.c;
import p119i5.d;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class GifImage implements c, p034c5.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f28464b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap.Config f28465a = null;
    private long mNativeContext;

    public GifImage() {
    }

    public static GifImage f(ByteBuffer byteBuffer, d dVar) {
        h();
        byteBuffer.rewind();
        GifImage gifImageNativeCreateFromDirectByteBuffer = nativeCreateFromDirectByteBuffer(byteBuffer, dVar.f37637b, dVar.f37642g);
        gifImageNativeCreateFromDirectByteBuffer.f28465a = dVar.f37644i;
        return gifImageNativeCreateFromDirectByteBuffer;
    }

    public static GifImage g(long j10, int i10, d dVar) {
        h();
        k.b(Boolean.valueOf(j10 != 0));
        GifImage gifImageNativeCreateFromNativeMemory = nativeCreateFromNativeMemory(j10, i10, dVar.f37637b, dVar.f37642g);
        gifImageNativeCreateFromNativeMemory.f28465a = dVar.f37644i;
        return gifImageNativeCreateFromNativeMemory;
    }

    private static synchronized void h() {
        if (!f28464b) {
            f28464b = true;
            a.d("gifimage");
        }
    }

    private static b.EnumC0364b i(int i10) {
        if (i10 == 0) {
            return b.EnumC0364b.DISPOSE_DO_NOT;
        }
        if (i10 == 1) {
            return b.EnumC0364b.DISPOSE_DO_NOT;
        }
        if (i10 == 2) {
            return b.EnumC0364b.DISPOSE_TO_BACKGROUND;
        }
        return i10 == 3 ? b.EnumC0364b.DISPOSE_TO_PREVIOUS : b.EnumC0364b.DISPOSE_DO_NOT;
    }

    private static native GifImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer, int i10, boolean z10);

    private static native GifImage nativeCreateFromFileDescriptor(int i10, int i11, boolean z10);

    private static native GifImage nativeCreateFromNativeMemory(long j10, int i10, int i11, boolean z10);

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDuration();

    private native GifFrame nativeGetFrame(int i10);

    private native int nativeGetFrameCount();

    private native int[] nativeGetFrameDurations();

    private native int nativeGetHeight();

    private native int nativeGetLoopCount();

    private native int nativeGetSizeInBytes();

    private native int nativeGetWidth();

    private native boolean nativeIsAnimated();

    @Override // p020b5.c
    public int a() {
        return nativeGetFrameCount();
    }

    @Override // p020b5.c
    public int b() {
        int iNativeGetLoopCount = nativeGetLoopCount();
        if (iNativeGetLoopCount == -1) {
            return 1;
        }
        if (iNativeGetLoopCount != 0) {
            return iNativeGetLoopCount + 1;
        }
        return 0;
    }

    @Override // p020b5.c
    public b c(int i10) {
        GifFrame gifFrameN = n(i10);
        try {
            return new b(i10, gifFrameN.c(), gifFrameN.d(), gifFrameN.getWidth(), gifFrameN.getHeight(), b.a.BLEND_WITH_PREVIOUS, i(gifFrameN.e()));
        } finally {
            gifFrameN.a();
        }
    }

    @Override // p034c5.c
    public c d(ByteBuffer byteBuffer, d dVar) {
        return f(byteBuffer, dVar);
    }

    @Override // p034c5.c
    public c e(long j10, int i10, d dVar) {
        return g(j10, i10, dVar);
    }

    protected void finalize() {
        nativeFinalize();
    }

    @Override // p020b5.c
    public int getHeight() {
        return nativeGetHeight();
    }

    @Override // p020b5.c
    public int getWidth() {
        return nativeGetWidth();
    }

    @Override // p020b5.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public GifFrame n(int i10) {
        return nativeGetFrame(i10);
    }

    @Override // p020b5.c
    public int k() {
        return nativeGetSizeInBytes();
    }

    @Override // p020b5.c
    public boolean l() {
        return false;
    }

    @Override // p020b5.c
    public Bitmap.Config m() {
        return this.f28465a;
    }

    @Override // p020b5.c
    public int[] o() {
        return nativeGetFrameDurations();
    }

    GifImage(long j10) {
        this.mNativeContext = j10;
    }
}
