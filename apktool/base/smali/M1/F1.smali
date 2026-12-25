.class public final synthetic LM1/F1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LM1/G1;

.field public final synthetic r:Landroid/media/metrics/PlaybackStateEvent;


# direct methods
.method public synthetic constructor <init>(LM1/G1;Landroid/media/metrics/PlaybackStateEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/F1;->q:LM1/G1;

    iput-object p2, p0, LM1/F1;->r:Landroid/media/metrics/PlaybackStateEvent;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LM1/F1;->q:LM1/G1;

    iget-object v1, p0, LM1/F1;->r:Landroid/media/metrics/PlaybackStateEvent;

    invoke-static {v0, v1}, LM1/G1;->H0(LM1/G1;Landroid/media/metrics/PlaybackStateEvent;)V

    return-void
.end method
