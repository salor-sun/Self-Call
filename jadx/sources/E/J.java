package E;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
enum J {
    TopBar,
    MainContent,
    Snackbar,
    Fab,
    BottomBar;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static J[] valuesCustom() {
        J[] jArrValuesCustom = values();
        return (J[]) Arrays.copyOf(jArrValuesCustom, jArrValuesCustom.length);
    }
}
