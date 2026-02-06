package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応分類・アラーム作成ウィザード画面間パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 尹 星晋 初版
 */
public class TaiouNoticeInfoWizCP implements ITaiouNoticeInfoWizCP {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 対応分類（新規）
     */
    public static final int STARTUPSBT_TAIOUBUNRUI_ADD = 1;
    /**
     * 対応分類（変更）
     */
    public static final int STARTUPSBT_TAIOUBUNRUI_CHANGE = 2;
    /**
     * アラーム（新規）
     */
    public static final int STARTUPSBT_ARAMU_ADD = 3;
    /**
     * アラーム（変更）
     */
    public static final int STARTUPSBT_ARAMU_CHANGE = 4;

    /**
     * 起動元種別です。
     */
    private int startUpSbt = NullValueConstants.INT_NULL;
    /**
     * 選択OPCです。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 処理結果です。
     */
    private int resultProcess = NullValueConstants.INT_NULL;
    /**
     * 対応分類CD/アラームIDです。
     */
    private long taioubunruiCdAlmId = NullValueConstants.LONG_NULL;
    /**
     * 対応分類条件ID/アラームID条件です。
     */
    private long jokenId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    public TaiouNoticeInfoWizCP() {
        super();
    }

    /**
     * <p>[概 要] 起動元種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元種別
     */
    public int getStartUpSbt() {
        return startUpSbt;
    }
    /**
     * <p>[概 要] 起動元種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartUpSbt 起動元種別
     */
    public void setStartUpSbt(int newStartUpSbt) {
        this.startUpSbt = newStartUpSbt;
    }
    /**
     * <p>[概 要] 選択OPCを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択OPC
     */
    public int getSelectOpcSbtCd() {
        return selectOpcSbtCd;
    }
    /**
     * <p>[概 要] 選択OPCを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectOpcSbtCd 選択OPC
     */
    public void setSelectOpcSbtCd(int newSelectOpcSbtCd) {
        this.selectOpcSbtCd = newSelectOpcSbtCd;
    }
    /**
     * <p>[概 要] 対応分類条件ID/アラームID条件ですを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件ID/アラームID条件です
     */
    public long getJokenId() {
        return jokenId;
    }
    /**
     * <p>[概 要] 対応分類条件ID/アラームID条件ですを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJokenId 対応分類条件ID/アラームID条件です
     */
    public void setJokenId(long newJokenId) {
        this.jokenId = newJokenId;
    }
    /**
     * <p>[概 要] 対応分類CD/アラームIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD/アラームID
     */
    public long getTaioubunruiCdAlmId() {
        return taioubunruiCdAlmId;
    }
    /**
     * <p>[概 要] 対応分類CD/アラームIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCdAlmId 対応分類CD/アラームID
     */
    public void setTaioubunruiCdAramuId(long newTaioubunruiCdAlmId) {
        this.taioubunruiCdAlmId = newTaioubunruiCdAlmId;
    }
    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public int getResultProcess() {
        return resultProcess;
    }
    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultProcess 処理結果
     */
    public void setResultProcess(int newResultProcess) {
        this.resultProcess = newResultProcess;
    }
}

/*
 * $Log: TaiouNoticeInfoWizCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */