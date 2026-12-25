package W2;

import Ma.D;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f18203c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y2.b f18204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f18205b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D c(i iVar) {
            iVar.y().a(new b(iVar));
            return D.f10906a;
        }

        public final h b(final i iVar) {
            n.g(iVar, "owner");
            return new h(new Y2.b(iVar, new p012ab.a() { // from class: W2.g
                @Override // p012ab.a
                public final Object invoke() {
                    return h.a.c(iVar);
                }
            }), null);
        }

        private a() {
        }
    }

    public /* synthetic */ h(Y2.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    public static final h a(i iVar) {
        return f18203c.b(iVar);
    }

    public final f b() {
        return this.f18205b;
    }

    public final void c() {
        this.f18204a.f();
    }

    public final void d(Bundle bundle) {
        this.f18204a.h(bundle);
    }

    public final void e(Bundle bundle) {
        n.g(bundle, "outBundle");
        this.f18204a.i(bundle);
    }

    private h(Y2.b bVar) {
        this.f18204a = bVar;
        this.f18205b = new f(bVar);
    }
}
