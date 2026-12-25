package p181mb;

import Na.AbstractC1199u;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f39559a = new l();

    private l() {
    }

    @Override // p181mb.h
    public List a() {
        return AbstractC1199u.l();
    }

    @Override // p181mb.h
    public /* bridge */ /* synthetic */ Member b() {
        return (Member) d();
    }

    @Override // p181mb.h
    public boolean c() {
        return h.a.b(this);
    }

    public Void d() {
        return null;
    }

    @Override // p181mb.h
    public Type e() {
        Class cls = Void.TYPE;
        n.f(cls, "TYPE");
        return cls;
    }

    @Override // p181mb.h
    public Object t(Object[] objArr) {
        n.g(objArr, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }
}
