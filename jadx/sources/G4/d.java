package G4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f6364a = a.BITMAP_ONLY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6365b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f6366c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6367d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6368e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6369f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6370g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6371h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6372i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6373j = false;

    public enum a {
        OVERLAY_COLOR,
        BITMAP_ONLY
    }

    public static d a(float f10) {
        return new d().m(f10);
    }

    private float[] e() {
        if (this.f6366c == null) {
            this.f6366c = new float[8];
        }
        return this.f6366c;
    }

    public int b() {
        return this.f6369f;
    }

    public float c() {
        return this.f6368e;
    }

    public float[] d() {
        return this.f6366c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f6365b == dVar.f6365b && this.f6367d == dVar.f6367d && Float.compare(dVar.f6368e, this.f6368e) == 0 && this.f6369f == dVar.f6369f && Float.compare(dVar.f6370g, this.f6370g) == 0 && this.f6364a == dVar.f6364a && this.f6371h == dVar.f6371h && this.f6372i == dVar.f6372i) {
            return Arrays.equals(this.f6366c, dVar.f6366c);
        }
        return false;
    }

    public int f() {
        return this.f6367d;
    }

    public float g() {
        return this.f6370g;
    }

    public boolean h() {
        return this.f6372i;
    }

    public int hashCode() {
        a aVar = this.f6364a;
        int iHashCode = (((aVar != null ? aVar.hashCode() : 0) * 31) + (this.f6365b ? 1 : 0)) * 31;
        float[] fArr = this.f6366c;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.f6367d) * 31;
        float f10 = this.f6368e;
        int iFloatToIntBits = (((iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + this.f6369f) * 31;
        float f11 = this.f6370g;
        return ((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + (this.f6371h ? 1 : 0)) * 31) + (this.f6372i ? 1 : 0);
    }

    public boolean i() {
        return this.f6373j;
    }

    public boolean j() {
        return this.f6365b;
    }

    public a k() {
        return this.f6364a;
    }

    public boolean l() {
        return this.f6371h;
    }

    public d m(float f10) {
        Arrays.fill(e(), f10);
        return this;
    }

    public d n(int i10) {
        this.f6367d = i10;
        this.f6364a = a.OVERLAY_COLOR;
        return this;
    }

    public d o(boolean z10) {
        this.f6372i = z10;
        return this;
    }

    public d p(a aVar) {
        this.f6364a = aVar;
        return this;
    }
}
