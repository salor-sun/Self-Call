package Ma;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: renamed from: Ma.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1154f implements Lazy, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f10914q;

    public C1154f(Object obj) {
        this.f10914q = obj;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        return this.f10914q;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
