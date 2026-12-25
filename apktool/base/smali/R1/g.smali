.class public final synthetic LR1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/hls/l$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/hls/l$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR1/g;->q:Landroidx/media3/exoplayer/hls/l$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/g;->q:Landroidx/media3/exoplayer/hls/l$b;

    invoke-interface {v0}, Landroidx/media3/exoplayer/hls/l$b;->f()V

    return-void
.end method
