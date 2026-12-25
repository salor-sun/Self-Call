package p315w5;

import android.graphics.Matrix;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p026bb.n;
import p119i5.g;
import p119i5.h;
import p132j4.f;
import p203o5.k;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f44941a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f44942b;

    static {
        f fVarJ = f.j(2, 7, 4, 5);
        n.f(fVarJ, "of(...)");
        f44942b = fVarJ;
    }

    private e() {
    }

    public static final int a(int i10) {
        return Math.max(1, 8 / i10);
    }

    public static final float b(g gVar, int i10, int i11) {
        if (gVar == null) {
            return 1.0f;
        }
        float f10 = i10;
        float f11 = i11;
        float fMax = Math.max(gVar.f37667a / f10, gVar.f37668b / f11);
        float f12 = f10 * fMax;
        float f13 = gVar.f37669c;
        if (f12 > f13) {
            fMax = f13 / f10;
        }
        return f11 * fMax > f13 ? f13 / f11 : fMax;
    }

    private final int c(k kVar) {
        int iU0 = kVar.u0();
        if (iU0 == 90 || iU0 == 180 || iU0 == 270) {
            return kVar.u0();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int d(h hVar, k kVar) {
        n.g(hVar, "rotationOptions");
        n.g(kVar, "encodedImage");
        int iI0 = kVar.i0();
        f fVar = f44942b;
        int iIndexOf = fVar.indexOf(Integer.valueOf(iI0));
        if (iIndexOf < 0) {
            throw new IllegalArgumentException("Only accepts inverted exif orientations");
        }
        E e10 = fVar.get((iIndexOf + ((!hVar.h() ? hVar.f() : 0) / 90)) % fVar.size());
        n.f(e10, "get(...)");
        return ((Number) e10).intValue();
    }

    public static final int e(h hVar, k kVar) {
        n.g(hVar, "rotationOptions");
        n.g(kVar, "encodedImage");
        if (!hVar.g()) {
            return 0;
        }
        int iC = f44941a.c(kVar);
        return hVar.h() ? iC : (iC + hVar.f()) % 360;
    }

    public static final int f(h hVar, g gVar, k kVar, boolean z10) {
        n.g(hVar, "rotationOptions");
        n.g(kVar, "encodedImage");
        if (!z10 || gVar == null) {
            return 8;
        }
        int iE = e(hVar, kVar);
        int iD = f44942b.contains(Integer.valueOf(kVar.i0())) ? d(hVar, kVar) : 0;
        boolean z11 = iE == 90 || iE == 270 || iD == 5 || iD == 7;
        int iK = k(b(gVar, z11 ? kVar.getHeight() : kVar.getWidth(), z11 ? kVar.getWidth() : kVar.getHeight()), gVar.f37670d);
        if (iK > 8) {
            return 8;
        }
        if (iK < 1) {
            return 1;
        }
        return iK;
    }

    public static final Matrix g(k kVar, h hVar) {
        n.g(kVar, "encodedImage");
        n.g(hVar, "rotationOptions");
        if (f44942b.contains(Integer.valueOf(kVar.i0()))) {
            return f44941a.h(d(hVar, kVar));
        }
        int iE = e(hVar, kVar);
        if (iE == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(iE);
        return matrix;
    }

    private final Matrix h(int i10) {
        Matrix matrix = new Matrix();
        if (i10 == 2) {
            matrix.setScale(-1.0f, 1.0f);
            return matrix;
        }
        if (i10 == 7) {
            matrix.setRotate(-90.0f);
            matrix.postScale(-1.0f, 1.0f);
            return matrix;
        }
        if (i10 == 4) {
            matrix.setRotate(180.0f);
            matrix.postScale(-1.0f, 1.0f);
            return matrix;
        }
        if (i10 != 5) {
            return null;
        }
        matrix.setRotate(90.0f);
        matrix.postScale(-1.0f, 1.0f);
        return matrix;
    }

    public static final boolean i(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static final boolean j(int i10) {
        return i10 >= 0 && i10 <= 270 && i10 % 90 == 0;
    }

    public static final int k(float f10, float f11) {
        return (int) (f11 + (f10 * 8));
    }
}
