.class public final synthetic LR2/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:LR2/O6;

.field public final synthetic c:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LR2/N1;LR2/O6;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/a0;->a:LR2/N1;

    iput-object p2, p0, LR2/a0;->b:LR2/O6;

    iput-object p3, p0, LR2/a0;->c:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/a0;->a:LR2/N1;

    iget-object v1, p0, LR2/a0;->b:LR2/O6;

    iget-object v2, p0, LR2/a0;->c:Landroid/os/Bundle;

    invoke-static {v0, v1, v2, p1, p2}, LR2/N1;->R1(LR2/N1;LR2/O6;Landroid/os/Bundle;LR2/r;I)V

    return-void
.end method
