package p203o5;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Set f40385s = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "original_url", "modified_url", "image_color_space"));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map f40386q = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private m f40387r;

    @Override // p203o5.e
    public p D0() {
        return o.f40417d;
    }

    @Override // p203o5.e
    public m F0() {
        if (this.f40387r == null) {
            this.f40387r = new n(getWidth(), getHeight(), k(), D0(), getExtras());
        }
        return this.f40387r;
    }

    @Override // U4.a
    public void J(Map map) {
        if (map == null) {
            return;
        }
        for (String str : f40385s) {
            Object obj = map.get(str);
            if (obj != null) {
                this.f40386q.put(str, obj);
            }
        }
    }

    @Override // p203o5.e
    public boolean T0() {
        return false;
    }

    @Override // p203o5.l, U4.a
    public Map getExtras() {
        return this.f40386q;
    }

    @Override // U4.a
    public void o(String str, Object obj) {
        if (f40385s.contains(str)) {
            this.f40386q.put(str, obj);
        }
    }
}
