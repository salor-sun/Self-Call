package p001a0;

import Ma.n;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public abstract class M {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19722a;

        static {
            int[] iArr = new int[o0.b.values().length];
            try {
                iArr[o0.b.CounterClockwise.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o0.b.Clockwise.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19722a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final o0 a() {
        return new L(null, 1, 0 == true ? 1 : 0);
    }

    public static final o0 c(Path path) {
        return new L(path);
    }

    public static final void d(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Path.Direction e(o0.b bVar) {
        int i10 = a.f19722a[bVar.ordinal()];
        if (i10 == 1) {
            return Path.Direction.CCW;
        }
        if (i10 == 2) {
            return Path.Direction.CW;
        }
        throw new n();
    }
}
