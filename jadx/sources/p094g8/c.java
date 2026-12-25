package p094g8;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f35934b;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f35936b = null;

        b(String str) {
            this.f35935a = str;
        }

        public c a() {
            return new c(this.f35935a, this.f35936b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f35936b)));
        }

        public b b(Annotation annotation) {
            if (this.f35936b == null) {
                this.f35936b = new HashMap();
            }
            this.f35936b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    public static b a(String str) {
        return new b(str);
    }

    public static c d(String str) {
        return new c(str, Collections.EMPTY_MAP);
    }

    public String b() {
        return this.f35933a;
    }

    public Annotation c(Class cls) {
        return (Annotation) this.f35934b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f35933a.equals(cVar.f35933a) && this.f35934b.equals(cVar.f35934b);
    }

    public int hashCode() {
        return (this.f35933a.hashCode() * 31) + this.f35934b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f35933a + ", properties=" + this.f35934b.values() + "}";
    }

    private c(String str, Map map) {
        this.f35933a = str;
        this.f35934b = map;
    }
}
