.class public final synthetic LR2/r3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic q:LR2/D3;


# direct methods
.method public synthetic constructor <init>(LR2/D3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/r3;->q:LR2/D3;

    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/r3;->q:LR2/D3;

    invoke-static {v0, p1}, LR2/D3;->w(LR2/D3;Ljava/lang/Runnable;)V

    return-void
.end method
