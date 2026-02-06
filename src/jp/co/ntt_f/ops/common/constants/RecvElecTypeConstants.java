package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 受電形態の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 *  <p>[履 歴] 2007/1/26 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/26 大久保 彰 初版
 */
public final class RecvElecTypeConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RecvElecTypeConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 商用受電を表します。
     */
    public static final int BUSINES_RECVELEC = 0;

    /**
     * 二次受電を表します。
     */
    public static final int SECOND_RECVELEC = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RecvElecTypeConstants() {
    }

}

/*
 * $Log: RecvElecTypeConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.1  2007/02/24 07:50:41  a-ookubo
 * UT　Complete(停電)
 *
 */