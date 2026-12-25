.class public final synthetic LR2/x6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/D3;

.field public final synthetic b:LR2/c3$g;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LR2/D3;LR2/c3$g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/x6;->a:LR2/D3;

    iput-object p2, p0, LR2/x6;->b:LR2/c3$g;

    iput p3, p0, LR2/x6;->c:I

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/x6;->a:LR2/D3;

    iget-object v1, p0, LR2/x6;->b:LR2/c3$g;

    iget v2, p0, LR2/x6;->c:I

    check-cast p1, Lcom/google/common/util/concurrent/o;

    invoke-static {v0, v1, v2, p1}, LR2/D6;->V2(LR2/D3;LR2/c3$g;ILcom/google/common/util/concurrent/o;)V

    return-void
.end method
