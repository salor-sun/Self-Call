.class public final synthetic LR2/P4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D3;

.field public final synthetic r:Landroid/content/Intent;


# direct methods
.method public synthetic constructor <init>(LR2/D3;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/P4;->q:LR2/D3;

    iput-object p2, p0, LR2/P4;->r:Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/P4;->q:LR2/D3;

    iget-object v1, p0, LR2/P4;->r:Landroid/content/Intent;

    invoke-static {v0, v1}, LR2/R4;->a(LR2/D3;Landroid/content/Intent;)V

    return-void
.end method
