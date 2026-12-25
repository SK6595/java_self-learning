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
}