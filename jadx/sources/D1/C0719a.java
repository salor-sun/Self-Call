package D1;

import G1.AbstractC0879a;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: D1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0719a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0719a f3046g = new C0719a(null, new C0030a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C0030a f3047h = new C0030a(0).l(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f3048i = G1.Y.G0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f3049j = G1.Y.G0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f3050k = G1.Y.G0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f3051l = G1.Y.G0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0030a[] f3057f;

    /* JADX INFO: renamed from: D1.a$a, reason: collision with other inner class name */
    public static final class C0030a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3058l = G1.Y.G0(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f3059m = G1.Y.G0(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f3060n = G1.Y.G0(2);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f3061o = G1.Y.G0(3);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f3062p = G1.Y.G0(4);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f3063q = G1.Y.G0(5);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f3064r = G1.Y.G0(6);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f3065s = G1.Y.G0(7);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final String f3066t = G1.Y.G0(8);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final String f3067u = G1.Y.G0(9);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        static final String f3068v = G1.Y.G0(10);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f3069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri[] f3072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final A[] f3073e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f3074f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f3075g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String[] f3076h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f3077i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f3078j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f3079k;

        public C0030a(long j10) {
            this(j10, -1, -1, new int[0], new A[0], new long[0], 0L, false, new String[0], false);
        }

        private static long[] a(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        private static int[] b(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        public static C0030a c(Bundle bundle) {
            long j10 = bundle.getLong(f3058l);
            int i10 = bundle.getInt(f3059m);
            int i11 = bundle.getInt(f3065s);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f3060n);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f3066t);
            int[] intArray = bundle.getIntArray(f3061o);
            long[] longArray = bundle.getLongArray(f3062p);
            long j11 = bundle.getLong(f3063q);
            boolean z10 = bundle.getBoolean(f3064r);
            ArrayList<String> stringArrayList = bundle.getStringArrayList(f3067u);
            boolean z11 = bundle.getBoolean(f3068v);
            if (intArray == null) {
                intArray = new int[0];
            }
            A[] aArrF = f(parcelableArrayList2, parcelableArrayList);
            if (longArray == null) {
                longArray = new long[0];
            }
            String[] strArr = new String[0];
            if (stringArrayList != null) {
                strArr = (String[]) stringArrayList.toArray(strArr);
            }
            return new C0030a(j10, i10, i11, intArray, aArrF, longArray, j11, z10, strArr, z11);
        }

        private ArrayList e() {
            ArrayList arrayList = new ArrayList();
            A[] aArr = this.f3073e;
            int length = aArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                A a10 = aArr[i10];
                arrayList.add(a10 == null ? null : a10.g());
            }
            return arrayList;
        }

        private static A[] f(ArrayList arrayList, ArrayList arrayList2) {
            int i10 = 0;
            if (arrayList != null) {
                A[] aArr = new A[arrayList.size()];
                while (i10 < arrayList.size()) {
                    Bundle bundle = (Bundle) arrayList.get(i10);
                    aArr[i10] = bundle == null ? null : A.b(bundle);
                    i10++;
                }
                return aArr;
            }
            if (arrayList2 == null) {
                return new A[0];
            }
            A[] aArr2 = new A[arrayList2.size()];
            while (i10 < arrayList2.size()) {
                Uri uri = (Uri) arrayList2.get(i10);
                aArr2[i10] = uri == null ? null : A.c(uri);
                i10++;
            }
            return aArr2;
        }

        public int d() {
            return g(-1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0030a.class == obj.getClass()) {
                C0030a c0030a = (C0030a) obj;
                if (this.f3069a == c0030a.f3069a && this.f3070b == c0030a.f3070b && this.f3071c == c0030a.f3071c && Arrays.equals(this.f3073e, c0030a.f3073e) && Arrays.equals(this.f3074f, c0030a.f3074f) && Arrays.equals(this.f3075g, c0030a.f3075g) && this.f3077i == c0030a.f3077i && this.f3078j == c0030a.f3078j && Arrays.equals(this.f3076h, c0030a.f3076h) && this.f3079k == c0030a.f3079k) {
                    return true;
                }
            }
            return false;
        }

        public int g(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f3074f;
                if (i12 >= iArr.length || this.f3078j || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public boolean h() {
            if (this.f3070b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f3070b; i10++) {
                int i11 = this.f3074f[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = ((this.f3070b * 31) + this.f3071c) * 31;
            long j10 = this.f3069a;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f3073e)) * 31) + Arrays.hashCode(this.f3074f)) * 31) + Arrays.hashCode(this.f3075g)) * 31;
            long j11 = this.f3077i;
            return ((((((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f3078j ? 1 : 0)) * 31) + Arrays.hashCode(this.f3076h)) * 31) + (this.f3079k ? 1 : 0);
        }

        public boolean i() {
            return this.f3079k && this.f3069a == Long.MIN_VALUE && this.f3070b == -1;
        }

        public boolean j() {
            return this.f3070b == -1 || d() < this.f3070b;
        }

        public Bundle k() {
            Bundle bundle = new Bundle();
            bundle.putLong(f3058l, this.f3069a);
            bundle.putInt(f3059m, this.f3070b);
            bundle.putInt(f3065s, this.f3071c);
            bundle.putParcelableArrayList(f3060n, new ArrayList<>(Arrays.asList(this.f3072d)));
            bundle.putParcelableArrayList(f3066t, e());
            bundle.putIntArray(f3061o, this.f3074f);
            bundle.putLongArray(f3062p, this.f3075g);
            bundle.putLong(f3063q, this.f3077i);
            bundle.putBoolean(f3064r, this.f3078j);
            bundle.putStringArrayList(f3067u, new ArrayList<>(Arrays.asList(this.f3076h)));
            bundle.putBoolean(f3068v, this.f3079k);
            return bundle;
        }

        public C0030a l(int i10) {
            int[] iArrB = b(this.f3074f, i10);
            long[] jArrA = a(this.f3075g, i10);
            return new C0030a(this.f3069a, i10, this.f3071c, iArrB, (A[]) Arrays.copyOf(this.f3073e, i10), jArrA, this.f3077i, this.f3078j, (String[]) Arrays.copyOf(this.f3076h, i10), this.f3079k);
        }

        private C0030a(long j10, int i10, int i11, int[] iArr, A[] aArr, long[] jArr, long j11, boolean z10, String[] strArr, boolean z11) {
            int i12 = 0;
            AbstractC0879a.a(iArr.length == aArr.length);
            this.f3069a = j10;
            this.f3070b = i10;
            this.f3071c = i11;
            this.f3074f = iArr;
            this.f3073e = aArr;
            this.f3075g = jArr;
            this.f3077i = j11;
            this.f3078j = z10;
            this.f3072d = new Uri[aArr.length];
            while (true) {
                Uri[] uriArr = this.f3072d;
                if (i12 >= uriArr.length) {
                    this.f3076h = strArr;
                    this.f3079k = z11;
                    return;
                } else {
                    A a10 = aArr[i12];
                    uriArr[i12] = a10 == null ? null : ((A.h) AbstractC0879a.e(a10.f2669b)).f2770a;
                    i12++;
                }
            }
        }
    }

    private C0719a(Object obj, C0030a[] c0030aArr, long j10, long j11, int i10) {
        this.f3052a = obj;
        this.f3054c = j10;
        this.f3055d = j11;
        this.f3053b = c0030aArr.length + i10;
        this.f3057f = c0030aArr;
        this.f3056e = i10;
    }

    public static C0719a a(Bundle bundle) {
        C0030a[] c0030aArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f3048i);
        if (parcelableArrayList == null) {
            c0030aArr = new C0030a[0];
        } else {
            C0030a[] c0030aArr2 = new C0030a[parcelableArrayList.size()];
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                c0030aArr2[i10] = C0030a.c((Bundle) parcelableArrayList.get(i10));
            }
            c0030aArr = c0030aArr2;
        }
        String str = f3049j;
        C0719a c0719a = f3046g;
        return new C0719a(null, c0030aArr, bundle.getLong(str, c0719a.f3054c), bundle.getLong(f3050k, c0719a.f3055d), bundle.getInt(f3051l, c0719a.f3056e));
    }

    private boolean f(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        C0030a c0030aB = b(i10);
        long j12 = c0030aB.f3069a;
        if (j12 == Long.MIN_VALUE) {
            return j11 == -9223372036854775807L || c0030aB.i() || j10 < j11;
        }
        return j10 < j12;
    }

    public C0030a b(int i10) {
        int i11 = this.f3056e;
        return i10 < i11 ? f3047h : this.f3057f[i10 - i11];
    }

    public int c(long j10, long j11) {
        if (j10 != Long.MIN_VALUE && (j11 == -9223372036854775807L || j10 < j11)) {
            int i10 = this.f3056e;
            while (i10 < this.f3053b && ((b(i10).f3069a != Long.MIN_VALUE && b(i10).f3069a <= j10) || !b(i10).j())) {
                i10++;
            }
            if (i10 < this.f3053b && (j11 == -9223372036854775807L || b(i10).f3069a <= j11)) {
                return i10;
            }
        }
        return -1;
    }

    public int d(long j10, long j11) {
        int i10 = this.f3053b - 1;
        int i11 = i10 - (e(i10) ? 1 : 0);
        while (i11 >= 0) {
            long j12 = j10;
            long j13 = j11;
            if (!f(j12, j13, i11)) {
                break;
            }
            i11--;
            j10 = j12;
            j11 = j13;
        }
        if (i11 < 0 || !b(i11).h()) {
            return -1;
        }
        return i11;
    }

    public boolean e(int i10) {
        return i10 == this.f3053b - 1 && b(i10).i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0719a.class == obj.getClass()) {
            C0719a c0719a = (C0719a) obj;
            if (Objects.equals(this.f3052a, c0719a.f3052a) && this.f3053b == c0719a.f3053b && this.f3054c == c0719a.f3054c && this.f3055d == c0719a.f3055d && this.f3056e == c0719a.f3056e && Arrays.equals(this.f3057f, c0719a.f3057f)) {
                return true;
            }
        }
        return false;
    }

    public Bundle g() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (C0030a c0030a : this.f3057f) {
            arrayList.add(c0030a.k());
        }
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArrayList(f3048i, arrayList);
        }
        long j10 = this.f3054c;
        C0719a c0719a = f3046g;
        if (j10 != c0719a.f3054c) {
            bundle.putLong(f3049j, j10);
        }
        long j11 = this.f3055d;
        if (j11 != c0719a.f3055d) {
            bundle.putLong(f3050k, j11);
        }
        int i10 = this.f3056e;
        if (i10 != c0719a.f3056e) {
            bundle.putInt(f3051l, i10);
        }
        return bundle;
    }

    public int hashCode() {
        int i10 = this.f3053b * 31;
        Object obj = this.f3052a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f3054c)) * 31) + ((int) this.f3055d)) * 31) + this.f3056e) * 31) + Arrays.hashCode(this.f3057f);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adsId=");
        sb2.append(this.f3052a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f3054c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f3057f.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f3057f[i10].f3069a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f3057f[i10].f3074f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f3057f[i10].f3074f[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append('R');
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.f3057f[i10].f3075g[i11]);
                sb2.append(')');
                if (i11 < this.f3057f[i10].f3074f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f3057f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }
}
