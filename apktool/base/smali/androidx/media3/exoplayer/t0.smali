.class public final synthetic Landroidx/media3/exoplayer/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/u0;

.field public final synthetic r:Lb8/u$a;

.field public final synthetic s:LZ1/D$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/u0;Lb8/u$a;LZ1/D$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/t0;->q:Landroidx/media3/exoplayer/u0;

    iput-object p2, p0, Landroidx/media3/exoplayer/t0;->r:Lb8/u$a;

    iput-object p3, p0, Landroidx/media3/exoplayer/t0;->s:LZ1/D$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t0;->q:Landroidx/media3/exoplayer/u0;

    iget-object v1, p0, Landroidx/media3/exoplayer/t0;->r:Lb8/u$a;

    iget-object v2, p0, Landroidx/media3/exoplayer/t0;->s:LZ1/D$b;

    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/u0;->a(Landroidx/media3/exoplayer/u0;Lb8/u$a;LZ1/D$b;)V

    return-void
.end method
