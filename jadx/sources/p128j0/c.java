package p128j0;

import Ma.n;
import Na.AbstractC1193n;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p111hb.g;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f37953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f37954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p128j0.a[] f37956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f37957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float[] f37958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f37959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f37960h;

    public enum a {
        Lsq2,
        Impulse;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f37964t = Ta.a.a(a());
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37965a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f37965a = iArr;
        }
    }

    public c(boolean z10, a aVar) {
        this.f37953a = z10;
        this.f37954b = aVar;
        if (z10 && aVar.equals(a.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i10 = b.f37965a[aVar.ordinal()];
        int i11 = 2;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new n();
            }
            i11 = 3;
        }
        this.f37955c = i11;
        this.f37956d = new p128j0.a[20];
        this.f37958f = new float[20];
        this.f37959g = new float[20];
        this.f37960h = new float[3];
    }

    private final float b(float[] fArr, float[] fArr2, int i10) {
        try {
            return e.j(fArr2, fArr, i10, 2, this.f37960h)[1];
        } catch (IllegalArgumentException unused) {
            return 0.0f;
        }
    }

    public final void a(long j10, float f10) {
        int i10 = (this.f37957e + 1) % 20;
        this.f37957e = i10;
        e.k(this.f37956d, i10, j10, f10);
    }

    public final float c() {
        float fG;
        float[] fArr = this.f37958f;
        float[] fArr2 = this.f37959g;
        int i10 = this.f37957e;
        p128j0.a aVar = this.f37956d[i10];
        if (aVar == null) {
            return 0.0f;
        }
        int i11 = 0;
        p128j0.a aVar2 = aVar;
        while (true) {
            p128j0.a aVar3 = this.f37956d[i10];
            if (aVar3 == null) {
                break;
            }
            float fB = aVar.b() - aVar3.b();
            float fAbs = Math.abs(aVar3.b() - aVar2.b());
            p128j0.a aVar4 = (this.f37954b == a.Lsq2 || this.f37953a) ? aVar3 : aVar;
            if (fB > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i11] = aVar3.a();
            fArr2[i11] = -fB;
            if (i10 == 0) {
                i10 = 20;
            }
            i10--;
            i11++;
            if (i11 >= 20) {
                break;
            }
            aVar2 = aVar4;
        }
        if (i11 < this.f37955c) {
            return 0.0f;
        }
        int i12 = b.f37965a[this.f37954b.ordinal()];
        if (i12 == 1) {
            fG = e.g(fArr, fArr2, i11, this.f37953a);
        } else {
            if (i12 != 2) {
                throw new n();
            }
            fG = b(fArr, fArr2, i11);
        }
        return fG * 1000;
    }

    public final float d(float f10) {
        if (!(f10 > 0.0f)) {
            p156l0.a.b("maximumVelocity should be a positive value. You specified=" + f10);
        }
        float fC = c();
        if (fC == 0.0f || Float.isNaN(fC)) {
            return 0.0f;
        }
        return fC > 0.0f ? g.h(fC, f10) : g.d(fC, -f10);
    }

    public final void e() {
        AbstractC1193n.y(this.f37956d, null, 0, 0, 6, null);
        this.f37957e = 0;
    }

    public /* synthetic */ c(boolean z10, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? a.Lsq2 : aVar);
    }
}
