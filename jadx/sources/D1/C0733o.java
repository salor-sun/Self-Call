package D1;

import G1.AbstractC0879a;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: D1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0733o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0733o f3263e = new b(0).e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3264f = G1.Y.G0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f3265g = G1.Y.G0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3266h = G1.Y.G0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f3267i = G1.Y.G0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3271d;

    /* JADX INFO: renamed from: D1.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3275d;

        public b(int i10) {
            this.f3272a = i10;
        }

        public C0733o e() {
            AbstractC0879a.a(this.f3273b <= this.f3274c);
            return new C0733o(this);
        }

        public b f(int i10) {
            this.f3274c = i10;
            return this;
        }

        public b g(int i10) {
            this.f3273b = i10;
            return this;
        }

        public b h(String str) {
            AbstractC0879a.a(this.f3272a != 0 || str == null);
            this.f3275d = str;
            return this;
        }
    }

    public static C0733o a(Bundle bundle) {
        int i10 = bundle.getInt(f3264f, 0);
        int i11 = bundle.getInt(f3265g, 0);
        int i12 = bundle.getInt(f3266h, 0);
        return new b(i10).g(i11).f(i12).h(bundle.getString(f3267i)).e();
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        int i10 = this.f3268a;
        if (i10 != 0) {
            bundle.putInt(f3264f, i10);
        }
        int i11 = this.f3269b;
        if (i11 != 0) {
            bundle.putInt(f3265g, i11);
        }
        int i12 = this.f3270c;
        if (i12 != 0) {
            bundle.putInt(f3266h, i12);
        }
        String str = this.f3271d;
        if (str != null) {
            bundle.putString(f3267i, str);
        }
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0733o)) {
            return false;
        }
        C0733o c0733o = (C0733o) obj;
        return this.f3268a == c0733o.f3268a && this.f3269b == c0733o.f3269b && this.f3270c == c0733o.f3270c && Objects.equals(this.f3271d, c0733o.f3271d);
    }

    public int hashCode() {
        int i10 = (((((527 + this.f3268a) * 31) + this.f3269b) * 31) + this.f3270c) * 31;
        String str = this.f3271d;
        return i10 + (str == null ? 0 : str.hashCode());
    }

    private C0733o(b bVar) {
        this.f3268a = bVar.f3272a;
        this.f3269b = bVar.f3273b;
        this.f3270c = bVar.f3274c;
        this.f3271d = bVar.f3275d;
    }
}
