.class public final Lwb/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGb/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwb/l$a;
    }
.end annotation


# static fields
.field public static final a:Lwb/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lwb/l;

    .line 2
    .line 3
    invoke-direct {v0}, Lwb/l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lwb/l;->a:Lwb/l;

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
.method public a(LHb/l;)LGb/a;
    .locals 1

    .line 1
    const-string v0, "javaElement"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwb/l$a;

    .line 7
    .line 8
    check-cast p1, Lxb/u;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lwb/l$a;-><init>(Lxb/u;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
