.class public final synthetic LR2/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:LR2/P6;


# direct methods
.method public synthetic constructor <init>(LR2/N1;LR2/P6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/F;->a:LR2/N1;

    iput-object p2, p0, LR2/F;->b:LR2/P6;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/F;->a:LR2/N1;

    iget-object v1, p0, LR2/F;->b:LR2/P6;

    check-cast p1, LR2/A$c;

    invoke-static {v0, v1, p1}, LR2/N1;->p2(LR2/N1;LR2/P6;LR2/A$c;)V

    return-void
.end method
