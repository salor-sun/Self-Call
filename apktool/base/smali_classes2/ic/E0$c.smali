.class public final Lic/E0$c;
.super Lic/E0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lic/E0;->h()Lic/E0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic c:Lic/E0;


# direct methods
.method constructor <init>(Lic/E0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lic/E0$c;->c:Lic/E0;

    .line 2
    .line 3
    invoke-direct {p0}, Lic/E0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public b()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public d(Lsb/h;)Lsb/h;
    .locals 1

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lic/E0$c;->c:Lic/E0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lic/E0;->d(Lsb/h;)Lsb/h;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public e(Lic/S;)Lic/B0;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lic/E0$c;->c:Lic/E0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lic/E0;->e(Lic/S;)Lic/B0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lic/E0$c;->c:Lic/E0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lic/E0;->f()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g(Lic/S;Lic/N0;)Lic/S;
    .locals 1

    .line 1
    const-string v0, "topLevelType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "position"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lic/E0$c;->c:Lic/E0;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Lic/E0;->g(Lic/S;Lic/N0;)Lic/S;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
