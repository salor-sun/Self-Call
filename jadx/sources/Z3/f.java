package Z3;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile Object f19519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f19520b;

        a(b bVar) {
            this.f19520b = bVar;
        }

        @Override // Z3.f.b
        public Object get() {
            if (this.f19519a == null) {
                synchronized (this) {
                    try {
                        if (this.f19519a == null) {
                            this.f19519a = k.d(this.f19520b.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f19519a;
        }
    }

    public interface b {
        Object get();
    }

    public static b a(b bVar) {
        return new a(bVar);
    }
}
