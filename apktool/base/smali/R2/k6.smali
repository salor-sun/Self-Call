.class public final synthetic LR2/k6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$b;


# instance fields
.field public final synthetic a:LR2/D6;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LR2/D6;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/k6;->a:LR2/D6;

    iput p2, p0, LR2/k6;->b:I

    return-void
.end method


# virtual methods
.method public final a(LR2/I6;LR2/c3$g;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/k6;->a:LR2/D6;

    iget v1, p0, LR2/k6;->b:I

    invoke-static {v0, v1, p1, p2}, LR2/D6;->v2(LR2/D6;ILR2/I6;LR2/c3$g;)V

    return-void
.end method
