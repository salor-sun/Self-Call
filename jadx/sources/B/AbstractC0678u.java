package B;

/* JADX INFO: renamed from: B.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0678u {
    public static final void a(int i10, int i11) {
        if (!(i10 > 0 && i11 > 0)) {
            p323x.a.a("both minLines " + i10 + " and maxLines " + i11 + " must be greater than zero");
        }
        if (i10 <= i11) {
            return;
        }
        p323x.a.a("minLines " + i10 + " must be less than or equal to maxLines " + i11);
    }
}
