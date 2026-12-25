package com.facebook.imagepipeline.nativecode;

import android.graphics.ColorSpace;
import java.io.InputStream;
import java.io.OutputStream;
import p119i5.g;
import p119i5.h;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class NativeJpegTranscoder implements p315w5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f28723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28725c;

    public NativeJpegTranscoder(boolean z10, int i10, boolean z11, boolean z12) {
        this.f28723a = z10;
        this.f28724b = i10;
        this.f28725c = z11;
        if (z12) {
            d.a();
        }
    }

    public static void e(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12) {
        d.a();
        k.b(Boolean.valueOf(i11 >= 1));
        k.b(Boolean.valueOf(i11 <= 16));
        k.b(Boolean.valueOf(i12 >= 0));
        k.b(Boolean.valueOf(i12 <= 100));
        k.b(Boolean.valueOf(p315w5.e.j(i10)));
        k.c((i11 == 8 && i10 == 0) ? false : true, "no transformation requested");
        nativeTranscodeJpeg((InputStream) k.g(inputStream), (OutputStream) k.g(outputStream), i10, i11, i12);
    }

    public static void f(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12) {
        d.a();
        k.b(Boolean.valueOf(i11 >= 1));
        k.b(Boolean.valueOf(i11 <= 16));
        k.b(Boolean.valueOf(i12 >= 0));
        k.b(Boolean.valueOf(i12 <= 100));
        k.b(Boolean.valueOf(p315w5.e.i(i10)));
        k.c((i11 == 8 && i10 == 1) ? false : true, "no transformation requested");
        nativeTranscodeJpegWithExifOrientation((InputStream) k.g(inputStream), (OutputStream) k.g(outputStream), i10, i11, i12);
    }

    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12);

    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i10, int i11, int i12);

    @Override // p315w5.c
    public String a() {
        return "NativeJpegTranscoder";
    }

    @Override // p315w5.c
    public boolean b(p203o5.k kVar, h hVar, g gVar) {
        if (hVar == null) {
            hVar = h.c();
        }
        return p315w5.e.f(hVar, gVar, kVar, this.f28723a) < 8;
    }

    @Override // p315w5.c
    public boolean c(p006a5.c cVar) {
        return cVar == p006a5.b.f19923b;
    }

    @Override // p315w5.c
    public p315w5.b d(p203o5.k kVar, OutputStream outputStream, h hVar, g gVar, p006a5.c cVar, Integer num, ColorSpace colorSpace) {
        if (num == null) {
            num = 85;
        }
        if (hVar == null) {
            hVar = h.c();
        }
        int iB = p315w5.a.b(hVar, gVar, kVar, this.f28724b);
        try {
            int iF = p315w5.e.f(hVar, gVar, kVar, this.f28723a);
            int iA = p315w5.e.a(iB);
            if (this.f28725c) {
                iF = iA;
            }
            InputStream inputStreamB = kVar.B();
            if (p315w5.e.f44942b.contains(Integer.valueOf(kVar.i0()))) {
                f((InputStream) k.h(inputStreamB, "Cannot transcode from null input stream!"), outputStream, p315w5.e.d(hVar, kVar), iF, num.intValue());
            } else {
                e((InputStream) k.h(inputStreamB, "Cannot transcode from null input stream!"), outputStream, p315w5.e.e(hVar, kVar), iF, num.intValue());
            }
            p132j4.b.b(inputStreamB);
            return new p315w5.b(iB != 1 ? 0 : 1);
        } catch (Throwable th) {
            p132j4.b.b(null);
            throw th;
        }
    }
}
