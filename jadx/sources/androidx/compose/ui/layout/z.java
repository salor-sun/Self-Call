package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
public interface z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f22078a = a.f22079a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f22079a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final z f22080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final z f22081c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final z f22082d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final z f22083e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final z f22084f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final z f22085g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final z f22086h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final z f22087i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final z f22088j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final z f22089k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final z f22090l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final z f22091m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final z f22092n;

        static {
            A a10 = new A("caption bar");
            f22080b = a10;
            A a11 = new A("display cutout");
            f22081c = a11;
            A a12 = new A("ime");
            f22082d = a12;
            A a13 = new A("mandatory system gestures");
            f22083e = a13;
            A a14 = new A("navigation bars");
            f22084f = a14;
            A a15 = new A("status bars");
            f22085g = a15;
            f22086h = new e("system bars", new z[]{a15, a14, a10});
            A a16 = new A("system gestures");
            f22087i = a16;
            A a17 = new A("tappable element");
            f22088j = a17;
            A a18 = new A("waterfall");
            f22089k = a18;
            f22090l = new e("safe drawing", new z[]{a15, a14, a10, a11, a12, a17});
            f22091m = new e("safe gestures", new z[]{a13, a16, a17, a18});
            f22092n = new e("safe content", new z[]{a15, a14, a10, a12, a16, a13, a17, a11, a18});
        }

        private a() {
        }

        public final z a() {
            return f22080b;
        }

        public final z b() {
            return f22081c;
        }

        public final z c() {
            return f22082d;
        }

        public final z d() {
            return f22083e;
        }

        public final z e() {
            return f22084f;
        }

        public final z f() {
            return f22085g;
        }

        public final z g() {
            return f22087i;
        }

        public final z h() {
            return f22088j;
        }

        public final z i() {
            return f22089k;
        }
    }

    o a();

    o b();
}
