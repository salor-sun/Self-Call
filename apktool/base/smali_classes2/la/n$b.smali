.class final Lla/n$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/n;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Lla/n;


# direct methods
.method constructor <init>(Lla/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lla/n$b;->q:Lla/n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    iget-object v0, p0, Lla/n$b;->q:Lla/n;

    .line 2
    .line 3
    invoke-static {v0}, Lla/n;->r(Lla/n;)Lla/n$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lla/n$b;->q:Lla/n;

    .line 20
    .line 21
    invoke-static {v1}, Lla/n;->q(Lla/n;)Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lla/n$b;->q:Lla/n;

    .line 30
    .line 31
    new-instance v3, Lla/n$a;

    .line 32
    .line 33
    iget-object v4, p0, Lla/n$b;->q:Lla/n;

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    invoke-direct {v3, v4, v0, v5}, Lla/n$a;-><init>(Lla/n;Landroid/os/Handler;I)V

    .line 37
    .line 38
    .line 39
    sget-object v4, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 40
    .line 41
    invoke-virtual {v1, v4, v5, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v2, v3}, Lla/n;->y(Lla/n;Lla/n$a;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lla/n$b;->q:Lla/n;

    .line 48
    .line 49
    new-instance v3, Lla/n$a;

    .line 50
    .line 51
    iget-object v4, p0, Lla/n$b;->q:Lla/n;

    .line 52
    .line 53
    const/4 v6, 0x3

    .line 54
    invoke-direct {v3, v4, v0, v6}, Lla/n$a;-><init>(Lla/n;Landroid/os/Handler;I)V

    .line 55
    .line 56
    .line 57
    sget-object v0, Landroid/provider/MediaStore$Video$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 58
    .line 59
    invoke-virtual {v1, v0, v5, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v2, v3}, Lla/n;->z(Lla/n;Lla/n$a;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lla/n$b;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
