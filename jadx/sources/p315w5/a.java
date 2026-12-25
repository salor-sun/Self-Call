package p315w5;

import p006a5.b;
import p026bb.n;
import p119i5.g;
import p119i5.h;
import p203o5.k;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f44939a = new a();

    private a() {
    }

    public static final float a(h hVar, g gVar, k kVar) {
        n.g(hVar, "rotationOptions");
        n.g(kVar, "encodedImage");
        if (!k.W(kVar)) {
            throw new IllegalStateException("Check failed.");
        }
        if (gVar == null || gVar.f37668b <= 0 || gVar.f37667a <= 0 || kVar.getWidth() == 0 || kVar.getHeight() == 0) {
            return 1.0f;
        }
        int iD = f44939a.d(hVar, kVar);
        boolean z10 = iD == 90 || iD == 270;
        int height = z10 ? kVar.getHeight() : kVar.getWidth();
        int width = z10 ? kVar.getWidth() : kVar.getHeight();
        float f10 = gVar.f37667a / height;
        float f11 = gVar.f37668b / width;
        float fD = p111hb.g.d(f10, f11);
        p146k4.a.D("DownsampleUtil", "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", Integer.valueOf(gVar.f37667a), Integer.valueOf(gVar.f37668b), Integer.valueOf(height), Integer.valueOf(width), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(fD));
        return fD;
    }

    public static final int b(h hVar, g gVar, k kVar, int i10) {
        n.g(hVar, "rotationOptions");
        n.g(kVar, "encodedImage");
        if (!k.W(kVar)) {
            return 1;
        }
        float fA = a(hVar, gVar, kVar);
        int iF = kVar.z() == b.f19923b ? f(fA) : e(fA);
        int iMax = Math.max(kVar.getHeight(), kVar.getWidth());
        float f10 = gVar != null ? gVar.f37669c : i10;
        while (iMax / iF > f10) {
            iF = kVar.z() == b.f19923b ? iF * 2 : iF + 1;
        }
        return iF;
    }

    public static final int c(k kVar, int i10, int i11) {
        n.g(kVar, "encodedImage");
        int iJ = kVar.J();
        while ((((kVar.getWidth() * kVar.getHeight()) * i10) / iJ) / iJ > i11) {
            iJ *= 2;
        }
        return iJ;
    }

    private final int d(h hVar, k kVar) {
        if (!hVar.h()) {
            return 0;
        }
        int iU0 = kVar.u0();
        if (iU0 == 0 || iU0 == 90 || iU0 == 180 || iU0 == 270) {
            return iU0;
        }
        throw new IllegalStateException("Check failed.");
    }

    public static final int e(float f10) {
        if (f10 > 0.6666667f) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            double d10 = i10;
            if ((1.0d / d10) + ((1.0d / (Math.pow(d10, 2.0d) - d10)) * ((double) 0.33333334f)) <= f10) {
                return i10 - 1;
            }
            i10++;
        }
    }

    public static final int f(float f10) {
        if (f10 > 0.6666667f) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            int i11 = i10 * 2;
            double d10 = 1.0d / ((double) i11);
            if (d10 + (((double) 0.33333334f) * d10) <= f10) {
                return i10;
            }
            i10 = i11;
        }
    }
}
