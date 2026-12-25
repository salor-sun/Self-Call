package p150k8;

import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f38482a;

    public a(Field field) {
        Objects.requireNonNull(field);
        this.f38482a = field;
    }

    public String toString() {
        return this.f38482a.toString();
    }
}
