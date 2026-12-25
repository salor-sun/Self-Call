package S;

import G.C0855s;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f, H.f, Qa.i.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f15621r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f15622s = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0855s f15623q;

    public static final class a implements Qa.i.c {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public String toString() {
            return "CompositionErrorContext";
        }

        private a() {
        }
    }

    public h(C0855s c0855s) {
        this.f15623q = c0855s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(h hVar, Object obj) {
        return hVar.f15623q.v1(obj);
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return Qa.i.b.a.a(this, obj, function2);
    }

    @Override // Qa.i
    public Qa.i R0(Qa.i iVar) {
        return Qa.i.b.a.d(this, iVar);
    }

    @Override // S.f
    public boolean a(Throwable th, final Object obj) {
        return d.c(th, new p012ab.a() { // from class: S.g
            @Override // p012ab.a
            public final Object invoke() {
                return h.f(this.f15619q, obj);
            }
        });
    }

    @Override // H.f
    public List c(Integer num) {
        return this.f15623q.c1();
    }

    @Override // Qa.i.b
    public Qa.i.c getKey() {
        return f15621r;
    }

    @Override // Qa.i.b, Qa.i
    public Qa.i.b m(Qa.i.c cVar) {
        return Qa.i.b.a.b(this, cVar);
    }

    @Override // Qa.i
    public Qa.i p0(Qa.i.c cVar) {
        return Qa.i.b.a.c(this, cVar);
    }
}
