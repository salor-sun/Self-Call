package p335xb;

import Hb.n;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends y implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f45263a;

    public w(Field field) {
        p026bb.n.g(field, "member");
        this.f45263a = field;
    }

    @Override // Hb.n
    public boolean M() {
        return V().isEnumConstant();
    }

    @Override // Hb.n
    public boolean R() {
        return false;
    }

    @Override // p335xb.y
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Field V() {
        return this.f45263a;
    }

    @Override // Hb.n
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public E getType() {
        E.a aVar = E.f45211a;
        Type genericType = V().getGenericType();
        p026bb.n.f(genericType, "getGenericType(...)");
        return aVar.a(genericType);
    }
}
