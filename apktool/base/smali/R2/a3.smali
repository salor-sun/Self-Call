.class public final synthetic LR2/a3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/b3;

.field public final synthetic r:LR2/A;

.field public final synthetic s:Ljava/lang/String;

.field public final synthetic t:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LR2/b3;LR2/A;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/a3;->q:LR2/b3;

    iput-object p2, p0, LR2/a3;->r:LR2/A;

    iput-object p3, p0, LR2/a3;->s:Ljava/lang/String;

    iput-object p4, p0, LR2/a3;->t:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/a3;->q:LR2/b3;

    iget-object v1, p0, LR2/a3;->r:LR2/A;

    iget-object v2, p0, LR2/a3;->s:Ljava/lang/String;

    iget-object v3, p0, LR2/a3;->t:Landroid/os/Bundle;

    invoke-static {v0, v1, v2, v3}, LR2/b3;->c(LR2/b3;LR2/A;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method
