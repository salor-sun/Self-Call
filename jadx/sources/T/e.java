package T;

import K0.n;
import K0.t;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f16459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f16460c;

    public static final class a implements d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f16461a;

        public a(float f10) {
            this.f16461a = f10;
        }

        @Override // T.d.b
        public int a(int i10, int i11, t tVar) {
            return Math.round(((i11 - i10) / 2.0f) * (1 + (tVar == t.Ltr ? this.f16461a : (-1) * this.f16461a)));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f16461a, ((a) obj).f16461a) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.f16461a);
        }

        public String toString() {
            return "Horizontal(bias=" + this.f16461a + ')';
        }
    }

    public static final class b implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f16462a;

        public b(float f10) {
            this.f16462a = f10;
        }

        @Override // T.d.c
        public int a(int i10, int i11) {
            return Math.round(((i11 - i10) / 2.0f) * (1 + this.f16462a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f16462a, ((b) obj).f16462a) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.f16462a);
        }

        public String toString() {
            return "Vertical(bias=" + this.f16462a + ')';
        }
    }

    public e(float f10, float f11) {
        this.f16459b = f10;
        this.f16460c = f11;
    }

    @Override // T.d
    public long a(long j10, long j11, t tVar) {
        float f10 = (((int) (j11 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        float f11 = (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f;
        float f12 = 1;
        return n.d((((long) Math.round(f10 * ((tVar == t.Ltr ? this.f16459b : (-1) * this.f16459b) + f12))) << 32) | (((long) Math.round(f11 * (f12 + this.f16460c))) & 4294967295L));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f16459b, eVar.f16459b) == 0 && Float.compare(this.f16460c, eVar.f16460c) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.f16459b) * 31) + Float.hashCode(this.f16460c);
    }

    public String toString() {
        return "BiasAlignment(horizontalBias=" + this.f16459b + ", verticalBias=" + this.f16460c + ')';
    }
}
