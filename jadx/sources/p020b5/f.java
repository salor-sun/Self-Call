package p020b5;

import java.util.List;
import p188n4.a;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f27072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f27073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f27074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f27076e;

    f(c cVar) {
        this.f27072a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e a() {
        try {
            return new e(this);
        } finally {
            a.E(this.f27073b);
            this.f27073b = null;
            a.B(this.f27074c);
            this.f27074c = null;
        }
    }

    public p329x5.a b() {
        return null;
    }

    public List c() {
        return a.m(this.f27074c);
    }

    public int d() {
        return this.f27075d;
    }

    public c e() {
        return this.f27072a;
    }

    public a f() {
        return a.u(this.f27073b);
    }

    public String g() {
        return this.f27076e;
    }

    public f i(List list) {
        this.f27074c = a.m(list);
        return this;
    }

    public f j(int i10) {
        this.f27075d = i10;
        return this;
    }

    public f k(a aVar) {
        this.f27073b = a.u(aVar);
        return this;
    }

    public f l(String str) {
        this.f27076e = str;
        return this;
    }

    public f h(p329x5.a aVar) {
        return this;
    }
}
