package p338y0;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class K0 implements C3206d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45542a;

    private /* synthetic */ K0(String str) {
        this.f45542a = str;
    }

    public static final /* synthetic */ K0 a(String str) {
        return new K0(str);
    }

    public static boolean c(String str, Object obj) {
        return (obj instanceof K0) && n.c(str, ((K0) obj).f());
    }

    public static int d(String str) {
        return str.hashCode();
    }

    public static String e(String str) {
        return "StringAnnotation(value=" + str + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f45542a, obj);
    }

    public final /* synthetic */ String f() {
        return this.f45542a;
    }

    public int hashCode() {
        return d(this.f45542a);
    }

    public String toString() {
        return e(this.f45542a);
    }

    public static String b(String str) {
        return str;
    }
}
