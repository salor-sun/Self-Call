package Sa;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends a {
    public j(Qa.e eVar) {
        super(eVar);
        if (eVar != null && eVar.a() != Qa.j.f13810q) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // Qa.e
    public Qa.i a() {
        return Qa.j.f13810q;
    }
}
