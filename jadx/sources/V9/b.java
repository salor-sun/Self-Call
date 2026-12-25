package V9;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f18000a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final int b() {
        int i10 = f18000a;
        int i11 = 1 << i10;
        f18000a = i10 + 1;
        return i11;
    }
}
