.class public final synthetic LR2/u3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D3;

.field public final synthetic r:LR2/I6;


# direct methods
.method public synthetic constructor <init>(LR2/D3;LR2/I6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/u3;->q:LR2/D3;

    iput-object p2, p0, LR2/u3;->r:LR2/I6;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/u3;->q:LR2/D3;

    iget-object v1, p0, LR2/u3;->r:LR2/I6;

    invoke-static {v0, v1}, LR2/D3;->t(LR2/D3;LR2/I6;)V

    return-void
.end method
