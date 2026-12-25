.class public final synthetic LR2/K1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:LR2/Q6;


# direct methods
.method public synthetic constructor <init>(LR2/N1;LR2/Q6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/K1;->a:LR2/N1;

    iput-object p2, p0, LR2/K1;->b:LR2/Q6;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/K1;->a:LR2/N1;

    iget-object v1, p0, LR2/K1;->b:LR2/Q6;

    check-cast p1, LR2/A$c;

    invoke-static {v0, v1, p1}, LR2/N1;->p1(LR2/N1;LR2/Q6;LR2/A$c;)V

    return-void
.end method
