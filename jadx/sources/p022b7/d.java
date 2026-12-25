package p022b7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f27106c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f27108b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27109a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f27110b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f27109a, Collections.unmodifiableList(this.f27110b));
        }

        public a b(List list) {
            this.f27110b = list;
            return this;
        }

        public a c(String str) {
            this.f27109a = str;
            return this;
        }
    }

    d(String str, List list) {
        this.f27107a = str;
        this.f27108b = list;
    }

    public static a c() {
        return new a();
    }

    public List a() {
        return this.f27108b;
    }

    public String b() {
        return this.f27107a;
    }
}
