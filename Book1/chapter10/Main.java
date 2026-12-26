public class Main {
  public static void main(String[] args) {
    Hero h = new Hero();
    h.run();
    SuperHero sh = new SuperHero();
    // SuperHeroクラスのソースコードにはrun()がないが、インスタンス化されればrun()を呼び出すことができる
    sh.run();
  }
}