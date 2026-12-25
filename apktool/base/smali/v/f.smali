.class public final synthetic Lv/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lj0/d;

.field public final synthetic r:Li0/J;

.field public final synthetic s:Lv/j;


# direct methods
.method public synthetic constructor <init>(Lj0/d;Li0/J;Lv/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/f;->q:Lj0/d;

    iput-object p2, p0, Lv/f;->r:Li0/J;

    iput-object p3, p0, Lv/f;->s:Lv/j;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lv/f;->q:Lj0/d;

    iget-object v1, p0, Lv/f;->r:Li0/J;

    iget-object v2, p0, Lv/f;->s:Lv/j;

    check-cast p1, Li0/C;

    invoke-static {v0, v1, v2, p1}, Lv/j$a;->a(Lj0/d;Li0/J;Lv/j;Li0/C;)LMa/D;

    move-result-object p1

    return-object p1
.end method
