.class public final synthetic LR2/Z2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/b3;

.field public final synthetic r:LR2/c3;

.field public final synthetic s:Ljava/lang/String;

.field public final synthetic t:Landroid/os/Bundle;

.field public final synthetic u:LR2/A;


# direct methods
.method public synthetic constructor <init>(LR2/b3;LR2/c3;Ljava/lang/String;Landroid/os/Bundle;LR2/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/Z2;->q:LR2/b3;

    iput-object p2, p0, LR2/Z2;->r:LR2/c3;

    iput-object p3, p0, LR2/Z2;->s:Ljava/lang/String;

    iput-object p4, p0, LR2/Z2;->t:Landroid/os/Bundle;

    iput-object p5, p0, LR2/Z2;->u:LR2/A;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LR2/Z2;->q:LR2/b3;

    iget-object v1, p0, LR2/Z2;->r:LR2/c3;

    iget-object v2, p0, LR2/Z2;->s:Ljava/lang/String;

    iget-object v3, p0, LR2/Z2;->t:Landroid/os/Bundle;

    iget-object v4, p0, LR2/Z2;->u:LR2/A;

    invoke-static {v0, v1, v2, v3, v4}, LR2/b3;->b(LR2/b3;LR2/c3;Ljava/lang/String;Landroid/os/Bundle;LR2/A;)V

    return-void
.end method
