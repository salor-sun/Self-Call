.class public final synthetic LX9/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:[Lkotlin/Pair;


# direct methods
.method public synthetic constructor <init>([Lkotlin/Pair;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX9/e;->q:[Lkotlin/Pair;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LX9/e;->q:[Lkotlin/Pair;

    invoke-static {v0}, LX9/g;->a([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
