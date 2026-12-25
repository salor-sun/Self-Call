.class public final synthetic LR2/D1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:Landroid/os/Bundle;

.field public final synthetic c:Z

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(LR2/N1;Landroid/os/Bundle;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/D1;->a:LR2/N1;

    iput-object p2, p0, LR2/D1;->b:Landroid/os/Bundle;

    iput-boolean p3, p0, LR2/D1;->c:Z

    iput-boolean p4, p0, LR2/D1;->d:Z

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/D1;->a:LR2/N1;

    iget-object v1, p0, LR2/D1;->b:Landroid/os/Bundle;

    iget-boolean v2, p0, LR2/D1;->c:Z

    iget-boolean v3, p0, LR2/D1;->d:Z

    check-cast p1, LR2/A$c;

    invoke-static {v0, v1, v2, v3, p1}, LR2/N1;->k1(LR2/N1;Landroid/os/Bundle;ZZLR2/A$c;)V

    return-void
.end method
