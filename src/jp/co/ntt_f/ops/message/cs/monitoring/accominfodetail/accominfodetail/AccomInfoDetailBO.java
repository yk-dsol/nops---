package jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 収容情報詳細のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＴＢＳＥ－Ｂ監視対象の場合の代替文字です。
     */
    public static final String TBSE_B = "ＴＢＳＥ－Ｂ監視対象";

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * Ｂ系装置設置フロア名称です。
     */
    private String floorNmBkup;

    /**
     * 機器品名ＣＤです。
     */
    private long machineNmCd;

    /**
     * 監視装置名称（共有)です。
     */
    private String monitorEquipNm1;

    /**
     * 監視装置名称（個別)です。
     */
    private String monitorEquipNm2;

    /**
     * Ｂ系装置監視装置名称（共有)です。
     */
    private String monitorEquipNm1Bkup;

    /**
     * Ｂ系装置監視装置名称（個別)です。
     */
    private String monitorEquipNm2Bkup;

    /**
     * 号器です。
     */
    private int num;

    /**
     * Ｂ系装置号器です。
     */
    private int numBkup;

    /**
     * ビルＩＤです。
     */
    private String bilId;

    /**
     * ビル名称です。
     */
    private String bilNm;

    /**
     * Ｂ系装置ビル名称です。
     */
    private String bilNmBkup;

    /**
     * ビルランクＣＤです。
     */
    private int bilRankCd;

    /**
     * Ｂ系装置ビルランクＣＤです。
     */
    private int bilRankCdBkup;

    /**
     * ビルランクです。
     */
    private String bilRank;

    /**
     * Ｂ系装置ビルランクです。
     */
    private String bilRankBkup;

    /**
     * 資産管理会社名称（ビル)です。
     */
    private String asstManageNmBill;

    /**
     * 資産管理会社名称（設備)です。
     */
    private String asstManageNmEquip;

    /**
     * 監視装置IDです。
     */
    private String monitorEquipId;

    /**
     * 情報転送装置ユニットＩＤです。
     */
    private String infoTransEquipUnitId;

    /**
     * 情報転送装置ＩＤです。
     */
    private String infoTransEquipId;

    /**
     * センタ接続装置ＩＤです。
     */
    private String centerConEquipId;

    /**
     * ＲＥ種別ＣＤです。
     */
    private int reKindCd;

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * セルの背景色です。
     */
    private int cellColor;

    /**
     * 旧Ｂ系接続有無です。
     */
    private int oblineFlg;

    /**
     * En識別IDです。
     */
    private int enDistingId;

    /**
     * 設備Ｉ／Ｆ種別です。
     */
    private int sotiIFCD;

    /**
     * データ編集キー装置ＩＤです。
     */
    private String keySotiId;

    /**
     * 配下Ｂ系装置情報付加判定用フラグです。
     */
    private boolean enDistingIdBkup = false;

    /**
     * <p>[機 能] 資産管理会社名称（ビル)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル)
     */
    public String getAsstManageNmBill() {
        return asstManageNmBill;
    }

    /**
     * <p>[機 能] 資産管理会社名称（ビル)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAsstManageNmBill 資産管理会社名称（ビル)
     */
    public void setAsstManageNmBill(String newAsstManageNmBill) {
        asstManageNmBill = newAsstManageNmBill;
    }

    /**
     * <p>[機 能] 資産管理会社名称（設備)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（設備)
     */
    public String getAsstManageNmEquip() {
        return asstManageNmEquip;
    }

    /**
     * <p>[機 能] 資産管理会社名称（設備)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAsstManageNmEquip 資産管理会社名称（設備)
     */
    public void setAsstManageNmEquip(String newAsstManageNmEquip) {
        asstManageNmEquip = newAsstManageNmEquip;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        bilId = newBillId;
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return bilId;
    }

    /**
     * <p>[機 能] ビル名称を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBilNm() {
        return bilNm;
    }

    /**
     * <p>[機 能] ビル名称を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilNm ビル名称
     */
    public void setBilNm(String newBilNm) {
        bilNm = newBilNm;
    }

    /**
     * <p>[機 能] Ｂ系装置ビル名称を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称Ｂ系装置
     */
    public String getBilNmBkup() {
        return bilNmBkup;
    }

    /**
     * <p>[機 能] Ｂ系装置ビル名称を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilNmBkup ビル名称Ｂ系装置
     */
    public void setBilNmBkup(String newBilNmBkup) {
        bilNmBkup = newBilNmBkup;
    }

    /**
     * <p>[機 能] ビルランクＣＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param intBilRankCd ビルランクＣＤ
     */
    public void setBilRankCd(int intBilRankCd) {
        this.bilRankCd = intBilRankCd;
    }

    /**
     * <p>[機 能] ビルランクＣＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public int getBilRankCd() {
        return bilRankCd;
    }

    /**
     * <p>[機 能] ビルランクを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilRank ビルランク
     */
    public void setBilRank(String newBilRank) {
        bilRank = newBilRank;
    }

    /**
     * <p>[機 能] ビルランクを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク
     */
    public String getBilRank() {
        return bilRank;
    }

    /**
     * <p>[機 能] Ｂ系装置ビルランクＣＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param intBilRankCdBkup Ｂ系装置ビルランクＣＤ
     */
    public void setBilRankCdBkup(int intBilRankCdBkup) {
        bilRankCdBkup = intBilRankCdBkup;
    }

    /**
     * <p>[機 能] Ｂ系装置ビルランクＣＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置ビルランクＣＤ
     */
    public int getBilRankCdBkup() {
        return bilRankCdBkup;
    }

    /**
     * <p>[機 能] Ｂ系装置ビルランクを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置ビルランク
     */
    public String getBilRankBkup() {
        return bilRankBkup;
    }

    /**
     * <p>[機 能] Ｂ系装置ビルランクを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilRankBkup Ｂ系装置ビルランク
     */
    public void setBilRankBkup(String newBilRankBkup) {
        bilRankBkup = newBilRankBkup;
    }

    /**
     * <p>[機 能] センタ接続装置ＩＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public String getCenterConEquipId() {
        return centerConEquipId;
    }

    /**
     * <p>[機 能] センタ接続装置ＩＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterConEquipId センタ接続装置ＩＤ
     */
    public void setCenterConEquipId(String newCenterConEquipId) {
        centerConEquipId = newCenterConEquipId;
    }

    /**
     * <p>[機 能] 設置フロア名称を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[機 能] 設置フロア名称を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[機 能] Ｂ系装置設置フロア名称を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置設置フロア名称
     */
    public String getFloorNmBkup() {
        return floorNmBkup;
    }

    /**
     * <p>[機 能] Ｂ系装置設置フロア名称を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNmBkup 設置フロア名称Ｂ系装置
     */
    public void setFloorNmBkup(String newFloorNmBkup) {
        floorNmBkup = newFloorNmBkup;
    }

    /**
     * <p>[機 能] 情報転送装置ＩＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getInfoTransEquipId() {
        return infoTransEquipId;
    }

    /**
     * <p>[機 能] 情報転送装置ＩＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipId 情報転送装置ＩＤ
     */
    public void setInfoTransEquipId(String newInfoTransEquipId) {
        infoTransEquipId = newInfoTransEquipId;
    }

    /**
     * <p>[機 能] 情報転送装置ユニットＩＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ユニットＩＤ
     */
    public String getInfoTransEquipUnitId() {
        return infoTransEquipUnitId;
    }

    /**
     * <p>[機 能] 情報転送装置ユニットＩＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipUnitId 情報転送装置ユニットＩＤ
     */
    public void setInfoTransEquipUnitId(String newInfoTransEquipUnitId) {
        infoTransEquipUnitId = newInfoTransEquipUnitId;
    }

    /**
     * <p>[機 能] 機器品名ＣＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public long getMachineNmCd() {
        return machineNmCd;
    }

    /**
     * <p>[機 能] 機器品名ＣＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMachineNmCd 機器品名ＣＤ
     */
    public void setMachineNmCd(int newMachineNmCd) {
        machineNmCd = newMachineNmCd;
    }

    /**
     * <p>[機 能] 監視装置IDを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getMonitorEquipId() {
        return monitorEquipId;
    }

    /**
     * <p>[機 能] 監視装置IDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorEquipId 監視装置ID
     */
    public void setMonitorEquipId(String newMonitorEquipId) {
        monitorEquipId = newMonitorEquipId;
    }

    /**
     * <p>[機 能] 監視装置名称（共有)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有)
     */
    public String getMonitorEquipNm1() {
        return monitorEquipNm1;
    }

    /**
     * <p>[機 能] 監視装置名称（共有)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorEquipNm1 監視装置名称（共有)
     */
    public void setMonitorEquipNm1(String newMonitorEquipNm1) {
        monitorEquipNm1 = newMonitorEquipNm1;
    }

    /**
     * <p>[機 能] 監視装置名称（個別)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別)
     */
    public String getMonitorEquipNm2() {
        return monitorEquipNm2;
    }

    /**
     * <p>[機 能] 監視装置名称（個別)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorEquipNm2 監視装置名称（個別)
     */
    public void setMonitorEquipNm2(String newMonitorEquipNm2) {
        monitorEquipNm2 = newMonitorEquipNm2;
    }

    /**
     * <p>[機 能] Ｂ系装置監視装置名称（共有)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置監視装置名称（共有)
     */
    public String getMonitorEquipNm1Bkup() {
        return monitorEquipNm1Bkup;
    }

    /**
     * <p>[機 能] Ｂ系装置監視装置名称（共有)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorEquipNm1Bkup Ｂ系装置監視装置名称（共有)
     */
    public void setMonitorEquipNm1Bkup(String newMonitorEquipNm1Bkup) {
        monitorEquipNm1Bkup = newMonitorEquipNm1Bkup;
    }

    /**
     * <p>[機 能] Ｂ系装置監視装置名称（個別)を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置監視装置名称（個別)
     */
    public String getMonitorEquipNm2Bkup() {
        return monitorEquipNm2Bkup;
    }

    /**
     * <p>[機 能] Ｂ系装置監視装置名称（個別)を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorEquipNm2Bkup Ｂ系装置監視装置名称（個別)
     */
    public void setMonitorEquipNm2Bkup(String newMonitorEquipNm2Bkup) {
        monitorEquipNm2Bkup = newMonitorEquipNm2Bkup;
    }

    /**
     * <p>[機 能] 号器を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getNum() {
        return num;
    }

    /**
     * <p>[機 能] 号器を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNum 号器
     */
    public void setNum(int newNum) {
        num = newNum;
    }

    /**
     * <p>[機 能] Ｂ系装置号器を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置号器
     */
    public int getNumBkup() {
        return numBkup;
    }

    /**
     * <p>[機 能] Ｂ系装置号器を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNumBkup Ｂ系装置号器
     */
    public void setNumBkup(int newNumBkup) {
        numBkup = newNumBkup;
    }

    /**
     * <p>[機 能] ＲＥ種別ＣＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ種別ＣＤ
     */
    public int getReKindCd() {
        return reKindCd;
    }

    /**
     * <p>[機 能] ＲＥ種別ＣＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReKindCd ＲＥ種別ＣＤ
     */
    public void setReKindCd(int newReKindCd) {
        reKindCd = newReKindCd;
    }

    /**
     * <p>[機 能] IPアドレスを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[機 能] IPアドレスを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[機 能] 設備Ｉ／Ｆ種別を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備Ｉ／Ｆ種別
     */
    public int getSotiIFCD() {
        return sotiIFCD;
    }

    /**
     * <p>[機 能] 設備Ｉ／Ｆ種別を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIFCD 設備Ｉ／Ｆ種別
     */
    public void setSotiIFCD(int newSotiIFCD) {
        sotiIFCD = newSotiIFCD;
    }

    /**
     * <p>[機 能] セルの背景色を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルの背景色
     */
    public int getCellColor() {
        return cellColor;
    }

    /**
     * <p>[機 能] セルの背景色を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellColor セルの背景色
     */
    public void setCellColor(int newCellColor) {
        cellColor = newCellColor;
    }

    /**
     * <p>[機 能] 旧Ｂ系接続有無を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 旧Ｂ系接続有無
     */
    public int getOblineFlg() {
        return oblineFlg;
    }

    /**
     * <p>[機 能] 旧Ｂ系接続有無を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOblineFlg 旧Ｂ系接続有無
     */
    public void setOblineFlg(int newOblineFlg) {
        oblineFlg = newOblineFlg;
    }

    /**
     * <p>[機 能] En識別IDを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnDistingId En識別ID
     */
    public void setEnDistingId(int newEnDistingId) {
        enDistingId = newEnDistingId;
    }

    /**
     * <p>[機 能] En識別IDを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return En識別ID
     */
    public int getEnDistingId() {
        return enDistingId;
    }

    /**
     * <p>[機 能] データ編集キー装置ＩＤを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ編集キー装置ＩＤ
     */
    public String getKeySotiId() {
        return keySotiId;
    }

    /**
     * <p>[機 能] データ編集キー装置ＩＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeySotiId データ編集キー装置ＩＤ
     */
    public void setKeySotiId(String newKeySotiId) {
        keySotiId = newKeySotiId;
    }

    /**
     * <p>[機 能] 配下Ｂ系装置情報付加判定用ＩＤを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnDistingIdBkup 配下Ｂ系装置情報付加判定用ＩＤ
     */
    public void setEnDistingIdBkup(boolean newEnDistingIdBkup) {
        enDistingIdBkup = newEnDistingIdBkup;
    }

    /**
     * <p>[機 能] 配下Ｂ系装置情報付加判定用ＩＤを返します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配下Ｂ系装置情報付加判定用ＩＤ
     */
    public boolean getEnDistingIdBkup() {
        return enDistingIdBkup;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailBO() {
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", machineNmCd = ");
        sb.append(machineNmCd);
        sb.append(", monitorEquipNm1 = ");
        sb.append(monitorEquipNm1);
        sb.append(", monitorEquipNm2 = ");
        sb.append(monitorEquipNm2);
        sb.append(", num = ");
        sb.append(num);
        sb.append(", bilId = ");
        sb.append(bilId);
        sb.append(", bilNm = ");
        sb.append(bilNm);
        sb.append(", bilRank = ");
        sb.append(bilRank);
        sb.append(", asstManageNmBill = ");
        sb.append(asstManageNmBill);
        sb.append(", asstManageNmEquip = ");
        sb.append(asstManageNmEquip);
        sb.append(", centerConEquipId = ");
        sb.append(centerConEquipId);
        sb.append(", infoTransEquipId = ");
        sb.append(infoTransEquipId);
        sb.append(", infoTransEquipUnitId = ");
        sb.append(infoTransEquipUnitId);
        sb.append(", monitorEquipId = ");
        sb.append(monitorEquipId);
        sb.append(", reKindCd = ");
        sb.append(reKindCd);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", sotiIFCD = ");
        sb.append(sotiIFCD);
        sb.append(", cellColor = ");
        sb.append(cellColor);
        sb.append(", enDistingId = ");
        sb.append(enDistingId);
        sb.append(", floorNmBkup = ");
        sb.append(floorNmBkup);
        sb.append(", monitorEquipNm1Bkup = ");
        sb.append(monitorEquipNm1Bkup);
        sb.append(", monitorEquipNm2Bkup = ");
        sb.append(monitorEquipNm2Bkup);
        sb.append(", bilNmBkup = ");
        sb.append(bilNmBkup);
        sb.append(", bilRankCdBkup = ");
        sb.append(bilRankCdBkup);
        sb.append(", bilRankBkup = ");
        sb.append(bilRankBkup);
        sb.append(", numBkup = ");
        sb.append(numBkup);
        sb.append(", oblineFlg = ");
        sb.append(oblineFlg);
        sb.append(", keySotiId = ");
        sb.append(keySotiId);
        sb.append(", enDistingIdBkup = ");
        sb.append(enDistingIdBkup);

        return sb.toString();
    }
 }

/*
 * $Log: AccomInfoDetailBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


