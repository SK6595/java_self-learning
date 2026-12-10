public class Main {
  public static void main(String[] args) {
    // Hero h1;を実行すると JVMは「Hero型の変数h1」をメモリ内に準備する
    Hero h1;
    // new Hero()が実行されると JVMはヒープ領域から必要な量のメモリを確保する
    h1 = new Hero();
    h.hp = 100;
    Hero h2;
    // 変数h1の内容をh2にコピーされているのは番地情報である
    // 代入の結果 h1とh2の両方に同じ番地情報が入る
    h2 = h1;
    h2.hp = 200;
    System.out.println(h1.hp)
  }
}