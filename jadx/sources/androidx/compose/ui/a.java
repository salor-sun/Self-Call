package androidx.compose.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f21703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f21704c;

    /* JADX INFO: renamed from: androidx.compose.ui.a$a, reason: collision with other inner class name */
    static final class C0303a extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final C0303a f21705r = new C0303a();

        C0303a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String w(String str, e.b bVar) {
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    public a(e eVar, e eVar2) {
        this.f21703b = eVar;
        this.f21704c = eVar2;
    }

    @Override // androidx.compose.ui.e
    public Object a(Object obj, Function2 function2) {
        return this.f21704c.a(this.f21703b.a(obj, function2), function2);
    }

    @Override // androidx.compose.ui.e
    public boolean b(Function1 function1) {
        return this.f21703b.b(function1) && this.f21704c.b(function1);
    }

    public final e e() {
        return this.f21704c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.c(this.f21703b, aVar.f21703b) && n.c(this.f21704c, aVar.f21704c);
    }

    public final e f() {
        return this.f21703b;
    }

    public int hashCode() {
        return this.f21703b.hashCode() + (this.f21704c.hashCode() * 31);
    }

    public String toString() {
        return '[' + ((String) a("", C0303a.f21705r)) + ']';
    }
}
