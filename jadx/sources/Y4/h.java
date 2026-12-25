package Y4;

import android.icu.util.ULocale;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ULocale f18873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ULocale.Builder f18874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18875c;

    private h(ULocale uLocale) {
        this.f18874b = null;
        this.f18875c = false;
        this.f18873a = uLocale;
    }

    public static b i() {
        return new h(ULocale.getDefault(ULocale.Category.FORMAT));
    }

    public static b j(String str) {
        return new h(str);
    }

    public static b k(ULocale uLocale) {
        return new h(uLocale);
    }

    private void l() throws f {
        if (this.f18875c) {
            try {
                this.f18873a = this.f18874b.build();
                this.f18875c = false;
            } catch (RuntimeException e10) {
                throw new f(e10.getMessage());
            }
        }
    }

    @Override // Y4.b
    public HashMap a() throws f {
        l();
        HashMap map = new HashMap();
        Iterator<String> keywords = this.f18873a.getKeywords();
        if (keywords != null) {
            while (keywords.hasNext()) {
                String next = keywords.next();
                map.put(j.b(next), this.f18873a.getKeywordValue(next));
            }
        }
        return map;
    }

    @Override // Y4.b
    public ArrayList b(String str) throws f {
        l();
        String strA = j.a(str);
        ArrayList arrayList = new ArrayList();
        String keywordValue = this.f18873a.getKeywordValue(strA);
        if (keywordValue != null && !keywordValue.isEmpty()) {
            Collections.addAll(arrayList, keywordValue.split("-|_"));
        }
        return arrayList;
    }

    @Override // Y4.b
    public b d() throws f {
        l();
        return new h(this.f18873a);
    }

    @Override // Y4.b
    public String e() {
        return c().toLanguageTag();
    }

    @Override // Y4.b
    public void f(String str, ArrayList arrayList) throws f {
        l();
        if (this.f18874b == null) {
            this.f18874b = new ULocale.Builder().setLocale(this.f18873a);
        }
        try {
            this.f18874b.setUnicodeLocaleKeyword(str, TextUtils.join("-", arrayList));
            this.f18875c = true;
        } catch (RuntimeException e10) {
            throw new f(e10.getMessage());
        }
    }

    @Override // Y4.b
    public String g() {
        return h().toLanguageTag();
    }

    @Override // Y4.b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ULocale h() throws f {
        l();
        return this.f18873a;
    }

    @Override // Y4.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ULocale c() throws f {
        l();
        ULocale.Builder builder = new ULocale.Builder();
        builder.setLocale(this.f18873a);
        builder.clearExtensions();
        return builder.build();
    }

    private h(String str) throws f {
        this.f18873a = null;
        this.f18874b = null;
        this.f18875c = false;
        ULocale.Builder builder = new ULocale.Builder();
        this.f18874b = builder;
        try {
            builder.setLanguageTag(str);
            this.f18875c = true;
        } catch (RuntimeException e10) {
            throw new f(e10.getMessage());
        }
    }
}
