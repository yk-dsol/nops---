package jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 非同期処理データ変更要求メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/07/27 CWK2-0271PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 * @author 2006/08/10 広瀬 直之 CWK2-0271 PT2 故障対応
 */
public final class GetDataReflectMdbMessageBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataReflectMdbMessageBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * GetDataReflectMdbMessageBOのJMS QUEUE の JNDI名です。
     */
    public static final String REF_QUEUE = "jms/FixedGetInfoReflectQueue";

    /**
     * データ作成スキーマ名です。
     */
    private String dataSaNm;

    /**
     *  ファイル名－装置・供給先対応です。
     */
    private String sotiCSVFileName;

    /**
     *  ファイル名－監視設備構成です。
     */
    private String kansiCSVFileName;

    /**
     *  ファイル名－地気です。
     */
    private String tikiCSVFileName;

    /**
     *  ファイル名－監視設備です。
     */
    private String kanCSVFileName;

    /**
     *  ファイル名－装置・エンジン情報です。
     */
    private String sotiengCSVFileName;

    /**
     *  ファイル名－装置情報です。
     */
    private String sotihCSVFileName;

    /**
     *  ファイル名－耐用保持時間管理です。
     */
    private String hojiCSVFileName;

    /**
     *  ファイル名－計測対象収容管理です。
     */
    private String kskCSVFileName;

    /**
     *  ファイル名－蓄電池情報です。
     */
    private String battCSVFileName;

    /**
     *  ファイル名－特定作業です。
     */
    private String tokuteiCSVFileName;

    /**
     *  ファイル名－作業予定です。
     */
    private String sguyoteiCSVFileName;

    /**
     *  ファイル名－業拡本体装置情報です。
     */
    private String gyksotiCSVFileName;

    /**
     *  県域支店コードです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 監視業務通知フラグです。
     */
    private boolean kansiNoticeFlg = false;

    /**
     * 監視業務通知リストです。
     */
    private ArrayList kansiNoticelist = new ArrayList();

    /**
     * 対応業務通知フラグです。
     */
    private boolean outaiNoticeflg = false;

    /**
     * 対応業務通知リストです。
     */
    private ArrayList outaiNoticelist = new ArrayList();

    /**
     * 作成日時です。
     */
    private String sysTime;

    /**
     * CSV ROWデータです。
     */
    private String[] csvRowData;

    /**
     * 機能CDです。
     */
    private String kinouCd;

    // CWK2-0271PT2 削除開始
    ///**
    // * 前回抽出日時です。
    // */
    //private String beforeSelectTime;
    // CWK2-0271PT2 削除終了

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public GetDataReflectMdbMessageBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GetDataReflectMdbMessageBO() {
    }

    /**
     * <p>[概 要] 対応業務通知フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 対応業務通知フラグ
     */
    public void setOutaiNoticeflg(boolean flg) {
        this.outaiNoticeflg = flg;
    }

    /**
     * <p>[概 要] 対応業務通知フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応業務通知フラグ
     */
    public boolean isOutaiNoticeflg() {
        return this.outaiNoticeflg;
    }

    /**
     * <p>[概 要] 対応業務通知 ArrayList を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list 対応業務通知List
     */

    public void setOutaiNoticelist(ArrayList list) {
        this.outaiNoticelist = list;
    }

    /**
     * <p>[概 要] 対応業務通知 ArrayList を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応業務通知 ArrayList
     */
    public ArrayList getOutaiNoticelist() {
        return this.outaiNoticelist;
    }

    /**
     * <p>[概 要] 監視業務通知フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg 監視業務通知フラグ
     */
    public void setKansiNoticeFlg(boolean flg) {
        this.kansiNoticeFlg = flg;
    }

    /**
     * <p>[概 要] 監視業務通知フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店コード
     */
    public boolean isKansiNoticeFlg() {
        return this.kansiNoticeFlg;
    }

    /**
     * <p>[概 要] 監視業務通知 ArrayList を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list 監視業務通知List
     */
    public void setKansiNoticelist(ArrayList list) {
        this.kansiNoticelist = list;
    }

    /**
     * <p>[概 要] 監視業務通知 ArrayList を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店コード
     */
    public ArrayList getKansiNoticelist() {
        return this.kansiNoticelist;
    }

    /**
     * <p>[概 要] 県域支店コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店コード
     */
    public void setEigyoCd (int newEigyoCd)
    {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店コード
     */
    public int getEigyoCd ()
    {
        return this.eigyoCd;
    }

    /**
     * <p>[概 要] 作成日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sysTime
     */
    public String getSysTime() {
        return sysTime;
    }

    /**
     * <p>[概 要] 作成日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysTime 作成日時
     */
    public void setSysTime(String newSysTime) {
        this.sysTime = newSysTime;
    }

    /**
     * <p>[概 要] データ作成スキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaNm
     */
    public String getDataSaNm() {
        return dataSaNm;
    }

    /**
     * <p>[概 要] データ作成スキーマ名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaNm データ作成スキーマ名
     */
    public void setDataSaNm(String newDataSaNm) {
        this.dataSaNm = newDataSaNm;
    }

    /**
     * <p>[概 要] 装置・供給先対応 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiCSVFileName 装置・供給先対応
     */
    public void setSotiCSVFileName(String newSotiCSVFileName) {
        this.sotiCSVFileName = newSotiCSVFileName;
    }

    /**
     * <p>[概 要] 装置・供給先対応 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置・供給先対応
     */
    public String getSotiCSVFileName() {
        return this.sotiCSVFileName;
    }

    /**
     * <p>[概 要] 監視設備構成 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiCSVFileName 監視設備構成
     */
    public void setKansiCSVFileName(String newKansiCSVFileName) {
        this.kansiCSVFileName = newKansiCSVFileName;
    }

    /**
     * <p>[概 要] 監視設備構成 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備構成
     */
    public String getKansiCSVFileName() {
        return this.kansiCSVFileName;
    }

    /**
     * <p>[概 要] 地気 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikiCSVFileName 地気
     */
    public void setTikiCSVFileName(String newTikiCSVFileName) {
        this.tikiCSVFileName = newTikiCSVFileName;
    }

    /**
     * <p>[概 要] 地気 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気
     */
    public String getTikiCSVFileName() {
        return this.tikiCSVFileName;
    }

    /**
     * <p>[概 要] 監視設備 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanCSVFileName 監視設備
     */
    public void setKanCSVFileName(String newKanCSVFileName) {
        this.kanCSVFileName = newKanCSVFileName;
    }

    /**
     * <p>[概 要] 監視設備 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備
     */
    public String getKanCSVFileName() {
        return this.kanCSVFileName;
    }

    /**
     * <p>[概 要] 装置・エンジン情報 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiengCSVFileName 装置・エンジン情報
     */
    public void setSotiengCSVFileName(String newSotiengCSVFileName) {
        this.sotiengCSVFileName = newSotiengCSVFileName;
    }

    /**
     * <p>[概 要] 装置・エンジン情報 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置・エンジン情報
     */
    public String getSotiengCSVFileName() {
        return this.sotiengCSVFileName;
    }

    /**
     * <p>[概 要] 装置情報 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotihCSVFileName 装置情報
     */
    public void setSotihCSVFileName(String newSotihCSVFileName) {
        this.sotihCSVFileName = newSotihCSVFileName;
    }

    /**
     * <p>[概 要] 装置情報 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置情報
     */
    public String getSotihCSVFileName() {
        return this.sotihCSVFileName;
    }

    /**
     * <p>[概 要] 耐用保持時間管理 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHojiCSVFileName 耐用保持時間管理
     */
    public void setHojiCSVFileName(String newHojiCSVFileName) {
        this.hojiCSVFileName = newHojiCSVFileName;
    }

    /**
     * <p>[概 要] 耐用保持時間管理 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 耐用保持時間管理
     */
    public String getHojiCSVFileName() {
        return this.hojiCSVFileName;
    }

    /**
     * <p>[概 要] 計測対象収容管理 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKskCSVFileName 計測対象収容管理
     */
    public void setKskCSVFileName(String newKskCSVFileName) {
        this.kskCSVFileName = newKskCSVFileName;
    }

    /**
     * <p>[概 要] 計測対象収容管理 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測対象収容管理
     */
    public String getKskCSVFileName() {
        return this.kskCSVFileName;
    }

    /**
     * <p>[概 要] 蓄電池情報 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBattCSVFileName 蓄電池情報
     */
    public void setBattCSVFileName(String newBattCSVFileName) {
        this.battCSVFileName = newBattCSVFileName;
    }

    /**
     * <p>[概 要] 蓄電池情報 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池情報
     */
    public String getBattCSVFileName() {
        return this.battCSVFileName;
    }

    /**
     * <p>[概 要] 特定作業 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiCSVFileName 特定作業
     */
    public void setTokuteiCSVFileName(String newTokuteiCSVFileName) {
        this.tokuteiCSVFileName = newTokuteiCSVFileName;
    }

    /**
     * <p>[概 要] 特定作業 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業
     */
    public String getTokuteiCSVFileName() {
        return this.tokuteiCSVFileName;
    }

    /**
     * <p>[概 要] 作業予定 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSguyoteiCSVFileName 作業予定
     */
    public void setSguyoteiCSVFileName(String newSguyoteiCSVFileName) {
        this.sguyoteiCSVFileName = newSguyoteiCSVFileName;
    }

    /**
     * <p>[概 要] 作業予定 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 作業予定
     */
    public String getSguyoteiCSVFileName() {
        return this.sguyoteiCSVFileName;
    }

    /**
     * <p>[概 要] 業拡本体装置情報 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGyksotiCSVFileName 作業予定
     */
    public void setGyksotiCSVFileName(String newGyksotiCSVFileName) {
        this.gyksotiCSVFileName = newGyksotiCSVFileName;
    }

    /**
     * <p>[概 要] 業拡本体装置情報 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡本体装置情報
     */
    public String getGyksotiCSVFileName() {
        return this.gyksotiCSVFileName;
    }

    /**
     * <p>[概 要] CSV ROWデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newcsvRowData データ配列
     */
    public void setCsvRowData(String[] newcsvRowData) {
        this.csvRowData = newcsvRowData;
    }

    /**
     * <p>[概 要] CSV ROWデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return csvRowData
     */
    public String[] getCsvRowData() {
        return csvRowData;
    }

    /**
     * <p>[概 要] 機能CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能CD
     */
    public String getKinouCd() {
        return kinouCd;
    }

    /**
     * <p>[概 要] 機能CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKinouCd 機能CD
     */
    public void setKinouCd(String newKinouCd) {
        this.kinouCd = newKinouCd;
    }

    // CWK2-0271PT2 削除開始
    ///**
    // * <p>[概 要] 前回抽出日時を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 前回抽出日時
    // */
    //public String getBeforeSelectTime() {
    //    return beforeSelectTime;
    //}
    //
    ///**
    // * <p>[概 要] 前回抽出日時を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newBeforeSelectTime 前回抽出日時
    // */
    //public void setBeforeSelectTime(String newBeforeSelectTime) {
    //    this.beforeSelectTime = newBeforeSelectTime;
    //}
    // CWK2-0271PT2 削除終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", dataSaNm = ");
        sb.append(dataSaNm);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", sotiCSVFileName= ");
        sb.append(sotiCSVFileName);
        sb.append(", kansiCSVFileName = ");
        sb.append(kansiCSVFileName);
        sb.append(", tikiCSVFileName = ");
        sb.append(tikiCSVFileName);
        sb.append(", kanCSVFileName = ");
        sb.append(kanCSVFileName);
        sb.append(", sotiengCSVFileName = ");
        sb.append(sotiengCSVFileName);
        sb.append(", sotihCSVFileName = ");
        sb.append(sotihCSVFileName);
        sb.append(", hojiCSVFileName = ");
        sb.append(hojiCSVFileName);
        sb.append(", kskCSVFileName = ");
        sb.append(kskCSVFileName);
        sb.append(", battCSVFileName = ");
        sb.append(battCSVFileName);
        sb.append(", tokuteiCSVFileName = ");
        sb.append(tokuteiCSVFileName);
        sb.append(", sguyoteiCSVFileName = ");
        sb.append(sguyoteiCSVFileName);
        sb.append(", gyksotiCSVFileName = ");
        sb.append(gyksotiCSVFileName);
        sb.append(", kinouCd = ");
        sb.append(kinouCd);
        // CWK2-0271PT2 削除開始
        //sb.append(", beforeSelectTime = ");
        //sb.append(beforeSelectTime);
        // CWK2-0271PT2 削除終了
        return sb.toString();
    }
}

/*
 * $Log: GetDataReflectMdbMessageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
