.class public final synthetic LR2/r4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/H4$i;


# instance fields
.field public final synthetic a:LR2/H4;

.field public final synthetic b:LR2/O6;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:Landroid/os/ResultReceiver;


# direct methods
.method public synthetic constructor <init>(LR2/H4;LR2/O6;Landroid/os/Bundle;Landroid/os/ResultReceiver;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/r4;->a:LR2/H4;

    iput-object p2, p0, LR2/r4;->b:LR2/O6;

    iput-object p3, p0, LR2/r4;->c:Landroid/os/Bundle;

    iput-object p4, p0, LR2/r4;->d:Landroid/os/ResultReceiver;

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$g;)V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/r4;->a:LR2/H4;

    iget-object v1, p0, LR2/r4;->b:LR2/O6;

    iget-object v2, p0, LR2/r4;->c:Landroid/os/Bundle;

    iget-object v3, p0, LR2/r4;->d:Landroid/os/ResultReceiver;

    invoke-static {v0, v1, v2, v3, p1}, LR2/H4;->O(LR2/H4;LR2/O6;Landroid/os/Bundle;Landroid/os/ResultReceiver;LR2/c3$g;)V

    return-void
.end method
