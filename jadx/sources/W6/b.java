package W6;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18216a;

    private b(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f18216a = str;
    }

    public static b b(String str) {
        return new b(str);
    }

    public String a() {
        return this.f18216a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f18216a.equals(((b) obj).f18216a);
        }
        return false;
    }

    public int hashCode() {
        return this.f18216a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f18216a + "\"}";
    }
}
