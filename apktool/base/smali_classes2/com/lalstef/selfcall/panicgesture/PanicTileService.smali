.class public final Lcom/lalstef/selfcall/panicgesture/PanicTileService;
.super Landroid/service/quicksettings/TileService;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0017\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u0003\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/lalstef/selfcall/panicgesture/PanicTileService;",
        "Landroid/service/quicksettings/TileService;",
        "<init>",
        "()V",
        "LMa/D;",
        "c",
        "",
        "armed",
        "d",
        "(Z)V",
        "onStartListening",
        "onClick",
        "panic-gesture_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/service/quicksettings/TileService;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/lalstef/selfcall/panicgesture/PanicTileService;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/lalstef/selfcall/panicgesture/PanicTileService;->b(Lcom/lalstef/selfcall/panicgesture/PanicTileService;)V

    return-void
.end method

.method private static final b(Lcom/lalstef/selfcall/panicgesture/PanicTileService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/lalstef/selfcall/panicgesture/PanicTileService;->c()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final c()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "selfcall://schedule-call?mode=prepare"

    .line 4
    .line 5
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "android.intent.action.VIEW"

    .line 10
    .line 11
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/high16 v1, 0x10000000

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "addFlags(...)"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 34
    .line 35
    const/16 v2, 0x22

    .line 36
    .line 37
    if-lt v1, v2, :cond_0

    .line 38
    .line 39
    const/4 v1, 0x2

    .line 40
    const/high16 v2, 0xc000000

    .line 41
    .line 42
    invoke-static {p0, v1, v0, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {p0, v0}, Lv8/f;->a(Lcom/lalstef/selfcall/panicgesture/PanicTileService;Landroid/app/PendingIntent;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    invoke-virtual {p0, v0}, Landroid/service/quicksettings/TileService;->startActivityAndCollapse(Landroid/content/Intent;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private final d(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/service/quicksettings/TileService;->getQsTile()Landroid/service/quicksettings/Tile;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v1, 0x1

    .line 13
    :goto_0
    invoke-virtual {v0, v1}, Landroid/service/quicksettings/Tile;->setState(I)V

    .line 14
    .line 15
    .line 16
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v2, 0x1d

    .line 19
    .line 20
    if-lt v1, v2, :cond_3

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    sget p1, Lv8/i;->e:I

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    sget p1, Lv8/i;->f:I

    .line 28
    .line 29
    :goto_1
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {v0, p1}, Lv8/e;->a(Landroid/service/quicksettings/Tile;Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    :cond_3
    invoke-virtual {v0}, Landroid/service/quicksettings/Tile;->updateTile()V

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public onClick()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onClick()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->u:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-class v2, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance v0, Landroid/content/Intent;

    .line 15
    .line 16
    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "com.lalstef.selfcall.panicgesture.DISARM"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-direct {p0, v0}, Lcom/lalstef/selfcall/panicgesture/PanicTileService;->d(Z)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-virtual {v0, p0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->d(Landroid/content/Context;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/service/quicksettings/TileService;->isLocked()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    new-instance v0, Lv8/g;

    .line 46
    .line 47
    invoke-direct {v0, p0}, Lv8/g;-><init>(Lcom/lalstef/selfcall/panicgesture/PanicTileService;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroid/service/quicksettings/TileService;->unlockAndRun(Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    invoke-direct {p0}, Lcom/lalstef/selfcall/panicgesture/PanicTileService;->c()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 59
    .line 60
    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p0, v0}, LV0/b;->m(Landroid/content/Context;Landroid/content/Intent;)V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    invoke-direct {p0, v0}, Lcom/lalstef/selfcall/panicgesture/PanicTileService;->d(Z)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public onStartListening()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onStartListening()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->u:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-direct {p0, v0}, Lcom/lalstef/selfcall/panicgesture/PanicTileService;->d(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
