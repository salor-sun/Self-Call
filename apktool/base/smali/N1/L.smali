.class public final synthetic LN1/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroid/media/AudioTrack;

.field public final synthetic r:LN1/z$d;

.field public final synthetic s:Landroid/os/Handler;

.field public final synthetic t:LN1/z$a;


# direct methods
.method public synthetic constructor <init>(Landroid/media/AudioTrack;LN1/z$d;Landroid/os/Handler;LN1/z$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/L;->q:Landroid/media/AudioTrack;

    iput-object p2, p0, LN1/L;->r:LN1/z$d;

    iput-object p3, p0, LN1/L;->s:Landroid/os/Handler;

    iput-object p4, p0, LN1/L;->t:LN1/z$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LN1/L;->q:Landroid/media/AudioTrack;

    iget-object v1, p0, LN1/L;->r:LN1/z$d;

    iget-object v2, p0, LN1/L;->s:Landroid/os/Handler;

    iget-object v3, p0, LN1/L;->t:LN1/z$a;

    invoke-static {v0, v1, v2, v3}, LN1/P;->E(Landroid/media/AudioTrack;LN1/z$d;Landroid/os/Handler;LN1/z$a;)V

    return-void
.end method
