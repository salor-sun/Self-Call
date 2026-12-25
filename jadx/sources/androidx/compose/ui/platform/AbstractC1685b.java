package androidx.compose.ui.platform;

/* JADX INFO: renamed from: androidx.compose.ui.platform.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1685b implements InterfaceC1695g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f22367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f22368b = new int[2];

    protected final int[] c(int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 == i11) {
            return null;
        }
        int[] iArr = this.f22368b;
        iArr[0] = i10;
        iArr[1] = i11;
        return iArr;
    }

    protected final String d() {
        String str = this.f22367a;
        if (str != null) {
            return str;
        }
        p026bb.n.t("text");
        return null;
    }

    public void e(String str) {
        f(str);
    }

    protected final void f(String str) {
        this.f22367a = str;
    }
}
