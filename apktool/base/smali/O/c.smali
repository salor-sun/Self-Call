.class public final synthetic LO/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:LO/f;

.field public final synthetic r:Ljava/lang/Object;

.field public final synthetic s:Ljava/lang/Object;

.field public final synthetic t:Ljava/lang/Object;

.field public final synthetic u:I


# direct methods
.method public synthetic constructor <init>(LO/f;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO/c;->q:LO/f;

    iput-object p2, p0, LO/c;->r:Ljava/lang/Object;

    iput-object p3, p0, LO/c;->s:Ljava/lang/Object;

    iput-object p4, p0, LO/c;->t:Ljava/lang/Object;

    iput p5, p0, LO/c;->u:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LO/c;->q:LO/f;

    iget-object v1, p0, LO/c;->r:Ljava/lang/Object;

    iget-object v2, p0, LO/c;->s:Ljava/lang/Object;

    iget-object v3, p0, LO/c;->t:Ljava/lang/Object;

    iget v4, p0, LO/c;->u:I

    move-object v5, p1

    check-cast v5, LG/m;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static/range {v0 .. v6}, LO/f;->a(LO/f;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILG/m;I)LMa/D;

    move-result-object p1

    return-object p1
.end method
