package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

/**
 * <p>[概 要] 対応分類・アラーム作成ウィザード画面間パラメータのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 尹 星晋 初版
 */
public interface ITaiouNoticeInfoWizCP {
    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ITaiouNoticeInfoWizCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * <p>[概 要] 選択OPCを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択OPC
     */
    public int getSelectOpcSbtCd();

    /**
     * <p>[概 要] 対応分類条件ID/アラームID条件ですを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件ID/アラームID条件です
     */
    public long getJokenId();

    /**
     * <p>[概 要] 対応分類CD/アラームIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD/アラームID
     */
    public long getTaioubunruiCdAlmId();
    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public int getResultProcess();
}

/*
 * $Log: ITaiouNoticeInfoWizCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
