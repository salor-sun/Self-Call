package p083fb;

import java.util.Random;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends p083fb.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a f35582s = new a();

    public static final class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // p083fb.a
    public Random c() {
        Object obj = this.f35582s.get();
        n.f(obj, "get(...)");
        return (Random) obj;
    }
}
