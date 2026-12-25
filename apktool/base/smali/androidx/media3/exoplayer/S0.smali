.class public final synthetic Landroidx/media3/exoplayer/S0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La8/e;


# instance fields
.field public final synthetic q:Landroidx/media3/exoplayer/e1;

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/e1;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/S0;->q:Landroidx/media3/exoplayer/e1;

    iput p2, p0, Landroidx/media3/exoplayer/S0;->r:I

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/S0;->q:Landroidx/media3/exoplayer/e1;

    iget v1, p0, Landroidx/media3/exoplayer/S0;->r:I

    check-cast p1, Landroidx/media3/exoplayer/e1$c;

    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/e1;->k(Landroidx/media3/exoplayer/e1;ILandroidx/media3/exoplayer/e1$c;)Landroidx/media3/exoplayer/e1$c;

    move-result-object p1

    return-object p1
.end method
