package p342y4;

import V4.g;
import java.util.List;
import p132j4.f;
import p132j4.n;
import p132j4.o;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f45687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f45688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f45689c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f45690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n f45691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f45692c;

        static /* bridge */ /* synthetic */ g c(a aVar) {
            aVar.getClass();
            return null;
        }

        public b e() {
            return new b(this);
        }
    }

    public static a e() {
        return new a();
    }

    public f a() {
        return this.f45687a;
    }

    public n b() {
        return this.f45689c;
    }

    public g c() {
        return null;
    }

    public h d() {
        return this.f45688b;
    }

    private b(a aVar) {
        this.f45687a = aVar.f45690a != null ? f.f(aVar.f45690a) : null;
        this.f45689c = aVar.f45691b != null ? aVar.f45691b : o.a(Boolean.FALSE);
        this.f45688b = aVar.f45692c;
        a.c(aVar);
    }
}
