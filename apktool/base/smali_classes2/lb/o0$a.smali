.class public final Llb/o0$a;
.super Llb/K0$d;
.source "SourceFile"

# interfaces
.implements Lib/h$a;
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llb/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final z:Llb/o0;


# direct methods
.method public constructor <init>(Llb/o0;)V
    .locals 1

    .line 1
    const-string v0, "property"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Llb/K0$d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Llb/o0$a;->z:Llb/o0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic k0()Llb/K0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llb/o0$a;->q0()Llb/o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o()Lib/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llb/o0$a;->q0()Llb/o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public q0()Llb/o0;
    .locals 1

    .line 1
    iget-object v0, p0, Llb/o0$a;->z:Llb/o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Llb/o0$a;->r0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object p1
.end method

.method public r0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Llb/o0$a;->q0()Llb/o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, Llb/o0;->D0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
