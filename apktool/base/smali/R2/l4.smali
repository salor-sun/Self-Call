.class public final synthetic LR2/l4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/H4$i;


# instance fields
.field public final synthetic a:LR2/H4;

.field public final synthetic b:LS2/l;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LR2/H4;LS2/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/l4;->a:LR2/H4;

    iput-object p2, p0, LR2/l4;->b:LS2/l;

    iput p3, p0, LR2/l4;->c:I

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$g;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/l4;->a:LR2/H4;

    iget-object v1, p0, LR2/l4;->b:LS2/l;

    iget v2, p0, LR2/l4;->c:I

    invoke-static {v0, v1, v2, p1}, LR2/H4;->P(LR2/H4;LS2/l;ILR2/c3$g;)V

    return-void
.end method
