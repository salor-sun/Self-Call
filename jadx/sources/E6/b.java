package E6;

import S1.h;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f4606a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f4607b;

    public static abstract class a {
        public abstract a a(String str, int i10);

        public abstract a b(String str, Object obj);

        public abstract void c();
    }

    /* JADX INFO: renamed from: E6.b$b, reason: collision with other inner class name */
    private static final class C0057b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f4608a;

        public C0057b(long j10) {
            this.f4608a = j10;
        }

        @Override // E6.b.a
        public a a(String str, int i10) {
            n.g(str, "key");
            return this;
        }

        @Override // E6.b.a
        public a b(String str, Object obj) {
            n.g(str, "key");
            n.g(obj, "value");
            return this;
        }

        @Override // E6.b.a
        public void c() {
            E6.a.i(this.f4608a);
        }
    }

    private static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f4609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f4610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f4611c;

        public c(long j10, String str) {
            n.g(str, "sectionName");
            this.f4609a = j10;
            this.f4610b = str;
            this.f4611c = new ArrayList();
        }

        private final void d(String str, String str2) {
            this.f4611c.add(str + ": " + str2);
        }

        @Override // E6.b.a
        public a a(String str, int i10) {
            n.g(str, "key");
            d(str, String.valueOf(i10));
            return this;
        }

        @Override // E6.b.a
        public a b(String str, Object obj) {
            n.g(str, "key");
            n.g(obj, "value");
            d(str, obj.toString());
            return this;
        }

        @Override // E6.b.a
        public void c() {
            String str;
            long j10 = this.f4609a;
            String str2 = this.f4610b;
            if (!b.f4607b || this.f4611c.isEmpty()) {
                str = "";
            } else {
                str = " (" + h.a(", ", this.f4611c) + ")";
            }
            E6.a.c(j10, str2 + str);
        }
    }

    private b() {
    }

    public static final a a(long j10, String str) {
        n.g(str, "sectionName");
        return new c(j10, str);
    }

    public static final a b(long j10) {
        return new C0057b(j10);
    }
}
