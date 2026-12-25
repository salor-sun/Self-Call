.class public final synthetic Landroidx/media3/exoplayer/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/o0;

.field public final synthetic r:Landroidx/media3/exoplayer/L0;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/o0;Landroidx/media3/exoplayer/L0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/l0;->q:Landroidx/media3/exoplayer/o0;

    iput-object p2, p0, Landroidx/media3/exoplayer/l0;->r:Landroidx/media3/exoplayer/L0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/l0;->q:Landroidx/media3/exoplayer/o0;

    iget-object v1, p0, Landroidx/media3/exoplayer/l0;->r:Landroidx/media3/exoplayer/L0;

    invoke-static {v0, v1}, Landroidx/media3/exoplayer/o0;->m(Landroidx/media3/exoplayer/o0;Landroidx/media3/exoplayer/L0;)V

    return-void
.end method
