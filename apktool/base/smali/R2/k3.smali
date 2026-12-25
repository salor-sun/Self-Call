.class public final synthetic LR2/k3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D3;

.field public final synthetic r:Z

.field public final synthetic s:LR2/c3$g;

.field public final synthetic t:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(LR2/D3;ZLR2/c3$g;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/k3;->q:LR2/D3;

    iput-boolean p2, p0, LR2/k3;->r:Z

    iput-object p3, p0, LR2/k3;->s:LR2/c3$g;

    iput-object p4, p0, LR2/k3;->t:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/k3;->q:LR2/D3;

    iget-boolean v1, p0, LR2/k3;->r:Z

    iget-object v2, p0, LR2/k3;->s:LR2/c3$g;

    iget-object v3, p0, LR2/k3;->t:Ljava/lang/Runnable;

    invoke-static {v0, v1, v2, v3}, LR2/D3;->e(LR2/D3;ZLR2/c3$g;Ljava/lang/Runnable;)V

    return-void
.end method
