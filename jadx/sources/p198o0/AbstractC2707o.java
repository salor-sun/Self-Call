package p198o0;

import java.util.Comparator;
import p026bb.n;

/* JADX INFO: renamed from: o0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2707o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator f40319a = new a();

    /* JADX INFO: renamed from: o0.o$a */
    public static final class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(I i10, I i11) {
            int iH = n.h(i10.R(), i11.R());
            return iH != 0 ? iH : n.h(i10.hashCode(), i11.hashCode());
        }
    }
}
