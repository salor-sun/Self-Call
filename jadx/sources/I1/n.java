package I1;

import D1.F;
import G1.AbstractC0879a;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f7408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f7411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f7412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f7416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f7418k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f7419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f7420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f7422d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f7423e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f7424f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f7425g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f7426h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f7427i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f7428j;

        public n a() {
            AbstractC0879a.j(this.f7419a, "The uri must be set.");
            return new n(this.f7419a, this.f7420b, this.f7421c, this.f7422d, this.f7423e, this.f7424f, this.f7425g, this.f7426h, this.f7427i, this.f7428j);
        }

        public b b(int i10) {
            this.f7427i = i10;
            return this;
        }

        public b c(byte[] bArr) {
            this.f7422d = bArr;
            return this;
        }

        public b d(int i10) {
            this.f7421c = i10;
            return this;
        }

        public b e(Map map) {
            this.f7423e = map;
            return this;
        }

        public b f(String str) {
            this.f7426h = str;
            return this;
        }

        public b g(long j10) {
            this.f7425g = j10;
            return this;
        }

        public b h(long j10) {
            this.f7424f = j10;
            return this;
        }

        public b i(Uri uri) {
            this.f7419a = uri;
            return this;
        }

        public b j(String str) {
            this.f7419a = Uri.parse(str);
            return this;
        }

        public b() {
            this.f7421c = 1;
            this.f7423e = Collections.EMPTY_MAP;
            this.f7425g = -1L;
        }

        private b(n nVar) {
            this.f7419a = nVar.f7408a;
            this.f7420b = nVar.f7409b;
            this.f7421c = nVar.f7410c;
            this.f7422d = nVar.f7411d;
            this.f7423e = nVar.f7412e;
            this.f7424f = nVar.f7414g;
            this.f7425g = nVar.f7415h;
            this.f7426h = nVar.f7416i;
            this.f7427i = nVar.f7417j;
            this.f7428j = nVar.f7418k;
        }
    }

    static {
        F.a("media3.datasource");
    }

    public static String c(int i10) {
        if (i10 == 1) {
            return "GET";
        }
        if (i10 == 2) {
            return "POST";
        }
        if (i10 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f7410c);
    }

    public boolean d(int i10) {
        return (this.f7417j & i10) == i10;
    }

    public n e(long j10) {
        long j11 = this.f7415h;
        return f(j10, j11 != -1 ? j11 - j10 : -1L);
    }

    public n f(long j10, long j11) {
        return (j10 == 0 && this.f7415h == j11) ? this : new n(this.f7408a, this.f7409b, this.f7410c, this.f7411d, this.f7412e, this.f7414g + j10, j11, this.f7416i, this.f7417j, this.f7418k);
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.f7408a + ", " + this.f7414g + ", " + this.f7415h + ", " + this.f7416i + ", " + this.f7417j + "]";
    }

    public n(Uri uri) {
        this(uri, 0L, -1L);
    }

    public n(Uri uri, long j10, long j11) {
        this(uri, j10, j11, null);
    }

    public n(Uri uri, long j10, long j11, String str) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j10, j11, str, 0, null);
    }

    private n(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        AbstractC0879a.a(j13 >= 0);
        AbstractC0879a.a(j11 >= 0);
        AbstractC0879a.a(j12 > 0 || j12 == -1);
        this.f7408a = (Uri) AbstractC0879a.e(uri);
        this.f7409b = j10;
        this.f7410c = i10;
        this.f7411d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f7412e = Collections.unmodifiableMap(new HashMap(map));
        this.f7414g = j11;
        this.f7413f = j13;
        this.f7415h = j12;
        this.f7416i = str;
        this.f7417j = i11;
        this.f7418k = obj;
    }
}
