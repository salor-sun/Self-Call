package p102h2;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f36850a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f36851b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f36852c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f36853d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f36854e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f36855f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f36856g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f36858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36860d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f36861e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36862f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f36863g;

        public a() {
        }

        public boolean a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!F.l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f36857a = i11;
            this.f36858b = F.f36850a[3 - i12];
            int i15 = F.f36851b[i14];
            this.f36860d = i15;
            if (i11 == 2) {
                this.f36860d = i15 / 2;
            } else if (i11 == 0) {
                this.f36860d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.f36863g = F.k(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? F.f36852c[i13 - 1] : F.f36853d[i13 - 1];
                this.f36862f = i17;
                this.f36859c = (((i17 * 12) / this.f36860d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? F.f36854e[i13 - 1] : F.f36855f[i13 - 1];
                    this.f36862f = i18;
                    this.f36859c = ((i18 * 144) / this.f36860d) + i16;
                } else {
                    int i19 = F.f36856g[i13 - 1];
                    this.f36862f = i19;
                    this.f36859c = (((i12 == 1 ? 72 : 144) * i19) / this.f36860d) + i16;
                }
            }
            this.f36861e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a(a aVar) {
            this.f36857a = aVar.f36857a;
            this.f36858b = aVar.f36858b;
            this.f36859c = aVar.f36859c;
            this.f36860d = aVar.f36860d;
            this.f36861e = aVar.f36861e;
            this.f36862f = aVar.f36862f;
            this.f36863g = aVar.f36863g;
        }
    }

    public static int j(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = f36851b[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f36852c[i13 - 1] : f36853d[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? f36854e[i13 - 1] : f36855f[i13 - 1];
        } else {
            i15 = f36856g[i13 - 1];
        }
        if (i11 == 3) {
            return ((i15 * 144) / i16) + i17;
        }
        return (((i12 == 1 ? 72 : 144) * i15) / i16) + i17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i10, int i11) {
        if (i11 == 1) {
            return i10 == 3 ? 1152 : 576;
        }
        if (i11 == 2) {
            return 1152;
        }
        if (i11 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    public static int m(int i10) {
        int i11;
        int i12;
        if (!l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return k(i11, i12);
    }
}
