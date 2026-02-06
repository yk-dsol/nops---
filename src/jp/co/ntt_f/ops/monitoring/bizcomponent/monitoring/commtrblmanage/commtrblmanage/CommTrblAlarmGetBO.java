package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常警報情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class CommTrblAlarmGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblAlarmGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommTrblAlarmGetBO() {
        super();
    }

    /**
     * 通信異常管理情報をコンテキストにマッピングする際のキーです。
     */
    static final String COMM_TRBL_ALARM_MSG_KEY = "COMM_TRBL_ALARM_MSG_KEY";

    /**
     * 警報ID。
     */
    private long keihoId;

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
     * 資産管理会社CD。
     */
    private int sisnkaiCd;

    /**
     * マスク終了日時。
     */
    private Timestamp mskEndDt;

    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        this.keihoId = newKeihoId;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        // 共通項目系ダンプ
        sb.append("keihoId = ");
        sb.append(keihoId);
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
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", mskEndDt = ");
        sb.append(mskEndDt);

        return sb.toString();
    }
}

/*
 * $Log: CommTrblAlarmGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
