.class public final synthetic LB/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:LB/P;

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(LB/P;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/J;->q:LB/P;

    iput p2, p0, LB/J;->r:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LB/J;->q:LB/P;

    iget v1, p0, LB/J;->r:I

    check-cast p1, LG/m;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-static {v0, v1, p1, p2}, LB/P;->l(LB/P;ILG/m;I)LMa/D;

    move-result-object p1

    return-object p1
.end method
