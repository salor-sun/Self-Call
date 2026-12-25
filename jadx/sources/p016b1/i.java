package p016b1;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f26469a;

    i(Object obj) {
        this.f26469a = (LocaleList) obj;
    }

    @Override // p016b1.h
    public String a() {
        return this.f26469a.toLanguageTags();
    }

    @Override // p016b1.h
    public Object b() {
        return this.f26469a;
    }

    public boolean equals(Object obj) {
        return this.f26469a.equals(((h) obj).b());
    }

    @Override // p016b1.h
    public Locale get(int i10) {
        return this.f26469a.get(i10);
    }

    public int hashCode() {
        return this.f26469a.hashCode();
    }

    @Override // p016b1.h
    public boolean isEmpty() {
        return this.f26469a.isEmpty();
    }

    @Override // p016b1.h
    public int size() {
        return this.f26469a.size();
    }

    public String toString() {
        return this.f26469a.toString();
    }
}
