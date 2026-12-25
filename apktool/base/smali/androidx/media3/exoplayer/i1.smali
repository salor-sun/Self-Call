.class public final synthetic Landroidx/media3/exoplayer/i1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/j1;

.field public final synthetic r:Z

.field public final synthetic s:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/j1;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/i1;->q:Landroidx/media3/exoplayer/j1;

    iput-boolean p2, p0, Landroidx/media3/exoplayer/i1;->r:Z

    iput-boolean p3, p0, Landroidx/media3/exoplayer/i1;->s:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/i1;->q:Landroidx/media3/exoplayer/j1;

    iget-boolean v1, p0, Landroidx/media3/exoplayer/i1;->r:Z

    iget-boolean v2, p0, Landroidx/media3/exoplayer/i1;->s:Z

    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/j1;->a(Landroidx/media3/exoplayer/j1;ZZ)V

    return-void
.end method
