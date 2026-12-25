.class public final synthetic LR2/Q2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/S2$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LR2/O6;

.field public final synthetic c:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(ILR2/O6;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LR2/Q2;->a:I

    iput-object p2, p0, LR2/Q2;->b:LR2/O6;

    iput-object p3, p0, LR2/Q2;->c:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final a(LR2/N1;)V
    .locals 3

    .line 1
    iget v0, p0, LR2/Q2;->a:I

    iget-object v1, p0, LR2/Q2;->b:LR2/O6;

    iget-object v2, p0, LR2/Q2;->c:Landroid/os/Bundle;

    invoke-static {v0, v1, v2, p1}, LR2/S2;->p2(ILR2/O6;Landroid/os/Bundle;LR2/N1;)V

    return-void
.end method
