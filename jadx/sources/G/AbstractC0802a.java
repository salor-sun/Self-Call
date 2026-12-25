package G;

import java.util.ArrayList;

/* JADX INFO: renamed from: G.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0802a implements InterfaceC0811d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5775d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f5777b = b2.c(null, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f5778c;

    public AbstractC0802a(Object obj) {
        this.f5776a = obj;
        this.f5778c = obj;
    }

    @Override // G.InterfaceC0811d
    public Object a() {
        return this.f5778c;
    }

    @Override // G.InterfaceC0811d
    public final void clear() {
        b2.a(this.f5777b);
        n(this.f5776a);
        m();
    }

    @Override // G.InterfaceC0811d
    public void h(Object obj) {
        b2.j(this.f5777b, a());
        n(obj);
    }

    @Override // G.InterfaceC0811d
    public void k() {
        n(b2.i(this.f5777b));
    }

    public final Object l() {
        return this.f5776a;
    }

    protected abstract void m();

    protected void n(Object obj) {
        this.f5778c = obj;
    }
}
