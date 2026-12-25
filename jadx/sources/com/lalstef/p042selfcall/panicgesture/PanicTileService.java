package com.lalstef.p042selfcall.panicgesture;

import V0.b;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.lalstef.p042selfcall.panicgesture.PanicTileService;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import p026bb.n;
import p304v8.i;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/lalstef/selfcall/panicgesture/PanicTileService;", "Landroid/service/quicksettings/TileService;", "<init>", "()V", "LMa/D;", "c", "", "armed", "d", "(Z)V", "onStartListening", "onClick", "panic-gesture_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class PanicTileService extends TileService {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(PanicTileService panicTileService) {
        panicTileService.c();
    }

    private final void c() {
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse("selfcall://schedule-call?mode=prepare")).setPackage(getPackageName()).addFlags(268435456);
        n.f(intentAddFlags, "addFlags(...)");
        if (Build.VERSION.SDK_INT >= 34) {
            startActivityAndCollapse(PendingIntent.getActivity(this, 2, intentAddFlags, 201326592));
        } else {
            startActivityAndCollapse(intentAddFlags);
        }
    }

    private final void d(boolean armed) {
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            return;
        }
        qsTile.setState(armed ? 2 : 1);
        if (Build.VERSION.SDK_INT >= 29) {
            qsTile.setSubtitle(getString(armed ? i.f44623e : i.f44624f));
        }
        qsTile.updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public void onClick() {
        super.onClick();
        PanicGestureService.Companion aVar = PanicGestureService.INSTANCE;
        if (aVar.c()) {
            startService(new Intent(this, (Class<?>) PanicGestureService.class).setAction("com.lalstef.selfcall.panicgesture.DISARM"));
            d(false);
        } else if (aVar.d(this)) {
            b.m(this, new Intent(this, (Class<?>) PanicGestureService.class));
            d(true);
        } else if (isLocked()) {
            unlockAndRun(new Runnable() { // from class: v8.g
                @Override // java.lang.Runnable
                public final void run() {
                    PanicTileService.b(this.f44617q);
                }
            });
        } else {
            c();
        }
    }

    @Override // android.service.quicksettings.TileService
    public void onStartListening() {
        super.onStartListening();
        d(PanicGestureService.INSTANCE.c());
    }
}
