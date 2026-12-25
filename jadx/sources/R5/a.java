package R5;

import G5.b;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p218p6.d;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final C0212a f15448k = new C0212a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f15449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final WritableMap f15450j;

    /* JADX INFO: renamed from: R5.a$a, reason: collision with other inner class name */
    private static final class C0212a {
        public /* synthetic */ C0212a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0212a() {
        }
    }

    static {
        b.b("InteropEvent", null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, WritableMap writableMap, int i10, int i11) {
        super(i10, i11);
        n.g(str, "interopEventName");
        this.f15449i = str;
        this.f15450j = writableMap;
    }

    @Override // p218p6.d
    public String b() {
        return this.f15449i;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        return this.f15450j;
    }
}
