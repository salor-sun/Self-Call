.class public final synthetic LR2/i1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(LR2/N1;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/i1;->a:LR2/N1;

    iput-boolean p2, p0, LR2/i1;->b:Z

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/i1;->a:LR2/N1;

    iget-boolean v1, p0, LR2/i1;->b:Z

    check-cast p1, LD1/N$d;

    invoke-static {v0, v1, p1}, LR2/N1;->Q0(LR2/N1;ZLD1/N$d;)V

    return-void
.end method
