.class public final synthetic Landroidx/media3/exoplayer/T0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La8/e;


# instance fields
.field public final synthetic q:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/exoplayer/T0;->q:I

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/T0;->q:I

    check-cast p1, Landroidx/media3/exoplayer/e1$c;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/e1;->b(ILandroidx/media3/exoplayer/e1$c;)Landroidx/media3/exoplayer/e1$c;

    move-result-object p1

    return-object p1
.end method
