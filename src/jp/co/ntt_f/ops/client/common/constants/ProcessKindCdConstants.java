package jp.co.ntt_f.ops.client.common.constants;


/**
 * <p>[概 要] 電文の処理種別 CD の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。
 *            また、このクラスに定義される定数も全て不変です。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class ProcessKindCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ProcessKindCdConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 処理種別 CD が「表示」であることを示します。
     */
    public static final String DISP = "1";

    /**
     * 処理種別 CD が「情報取得」であることを示します。
     */
    public static final String INFO = "2";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ProcessKindCdConstants() {
    }

}


/*
 * $Log: ProcessKindCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */