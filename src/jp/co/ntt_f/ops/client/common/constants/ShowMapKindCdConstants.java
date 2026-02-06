package jp.co.ntt_f.ops.client.common.constants;


/**
 * <p>[概 要] 地図表示種別 CD の定数定義クラスです。</p>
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
public final class ShowMapKindCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ShowMapKindCdConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 地図表示種別 CD が「常駐のみ」であることを示します。
     */
    public static final String STATIONED_ONLY = "0";

    /**
     * 地図表示種別 CD が「地図表示」であることを示します。
     */
    public static final String MAP_DISP = "1";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ShowMapKindCdConstants() {
    }

}


/*
 * $Log: ShowMapKindCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */