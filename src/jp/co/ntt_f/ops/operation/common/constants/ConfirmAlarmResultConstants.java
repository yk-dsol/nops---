package jp.co.ntt_f.ops.operation.common.constants;

/**
 * <p>[概 要] WJシステムの警報確認（消込）応答電文の処理結果の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
public class ConfirmAlarmResultConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] privateです。他から生成できません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ConfirmAlarmResultConstants() {}

    /**
     * 正常です。
     */
    public static final String NORMAL = "0";

    /**
     * 異常です。
     */
    public static final String ABNORMAL = "1";

    /**
     * フォーマットエラーです。
     */
    public static final String FORMAT_ERROR = "1";

    /**
     * システム異常です。
     */
    public static final String SYS_ERROR = "9";
}

/*
 * $Log$
 */
