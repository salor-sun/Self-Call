package p338y0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: y0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3214h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f45614b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f45615c = e(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f45616d = e(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f45617e = e(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45618a;

    /* JADX INFO: renamed from: y0.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return C3214h.f45617e;
        }

        public final int b() {
            return C3214h.f45615c;
        }

        public final int c() {
            return C3214h.f45616d;
        }

        private a() {
        }
    }

    private /* synthetic */ C3214h(int i10) {
        this.f45618a = i10;
    }

    public static final /* synthetic */ C3214h d(int i10) {
        return new C3214h(i10);
    }

    public static boolean f(int i10, Object obj) {
        return (obj instanceof C3214h) && i10 == ((C3214h) obj).j();
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return Integer.hashCode(i10);
    }

    public static String i(int i10) {
        if (i10 == f45615c) {
            return "EmojiSupportMatch.Default";
        }
        if (i10 == f45616d) {
            return "EmojiSupportMatch.None";
        }
        if (i10 == f45617e) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return f(this.f45618a, obj);
    }

    public int hashCode() {
        return h(this.f45618a);
    }

    public final /* synthetic */ int j() {
        return this.f45618a;
    }

    public String toString() {
        return i(this.f45618a);
    }

    private static int e(int i10) {
        return i10;
    }
}
