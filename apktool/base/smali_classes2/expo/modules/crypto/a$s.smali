.class public final Lexpo/modules/crypto/a$s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/crypto/a;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lexpo/modules/crypto/a;


# direct methods
.method public constructor <init>(Lexpo/modules/crypto/a;)V
    .locals 0

    iput-object p1, p0, Lexpo/modules/crypto/a$s;->q:Lexpo/modules/crypto/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object p1, p1, v0

    .line 8
    .line 9
    check-cast p1, Lba/j;

    .line 10
    .line 11
    iget-object v0, p0, Lexpo/modules/crypto/a$s;->q:Lexpo/modules/crypto/a;

    .line 12
    .line 13
    invoke-static {v0, p1}, Lexpo/modules/crypto/a;->s(Lexpo/modules/crypto/a;Lba/j;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LMa/D;->a:LMa/D;

    .line 17
    .line 18
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lexpo/modules/crypto/a$s;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
