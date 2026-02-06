package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 画面初期情報取得応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 CWK2-0131 SI4 対応。</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/25 梅崎 聡 CWK2-0131 SI4 故障対応
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 */
public final class SystemAlarmTestInitInfoGetReplyMsgBO extends AbstractSystemAlarmTestResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestInitInfoGetReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 試験結果取得タイマ時間です。
     */
    private int sknKekkaGetTimerTm = NullValueConstants.INT_NULL;

    /**
     * 試験結果待ちタイマ時間です。
     */
    private int sknKekkaMatiTimerTm = NullValueConstants.INT_NULL;

    // CWK2-0131 SI4 追加開始
    /**
     * 旧B系結果確認待ちタイマ時間です。
     */
    private int oldBKekkaMatiTimerTm = NullValueConstants.INT_NULL;
    // CWK2-0131 SI4 追加終了

    // v3_1-56 追加開始
    /**
     * 日付有効範囲設定値です。
     */
    private int dateEffectiveRangeSetupVal = NullValueConstants.INT_NULL;
    // v3_1-56 追加終了

    /**
     * 試験結果名称情報件数です。
     */
    private int sknKekkaNmInfoNum = NullValueConstants.INT_NULL;

    /**
     * 試験結果名称情報です。
     */
    private SknKekkaNmInfoBO[] sknKekkaNmInfoBO = null;

    /**
     * 試験状態名称情報件数です。
     */
    private int sknjisNmInfoNum = NullValueConstants.INT_NULL;

    /**
     * 試験状態名称情報です。
     */
    private SknjisNmInfoBO[] sknjisNmInfoBO = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    SystemAlarmTestInitInfoGetReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);

    }


    /**
     * <p>[概 要] 試験結果取得タイマ時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果取得タイマ時間
     */
    public int getSknKekkaGetTimerTm() {

        return sknKekkaGetTimerTm;
    }


    /**
     * <p>[概 要] 試験結果取得タイマ時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKekkaGetTimerTm 試験結果取得タイマ時間
     */
    public void setSknKekkaGetTimerTm(int newSknKekkaGetTimerTm) {

        sknKekkaGetTimerTm = newSknKekkaGetTimerTm;
    }


    /**
     * <p>[概 要] 試験結果待ちタイマ時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果待ちタイマ時間
     */
    public int getSknKekkaMatiTimerTm() {

        return sknKekkaMatiTimerTm;
    }


    /**
     * <p>[概 要] 試験結果待ちタイマ時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKekkaMatiTimerTm 試験結果待ちタイマ時間
     */
    public void setSknKekkaMatiTimerTm(int newSknKekkaMatiTimerTm) {

        sknKekkaMatiTimerTm = newSknKekkaMatiTimerTm;
    }


    /**
     * <p>[概 要] 旧B系結果確認待ちタイマ時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0131SI4対応により追加。</p>
     * @return 旧B系結果確認待ちタイマ時間
     */
    public int getOldBKekkaMatiTimerTm() {

        return oldBKekkaMatiTimerTm;
    }


    /**
     * <p>[概 要] 旧B系結果確認待ちタイマ時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0131SI4対応により追加。</p>
     * @param newOldBKekkaMatiTimerTm 旧B系結果確認待ちタイマ時間
     */
    public void setOldBKekkaMatiTimerTm(int newOldBKekkaMatiTimerTm) {

        oldBKekkaMatiTimerTm = newOldBKekkaMatiTimerTm;
    }


    /**
     * <p>[概 要] 日付有効範囲設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 日付有効範囲設定値
     */
    public int getDateEffectiveRangeSetupVal() {
        return dateEffectiveRangeSetupVal;
    }

    /**
     * <p>[概 要] 日付有効範囲設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newDateEffectiveRangeSetupVal 日付有効範囲設定値
     */
    public void setDateEffectiveRangeSetupVal(int newDateEffectiveRangeSetupVal) {
        dateEffectiveRangeSetupVal = newDateEffectiveRangeSetupVal;
    }

    /**
     * <p>[概 要] 試験結果名称情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果名称情報件数
     */
    public int getSknKekkaNmInfoNum() {

        return sknKekkaNmInfoNum;
    }


    /**
     * <p>[概 要] 試験結果名称情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKekkaNmInfoNum 試験結果名称情報件数
     */
    public void setSknKekkaNmInfoNum(int newSknKekkaNmInfoNum) {

        sknKekkaNmInfoNum = newSknKekkaNmInfoNum;
    }


    /**
     * <p>[概 要] 試験結果名称情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果名称情報
     */
    public SknKekkaNmInfoBO[] getSknKekkaNmInfoBO() {

        return sknKekkaNmInfoBO;
    }


    /**
     * <p>[概 要] 試験結果名称情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKekkaNmInfoBO 試験結果名称情報
     */
    public void setSknKekkaNmInfoBO(SknKekkaNmInfoBO[] newSknKekkaNmInfoBO) {

        sknKekkaNmInfoBO = newSknKekkaNmInfoBO;
    }


    /**
     * <p>[概 要] 試験状態名称情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態名称情報件数
     */
    public int getSknjisNmInfoNum() {

        return sknjisNmInfoNum;
    }


    /**
     * <p>[概 要] 試験状態名称情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknjisNmInfoNum 試験状態名称情報件数
     */
    public void setSknjisNmInfoNum(int newSknjisNmInfoNum) {

        sknjisNmInfoNum = newSknjisNmInfoNum;
    }


    /**
     * <p>[概 要] 試験状態名称情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態名称情報
     */
    public SknjisNmInfoBO[] getSknjisNmInfoBO() {

        return sknjisNmInfoBO;
    }


    /**
     * <p>[概 要] 試験状態名称情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknjisNmInfoBO 試験状態名称情報
     */
    public void setSknjisNmInfoBO(SknjisNmInfoBO[] newSknjisNmInfoBO) {

        sknjisNmInfoBO = newSknjisNmInfoBO;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", sknKekkaGetTimerTm = ");
        sb.append(sknKekkaGetTimerTm);
        sb.append(", sknKekkaMatiTimerTm = ");
        sb.append(sknKekkaMatiTimerTm);
        // CWK2-0131 SI4 追加開始
        sb.append(", oldBKekkaMatiTimerTm = ");
        sb.append(oldBKekkaMatiTimerTm);
        // CWK2-0131 SI4 追加終了
        // v3_1-56 追加開始
        sb.append(", dateEffectiveRangeSetupVal = ");
        sb.append(dateEffectiveRangeSetupVal);
        // v3_1-56 追加終了
        sb.append(", sknKekkaNmInfoNum = ");
        sb.append(sknKekkaNmInfoNum);
        if (sknKekkaNmInfoBO != null) {
            for (int i = 0; i < sknKekkaNmInfoBO.length; i++) {
                sb.append(", sknKekkaNmInfoBO[");
                sb.append(i);
                sb.append("] = ");
                sb.append(sknKekkaNmInfoBO[i]);
            }
        } else {
            sb.append(", sknKekkaNmInfoBO[] =");
            sb.append(sknKekkaNmInfoBO);
        }

        sb.append(", sknjisNmInfoNum = ");
        sb.append(sknjisNmInfoNum);
        if (sknjisNmInfoBO != null) {
            for (int i = 0; i < sknjisNmInfoBO.length; i++) {
                sb.append(", sknjisNmInfoBO[");
                sb.append(i);
                sb.append("] = ");
                sb.append(sknjisNmInfoBO[i]);
            }
        } else {
            sb.append(", sknjisNmInfoBO[] =");
            sb.append(sknjisNmInfoBO);
        }

        return sb.toString();
    }
}

/*
 * $Log: SystemAlarmTestInitInfoGetReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */