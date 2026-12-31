// HeroクラスをベースにしてSuperHeroクラスを定義する
// Heroと同じメンバの定義は省略し違いだけを記述
public class SuperHero extends Hero {
  // 親クラスとの差分となるメンバ
  boolean flying;
  public void fly() {
    this.flying = true;
    System.out.println("飛び上がった!");
  }
  public void land() {
    this.flying = false;
    System.out.println("着地した!");
  }
  // 親クラスにも定義してあるが、子クラスで再定義（上書き）するメソッド
  public void run() {
    System.out.println(this.name + "は撤退した");
  }
  public void attack(Matango m) {
    // 親インスタンス部分のattack()を呼び出し
    // superとは、今より1つ内側のインスタンス部分を表す予約語である
    // superを利用すれば、親インスタンス部分のメソッドやフィールドに子インスタンス部分からアクセスできる
    super.attack(m);
    if (this.flying) {
      // 親インスタンス部分のattack()を呼び出し
      super.attack(m);
    }
  }
}