package jp.co.ntt_f.ops.client.support.general.sort.framelesssort;
import java.util.ArrayList;

/**
 * <p>[概 要] 所有者／ソート画面間の遷移パラメータ情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/12/26 v2_2-2 新規
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/26　大久保彰  初版
 */
public final class FramelessSortCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FramelessSortCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * 前回の遷移パラメータ情報です。
     */
    private static ArrayList previous = new ArrayList();

    /**
     * 現在の遷移パラメータ情報です。
     */
    private static ArrayList current = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newItemList ソート順リスト
     */
    public FramelessSortCP(ArrayList newItemList) {

        current = (ArrayList)newItemList.clone();
        previous = (ArrayList)current.clone();
    }

    /**
     * <p>[概 要] 現在設定されている(最後にOKを押下されたとき)ソート優先度を返却します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ソート順リスト
     */
    public ArrayList getCurrentSortOrder() {
        return current;
    }

    /**
     * <p>[概 要] 現在の遷移パラメータ情報が変更されたかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在の遷移パラメータ情報が変更されているなら true、そうでなければ false
     */
    public boolean hasChanged() {

        return !(previous.equals(current));
    }

    /**
     * <p>[概 要] 現在の遷移パラメータ情報を前回の遷移パラメータ情報として保有します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newItemList ソート順リスト
     */
    public static final void save(ArrayList newItemList) {
        previous = current;
        current = (ArrayList)newItemList.clone();
    }

    /**
    * <p>[概 要] オブジェクトの文字列表現を返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return このオブジェクトの文字列表現
    */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        if (previous != null) {
            sb.append("\nprevious=" + previous.size());
            for (int i = 0; i < previous.size(); i++) {
                sb.append("|" + i + ":" + previous.get(i));
            }
        }
        if (current != null) {
            sb.append("\n current=" + current.size());
            for (int i = 0; i < current.size(); i++) {
                sb.append("|" + i + ":" + current.get(i));
            }
        }
        return new String(sb);
    }

}

/*
 * $Log: FramelessSortCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 * Revision 1.1  2007/01/29 04:37:30  y-nakajima
 * CD Complete （パッケージ名修正、共通部品Class名修正）
 *
 * Revision 1.1  2007/01/19 13:11:46  y-nakajima
 * CD Complete ソート画面修正
 *
 */