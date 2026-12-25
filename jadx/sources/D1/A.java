package D1;

import G1.AbstractC0879a;
import G1.AbstractC0886h;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1938v;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final A f2661i = new c().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f2662j = G1.Y.G0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f2663k = G1.Y.G0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f2664l = G1.Y.G0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f2665m = G1.Y.G0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f2666n = G1.Y.G0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f2667o = G1.Y.G0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f2669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f2670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f2671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f2672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f2673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f2674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f2675h;

    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f2676c = G1.Y.G0(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f2677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f2678b;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f2679a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Object f2680b;

            public a(Uri uri) {
                this.f2679a = uri;
            }

            public b c() {
                return new b(this);
            }
        }

        public static b a(Bundle bundle) {
            Uri uri = (Uri) bundle.getParcelable(f2676c);
            AbstractC0879a.e(uri);
            return new a(uri).c();
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f2676c, this.f2677a);
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2677a.equals(bVar.f2677a) && Objects.equals(this.f2678b, bVar.f2678b);
        }

        public int hashCode() {
            int iHashCode = this.f2677a.hashCode() * 31;
            Object obj = this.f2678b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        private b(a aVar) {
            this.f2677a = aVar.f2679a;
            this.f2678b = aVar.f2680b;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f2682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f2683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d.a f2684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f.a f2685e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f2686f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f2687g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private AbstractC1937u f2688h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private b f2689i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f2690j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f2691k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private G f2692l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private g.a f2693m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private i f2694n;

        public A a() {
            h hVar;
            AbstractC0879a.g(this.f2685e.f2739b == null || this.f2685e.f2738a != null);
            Uri uri = this.f2682b;
            if (uri != null) {
                hVar = new h(uri, this.f2683c, this.f2685e.f2738a != null ? this.f2685e.i() : null, this.f2689i, this.f2686f, this.f2687g, this.f2688h, this.f2690j, this.f2691k);
            } else {
                hVar = null;
            }
            String str = this.f2681a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarH = this.f2684d.h();
            g gVarF = this.f2693m.f();
            G g10 = this.f2692l;
            if (g10 == null) {
                g10 = G.f2813K;
            }
            return new A(str2, eVarH, hVar, gVarF, g10, this.f2694n);
        }

        public c b(g gVar) {
            this.f2693m = gVar.a();
            return this;
        }

        public c c(String str) {
            this.f2681a = (String) AbstractC0879a.e(str);
            return this;
        }

        public c d(G g10) {
            this.f2692l = g10;
            return this;
        }

        public c e(i iVar) {
            this.f2694n = iVar;
            return this;
        }

        public c f(List list) {
            this.f2688h = AbstractC1937u.z(list);
            return this;
        }

        public c g(Object obj) {
            this.f2690j = obj;
            return this;
        }

        public c h(Uri uri) {
            this.f2682b = uri;
            return this;
        }

        public c i(String str) {
            return h(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f2684d = new d.a();
            this.f2685e = new f.a();
            this.f2686f = Collections.EMPTY_LIST;
            this.f2688h = AbstractC1937u.F();
            this.f2693m = new g.a();
            this.f2694n = i.f2780d;
            this.f2691k = -9223372036854775807L;
        }

        private c(A a10) {
            f.a aVar;
            this();
            this.f2684d = a10.f2673f.a();
            this.f2681a = a10.f2668a;
            this.f2692l = a10.f2672e;
            this.f2693m = a10.f2671d.a();
            this.f2694n = a10.f2675h;
            h hVar = a10.f2669b;
            if (hVar != null) {
                this.f2687g = hVar.f2775f;
                this.f2683c = hVar.f2771b;
                this.f2682b = hVar.f2770a;
                this.f2686f = hVar.f2774e;
                this.f2688h = hVar.f2776g;
                this.f2690j = hVar.f2778i;
                f fVar = hVar.f2772c;
                if (fVar != null) {
                    aVar = fVar.b();
                } else {
                    aVar = new f.a();
                }
                this.f2685e = aVar;
                this.f2689i = hVar.f2773d;
                this.f2691k = hVar.f2779j;
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final d f2695i = new a().g();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f2696j = G1.Y.G0(0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2697k = G1.Y.G0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2698l = G1.Y.G0(2);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f2699m = G1.Y.G0(3);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f2700n = G1.Y.G0(4);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f2701o = G1.Y.G0(5);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String f2702p = G1.Y.G0(6);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f2703q = G1.Y.G0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f2704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f2706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f2707d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f2708e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f2709f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f2710g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f2711h;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f2712a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f2713b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f2714c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f2715d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f2716e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f2717f;

            public d g() {
                return new d(this);
            }

            public e h() {
                return new e(this);
            }

            public a i(boolean z10) {
                this.f2717f = z10;
                return this;
            }

            public a j(long j10) {
                return k(G1.Y.U0(j10));
            }

            public a k(long j10) {
                AbstractC0879a.a(j10 == Long.MIN_VALUE || j10 >= 0);
                this.f2713b = j10;
                return this;
            }

            public a l(boolean z10) {
                this.f2715d = z10;
                return this;
            }

            public a m(boolean z10) {
                this.f2714c = z10;
                return this;
            }

            public a n(long j10) {
                return o(G1.Y.U0(j10));
            }

            public a o(long j10) {
                AbstractC0879a.a(j10 >= 0);
                this.f2712a = j10;
                return this;
            }

            public a p(boolean z10) {
                this.f2716e = z10;
                return this;
            }

            public a() {
                this.f2713b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f2712a = dVar.f2705b;
                this.f2713b = dVar.f2707d;
                this.f2714c = dVar.f2708e;
                this.f2715d = dVar.f2709f;
                this.f2716e = dVar.f2710g;
                this.f2717f = dVar.f2711h;
            }
        }

        public static e b(Bundle bundle) {
            a aVar = new a();
            String str = f2696j;
            d dVar = f2695i;
            a aVarI = aVar.n(bundle.getLong(str, dVar.f2704a)).j(bundle.getLong(f2697k, dVar.f2706c)).m(bundle.getBoolean(f2698l, dVar.f2708e)).l(bundle.getBoolean(f2699m, dVar.f2709f)).p(bundle.getBoolean(f2700n, dVar.f2710g)).i(bundle.getBoolean(f2703q, dVar.f2711h));
            long j10 = bundle.getLong(f2701o, dVar.f2705b);
            if (j10 != dVar.f2705b) {
                aVarI.o(j10);
            }
            long j11 = bundle.getLong(f2702p, dVar.f2707d);
            if (j11 != dVar.f2707d) {
                aVarI.k(j11);
            }
            return aVarI.h();
        }

        public a a() {
            return new a();
        }

        public Bundle c() {
            Bundle bundle = new Bundle();
            long j10 = this.f2704a;
            d dVar = f2695i;
            if (j10 != dVar.f2704a) {
                bundle.putLong(f2696j, j10);
            }
            long j11 = this.f2706c;
            if (j11 != dVar.f2706c) {
                bundle.putLong(f2697k, j11);
            }
            long j12 = this.f2705b;
            if (j12 != dVar.f2705b) {
                bundle.putLong(f2701o, j12);
            }
            long j13 = this.f2707d;
            if (j13 != dVar.f2707d) {
                bundle.putLong(f2702p, j13);
            }
            boolean z10 = this.f2708e;
            if (z10 != dVar.f2708e) {
                bundle.putBoolean(f2698l, z10);
            }
            boolean z11 = this.f2709f;
            if (z11 != dVar.f2709f) {
                bundle.putBoolean(f2699m, z11);
            }
            boolean z12 = this.f2710g;
            if (z12 != dVar.f2710g) {
                bundle.putBoolean(f2700n, z12);
            }
            boolean z13 = this.f2711h;
            if (z13 != dVar.f2711h) {
                bundle.putBoolean(f2703q, z13);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f2705b == dVar.f2705b && this.f2707d == dVar.f2707d && this.f2708e == dVar.f2708e && this.f2709f == dVar.f2709f && this.f2710g == dVar.f2710g && this.f2711h == dVar.f2711h;
        }

        public int hashCode() {
            long j10 = this.f2705b;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f2707d;
            return ((((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f2708e ? 1 : 0)) * 31) + (this.f2709f ? 1 : 0)) * 31) + (this.f2710g ? 1 : 0)) * 31) + (this.f2711h ? 1 : 0);
        }

        private d(a aVar) {
            this.f2704a = G1.Y.B1(aVar.f2712a);
            this.f2706c = G1.Y.B1(aVar.f2713b);
            this.f2705b = aVar.f2712a;
            this.f2707d = aVar.f2713b;
            this.f2708e = aVar.f2714c;
            this.f2709f = aVar.f2715d;
            this.f2710g = aVar.f2716e;
            this.f2711h = aVar.f2717f;
        }
    }

    public static final class e extends d {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final e f2718r = new d.a().h();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2719l = G1.Y.G0(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f2720m = G1.Y.G0(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f2721n = G1.Y.G0(2);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f2722o = G1.Y.G0(3);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String f2723p = G1.Y.G0(4);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f2724q = G1.Y.G0(5);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f2725r = G1.Y.G0(6);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f2726s = G1.Y.G0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f2727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f2728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f2729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AbstractC1938v f2730d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AbstractC1938v f2731e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f2732f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f2733g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f2734h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AbstractC1937u f2735i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AbstractC1937u f2736j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final byte[] f2737k;

        public static f c(Bundle bundle) {
            UUID uuidFromString = UUID.fromString((String) AbstractC0879a.e(bundle.getString(f2719l)));
            Uri uri = (Uri) bundle.getParcelable(f2720m);
            AbstractC1938v abstractC1938vB = AbstractC0886h.b(AbstractC0886h.e(bundle, f2721n, Bundle.EMPTY));
            boolean z10 = bundle.getBoolean(f2722o, false);
            boolean z11 = bundle.getBoolean(f2723p, false);
            boolean z12 = bundle.getBoolean(f2724q, false);
            AbstractC1937u abstractC1937uZ = AbstractC1937u.z(AbstractC0886h.f(bundle, f2725r, new ArrayList()));
            return new a(uuidFromString).n(uri).m(abstractC1938vB).o(z10).j(z12).p(z11).k(abstractC1937uZ).l(bundle.getByteArray(f2726s)).i();
        }

        public a b() {
            return new a();
        }

        public byte[] d() {
            byte[] bArr = this.f2737k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public Bundle e() {
            Bundle bundle = new Bundle();
            bundle.putString(f2719l, this.f2727a.toString());
            Uri uri = this.f2729c;
            if (uri != null) {
                bundle.putParcelable(f2720m, uri);
            }
            if (!this.f2731e.isEmpty()) {
                bundle.putBundle(f2721n, AbstractC0886h.g(this.f2731e));
            }
            boolean z10 = this.f2732f;
            if (z10) {
                bundle.putBoolean(f2722o, z10);
            }
            boolean z11 = this.f2733g;
            if (z11) {
                bundle.putBoolean(f2723p, z11);
            }
            boolean z12 = this.f2734h;
            if (z12) {
                bundle.putBoolean(f2724q, z12);
            }
            if (!this.f2736j.isEmpty()) {
                bundle.putIntegerArrayList(f2725r, new ArrayList<>(this.f2736j));
            }
            byte[] bArr = this.f2737k;
            if (bArr != null) {
                bundle.putByteArray(f2726s, bArr);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f2727a.equals(fVar.f2727a) && Objects.equals(this.f2729c, fVar.f2729c) && Objects.equals(this.f2731e, fVar.f2731e) && this.f2732f == fVar.f2732f && this.f2734h == fVar.f2734h && this.f2733g == fVar.f2733g && this.f2736j.equals(fVar.f2736j) && Arrays.equals(this.f2737k, fVar.f2737k);
        }

        public int hashCode() {
            int iHashCode = this.f2727a.hashCode() * 31;
            Uri uri = this.f2729c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f2731e.hashCode()) * 31) + (this.f2732f ? 1 : 0)) * 31) + (this.f2734h ? 1 : 0)) * 31) + (this.f2733g ? 1 : 0)) * 31) + this.f2736j.hashCode()) * 31) + Arrays.hashCode(this.f2737k);
        }

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private UUID f2738a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Uri f2739b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private AbstractC1938v f2740c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f2741d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f2742e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f2743f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private AbstractC1937u f2744g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private byte[] f2745h;

            public f i() {
                return new f(this);
            }

            public a j(boolean z10) {
                this.f2743f = z10;
                return this;
            }

            public a k(List list) {
                this.f2744g = AbstractC1937u.z(list);
                return this;
            }

            public a l(byte[] bArr) {
                this.f2745h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            public a m(Map map) {
                this.f2740c = AbstractC1938v.c(map);
                return this;
            }

            public a n(Uri uri) {
                this.f2739b = uri;
                return this;
            }

            public a o(boolean z10) {
                this.f2741d = z10;
                return this;
            }

            public a p(boolean z10) {
                this.f2742e = z10;
                return this;
            }

            public a(UUID uuid) {
                this();
                this.f2738a = uuid;
            }

            private a() {
                this.f2740c = AbstractC1938v.l();
                this.f2742e = true;
                this.f2744g = AbstractC1937u.F();
            }

            private a(f fVar) {
                this.f2738a = fVar.f2727a;
                this.f2739b = fVar.f2729c;
                this.f2740c = fVar.f2731e;
                this.f2741d = fVar.f2732f;
                this.f2742e = fVar.f2733g;
                this.f2743f = fVar.f2734h;
                this.f2744g = fVar.f2736j;
                this.f2745h = fVar.f2737k;
            }
        }

        private f(a aVar) {
            AbstractC0879a.g((aVar.f2743f && aVar.f2739b == null) ? false : true);
            UUID uuid = (UUID) AbstractC0879a.e(aVar.f2738a);
            this.f2727a = uuid;
            this.f2728b = uuid;
            this.f2729c = aVar.f2739b;
            this.f2730d = aVar.f2740c;
            this.f2731e = aVar.f2740c;
            this.f2732f = aVar.f2741d;
            this.f2734h = aVar.f2743f;
            this.f2733g = aVar.f2742e;
            this.f2735i = aVar.f2744g;
            this.f2736j = aVar.f2744g;
            this.f2737k = aVar.f2745h != null ? Arrays.copyOf(aVar.f2745h, aVar.f2745h.length) : null;
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g f2746f = new a().f();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f2747g = G1.Y.G0(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f2748h = G1.Y.G0(1);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f2749i = G1.Y.G0(2);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f2750j = G1.Y.G0(3);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2751k = G1.Y.G0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f2752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f2754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f2755d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f2756e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f2757a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f2758b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f2759c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f2760d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f2761e;

            public g f() {
                return new g(this);
            }

            public a g(long j10) {
                this.f2759c = j10;
                return this;
            }

            public a h(float f10) {
                this.f2761e = f10;
                return this;
            }

            public a i(long j10) {
                this.f2758b = j10;
                return this;
            }

            public a j(float f10) {
                this.f2760d = f10;
                return this;
            }

            public a k(long j10) {
                this.f2757a = j10;
                return this;
            }

            public a() {
                this.f2757a = -9223372036854775807L;
                this.f2758b = -9223372036854775807L;
                this.f2759c = -9223372036854775807L;
                this.f2760d = -3.4028235E38f;
                this.f2761e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f2757a = gVar.f2752a;
                this.f2758b = gVar.f2753b;
                this.f2759c = gVar.f2754c;
                this.f2760d = gVar.f2755d;
                this.f2761e = gVar.f2756e;
            }
        }

        public static g b(Bundle bundle) {
            a aVar = new a();
            String str = f2747g;
            g gVar = f2746f;
            return aVar.k(bundle.getLong(str, gVar.f2752a)).i(bundle.getLong(f2748h, gVar.f2753b)).g(bundle.getLong(f2749i, gVar.f2754c)).j(bundle.getFloat(f2750j, gVar.f2755d)).h(bundle.getFloat(f2751k, gVar.f2756e)).f();
        }

        public a a() {
            return new a();
        }

        public Bundle c() {
            Bundle bundle = new Bundle();
            long j10 = this.f2752a;
            g gVar = f2746f;
            if (j10 != gVar.f2752a) {
                bundle.putLong(f2747g, j10);
            }
            long j11 = this.f2753b;
            if (j11 != gVar.f2753b) {
                bundle.putLong(f2748h, j11);
            }
            long j12 = this.f2754c;
            if (j12 != gVar.f2754c) {
                bundle.putLong(f2749i, j12);
            }
            float f10 = this.f2755d;
            if (f10 != gVar.f2755d) {
                bundle.putFloat(f2750j, f10);
            }
            float f11 = this.f2756e;
            if (f11 != gVar.f2756e) {
                bundle.putFloat(f2751k, f11);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f2752a == gVar.f2752a && this.f2753b == gVar.f2753b && this.f2754c == gVar.f2754c && this.f2755d == gVar.f2755d && this.f2756e == gVar.f2756e;
        }

        public int hashCode() {
            long j10 = this.f2752a;
            long j11 = this.f2753b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f2754c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f2755d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f2756e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        private g(a aVar) {
            this(aVar.f2757a, aVar.f2758b, aVar.f2759c, aVar.f2760d, aVar.f2761e);
        }

        public g(long j10, long j11, long j12, float f10, float f11) {
            this.f2752a = j10;
            this.f2753b = j11;
            this.f2754c = j12;
            this.f2755d = f10;
            this.f2756e = f11;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2762k = G1.Y.G0(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2763l = G1.Y.G0(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f2764m = G1.Y.G0(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f2765n = G1.Y.G0(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f2766o = G1.Y.G0(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f2767p = G1.Y.G0(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f2768q = G1.Y.G0(6);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f2769r = G1.Y.G0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f2770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f2772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f2773d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f2774e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f2775f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AbstractC1937u f2776g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List f2777h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Object f2778i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f2779j;

        public static h a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f2764m);
            f fVarC = bundle2 == null ? null : f.c(bundle2);
            Bundle bundle3 = bundle.getBundle(f2765n);
            b bVarA = bundle3 != null ? b.a(bundle3) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f2766o);
            AbstractC1937u abstractC1937uF = parcelableArrayList == null ? AbstractC1937u.F() : AbstractC0886h.d(new p009a8.e() { // from class: D1.D
                @Override // p009a8.e
                public final Object apply(Object obj) {
                    return Q.f((Bundle) obj);
                }
            }, parcelableArrayList);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f2768q);
            return new h((Uri) AbstractC0879a.e((Uri) bundle.getParcelable(f2762k)), bundle.getString(f2763l), fVarC, bVarA, abstractC1937uF, bundle.getString(f2767p), parcelableArrayList2 == null ? AbstractC1937u.F() : AbstractC0886h.d(new p009a8.e() { // from class: D1.E
                @Override // p009a8.e
                public final Object apply(Object obj) {
                    return A.k.b((Bundle) obj);
                }
            }, parcelableArrayList2), null, bundle.getLong(f2769r, -9223372036854775807L));
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f2762k, this.f2770a);
            String str = this.f2771b;
            if (str != null) {
                bundle.putString(f2763l, str);
            }
            f fVar = this.f2772c;
            if (fVar != null) {
                bundle.putBundle(f2764m, fVar.e());
            }
            b bVar = this.f2773d;
            if (bVar != null) {
                bundle.putBundle(f2765n, bVar.b());
            }
            if (!this.f2774e.isEmpty()) {
                bundle.putParcelableArrayList(f2766o, AbstractC0886h.h(this.f2774e, new p009a8.e() { // from class: D1.B
                    @Override // p009a8.e
                    public final Object apply(Object obj) {
                        return ((Q) obj).g();
                    }
                }));
            }
            String str2 = this.f2775f;
            if (str2 != null) {
                bundle.putString(f2767p, str2);
            }
            if (!this.f2776g.isEmpty()) {
                bundle.putParcelableArrayList(f2768q, AbstractC0886h.h(this.f2776g, new p009a8.e() { // from class: D1.C
                    @Override // p009a8.e
                    public final Object apply(Object obj) {
                        return ((A.k) obj).c();
                    }
                }));
            }
            long j10 = this.f2779j;
            if (j10 != -9223372036854775807L) {
                bundle.putLong(f2769r, j10);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f2770a.equals(hVar.f2770a) && Objects.equals(this.f2771b, hVar.f2771b) && Objects.equals(this.f2772c, hVar.f2772c) && Objects.equals(this.f2773d, hVar.f2773d) && this.f2774e.equals(hVar.f2774e) && Objects.equals(this.f2775f, hVar.f2775f) && this.f2776g.equals(hVar.f2776g) && Objects.equals(this.f2778i, hVar.f2778i) && this.f2779j == hVar.f2779j;
        }

        public int hashCode() {
            int iHashCode = this.f2770a.hashCode() * 31;
            String str = this.f2771b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f2772c;
            int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            b bVar = this.f2773d;
            int iHashCode4 = (((iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.f2774e.hashCode()) * 31;
            String str2 = this.f2775f;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f2776g.hashCode()) * 31;
            Object obj = this.f2778i;
            return (int) ((((long) (iHashCode5 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f2779j);
        }

        private h(Uri uri, String str, f fVar, b bVar, List list, String str2, AbstractC1937u abstractC1937u, Object obj, long j10) {
            this.f2770a = uri;
            this.f2771b = I.u(str);
            this.f2772c = fVar;
            this.f2773d = bVar;
            this.f2774e = list;
            this.f2775f = str2;
            this.f2776g = abstractC1937u;
            AbstractC1937u.a aVarS = AbstractC1937u.s();
            for (int i10 = 0; i10 < abstractC1937u.size(); i10++) {
                aVarS.a(((k) abstractC1937u.get(i10)).a().j());
            }
            this.f2777h = aVarS.k();
            this.f2778i = obj;
            this.f2779j = j10;
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f2780d = new a().d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f2781e = G1.Y.G0(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f2782f = G1.Y.G0(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f2783g = G1.Y.G0(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f2784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f2786c;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f2787a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f2788b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Bundle f2789c;

            public i d() {
                return new i(this);
            }

            public a e(Bundle bundle) {
                this.f2789c = bundle;
                return this;
            }

            public a f(Uri uri) {
                this.f2787a = uri;
                return this;
            }

            public a g(String str) {
                this.f2788b = str;
                return this;
            }
        }

        public static i a(Bundle bundle) {
            return new a().f((Uri) bundle.getParcelable(f2781e)).g(bundle.getString(f2782f)).e(bundle.getBundle(f2783g)).d();
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            Uri uri = this.f2784a;
            if (uri != null) {
                bundle.putParcelable(f2781e, uri);
            }
            String str = this.f2785b;
            if (str != null) {
                bundle.putString(f2782f, str);
            }
            Bundle bundle2 = this.f2786c;
            if (bundle2 != null) {
                bundle.putBundle(f2783g, bundle2);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Objects.equals(this.f2784a, iVar.f2784a) && Objects.equals(this.f2785b, iVar.f2785b)) {
                if ((this.f2786c == null) == (iVar.f2786c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f2784a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f2785b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f2786c != null ? 1 : 0);
        }

        private i(a aVar) {
            this.f2784a = aVar.f2787a;
            this.f2785b = aVar.f2788b;
            this.f2786c = aVar.f2789c;
        }
    }

    public static final class j extends k {
        private j(k.a aVar) {
            super(aVar);
        }
    }

    public static class k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f2790h = G1.Y.G0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f2791i = G1.Y.G0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f2792j = G1.Y.G0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2793k = G1.Y.G0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2794l = G1.Y.G0(4);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f2795m = G1.Y.G0(5);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f2796n = G1.Y.G0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f2797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f2799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2801e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f2802f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f2803g;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f2804a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f2805b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f2806c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f2807d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f2808e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f2809f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f2810g;

            /* JADX INFO: Access modifiers changed from: private */
            public j j() {
                return new j(this);
            }

            public k i() {
                return new k(this);
            }

            public a k(String str) {
                this.f2810g = str;
                return this;
            }

            public a l(String str) {
                this.f2809f = str;
                return this;
            }

            public a m(String str) {
                this.f2806c = str;
                return this;
            }

            public a n(String str) {
                this.f2805b = I.u(str);
                return this;
            }

            public a o(int i10) {
                this.f2808e = i10;
                return this;
            }

            public a p(int i10) {
                this.f2807d = i10;
                return this;
            }

            public a(Uri uri) {
                this.f2804a = uri;
            }

            private a(k kVar) {
                this.f2804a = kVar.f2797a;
                this.f2805b = kVar.f2798b;
                this.f2806c = kVar.f2799c;
                this.f2807d = kVar.f2800d;
                this.f2808e = kVar.f2801e;
                this.f2809f = kVar.f2802f;
                this.f2810g = kVar.f2803g;
            }
        }

        public static k b(Bundle bundle) {
            Uri uri = (Uri) AbstractC0879a.e((Uri) bundle.getParcelable(f2790h));
            String string = bundle.getString(f2791i);
            String string2 = bundle.getString(f2792j);
            int i10 = bundle.getInt(f2793k, 0);
            int i11 = bundle.getInt(f2794l, 0);
            String string3 = bundle.getString(f2795m);
            return new a(uri).n(string).m(string2).p(i10).o(i11).l(string3).k(bundle.getString(f2796n)).i();
        }

        public a a() {
            return new a();
        }

        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f2790h, this.f2797a);
            String str = this.f2798b;
            if (str != null) {
                bundle.putString(f2791i, str);
            }
            String str2 = this.f2799c;
            if (str2 != null) {
                bundle.putString(f2792j, str2);
            }
            int i10 = this.f2800d;
            if (i10 != 0) {
                bundle.putInt(f2793k, i10);
            }
            int i11 = this.f2801e;
            if (i11 != 0) {
                bundle.putInt(f2794l, i11);
            }
            String str3 = this.f2802f;
            if (str3 != null) {
                bundle.putString(f2795m, str3);
            }
            String str4 = this.f2803g;
            if (str4 != null) {
                bundle.putString(f2796n, str4);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.f2797a.equals(kVar.f2797a) && Objects.equals(this.f2798b, kVar.f2798b) && Objects.equals(this.f2799c, kVar.f2799c) && this.f2800d == kVar.f2800d && this.f2801e == kVar.f2801e && Objects.equals(this.f2802f, kVar.f2802f) && Objects.equals(this.f2803g, kVar.f2803g);
        }

        public int hashCode() {
            int iHashCode = this.f2797a.hashCode() * 31;
            String str = this.f2798b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f2799c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f2800d) * 31) + this.f2801e) * 31;
            String str3 = this.f2802f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f2803g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private k(a aVar) {
            this.f2797a = aVar.f2804a;
            this.f2798b = aVar.f2805b;
            this.f2799c = aVar.f2806c;
            this.f2800d = aVar.f2807d;
            this.f2801e = aVar.f2808e;
            this.f2802f = aVar.f2809f;
            this.f2803g = aVar.f2810g;
        }
    }

    public static A b(Bundle bundle) {
        String str = (String) AbstractC0879a.e(bundle.getString(f2662j, ""));
        Bundle bundle2 = bundle.getBundle(f2663k);
        g gVarB = bundle2 == null ? g.f2746f : g.b(bundle2);
        Bundle bundle3 = bundle.getBundle(f2664l);
        G gB = bundle3 == null ? G.f2813K : G.b(bundle3);
        Bundle bundle4 = bundle.getBundle(f2665m);
        e eVarB = bundle4 == null ? e.f2718r : d.b(bundle4);
        Bundle bundle5 = bundle.getBundle(f2666n);
        i iVarA = bundle5 == null ? i.f2780d : i.a(bundle5);
        Bundle bundle6 = bundle.getBundle(f2667o);
        return new A(str, eVarB, bundle6 == null ? null : h.a(bundle6), gVarB, gB, iVarA);
    }

    public static A c(Uri uri) {
        return new c().h(uri).a();
    }

    public static A d(String str) {
        return new c().i(str).a();
    }

    private Bundle f(boolean z10) {
        h hVar;
        Bundle bundle = new Bundle();
        if (!this.f2668a.equals("")) {
            bundle.putString(f2662j, this.f2668a);
        }
        if (!this.f2671d.equals(g.f2746f)) {
            bundle.putBundle(f2663k, this.f2671d.c());
        }
        if (!this.f2672e.equals(G.f2813K)) {
            bundle.putBundle(f2664l, this.f2672e.e());
        }
        if (!this.f2673f.equals(d.f2695i)) {
            bundle.putBundle(f2665m, this.f2673f.c());
        }
        if (!this.f2675h.equals(i.f2780d)) {
            bundle.putBundle(f2666n, this.f2675h.b());
        }
        if (z10 && (hVar = this.f2669b) != null) {
            bundle.putBundle(f2667o, hVar.b());
        }
        return bundle;
    }

    public c a() {
        return new c();
    }

    public Bundle e() {
        return f(false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return Objects.equals(this.f2668a, a10.f2668a) && this.f2673f.equals(a10.f2673f) && Objects.equals(this.f2669b, a10.f2669b) && Objects.equals(this.f2671d, a10.f2671d) && Objects.equals(this.f2672e, a10.f2672e) && Objects.equals(this.f2675h, a10.f2675h);
    }

    public Bundle g() {
        return f(true);
    }

    public int hashCode() {
        int iHashCode = this.f2668a.hashCode() * 31;
        h hVar = this.f2669b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f2671d.hashCode()) * 31) + this.f2673f.hashCode()) * 31) + this.f2672e.hashCode()) * 31) + this.f2675h.hashCode();
    }

    private A(String str, e eVar, h hVar, g gVar, G g10, i iVar) {
        this.f2668a = str;
        this.f2669b = hVar;
        this.f2670c = hVar;
        this.f2671d = gVar;
        this.f2672e = g10;
        this.f2673f = eVar;
        this.f2674g = eVar;
        this.f2675h = iVar;
    }
}
