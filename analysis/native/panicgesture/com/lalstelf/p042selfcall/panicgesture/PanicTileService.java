/* original: panicgesture/PanicTileService */
package com.lalstelf.selfcall.panicgesture;

import V0.b;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.lalstelf.selfcall.panicgesture.PanicTileService;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import p026bb.n;
import p304v8.i;

/* JADX INFO: renamed from: com.lalstelf.selfcall.panicgesture.PanicTileService */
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
            qsTile.setSubtitle(armed ? i.f44623e : i.f44624f);
        }
        qsTile.updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public void onClick() {
        super.onClick();
        com.lalstelf.selfcall.panicgesture.PanicGestureService.Companion aVar = com.lalstelf.selfcall.panicgesture.PanicGestureService.INSTANCE;
        if (aVar.c()) {
            startService(new Intent(this, (Class<?>) PanicGestureService.class).setAction("com.lalstelf.selfcall.panicgesture.DISARM"));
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