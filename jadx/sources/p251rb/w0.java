package p251rb;

import Na.O;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f42566a = new w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f42567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f42568c;

    public static final class a extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f42569c = new a();

        private a() {
            super("inherited", false);
        }
    }

    public static final class b extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f42570c = new b();

        private b() {
            super("internal", false);
        }
    }

    public static final class c extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f42571c = new c();

        private c() {
            super("invisible_fake", false);
        }
    }

    public static final class d extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f42572c = new d();

        private d() {
            super("local", false);
        }
    }

    public static final class e extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f42573c = new e();

        private e() {
            super("private", false);
        }
    }

    public static final class f extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f42574c = new f();

        private f() {
            super("private_to_this", false);
        }

        @Override // p251rb.x0
        public String b() {
            return "private/*private to this*/";
        }
    }

    public static final class g extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f42575c = new g();

        private g() {
            super("protected", true);
        }
    }

    public static final class h extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f42576c = new h();

        private h() {
            super("public", true);
        }
    }

    public static final class i extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f42577c = new i();

        private i() {
            super("unknown", false);
        }
    }

    static {
        Map mapC = O.c();
        mapC.put(f.f42574c, 0);
        mapC.put(e.f42573c, 0);
        mapC.put(b.f42570c, 1);
        mapC.put(g.f42575c, 1);
        h hVar = h.f42576c;
        mapC.put(hVar, 2);
        f42567b = O.b(mapC);
        f42568c = hVar;
    }

    private w0() {
    }

    public final Integer a(x0 x0Var, x0 x0Var2) {
        n.g(x0Var, "first");
        n.g(x0Var2, "second");
        if (x0Var == x0Var2) {
            return 0;
        }
        Map map = f42567b;
        Integer num = (Integer) map.get(x0Var);
        Integer num2 = (Integer) map.get(x0Var2);
        if (num == null || num2 == null || n.c(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public final boolean b(x0 x0Var) {
        n.g(x0Var, "visibility");
        return x0Var == e.f42573c || x0Var == f.f42574c;
    }
}
