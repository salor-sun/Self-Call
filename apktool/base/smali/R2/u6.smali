.class public final synthetic LR2/u6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/g$a;


# instance fields
.field public final synthetic a:LR2/D6$e;

.field public final synthetic b:LR2/D3;

.field public final synthetic c:LR2/c3$g;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LR2/D6$e;LR2/D3;LR2/c3$g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/u6;->a:LR2/D6$e;

    iput-object p2, p0, LR2/u6;->b:LR2/D3;

    iput-object p3, p0, LR2/u6;->c:LR2/c3$g;

    iput p4, p0, LR2/u6;->d:I

    return-void
.end method


# virtual methods
.method public final run()Lcom/google/common/util/concurrent/o;
    .locals 4

    .line 1
    iget-object v0, p0, LR2/u6;->a:LR2/D6$e;

    iget-object v1, p0, LR2/u6;->b:LR2/D3;

    iget-object v2, p0, LR2/u6;->c:LR2/c3$g;

    iget v3, p0, LR2/u6;->d:I

    invoke-static {v0, v1, v2, v3}, LR2/D6;->Q2(LR2/D6$e;LR2/D3;LR2/c3$g;I)Lcom/google/common/util/concurrent/o;

    move-result-object v0

    return-object v0
.end method
