.class public final synthetic LB/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:Ly0/d;

.field public final synthetic r:Ljava/util/List;

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Ly0/d;Ljava/util/List;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/a;->q:Ly0/d;

    iput-object p2, p0, LB/a;->r:Ljava/util/List;

    iput p3, p0, LB/a;->s:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LB/a;->q:Ly0/d;

    iget-object v1, p0, LB/a;->r:Ljava/util/List;

    iget v2, p0, LB/a;->s:I

    check-cast p1, LG/m;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, LB/c;->a(Ly0/d;Ljava/util/List;ILG/m;I)LMa/D;

    move-result-object p1

    return-object p1
.end method
