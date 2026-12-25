package p361z9;

import Na.AbstractC1193n;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public enum a {
    NONE(D3.a.LOCAL, D3.a.REMOTE),
    DISK(D3.a.DATA_DISK_CACHE, D3.a.RESOURCE_DISK_CACHE),
    MEMORY(D3.a.MEMORY_CACHE);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final D3.a[] f46090q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f46089w = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0623a f46084r = new C0623a(null);

    /* JADX INFO: renamed from: z9.a$a, reason: collision with other inner class name */
    public static final class C0623a {
        public /* synthetic */ C0623a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(D3.a aVar) {
            Object next;
            n.g(aVar, "value");
            Iterator<E> it = a.g().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC1193n.M(((a) next).f46090q, aVar));
            a aVar2 = (a) next;
            return aVar2 == null ? a.NONE : aVar2;
        }

        private C0623a() {
        }
    }

    a(D3.a... aVarArr) {
        this.f46090q = aVarArr;
    }

    public static EnumEntries g() {
        return f46089w;
    }
}
