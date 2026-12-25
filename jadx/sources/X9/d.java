package X9;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC0271d f18630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f18631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p012ab.a f18632c;

    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18633a = new a();

        private a() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return 728698842;
        }

        public String toString() {
            return "AllEventsFilter";
        }
    }

    public static abstract class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18634a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(null);
            p026bb.n.g(str, "event");
            this.f18634a = str;
        }

        public final String a() {
            return this.f18634a;
        }
    }

    /* JADX INFO: renamed from: X9.d$d, reason: collision with other inner class name */
    public enum EnumC0271d {
        StartObserving("startObserving"),
        StopObserving("stopObserving");


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f18638u = Ta.a.a(a());

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f18639q;

        EnumC0271d(String str) {
            this.f18639q = str;
        }

        public static EnumEntries f() {
            return f18638u;
        }

        public final String g() {
            return this.f18639q;
        }
    }

    public d(EnumC0271d enumC0271d, b bVar, p012ab.a aVar) {
        p026bb.n.g(enumC0271d, "type");
        p026bb.n.g(bVar, "filer");
        p026bb.n.g(aVar, "body");
        this.f18630a = enumC0271d;
        this.f18631b = bVar;
        this.f18632c = aVar;
    }

    public final void a(EnumC0271d enumC0271d, String str) {
        p026bb.n.g(enumC0271d, "eventType");
        p026bb.n.g(str, "eventName");
        if (enumC0271d == this.f18630a && b(str)) {
            this.f18632c.invoke();
        }
    }

    public final boolean b(String str) {
        p026bb.n.g(str, "eventName");
        b bVar = this.f18631b;
        if (bVar instanceof a) {
            return true;
        }
        if (bVar instanceof c) {
            return p026bb.n.c(((c) bVar).a(), str);
        }
        throw new Ma.n();
    }
}
