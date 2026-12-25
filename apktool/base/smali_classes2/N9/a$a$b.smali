.class public final LN9/a$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN9/a$a;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LM9/a;

.field final synthetic r:LN9/a$a$a;


# direct methods
.method public constructor <init>(LM9/a;LN9/a$a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN9/a$a$b;->q:LM9/a;

    .line 2
    .line 3
    iput-object p2, p0, LN9/a$a$b;->r:LN9/a$a$a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, LN9/a$a$b;->q:LM9/a;

    .line 2
    .line 3
    iget-object v0, p0, LN9/a$a$b;->r:LN9/a$a$a;

    .line 4
    .line 5
    invoke-interface {p1, v0}, LM9/a;->b(LM9/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN9/a$a$b;->a(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
