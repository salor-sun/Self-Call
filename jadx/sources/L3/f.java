package L3;

import D3.i;
import M3.l;
import M3.p;
import M3.t;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f8545a = t.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D3.b f8548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f8549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f8550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f8551g;

    class a implements ImageDecoder$OnPartialImageListener {
        a() {
        }

        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public f(int i10, int i11, D3.h hVar) {
        this.f8546b = i10;
        this.f8547c = i11;
        this.f8548d = (D3.b) hVar.c(p.f9589f);
        this.f8549e = (l) hVar.c(l.f9584h);
        D3.g gVar = p.f9593j;
        this.f8550f = hVar.c(gVar) != null && ((Boolean) hVar.c(gVar)).booleanValue();
        this.f8551g = (i) hVar.c(p.f9590g);
    }

    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f8545a.f(this.f8546b, this.f8547c, this.f8550f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f8548d == D3.b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f8546b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f8547c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f8549e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        i iVar = this.f8551g;
        if (iVar != null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((iVar == i.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i10 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
