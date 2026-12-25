package M3;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f9577a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f9578b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f9579c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f9580d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f9581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f9582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f9583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final D3.g f9584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final boolean f9585i;

    private static class a extends l {
        a() {
        }

        @Override // M3.l
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // M3.l
        public float b(int i10, int i11, int i12, int i13) {
            int iMin = Math.min(i11 / i13, i10 / i12);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    private static class b extends l {
        b() {
        }

        @Override // M3.l
        public g a(int i10, int i11, int i12, int i13) {
            return g.MEMORY;
        }

        @Override // M3.l
        public float b(int i10, int i11, int i12, int i13) {
            int iCeil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    private static class c extends l {
        c() {
        }

        @Override // M3.l
        public g a(int i10, int i11, int i12, int i13) {
            return b(i10, i11, i12, i13) == 1.0f ? g.QUALITY : l.f9579c.a(i10, i11, i12, i13);
        }

        @Override // M3.l
        public float b(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, l.f9579c.b(i10, i11, i12, i13));
        }
    }

    private static class d extends l {
        d() {
        }

        @Override // M3.l
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // M3.l
        public float b(int i10, int i11, int i12, int i13) {
            return Math.max(i12 / i10, i13 / i11);
        }
    }

    private static class e extends l {
        e() {
        }

        @Override // M3.l
        public g a(int i10, int i11, int i12, int i13) {
            return l.f9585i ? g.QUALITY : g.MEMORY;
        }

        @Override // M3.l
        public float b(int i10, int i11, int i12, int i13) {
            if (l.f9585i) {
                return Math.min(i12 / i10, i13 / i11);
            }
            int iMax = Math.max(i11 / i13, i10 / i12);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    private static class f extends l {
        f() {
        }

        @Override // M3.l
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // M3.l
        public float b(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }
    }

    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f9581e = dVar;
        f9582f = new f();
        f9583g = dVar;
        f9584h = D3.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f9585i = true;
    }

    public abstract g a(int i10, int i11, int i12, int i13);

    public abstract float b(int i10, int i11, int i12, int i13);
}
