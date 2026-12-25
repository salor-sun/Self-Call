.class public final Lic/o0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lic/o0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lic/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lic/o0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lic/o0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lic/o0$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lic/o0$a;->a:Lic/o0$a;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lrb/l0;Lrb/m0;Lic/S;)V
    .locals 0

    .line 1
    const-string p2, "typeAlias"

    invoke-static {p1, p2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "substitutedArgument"

    invoke-static {p3, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public b(Lic/G0;Lic/S;Lic/S;Lrb/m0;)V
    .locals 1

    .line 1
    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "unsubstitutedArgument"

    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "argument"

    invoke-static {p3, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "typeParameter"

    invoke-static {p4, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public c(Lrb/l0;)V
    .locals 1

    .line 1
    const-string v0, "typeAlias"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public d(Lsb/c;)V
    .locals 1

    .line 1
    const-string v0, "annotation"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
