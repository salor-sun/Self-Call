.class public final synthetic LB/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:LB/P;

.field public final synthetic r:[Ljava/lang/Object;

.field public final synthetic s:Lkotlin/jvm/functions/Function1;

.field public final synthetic t:I


# direct methods
.method public synthetic constructor <init>(LB/P;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/N;->q:LB/P;

    iput-object p2, p0, LB/N;->r:[Ljava/lang/Object;

    iput-object p3, p0, LB/N;->s:Lkotlin/jvm/functions/Function1;

    iput p4, p0, LB/N;->t:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LB/N;->q:LB/P;

    iget-object v1, p0, LB/N;->r:[Ljava/lang/Object;

    iget-object v2, p0, LB/N;->s:Lkotlin/jvm/functions/Function1;

    iget v3, p0, LB/N;->t:I

    move-object v4, p1

    check-cast v4, LG/m;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static/range {v0 .. v5}, LB/P;->h(LB/P;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;ILG/m;I)LMa/D;

    move-result-object p1

    return-object p1
.end method
