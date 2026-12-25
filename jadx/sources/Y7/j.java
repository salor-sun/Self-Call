package Y7;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final A7.g f18990q;

    j() {
        this.f18990q = null;
    }

    protected abstract void a();

    final A7.g b() {
        return this.f18990q;
    }

    public final void c(Exception exc) {
        A7.g gVar = this.f18990q;
        if (gVar != null) {
            gVar.c(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e10) {
            c(e10);
        }
    }

    public j(A7.g gVar) {
        this.f18990q = gVar;
    }
}
