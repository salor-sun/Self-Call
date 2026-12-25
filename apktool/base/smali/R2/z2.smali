.class public final synthetic LR2/z2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/w2$c;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LR2/w2$c;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/z2;->a:LR2/w2$c;

    iput-object p2, p0, LR2/z2;->b:Ljava/lang/String;

    iput-object p3, p0, LR2/z2;->c:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/z2;->a:LR2/w2$c;

    iget-object v1, p0, LR2/z2;->b:Ljava/lang/String;

    iget-object v2, p0, LR2/z2;->c:Landroid/os/Bundle;

    check-cast p1, LR2/A$c;

    invoke-static {v0, v1, v2, p1}, LR2/w2$c;->p(LR2/w2$c;Ljava/lang/String;Landroid/os/Bundle;LR2/A$c;)V

    return-void
.end method
