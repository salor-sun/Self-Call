.class public final synthetic LU1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/MediaCodec$OnFrameRenderedListener;


# instance fields
.field public final synthetic a:LU1/c;

.field public final synthetic b:LU1/q$d;


# direct methods
.method public synthetic constructor <init>(LU1/c;LU1/q$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU1/b;->a:LU1/c;

    iput-object p2, p0, LU1/b;->b:LU1/q$d;

    return-void
.end method


# virtual methods
.method public final onFrameRendered(Landroid/media/MediaCodec;JJ)V
    .locals 7

    .line 1
    iget-object v0, p0, LU1/b;->a:LU1/c;

    iget-object v1, p0, LU1/b;->b:LU1/q$d;

    move-object v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-static/range {v0 .. v6}, LU1/c;->r(LU1/c;LU1/q$d;Landroid/media/MediaCodec;JJ)V

    return-void
.end method
