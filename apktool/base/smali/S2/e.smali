.class public final LS2/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS2/e$f;,
        LS2/e$b;,
        LS2/e$c;,
        LS2/e$e;,
        LS2/e$d;,
        LS2/e$i;,
        LS2/e$a;,
        LS2/e$g;,
        LS2/e$h;
    }
.end annotation


# static fields
.field static final b:Z


# instance fields
.field private final a:LS2/e$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "MediaBrowserCompat"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput-boolean v0, LS2/e;->b:Z

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/content/ComponentName;LS2/e$b;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x1a

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    new-instance v0, LS2/e$f;

    .line 11
    .line 12
    invoke-direct {v0, p1, p2, p3, p4}, LS2/e$f;-><init>(Landroid/content/Context;Landroid/content/ComponentName;LS2/e$b;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LS2/e;->a:LS2/e$c;

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v0, LS2/e$e;

    .line 19
    .line 20
    invoke-direct {v0, p1, p2, p3, p4}, LS2/e$e;-><init>(Landroid/content/Context;Landroid/content/ComponentName;LS2/e$b;Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LS2/e;->a:LS2/e$c;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    const-string v0, "MediaBrowserCompat"

    .line 2
    .line 3
    const-string v1, "Connecting to a MediaBrowserService."

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LS2/e;->a:LS2/e$c;

    .line 9
    .line 10
    invoke-interface {v0}, LS2/e$c;->b()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, LS2/e;->a:LS2/e$c;

    .line 2
    .line 3
    invoke-interface {v0}, LS2/e$c;->f()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c()LS2/n$j;
    .locals 1

    .line 1
    iget-object v0, p0, LS2/e;->a:LS2/e$c;

    .line 2
    .line 3
    invoke-interface {v0}, LS2/e$c;->e()LS2/n$j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
