.class public final synthetic LN8/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx3/B;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Ljava/util/Set;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN8/q;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p2, p0, LN8/q;->b:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, LN8/q;->c:Ljava/util/Set;

    iput-object p4, p0, LN8/q;->d:Ljava/lang/String;

    iput-object p5, p0, LN8/q;->e:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final a(Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 7

    .line 1
    iget-object v0, p0, LN8/q;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v1, p0, LN8/q;->b:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, LN8/q;->c:Ljava/util/Set;

    iget-object v3, p0, LN8/q;->d:Ljava/lang/String;

    iget-object v4, p0, LN8/q;->e:Ljava/util/Map;

    move-object v5, p1

    move-object v6, p2

    invoke-static/range {v0 .. v6}, LN8/r;->b(Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Lcom/android/billingclient/api/e;Ljava/util/List;)V

    return-void
.end method
