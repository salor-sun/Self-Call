package p050d6;

import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;
import p026bb.n;
import p231q5.a;
import p287u5.b;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f34301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f34302b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f34303c = new LinkedHashMap();

    @Override // p231q5.e
    public void a(b bVar, String str, boolean z10) {
        Pair pair;
        n.g(bVar, "request");
        n.g(str, "requestId");
        if (E6.a.j(0L) && (pair = (Pair) this.f34303c.get(str)) != null) {
            Object obj = pair.second;
            n.f(obj, "second");
            Object obj2 = pair.first;
            n.f(obj2, "first");
            E6.a.g(0L, (String) obj, ((Number) obj2).intValue());
            this.f34303c.remove(str);
        }
    }

    @Override // p231q5.a, com.facebook.imagepipeline.producers.h0
    public void b(String str, String str2) {
        n.g(str, "requestId");
        n.g(str2, "producerName");
        if (E6.a.j(0L)) {
            Pair pairCreate = Pair.create(Integer.valueOf(this.f34301a), "FRESCO_PRODUCER_" + q.G(str2, ':', '_', false, 4, null));
            Object obj = pairCreate.second;
            n.f(obj, "second");
            E6.a.a(0L, (String) obj, this.f34301a);
            this.f34302b.put(str, pairCreate);
            this.f34301a++;
        }
    }

    @Override // p231q5.a, com.facebook.imagepipeline.producers.h0
    public boolean c(String str) {
        n.g(str, "requestId");
        return false;
    }

    @Override // p231q5.a, com.facebook.imagepipeline.producers.h0
    public void d(String str, String str2, Map map) {
        Pair pair;
        n.g(str, "requestId");
        n.g(str2, "producerName");
        if (E6.a.j(0L) && (pair = (Pair) this.f34302b.get(str)) != null) {
            Object obj = pair.second;
            n.f(obj, "second");
            Object obj2 = pair.first;
            n.f(obj2, "first");
            E6.a.g(0L, (String) obj, ((Number) obj2).intValue());
            this.f34302b.remove(str);
        }
    }

    @Override // p231q5.e
    public void e(b bVar, Object obj, String str, boolean z10) {
        n.g(bVar, "request");
        n.g(obj, "callerContext");
        n.g(str, "requestId");
        if (E6.a.j(0L)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("FRESCO_REQUEST_");
            String string = bVar.v().toString();
            n.f(string, "toString(...)");
            sb2.append(q.G(string, ':', '_', false, 4, null));
            Pair pairCreate = Pair.create(Integer.valueOf(this.f34301a), sb2.toString());
            Object obj2 = pairCreate.second;
            n.f(obj2, "second");
            E6.a.a(0L, (String) obj2, this.f34301a);
            this.f34303c.put(str, pairCreate);
            this.f34301a++;
        }
    }

    @Override // p231q5.a, com.facebook.imagepipeline.producers.h0
    public void f(String str, String str2, Throwable th, Map map) {
        Pair pair;
        n.g(str, "requestId");
        n.g(str2, "producerName");
        n.g(th, "t");
        if (E6.a.j(0L) && (pair = (Pair) this.f34302b.get(str)) != null) {
            Object obj = pair.second;
            n.f(obj, "second");
            Object obj2 = pair.first;
            n.f(obj2, "first");
            E6.a.g(0L, (String) obj, ((Number) obj2).intValue());
            this.f34302b.remove(str);
        }
    }

    @Override // p231q5.e
    public void g(b bVar, String str, Throwable th, boolean z10) {
        Pair pair;
        n.g(bVar, "request");
        n.g(str, "requestId");
        n.g(th, "throwable");
        if (E6.a.j(0L) && (pair = (Pair) this.f34303c.get(str)) != null) {
            Object obj = pair.second;
            n.f(obj, "second");
            Object obj2 = pair.first;
            n.f(obj2, "first");
            E6.a.g(0L, (String) obj, ((Number) obj2).intValue());
            this.f34303c.remove(str);
        }
    }

    @Override // p231q5.a, com.facebook.imagepipeline.producers.h0
    public void h(String str, String str2, Map map) {
        Pair pair;
        n.g(str, "requestId");
        n.g(str2, "producerName");
        if (E6.a.j(0L) && (pair = (Pair) this.f34302b.get(str)) != null) {
            Object obj = pair.second;
            n.f(obj, "second");
            Object obj2 = pair.first;
            n.f(obj2, "first");
            E6.a.g(0L, (String) obj, ((Number) obj2).intValue());
            this.f34302b.remove(str);
        }
    }

    @Override // p231q5.a, com.facebook.imagepipeline.producers.h0
    public void j(String str, String str2, String str3) {
        n.g(str, "requestId");
        n.g(str2, "producerName");
        n.g(str3, "eventName");
        if (E6.a.j(0L)) {
            E6.a.n(0L, "FRESCO_PRODUCER_EVENT_" + q.G(str, ':', '_', false, 4, null) + "_" + q.G(str2, ':', '_', false, 4, null) + "_" + q.G(str3, ':', '_', false, 4, null), E6.a.EnumC0056a.THREAD);
        }
    }

    @Override // p231q5.e
    public void k(String str) {
        Pair pair;
        n.g(str, "requestId");
        if (E6.a.j(0L) && (pair = (Pair) this.f34303c.get(str)) != null) {
            Object obj = pair.second;
            n.f(obj, "second");
            Object obj2 = pair.first;
            n.f(obj2, "first");
            E6.a.g(0L, (String) obj, ((Number) obj2).intValue());
            this.f34303c.remove(str);
        }
    }
}
