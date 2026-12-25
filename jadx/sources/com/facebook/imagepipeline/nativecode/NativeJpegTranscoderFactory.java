package com.facebook.imagepipeline.nativecode;

/* JADX INFO: loaded from: classes.dex */
public class NativeJpegTranscoderFactory implements p315w5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28728c;

    public NativeJpegTranscoderFactory(int i10, boolean z10, boolean z11) {
        this.f28726a = i10;
        this.f28727b = z10;
        this.f28728c = z11;
    }

    @Override // p315w5.d
    public p315w5.c createImageTranscoder(p006a5.c cVar, boolean z10) {
        if (cVar != p006a5.b.f19923b) {
            return null;
        }
        return new NativeJpegTranscoder(z10, this.f28726a, this.f28727b, this.f28728c);
    }
}
