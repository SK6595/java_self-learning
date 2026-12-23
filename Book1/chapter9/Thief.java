public class Thief {
  String name;
  int hp;
  int mp;

  // 名前・HP・MPを指定してインスタンス化する
  public Thief(String name, int hp, int mp) {
    this.name = name;
    this.hp = hp;
    this.mp = mp;

  // 名前・HPだけを指定してインスタンス化する
  // MPは5で初期化される
  public Thief(String name, int hp) {
    this(name, hp, 5);
  }

  // 名前だけを指定してインスタンス化する
  // HPは40、MPは5で初期化される
  public Thief(String nmae) {
    this(name, 40);
  }
}

