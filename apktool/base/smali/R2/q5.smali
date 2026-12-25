.class public final synthetic LR2/q5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$e;


# instance fields
.field public final synthetic a:LR2/O6;

.field public final synthetic b:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LR2/O6;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/q5;->a:LR2/O6;

    iput-object p2, p0, LR2/q5;->b:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final a(LR2/D3;LR2/c3$g;I)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LR2/q5;->a:LR2/O6;

    iget-object v1, p0, LR2/q5;->b:Landroid/os/Bundle;

    invoke-static {v0, v1, p1, p2, p3}, LR2/D6;->y3(LR2/O6;Landroid/os/Bundle;LR2/D3;LR2/c3$g;I)Lcom/google/common/util/concurrent/o;

    move-result-object p1

    return-object p1
.end method
