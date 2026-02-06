package jp.co.ntt_f.ops.operation.common.constants;

/**
 * <p>[概 要] 警報マスク設定応答電文の処理結果の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class AlarmMaskResultConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskResultConstants.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] privateです。他から生成できません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private AlarmMaskResultConstants() {
    }

    /**
     * 正常。
     */
    public static final String NORMAL = "0000";

    /**
     * 激甚切替中。
     */
    public static final String SVRE = "0001";

    /**
     * アクセスサイト不正。
     */
    public static final String ACCESSINJST = "0002";

    /**
     * ＤＢエラー。
     */
    public static final String DBERR = "0003";

    /**
     * 入力パラメータエラー。
     */
    public static final String PARAMERR = "0004";

    /**
     * 監視システム未接続エラー。
     */
    public static final String MONITORING_SYSTEM_CONNECTERR = "0005";

    /**
     * 監視装置 論理エラー。
     */
    public static final String MONITORING_EQUIP_LOGICALERR = "0006";

    /**
     * 日時矛盾エラー。
     */
    public static final String DATE_INCONSISTENCY = "0007";

}

/*
 * $Log: AlarmMaskResultConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
