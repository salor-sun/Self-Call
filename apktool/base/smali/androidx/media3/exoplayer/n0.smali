.class public final synthetic Landroidx/media3/exoplayer/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf2/s;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/o0;

.field public final synthetic r:Lf2/s;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/o0;Lf2/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/n0;->q:Landroidx/media3/exoplayer/o0;

    iput-object p2, p0, Landroidx/media3/exoplayer/n0;->r:Lf2/s;

    return-void
.end method


# virtual methods
.method public final e(JJLD1/v;Landroid/media/MediaFormat;)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n0;->q:Landroidx/media3/exoplayer/o0;

    iget-object v1, p0, Landroidx/media3/exoplayer/n0;->r:Lf2/s;

    move-wide v2, p1

    move-wide v4, p3

    move-object v6, p5

    move-object v7, p6

    invoke-static/range {v0 .. v7}, Landroidx/media3/exoplayer/o0;->l(Landroidx/media3/exoplayer/o0;Lf2/s;JJLD1/v;Landroid/media/MediaFormat;)V

    return-void
.end method
