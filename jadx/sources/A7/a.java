package A7;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends IllegalStateException {
    private a(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(f fVar) {
        String strConcat;
        if (!fVar.f()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excC = fVar.c();
        if (excC != null) {
            strConcat = "failure";
        } else if (fVar.g()) {
            strConcat = "result ".concat(String.valueOf(fVar.d()));
        } else {
            strConcat = fVar.e() ? "cancellation" : "unknown issue";
        }
        return new a("Complete with: ".concat(strConcat), excC);
    }
}
