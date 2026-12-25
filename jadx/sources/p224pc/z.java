package p224pc;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p125ib.d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f41634a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f41635b = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(z zVar, String str) {
        n.g(str, "it");
        return zVar.f41635b.getAndIncrement();
    }

    public final Map b() {
        return this.f41634a;
    }

    public abstract int c(ConcurrentHashMap concurrentHashMap, String str, Function1 function1);

    public final n d(d dVar) {
        n.g(dVar, "kClass");
        return new n(e(dVar));
    }

    public final int e(d dVar) {
        n.g(dVar, "kClass");
        String strZ = dVar.z();
        n.d(strZ);
        return f(strZ);
    }

    public final int f(String str) {
        n.g(str, "keyQualifiedName");
        return c(this.f41634a, str, new y(this));
    }

    protected final Collection h() {
        Collection collectionValues = this.f41634a.values();
        n.f(collectionValues, "<get-values>(...)");
        return collectionValues;
    }
}
