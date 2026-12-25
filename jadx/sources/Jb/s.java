package Jb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8013a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f8014b = new d(Zb.e.BOOLEAN);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f8015c = new d(Zb.e.CHAR);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f8016d = new d(Zb.e.BYTE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f8017e = new d(Zb.e.SHORT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f8018f = new d(Zb.e.INT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final d f8019g = new d(Zb.e.FLOAT);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final d f8020h = new d(Zb.e.LONG);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d f8021i = new d(Zb.e.DOUBLE);

    public static final class a extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final s f8022j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s sVar) {
            super(null);
            p026bb.n.g(sVar, "elementType");
            this.f8022j = sVar;
        }

        public final s i() {
            return this.f8022j;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a() {
            return s.f8014b;
        }

        public final d b() {
            return s.f8016d;
        }

        public final d c() {
            return s.f8015c;
        }

        public final d d() {
            return s.f8021i;
        }

        public final d e() {
            return s.f8019g;
        }

        public final d f() {
            return s.f8018f;
        }

        public final d g() {
            return s.f8020h;
        }

        public final d h() {
            return s.f8017e;
        }

        private b() {
        }
    }

    public static final class c extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f8023j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(null);
            p026bb.n.g(str, "internalName");
            this.f8023j = str;
        }

        public final String i() {
            return this.f8023j;
        }
    }

    public static final class d extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Zb.e f8024j;

        public d(Zb.e eVar) {
            super(null);
            this.f8024j = eVar;
        }

        public final Zb.e i() {
            return this.f8024j;
        }
    }

    public /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public String toString() {
        return u.f8025a.d(this);
    }

    private s() {
    }
}
