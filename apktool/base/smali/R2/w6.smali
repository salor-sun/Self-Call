.class public final synthetic LR2/w6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/common/util/concurrent/c;


# instance fields
.field public final synthetic a:LR2/D3;

.field public final synthetic b:LR2/c3$g;

.field public final synthetic c:LR2/D6$c;


# direct methods
.method public synthetic constructor <init>(LR2/D3;LR2/c3$g;LR2/D6$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/w6;->a:LR2/D3;

    iput-object p2, p0, LR2/w6;->b:LR2/c3$g;

    iput-object p3, p0, LR2/w6;->c:LR2/D6$c;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Lcom/google/common/util/concurrent/o;
    .locals 3

    .line 1
    iget-object v0, p0, LR2/w6;->a:LR2/D3;

    iget-object v1, p0, LR2/w6;->b:LR2/c3$g;

    iget-object v2, p0, LR2/w6;->c:LR2/D6$c;

    check-cast p1, Ljava/util/List;

    invoke-static {v0, v1, v2, p1}, LR2/D6;->K2(LR2/D3;LR2/c3$g;LR2/D6$c;Ljava/util/List;)Lcom/google/common/util/concurrent/o;

    move-result-object p1

    return-object p1
.end method
