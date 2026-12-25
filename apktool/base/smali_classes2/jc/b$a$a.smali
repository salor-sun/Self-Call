.class public final Ljc/b$a$a;
.super Lic/u0$c$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ljc/b$a;->k0(Ljc/b;Lmc/j;)Lic/u0$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljc/b;

.field final synthetic b:Lic/G0;


# direct methods
.method constructor <init>(Ljc/b;Lic/G0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljc/b$a$a;->a:Ljc/b;

    .line 2
    .line 3
    iput-object p2, p0, Ljc/b$a$a;->b:Lic/G0;

    .line 4
    .line 5
    invoke-direct {p0}, Lic/u0$c$a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lic/u0;Lmc/i;)Lmc/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ljc/b$a$a;->b(Lic/u0;Lmc/i;)Lmc/k;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lic/u0;Lmc/i;)Lmc/k;
    .locals 2

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "type"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Ljc/b$a$a;->a:Ljc/b;

    .line 12
    .line 13
    iget-object v0, p0, Ljc/b$a$a;->b:Lic/G0;

    .line 14
    .line 15
    invoke-interface {p1, p2}, Lmc/r;->c0(Lmc/i;)Lmc/j;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType"

    .line 20
    .line 21
    invoke-static {p2, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p2, Lic/S;

    .line 25
    .line 26
    sget-object v1, Lic/N0;->u:Lic/N0;

    .line 27
    .line 28
    invoke-virtual {v0, p2, v1}, Lic/G0;->n(Lic/S;Lic/N0;)Lic/S;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const-string v0, "safeSubstitute(...)"

    .line 33
    .line 34
    invoke-static {p2, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1, p2}, Ljc/b;->e(Lmc/i;)Lmc/k;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-object p1
.end method
