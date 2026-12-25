package p296v0;

import kotlin.jvm.functions.Function2;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f44525a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final B f44526b = new B("TestTagsAsResourceId", false, b.f44530r, null, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final B f44527c = new B("AccessibilityClassName", true, a.f44529r, null, 8, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f44528d = 8;

    private y() {
    }

    public final B a() {
        return f44527c;
    }

    public final B b() {
        return f44526b;
    }

    static final class a extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f44529r = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String w(String str, String str2) {
            return str;
        }
    }

    static final class b extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f44530r = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return a((Boolean) obj, ((Boolean) obj2).booleanValue());
        }

        public final Boolean a(Boolean bool, boolean z10) {
            return bool;
        }
    }
}
