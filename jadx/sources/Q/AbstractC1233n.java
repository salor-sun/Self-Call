package Q;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Q.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1233n {

    /* JADX INFO: renamed from: Q.n$a */
    public static final class a extends AbstractC1233n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC1231l f13236a;

        public a(AbstractC1231l abstractC1231l) {
            super(null);
            this.f13236a = abstractC1231l;
        }

        @Override // Q.AbstractC1233n
        public void a() throws C1232m {
            this.f13236a.d();
            throw new C1232m(this.f13236a);
        }
    }

    public /* synthetic */ AbstractC1233n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract void a();

    private AbstractC1233n() {
    }

    /* JADX INFO: renamed from: Q.n$b */
    public static final class b extends AbstractC1233n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f13237a = new b();

        private b() {
            super(null);
        }

        @Override // Q.AbstractC1233n
        public void a() {
        }
    }
}
