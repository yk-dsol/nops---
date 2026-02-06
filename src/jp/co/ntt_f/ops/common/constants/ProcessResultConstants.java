package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 電文の処理結果の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。
 *            また、このクラスに定義される定数も全て不変です。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] J2SE 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class ProcessResultConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ProcessResultConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 正常です。
     */
    public static final String NORMAL = "0000";

    /**
     * 拒否です。
     */
    public static final String REFUSE = "8888";

    /**
     * 異常です。
     */
    public static final String ERROR = "9999";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] privateです。他から生成できません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ProcessResultConstants() {
    }

}

/*
 * $Log: ProcessResultConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
