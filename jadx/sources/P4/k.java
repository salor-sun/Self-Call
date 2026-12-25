package P4;

import Ma.D;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f12816d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap f12817e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p091g5.d f12818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12820c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Date date) {
            n.g(date, "until");
            synchronized (k.f12817e) {
                try {
                    ConcurrentHashMap concurrentHashMap = k.f12817e;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        if (((m) entry.getValue()).b().compareTo(date) < 0) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        ((m) entry2.getValue()).a().clear();
                        k.f12817e.remove(entry2.getKey());
                    }
                    D d10 = D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b(String str, j jVar) {
            n.g(str, "cacheKey");
            n.g(jVar, "frameLoader");
            k.f12817e.put(str, new m(jVar, new Date()));
        }

        private a() {
        }
    }

    public k(p091g5.d dVar, int i10, int i11) {
        n.g(dVar, "platformBitmapFactory");
        this.f12818a = dVar;
        this.f12819b = i10;
        this.f12820c = i11;
    }

    public final j b(String str, L4.c cVar, K4.d dVar) {
        n.g(str, "cacheKey");
        n.g(cVar, "bitmapFrameRenderer");
        n.g(dVar, "animationInformation");
        ConcurrentHashMap concurrentHashMap = f12817e;
        synchronized (concurrentHashMap) {
            m mVar = (m) concurrentHashMap.get(str);
            if (mVar == null) {
                D d10 = D.f10906a;
                return new g(this.f12818a, cVar, new O4.c(this.f12819b), dVar, this.f12820c);
            }
            concurrentHashMap.remove(str);
            return mVar.a();
        }
    }
}
