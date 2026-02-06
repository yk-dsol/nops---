package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.Timestamp;

// CWK2-0128 MA 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] タイムアウト情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/08/31 CWK2-0128 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2006/08/31 鈴木 加奈 CWK2-0128 MA 故障対応
 */
final class TimeoutMsgGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeoutMsgGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeoutMsgGetBO() {
        super();
    }

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ブロック支店CD。
     */
    private int sitenCd;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd;

    /**
     * サービスセンタCDです。
     */
    private int scCd;

    /**
     * 監視装置ID。
     */
    private String sotiId;

    /**
     * 警報内容CD。
     */
    private int keihouCd;

    /**
     * 警報種別CD。
     */
    private int keihouSbtCd;

    /**
     * 警報識別CD。
     */
    private int keihoSibtCd;

    /**
     * 警報識別詳細CD。
     */
    private int keihoSistCd;

    /**
     * 地気端子種別CD。
     */
    private int tikitansiSbtCd;

    /**
     * 新設中試験モードフラグ。
     */
    private int sinsetuFlg;

    // CWK2-0128 MA 追加開始
    /**
     * 停電マスクフラグ。
     */
    private int tidenmskFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスクフラグ。
     */
    private int keihoMskFlg = NullValueConstants.INT_NULL;
    // CWK2-0128 MA 追加開始

    /**
     * 警報履歴発生警報ID。
     */
    private long keihorGenId;

    /**
     * 警報履歴復旧警報ID。
     */
    private long keihorRecvId;

    /**
     * 発生・復旧フラグ。
     */
    private int heHuFlg;

    /**
     * 警報ID。
     */
    private long keihouId;

    /**
     * マスク終了日時。
     */
    private Timestamp mskEndDt;

    /**
     * 資産管理会社CD。
     */
    private int sisnkaiCd;

    /**
     * 編集用日時。
     */
    private Timestamp editTime;

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        this.sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 警報内容CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        this.keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihouSbtCd() {
        return keihouSbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtCd 警報種別CD
     */
    public void setKeihouSbtCd(int newKeihouSbtCd) {
        this.keihouSbtCd = newKeihouSbtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        this.keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細CD
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        this.keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD
     */
    public int getTikitansiSbtCd() {
        return tikitansiSbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansiSbtCd 地気端子種別CD
     */
    public void setTikitansiSbtCd(int newTikitansiSbtCd) {
        this.tikitansiSbtCd = newTikitansiSbtCd;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public int getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(int newSinsetuFlg) {
        this.sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] 警報履歴発生警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴発生警報ID
     */
    public long getKeihorGenId() {
        return keihorGenId;
    }

    /**
     * <p>[概 要] 警報履歴発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihorGenId 警報履歴発生警報ID
     */
    public void setKeihorGenId(long newKeihorGenId) {
        this.keihorGenId = newKeihorGenId;
    }

    /**
     * <p>[概 要] 警報履歴復旧警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴復旧警報ID
     */
    public long getKeihorRecvId() {
        return keihorRecvId;
    }

    /**
     * <p>[概 要] 警報履歴復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihorRecvId 警報履歴復旧警報ID
     */
    public void setKeihorRecvId(long newKeihorRecvId) {
        this.keihorRecvId = newKeihorRecvId;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生・復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {
        this.heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihouId() {
        return keihouId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouId 警報ID
     */
    public void setKeihouId(long newKeihouId) {
        this.keihouId = newKeihouId;
    }

    /**
     * <p>[概 要] マスク終了日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マスク終了日時
     */
    public Timestamp getMskEndDt() {
        return mskEndDt;
    }

    /**
     * <p>[概 要] マスク終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMskEndDt マスク終了日時
     */
    public void setMskEndDt(Timestamp newMskEndDt) {
        this.mskEndDt = newMskEndDt;
    }

    /**
     * <p>[概 要] 資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        this.sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 編集用日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 編集用日時
     */
    public Timestamp getEditTime() {
        return editTime;
    }

    /**
     * <p>[概 要] 編集用日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEditTime 編集用日時
     */
    public void setEditTime(Timestamp newEditTime) {
        this.editTime = newEditTime;
    }

    // CWK2-0128 MA 追加開始
    /**
     * <p>[概 要] 停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public int getTidenmskFlg() {
        return tidenmskFlg;
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskFlg 停電マスクフラグ
     */
    public void setTidenmskFlg(int newTidenmskFlg) {
        tidenmskFlg = newTidenmskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public int getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlg 警報マスクフラグ
     */
    public void setKeihoMskFlg(int newKeihoMskFlg) {
        keihoMskFlg = newKeihoMskFlg;
    }
    // CWK2-0128 MA 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        // 共通項目系ダンプ
        sb.append("billId = ");
        sb.append(billId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouSbtCd = ");
        sb.append(keihouSbtCd);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", tikitansiSbtCd = ");
        sb.append(tikitansiSbtCd);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", keihorGenId = ");
        sb.append(keihorGenId);
        sb.append(", keihorRecvId = ");
        sb.append(keihorRecvId);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", keihouId = ");
        sb.append(keihouId);
        sb.append(", mskEndDt = ");
        sb.append(mskEndDt);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", editTime = ");
        sb.append(editTime);
        // CWK2-0128 MA 追加開始
        sb.append(", tidenmskFlg = ");
        sb.append(tidenmskFlg);
        sb.append(", keihoMskFlg = ");
        sb.append(keihoMskFlg);
        // CWK2-0128 MA 追加終了

        return sb.toString();
    }
}

/*
 * $Log: TimeoutMsgGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
