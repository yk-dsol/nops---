package jp.co.ntt_f.ops.common.constants;

/**
 * <p>[概 要] 機能番号の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスのインスタンスは定数として扱えます。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 石神 慎也
 */
public final class FunctionNumConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FunctionNumConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報確認機能であることを示します。
     */
    public static final int ALARM_CONFIRM = 102;

    /**
     * 定間隔計測機能であることを示します。
     */
    public static final int REGULAR_INTERVALS = 104;

    /**
     * 運転状況設定機能であることを示します。
     */
    public static final int OPERATION_SITUATION = 105;

    /**
     * 遠隔制御機能であることを示します。
     */
    public static final int REMOTE_CONTROL = 106;

    /**
     * 診断情報表示機能であることを示します。
     */
    public static final int CHECKUP_INFORMATION = 107;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private FunctionNumConstants() {
    }

}

/*
 * $Log: FunctionNumConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */