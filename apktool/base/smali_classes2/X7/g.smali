.class final LX7/g;
.super Landroid/os/ResultReceiver;
.source "SourceFile"


# instance fields
.field final synthetic q:LA7/g;


# direct methods
.method constructor <init>(LX7/h;Landroid/os/Handler;LA7/g;)V
    .locals 0

    .line 1
    iput-object p3, p0, LX7/g;->q:LA7/g;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/ResultReceiver;-><init>(Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceiveResult(ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p1, p0, LX7/g;->q:LA7/g;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-virtual {p1, p2}, LA7/g;->d(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method
