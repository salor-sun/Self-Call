.class public final synthetic LG/T1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:Lzc/g;


# direct methods
.method public synthetic constructor <init>(Lzc/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/T1;->q:Lzc/g;

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LG/T1;->q:Lzc/g;

    check-cast p1, Ljava/util/Set;

    check-cast p2, LQ/l;

    invoke-static {v0, p1, p2}, LG/U1$a;->z(Lzc/g;Ljava/util/Set;LQ/l;)LMa/D;

    move-result-object p1

    return-object p1
.end method
