package S;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f15625q;

    public m(List list) {
        this.f15625q = list;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Composition stack when thrown:");
        p026bb.n.f(sb2, "append(...)");
        sb2.append('\n');
        p026bb.n.f(sb2, "append(...)");
        d.a(sb2, this.f15625q);
        String string = sb2.toString();
        p026bb.n.f(string, "toString(...)");
        return string;
    }
}
