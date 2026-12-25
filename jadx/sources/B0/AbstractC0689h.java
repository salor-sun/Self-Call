package B0;

import G.c2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: B0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0689h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f955b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final D f956c = new C0687f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u f957d = new u("sans-serif", "FontFamily.SansSerif");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final u f958e = new u("serif", "FontFamily.Serif");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final u f959f = new u("monospace", "FontFamily.Monospace");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final u f960g = new u("cursive", "FontFamily.Cursive");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f961a;

    /* JADX INFO: renamed from: B0.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final D a() {
            return AbstractC0689h.f956c;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: B0.h$b */
    public interface b {
        static /* synthetic */ c2 a(b bVar, AbstractC0689h abstractC0689h, r rVar, int i10, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ");
            }
            if ((i12 & 1) != 0) {
                abstractC0689h = null;
            }
            if ((i12 & 2) != 0) {
                rVar = r.f1000r.c();
            }
            if ((i12 & 4) != 0) {
                i10 = p.f979b.b();
            }
            if ((i12 & 8) != 0) {
                i11 = q.f983b.a();
            }
            return bVar.b(abstractC0689h, rVar, i10, i11);
        }

        c2 b(AbstractC0689h abstractC0689h, r rVar, int i10, int i11);
    }

    public /* synthetic */ AbstractC0689h(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    private AbstractC0689h(boolean z10) {
        this.f961a = z10;
    }
}
