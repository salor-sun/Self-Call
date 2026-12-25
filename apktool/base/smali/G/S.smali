.class public final synthetic LG/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LG/T;

.field public final synthetic r:LO/i;

.field public final synthetic s:Lq/K;

.field public final synthetic t:I


# direct methods
.method public synthetic constructor <init>(LG/T;LO/i;Lq/K;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/S;->q:LG/T;

    iput-object p2, p0, LG/S;->r:LO/i;

    iput-object p3, p0, LG/S;->s:Lq/K;

    iput p4, p0, LG/S;->t:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LG/S;->q:LG/T;

    iget-object v1, p0, LG/S;->r:LO/i;

    iget-object v2, p0, LG/S;->s:Lq/K;

    iget v3, p0, LG/S;->t:I

    invoke-static {v0, v1, v2, v3, p1}, LG/T;->u(LG/T;LO/i;Lq/K;ILjava/lang/Object;)LMa/D;

    move-result-object p1

    return-object p1
.end method
