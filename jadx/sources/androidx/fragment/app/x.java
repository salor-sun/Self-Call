package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1803k;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f24125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f24126b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f24128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f24129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f24130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f24131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f24132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f24133i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f24135k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f24136l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f24137m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f24138n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f24139o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f24140p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f24141q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList f24143s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList f24127c = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f24134j = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f24142r = false;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i f24145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f24146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24148e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24149f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f24150g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        AbstractC1803k.b f24151h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        AbstractC1803k.b f24152i;

        a() {
        }

        a(int i10, i iVar) {
            this.f24144a = i10;
            this.f24145b = iVar;
            this.f24146c = false;
            AbstractC1803k.b bVar = AbstractC1803k.b.RESUMED;
            this.f24151h = bVar;
            this.f24152i = bVar;
        }

        a(int i10, i iVar, boolean z10) {
            this.f24144a = i10;
            this.f24145b = iVar;
            this.f24146c = z10;
            AbstractC1803k.b bVar = AbstractC1803k.b.RESUMED;
            this.f24151h = bVar;
            this.f24152i = bVar;
        }
    }

    x(m mVar, ClassLoader classLoader) {
        this.f24125a = mVar;
        this.f24126b = classLoader;
    }

    public x b(int i10, i iVar) {
        l(i10, iVar, null, 1);
        return this;
    }

    public x c(int i10, i iVar, String str) {
        l(i10, iVar, str, 1);
        return this;
    }

    x d(ViewGroup viewGroup, i iVar, String str) {
        iVar.f23937X = viewGroup;
        return c(viewGroup.getId(), iVar, str);
    }

    public x e(i iVar, String str) {
        l(0, iVar, str, 1);
        return this;
    }

    void f(a aVar) {
        this.f24127c.add(aVar);
        aVar.f24147d = this.f24128d;
        aVar.f24148e = this.f24129e;
        aVar.f24149f = this.f24130f;
        aVar.f24150g = this.f24131g;
    }

    public abstract int g();

    public abstract int h();

    public abstract void i();

    public abstract void j();

    public x k() {
        if (this.f24133i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f24134j = false;
        return this;
    }

    void l(int i10, i iVar, String str, int i11) {
        String str2 = iVar.f23947h0;
        if (str2 != null) {
            p297v1.c.f(iVar, str2);
        }
        Class<?> cls = iVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = iVar.f23929P;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + iVar + ": was " + iVar.f23929P + " now " + str);
            }
            iVar.f23929P = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + iVar + " with tag " + str + " to container view with no id");
            }
            int i12 = iVar.f23927N;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + iVar + ": was " + iVar.f23927N + " now " + i10);
            }
            iVar.f23927N = i10;
            iVar.f23928O = i10;
        }
        f(new a(i11, iVar));
    }

    public x m(i iVar) {
        f(new a(3, iVar));
        return this;
    }

    public x n(int i10, i iVar) {
        return o(i10, iVar, null);
    }

    public x o(int i10, i iVar, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        l(i10, iVar, str, 2);
        return this;
    }

    public x p(Runnable runnable) {
        k();
        if (this.f24143s == null) {
            this.f24143s = new ArrayList();
        }
        this.f24143s.add(runnable);
        return this;
    }

    public x q(int i10, int i11) {
        return r(i10, i11, 0, 0);
    }

    public x r(int i10, int i11, int i12, int i13) {
        this.f24128d = i10;
        this.f24129e = i11;
        this.f24130f = i12;
        this.f24131g = i13;
        return this;
    }

    public x s(boolean z10) {
        this.f24142r = z10;
        return this;
    }
}
