package p296v0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.p;
import p125ib.k;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f44370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f44371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f44372d;

    static final class a extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f44373r = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return obj == null ? obj2 : obj;
        }
    }

    public B(String str, Function2 function2) {
        this.f44369a = str;
        this.f44370b = function2;
    }

    public final String a() {
        return this.f44372d;
    }

    public final String b() {
        return this.f44369a;
    }

    public final boolean c() {
        return this.f44371c;
    }

    public final Object d(Object obj, Object obj2) {
        return this.f44370b.w(obj, obj2);
    }

    public final void e(C c10, k kVar, Object obj) {
        c10.a(this, obj);
    }

    public String toString() {
        return "AccessibilityKey: " + this.f44369a;
    }

    public /* synthetic */ B(String str, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? a.f44373r : function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public B(String str, boolean z10) {
        this(str, (Function2) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        this.f44371c = z10;
    }

    public /* synthetic */ B(String str, boolean z10, Function2 function2, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, function2, (i10 & 8) != 0 ? null : str2);
    }

    public B(String str, boolean z10, Function2 function2, String str2) {
        this(str, function2);
        this.f44371c = z10;
        this.f44372d = str2;
    }
}
