.class public final synthetic LO/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:LO/f;

.field public final synthetic r:Ljava/lang/Object;

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(LO/f;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO/d;->q:LO/f;

    iput-object p2, p0, LO/d;->r:Ljava/lang/Object;

    iput p3, p0, LO/d;->s:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LO/d;->q:LO/f;

    iget-object v1, p0, LO/d;->r:Ljava/lang/Object;

    iget v2, p0, LO/d;->s:I

    check-cast p1, LG/m;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LO/f;->d(LO/f;Ljava/lang/Object;ILG/m;I)LMa/D;

    move-result-object p1

    return-object p1
.end method
