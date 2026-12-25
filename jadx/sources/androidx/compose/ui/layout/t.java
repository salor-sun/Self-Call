package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public static final float b(m.a aVar, boolean z10, s[] sVarArr, float f10) {
        float f11 = Float.NaN;
        for (s sVar : sVarArr) {
            float fY = aVar.y(sVar, Float.NaN);
            if (Float.isNaN(f11)) {
                f11 = fY;
            } else if (z10 == (fY > f11)) {
                f11 = fY;
            }
        }
        return Float.isNaN(f11) ? f10 : f11;
    }
}
