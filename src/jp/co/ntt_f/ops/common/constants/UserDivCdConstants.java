package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] ユーザ区分コードの定数コレクションです。</p>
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
public final class UserDivCdConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UserDivCdConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Ｆ社ユーザであることを示します。
     */
    public static final int F_CO_USER = 1;

    /**
     * Ｆ社ユーザであることを示します。
     */
    public static final int FE_CO_USER = 2;

    /**
     * 監視端末ユーザであることを示します。
     */
    public static final int MONITORING_TERMINAL_USER = 11;

    /**
     * 統制措置端末ユーザであることを示します。
     */
    public static final int REGULATION_TERMINAL_USER = 12;

    /**
     * 災害対策用端末ユーザであることを示します。
     */
    public static final int RESCUE_TERMINAL_USER = 13;

    /**
     * 情報表示端末ユーザであることを示します。
     */
    public static final int INFO_TERMINAL_USER = 14;

    /**
     * お客様監視端末ユーザであることを示します。
     */
    public static final int CUSTOMER_MONITORING_TERMINAL_USER = 15;

    /**
     * お客様ユーザであることを示します。
     */
    public static final int CUSTOMER_USER = 21;

    /**
     * メーカユーザであることを示します。
     */
    public static final int MAKER_USER = 22;

    /**
     * 協力会社ユーザであることを示します。
     */
    public static final int PERTNER_USER = 23;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private UserDivCdConstants() {
    }

}


/*
 * $Log: UserDivCdConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */