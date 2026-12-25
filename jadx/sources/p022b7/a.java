package p022b7;

import Y6.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f27080e = new C0365a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f27081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f27082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f27083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f27084d;

    /* JADX INFO: renamed from: b7.a$a, reason: collision with other inner class name */
    public static final class C0365a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f27085a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f27086b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f27087c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f27088d = "";

        C0365a() {
        }

        public C0365a a(d dVar) {
            this.f27086b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f27085a, Collections.unmodifiableList(this.f27086b), this.f27087c, this.f27088d);
        }

        public C0365a c(String str) {
            this.f27088d = str;
            return this;
        }

        public C0365a d(b bVar) {
            this.f27087c = bVar;
            return this;
        }

        public C0365a e(f fVar) {
            this.f27085a = fVar;
            return this;
        }
    }

    a(f fVar, List list, b bVar, String str) {
        this.f27081a = fVar;
        this.f27082b = list;
        this.f27083c = bVar;
        this.f27084d = str;
    }

    public static C0365a e() {
        return new C0365a();
    }

    public String a() {
        return this.f27084d;
    }

    public b b() {
        return this.f27083c;
    }

    public List c() {
        return this.f27082b;
    }

    public f d() {
        return this.f27081a;
    }

    public byte[] f() {
        return l.a(this);
    }
}
