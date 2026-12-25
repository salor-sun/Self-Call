package com.reactcommunity.rndatetimepicker;

import android.os.Bundle;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Calendar f33287a = Calendar.getInstance();

    public h(Bundle bundle) {
        if (bundle != null && bundle.containsKey("value")) {
            this.f33287a.setTimeInMillis(bundle.getLong("value"));
        }
        this.f33287a.setTimeZone(b.j(bundle));
    }

    public int a() {
        return this.f33287a.get(5);
    }

    public int b() {
        return this.f33287a.get(11);
    }

    public int c() {
        return this.f33287a.get(12);
    }

    public int d() {
        return this.f33287a.get(2);
    }

    public Long e() {
        return Long.valueOf(this.f33287a.getTimeInMillis());
    }

    public int f() {
        return this.f33287a.get(1);
    }
}
