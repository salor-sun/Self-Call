package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import java.util.Locale;
import p119i5.i;
import p132j4.p;
import p203o5.k;
import p245r5.g;
import p245r5.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class DalvikPurgeableDecoder implements p259s5.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final byte[] f28721b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f28722a = h.a();

    private static class OreoUtils {
        private OreoUtils() {
        }

        static void a(BitmapFactory.Options options, ColorSpace colorSpace) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
    }

    static {
        a.a();
        f28721b = new byte[]{-1, -39};
    }

    protected DalvikPurgeableDecoder() {
    }

    public static boolean e(p188n4.a aVar, int i10) {
        p174m4.h hVar = (p174m4.h) aVar.M();
        return i10 >= 2 && hVar.l(i10 + (-2)) == -1 && hVar.l(i10 - 1) == -39;
    }

    public static BitmapFactory.Options f(int i10, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i10;
        options.inMutable = true;
        return options;
    }

    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // p259s5.d
    public p188n4.a a(k kVar, Bitmap.Config config, Rect rect, int i10, ColorSpace colorSpace) {
        BitmapFactory.Options optionsF = f(kVar.J(), config);
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(optionsF, colorSpace);
        }
        p188n4.a aVarM = kVar.m();
        p132j4.k.g(aVarM);
        try {
            return g(d(aVarM, i10, optionsF));
        } finally {
            p188n4.a.E(aVarM);
        }
    }

    @Override // p259s5.d
    public p188n4.a b(k kVar, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsF = f(kVar.J(), config);
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(optionsF, colorSpace);
        }
        p188n4.a aVarM = kVar.m();
        p132j4.k.g(aVarM);
        try {
            return g(c(aVarM, optionsF));
        } finally {
            p188n4.a.E(aVarM);
        }
    }

    protected abstract Bitmap c(p188n4.a aVar, BitmapFactory.Options options);

    protected abstract Bitmap d(p188n4.a aVar, int i10, BitmapFactory.Options options);

    public p188n4.a g(Bitmap bitmap) {
        p132j4.k.g(bitmap);
        try {
            nativePinBitmap(bitmap);
            if (this.f28722a.g(bitmap)) {
                return p188n4.a.a0(bitmap, this.f28722a.e());
            }
            int iJ = p357z5.c.j(bitmap);
            bitmap.recycle();
            throw new i(String.format(Locale.US, "Attempted to pin a bitmap of size %d bytes. The current pool count is %d, the current pool size is %d bytes. The current pool max count is %d, the current pool max size is %d bytes.", Integer.valueOf(iJ), Integer.valueOf(this.f28722a.b()), Long.valueOf(this.f28722a.f()), Integer.valueOf(this.f28722a.c()), Integer.valueOf(this.f28722a.d())));
        } catch (Exception e10) {
            bitmap.recycle();
            throw p.a(e10);
        }
    }
}
