.class public final synthetic LR2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/g$a;


# instance fields
.field public final synthetic a:LR2/g;

.field public final synthetic b:LR2/c3$g;

.field public final synthetic c:LD1/N$b;


# direct methods
.method public synthetic constructor <init>(LR2/g;LR2/c3$g;LD1/N$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/d;->a:LR2/g;

    iput-object p2, p0, LR2/d;->b:LR2/c3$g;

    iput-object p3, p0, LR2/d;->c:LD1/N$b;

    return-void
.end method


# virtual methods
.method public final run()Lcom/google/common/util/concurrent/o;
    .locals 3

    .line 1
    iget-object v0, p0, LR2/d;->a:LR2/g;

    iget-object v1, p0, LR2/d;->b:LR2/c3$g;

    iget-object v2, p0, LR2/d;->c:LD1/N$b;

    invoke-static {v0, v1, v2}, LR2/g;->c(LR2/g;LR2/c3$g;LD1/N$b;)Lcom/google/common/util/concurrent/o;

    move-result-object v0

    return-object v0
.end method
