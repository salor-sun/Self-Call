package p050d6;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p287u5.c;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends p287u5.b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final a f34297D = new a(null);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ReadableMap f34298B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final p050d6.a f34299C;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ b b(a aVar, c cVar, ReadableMap readableMap, p050d6.a aVar2, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                aVar2 = p050d6.a.DEFAULT;
            }
            return aVar.a(cVar, readableMap, aVar2);
        }

        public final b a(c cVar, ReadableMap readableMap, p050d6.a aVar) {
            n.g(cVar, "builder");
            n.g(aVar, "cacheControl");
            return new b(cVar, readableMap, aVar, null);
        }

        private a() {
        }
    }

    public /* synthetic */ b(c cVar, ReadableMap readableMap, p050d6.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, readableMap, aVar);
    }

    public final p050d6.a A() {
        return this.f34299C;
    }

    public final ReadableMap B() {
        return this.f34298B;
    }

    private b(c cVar, ReadableMap readableMap, p050d6.a aVar) {
        super(cVar);
        this.f34298B = readableMap;
        this.f34299C = aVar;
    }
}
