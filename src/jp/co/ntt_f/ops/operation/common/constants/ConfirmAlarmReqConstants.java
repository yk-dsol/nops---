package jp.co.ntt_f.ops.operation.common.constants;

/**
 * <p>[概 要] WJシステムの警報確認（消込）要求電文の定数を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
public class ConfirmAlarmReqConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] privateです。他から生成できません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ConfirmAlarmReqConstants() {}

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "A3001";

    /**
     * 機能名です。
     */
    public static final String FUNCTION_NAME = "作業警報判別システム連携機能";

    /**
     * 日時フォーマットです。
     */
    public static final String DATE_FORMAT = "yyyyMMddHHmmss";

    /**
     * イベント操作履歴のイベント内容です。
     */
    public static final String EVENT_MESSAGE = "警報確認(WJ)";
}

/*
 * $Log$
 */
