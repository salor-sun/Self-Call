.class public final synthetic LR2/H1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:LR2/O6;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LR2/N1;LR2/O6;Landroid/os/Bundle;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/H1;->a:LR2/N1;

    iput-object p2, p0, LR2/H1;->b:LR2/O6;

    iput-object p3, p0, LR2/H1;->c:Landroid/os/Bundle;

    iput p4, p0, LR2/H1;->d:I

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/H1;->a:LR2/N1;

    iget-object v1, p0, LR2/H1;->b:LR2/O6;

    iget-object v2, p0, LR2/H1;->c:Landroid/os/Bundle;

    iget v3, p0, LR2/H1;->d:I

    check-cast p1, LR2/A$c;

    invoke-static {v0, v1, v2, v3, p1}, LR2/N1;->T1(LR2/N1;LR2/O6;Landroid/os/Bundle;ILR2/A$c;)V

    return-void
.end method
