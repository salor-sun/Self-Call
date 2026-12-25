.class public final synthetic Landroidx/media3/exoplayer/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/l$c;

.field public final synthetic r:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/l$c;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/r;->q:Landroidx/media3/exoplayer/l$c;

    iput-object p2, p0, Landroidx/media3/exoplayer/r;->r:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/r;->q:Landroidx/media3/exoplayer/l$c;

    iget-object v1, p0, Landroidx/media3/exoplayer/r;->r:Landroid/content/Context;

    invoke-static {v0, v1}, Landroidx/media3/exoplayer/l$c;->e(Landroidx/media3/exoplayer/l$c;Landroid/content/Context;)V

    return-void
.end method
