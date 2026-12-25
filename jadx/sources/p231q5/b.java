package p231q5;

import Na.AbstractC1199u;
import com.facebook.imagepipeline.producers.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f42026b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f42027a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(Set set) {
        if (set == null) {
            this.f42027a = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(set.size());
        this.f42027a = arrayList;
        AbstractC1199u.h0(set, arrayList);
    }

    @Override // p231q5.d
    public void a(e0 e0Var) {
        n.g(e0Var, "producerContext");
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).a(e0Var);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void b(e0 e0Var, String str, boolean z10) {
        n.g(e0Var, "producerContext");
        n.g(str, "producerName");
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).b(e0Var, str, z10);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void c(e0 e0Var, String str, Map map) {
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).c(e0Var, str, map);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void d(e0 e0Var, String str) {
        n.g(e0Var, "producerContext");
        n.g(str, "producerName");
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).d(e0Var, str);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e10);
            }
        }
    }

    @Override // p231q5.d
    public void e(e0 e0Var) {
        n.g(e0Var, "producerContext");
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).e(e0Var);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public boolean f(e0 e0Var, String str) {
        n.g(e0Var, "producerContext");
        n.g(str, "producerName");
        List list = this.f42027a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).f(e0Var, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // p231q5.d
    public void g(e0 e0Var) {
        n.g(e0Var, "producerContext");
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).g(e0Var);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onRequestCancellation", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void h(e0 e0Var, String str, String str2) {
        n.g(e0Var, "producerContext");
        n.g(str, "producerName");
        n.g(str2, "producerEventName");
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).h(e0Var, str, str2);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onIntermediateChunkStart", e10);
            }
        }
    }

    @Override // p231q5.d
    public void i(e0 e0Var, Throwable th) {
        n.g(e0Var, "producerContext");
        n.g(th, "throwable");
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).i(e0Var, th);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void j(e0 e0Var, String str, Map map) {
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).j(e0Var, str, map);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void k(e0 e0Var, String str, Throwable th, Map map) {
        Iterator it = this.f42027a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).k(e0Var, str, th, map);
            } catch (Exception e10) {
                p146k4.a.n("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e10);
            }
        }
    }
}
