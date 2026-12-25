package p305v9;

import M3.l;
import expo.modules.image.enums.ContentFit;
import p026bb.n;

/* JADX INFO: renamed from: v9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3054b extends AbstractC3055c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final r f44635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ContentFit f44636k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f44637l;

    /* JADX INFO: renamed from: v9.b$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44638a;

        static {
            int[] iArr = new int[ContentFit.values().length];
            try {
                iArr[ContentFit.Contain.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentFit.Cover.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContentFit.ScaleDown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44638a = iArr;
        }
    }

    public C3054b(r rVar, ContentFit contentFit) {
        n.g(rVar, "target");
        n.g(contentFit, "contentFit");
        this.f44635j = rVar;
        this.f44636k = contentFit;
    }

    private final float c(float f10, float f11, float f12, float f13) {
        int i10 = a.f44638a[this.f44636k.ordinal()];
        if (i10 == 1) {
            return Math.min(f12 / f10, f13 / f11);
        }
        if (i10 == 2) {
            return Float.max(f12 / f10, f13 / f11);
        }
        if (i10 != 3) {
            return 1.0f;
        }
        if (f12 < f10 || f13 < f11) {
            return Math.min(f12 / f10, f13 / f11);
        }
        return 1.0f;
    }

    @Override // M3.l
    public l.g a(int i10, int i11, int i12, int i13) {
        return l.g.QUALITY;
    }

    @Override // M3.l
    public float b(int i10, int i11, int i12, int i13) {
        if (!this.f44637l) {
            this.f44635j.B(i10);
            this.f44635j.A(i11);
            this.f44637l = true;
        }
        if (i12 == Integer.MIN_VALUE || i13 == Integer.MIN_VALUE) {
            return 1.0f;
        }
        return Math.min(1.0f, c(i10, i11, i12, i13));
    }
}
