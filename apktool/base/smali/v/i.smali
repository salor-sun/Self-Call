.class public final synthetic Lv/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:Lv/j;

.field public final synthetic r:Lbb/C;

.field public final synthetic s:Lj0/d;


# direct methods
.method public synthetic constructor <init>(Lv/j;Lbb/C;Lj0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/i;->q:Lv/j;

    iput-object p2, p0, Lv/i;->r:Lbb/C;

    iput-object p3, p0, Lv/i;->s:Lj0/d;

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lv/i;->q:Lv/j;

    iget-object v1, p0, Lv/i;->r:Lbb/C;

    iget-object v2, p0, Lv/i;->s:Lj0/d;

    check-cast p1, Li0/C;

    check-cast p2, LZ/e;

    invoke-static {v0, v1, v2, p1, p2}, Lv/j$a;->c(Lv/j;Lbb/C;Lj0/d;Li0/C;LZ/e;)LMa/D;

    move-result-object p1

    return-object p1
.end method
