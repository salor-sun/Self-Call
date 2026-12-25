package com.facebook.animated.gif;

import android.graphics.Bitmap;
import p020b5.d;

/* JADX INFO: loaded from: classes.dex */
public class GifFrame implements d {
    private long mNativeContext;

    GifFrame(long j10) {
        this.mNativeContext = j10;
    }

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDisposalMode();

    private native int nativeGetDurationMs();

    private native int nativeGetHeight();

    private native int nativeGetTransparentPixelColor();

    private native int nativeGetWidth();

    private native int nativeGetXOffset();

    private native int nativeGetYOffset();

    private native boolean nativeHasTransparency();

    private native void nativeRenderFrame(int i10, int i11, Bitmap bitmap);

    @Override // p020b5.d
    public void a() {
        nativeDispose();
    }

    @Override // p020b5.d
    public void b(int i10, int i11, Bitmap bitmap) {
        nativeRenderFrame(i10, i11, bitmap);
    }

    @Override // p020b5.d
    public int c() {
        return nativeGetXOffset();
    }

    @Override // p020b5.d
    public int d() {
        return nativeGetYOffset();
    }

    public int e() {
        return nativeGetDisposalMode();
    }

    protected void finalize() {
        nativeFinalize();
    }

    @Override // p020b5.d
    public int getHeight() {
        return nativeGetHeight();
    }

    @Override // p020b5.d
    public int getWidth() {
        return nativeGetWidth();
    }
}
