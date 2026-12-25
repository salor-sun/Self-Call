.class public final synthetic Landroidx/media3/exoplayer/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/Y;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/Y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/F;->q:Landroidx/media3/exoplayer/Y;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/F;->q:Landroidx/media3/exoplayer/Y;

    invoke-static {v0}, Landroidx/media3/exoplayer/Y;->j1(Landroidx/media3/exoplayer/Y;)V

    return-void
.end method
