package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate;

import java.util.Date;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報・警報履歴情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Weblogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中谷 崇浩
 */
public class KeihorBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "KEIHOR_BO_PARAM_KEY";

    /**
     * 発生中警報・警報ＩＤです。
     */
    private long keihoKeihoId;

    /**
     * 発生中警報・放電マスク中フラグです。
     */
    private int keihoHoudenFlg;

    /**
     * 発生中警報・遠隔試験中フラグです。
     */
    private int keihoEnsikenFlg;

    /**
     * 発生中警報・停電マスク中フラグです。
     */
    private int keihoTidenmskcFlg;

    /**
     * 発生中警報・警報マスク中フラグです。
     */
    private int keihoKeihoMskcFlg;

    /**
     * 発生中警報・通信中フラグです。
     */
    private int keihoTushincFlg;

    /**
     * 発生中警報・ビルランクＣＤです。
     */
    private int keihoBlrankCd;

    /**
     * 発生中警報・設置フロアＣＤです。
     */
    private int keihoFloorCd;

    /**
     * 発生中警報・設置フロア名称です。
     */
    private String keihoFloorNm;

    /**
     * 発生中警報・対応分類ＣＤです。
     */
    private int keihoTaioubunruiCd;

    /**
     * 発生中警報・対応分類名称です。
     */
    private String keihoTaioubunruiNm;

    /**
     * 発生中警報・情報転送装置ＩＤです。
     */
    private String keihoXferId;

    /**
     * 発生中警報・Ｍ系・簡易ＲＥ識別フラグです。
     */
    private int keihoMbFlg;

    /**
     * 警報履歴（復旧）の警報ＩＤです。
     */
    private long fukkyuKeihoId;

    /**
     * 警報履歴・警報ＩＤです。
     */
    private long keihorKeihoId;

    /**
     * 発生・復旧フラグです。
     */
    private int heHuFlg;

    /**
     * 警報発生・復旧日時です。
     */
    private Date khafuDt;

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd;

    /**
     * ブロック支店履歴ＩＤです。
     */
    private long sitenRid;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd;

    /**
     * 県域支店履歴ＩＤです。
     */
    private long eigyoRid;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd;

    /**
     * サービスセンタ履歴ＩＤです。
     */
    private long scRid;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * ビル履歴ＩＤです。
     */
    private long billRid;

    /**
     * ビルランクＣＤです。
     */
    private int blrankCd;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 監視装置履歴ＩＤです。
     */
    private long ksouchiRid;

    /**
     * 資産管理会社履歴ＩＤ（ビル）です。
     */
    private long sisnkaiBkRid;

    /**
     * 資産管理会社ＣＤ（装置）です。
     */
    private int sisnkaiSoCd;

    /**
     * 資産管理会社履歴ＩＤ（装置）です。
     */
    private long sisnkaiSoRid;

    /**
     * 資産管理事業本部ＣＤです。
     */
    private int sisnjghbCd;

    /**
     * 資産管理事業部ＣＤです。
     */
    private int sisnjgbuCd;

    /**
     * 資産管理事業所ＣＤです。
     */
    private int sisnjgshCd;

    /**
     * 資産管理事業所履歴ＩＤです。
     */
    private long sisnjgshRid;

    /**
     * Ｍ系・簡易ＲＥ識別フラグです。
     */
    private int mbFlg;

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCd;

    /**
     * 警報内容名称です。
     */
    private String keihouNm;

    /**
     * 警報種別ＣＤです。
     */
    private int keihousbtCd;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * 地気端子種別ＣＤです。
     */
    private int tikitansisbtCd;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt;

    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCd;

    /**
     * 警報識別詳細ＣＤです。
     */
    private int keihoSistCd;

    /**
     * 対応分類ＣＤです。
     */
    private int taioubunruiCd;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm;

    /**
     * 停電マスクフラグです。
     */
    private int tidenmskFlg;

    /**
     * 停電待ちフラグです。
     */
    private int tidenmatiFlg;

    /**
     * 停電マスク中フラグです。
     */
    private int tidenmskcFlg;

    /**
     * 警報マスクフラグです。
     */
    private int keihoMskFlg;

    /**
     * 警報マスク中フラグです。
     */
    private int keihoMskcFlg;

    /**
     * Ｂ系マスク中フラグです。
     */
    private int bkeiFlg;

    /**
     * 新設中試験モードフラグです。
     */
    private int sinsetuFlg;

    /**
     * ＲＥ試験中フラグです。
     */
    private int resikenFlg;

    /**
     * 装置試験中フラグです。
     */
    private int sikenFlg;

    /**
     * 遠隔試験中フラグです。
     */
    private int ensikenFlg;

    /**
     * 通信異常マスク中フラグです。
     */
    private int tushincFlg;

    /**
     * 放電待ちフラグです。
     */
    private int houdenmatiFlg;

    /**
     * 放電マスク中フラグです。
     */
    private int houdenFlg;

    /**
     * 対応中フラグです。
     */
    private int taiocyuFlg;

    /**
     * 抑止解除種別ＣＤです。
     */
    private int yokukaisbtCd;

    /**
     * 確認決定日時です。
     */
    private Date yokukaiMdt;

    /**
     * ユニット数です。
     */
    private int unitSu;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg;

    /**
     * 配信対象区分です。
     */
    private int mikakuFlg;

    /**
     * 発生警報ＩＤです。
     */
    private long genId;

    /**
     * 復旧警報ＩＤです。
     */
    private long recvId;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 警報計測値グループＩＤです。
     */
    private long keisokuGid;

    /**
     * レコード更新日時です。
     */
    private Date recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * 自動対応管理フラグです。
     */
    private int autoTaioFlg;

    /**
     * ＲＥ試験中フラグ（編集）です。
     */
    private int editResikenFlg;

    /**
     * 装置試験中フラグ（編集）です。
     */
    private int editSikenFlg;

    /**
     * <p>[概 要] 発生中警報・警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・警報ＩＤ
     */
    public long getKeihoKeihoId() {
        return keihoKeihoId;
    }

    /**
     * <p>[概 要] 発生中警報・警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoKeihoId 発生中警報・警報ＩＤ
     */
    public void setKeihoKeihoId(long newKeihoKeihoId) {
        keihoKeihoId = newKeihoKeihoId;
    }

    /**
     * <p>[概 要] 発生中警報・遠隔試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・遠隔試験中フラグ
     */
    public int getKeihoEnsikenFlg() {
        return keihoEnsikenFlg;
    }

    /**
     * <p>[概 要] 発生中警報・遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoEnsikenFlg 発生中警報・遠隔試験中フラグ
     */
    public void setKeihoEnsikenFlg(int keihoEnsikenFlg) {
        this.keihoEnsikenFlg = keihoEnsikenFlg;
    }

    /**
     * <p>[概 要] 発生中警報・放電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・放電マスク中フラグ
     */
    public int getKeihoHoudenFlg() {
        return keihoHoudenFlg;
    }

    /**
     * <p>[概 要] 発生中警報・放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoHoudenFlg 発生中警報・放電マスク中フラグ
     */
    public void setKeihoHoudenFlg(int keihoHoudenFlg) {
        this.keihoHoudenFlg = keihoHoudenFlg;
    }

    /**
     * <p>[概 要] 発生中警報・警報マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・警報マスク中フラグ
     */
    public int getKeihoKeihoMskcFlg() {
        return keihoKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 発生中警報・警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoKeihoMskcFlg 発生中警報・警報マスク中フラグ
     */
    public void setKeihoKeihoMskcFlg(int keihoKeihoMskcFlg) {
        this.keihoKeihoMskcFlg = keihoKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 発生中警報・停電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・停電マスク中フラグ
     */
    public int getKeihoTidenmskcFlg() {
        return keihoTidenmskcFlg;
    }

    /**
     * <p>[概 要] 発生中警報・停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoTidenmskcFlg 発生中警報・停電マスク中フラグ
     */
    public void setKeihoTidenmskcFlg(int keihoTidenmskcFlg) {
        this.keihoTidenmskcFlg = keihoTidenmskcFlg;
    }

    /**
     * <p>[概 要] 発生中警報・通信中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・通信中フラグ
     */
    public int getKeihoTushincFlg() {
        return keihoTushincFlg;
    }

    /**
     * <p>[概 要] 発生中警報・通信中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoTushincFlg 発生中警報・通信中フラグ
     */
    public void setKeihoTushincFlg(int keihoTushincFlg) {
        this.keihoTushincFlg = keihoTushincFlg;
    }

    /**
     * <p>[概 要] 警報履歴・警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihorKeihoId 警報履歴・警報ＩＤ
     */
    public void setKeihorKeihoId(long newKeihorKeihoId) {
        keihorKeihoId = newKeihorKeihoId;
    }

    /**
     * <p>[概 要] 警報履歴・警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴・警報ＩＤ
     */
    public long getKeihorKeihoId() {
        return keihorKeihoId;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生・復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {
        heHuFlg = newHeHuFlg;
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
     * <p>[概 要] 警報発生・復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKhafuDt 警報発生・復旧日時
     */
    public void setKhafuDt(Date newKhafuDt) {
        khafuDt = newKhafuDt;
    }

    /**
     * <p>[概 要] 警報発生・復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生・復旧日時
     */
    public Date getKhafuDt() {
        return khafuDt;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ＩＤ
     */
    public void setSitenRid(long newSitenRid) {
        sitenRid = newSitenRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ＩＤ
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ＩＤ
     */
    public void setEigyoRid(long newEigyoRid) {
        eigyoRid = newEigyoRid;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ＩＤ
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
     */
    public void setScRid(long newScRid) {
        scRid = newScRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ＩＤ
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ＩＤ
     */
    public void setBillRid(long newBillRid) {
        billRid = newBillRid;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ＩＤ
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクＣＤ
     */
    public void setBlrankCd(int newBlrankCd) {
        blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビルランクＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public int getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ＩＤ
     */
    public void setKsouchiRid(long newKsouchiRid) {
        ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ＩＤ
     */
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ＩＤ（ビル）
     */
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ（ビル）
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoCd 資産管理会社ＣＤ（装置）
     */
    public void setSisnkaiSoCd(int newSisnkaiSoCd) {
        sisnkaiSoCd = newSisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（装置）
     */
    public int getSisnkaiSoCd() {
        return sisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoRid 資産管理会社履歴ＩＤ（装置）
     */
    public void setSisnkaiSoRid(long newSisnkaiSoRid) {
        sisnkaiSoRid = newSisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ（装置）
     */
    public long getSisnkaiSoRid() {
        return sisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部ＣＤ
     */
    public void setSisnjghbCd(int newSisnjghbCd) {
        sisnjghbCd = newSisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部ＣＤ
     */
    public int getSisnjghbCd() {
        return sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部ＣＤ
     */
    public void setSisnjgbuCd(int newSisnjgbuCd) {
        sisnjgbuCd = newSisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部ＣＤ
     */
    public int getSisnjgbuCd() {
        return sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ＩＤ
     */
    public void setSisnjgshRid(long newSisnjgshRid) {
        sisnjgshRid = newSisnjgshRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ＩＤ
     */
    public long getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    public void setMbFlg(int newMbFlg) {
        mbFlg = newMbFlg;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系・簡易ＲＥ識別フラグ
     */
    public int getMbFlg() {
        return mbFlg;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {
        keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別ＣＤ
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別ＣＤ
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        tikitansisbtCd = newTikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別ＣＤ
     */
    public int getTikitansisbtCd() {
        return tikitansisbtCd;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {
        keihodtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public int getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別ＣＤ
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細ＣＤ
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類ＣＤ
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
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
     * <p>[概 要] 停電マスクフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public int getTidenmskFlg() {
        return tidenmskFlg;
    }

    /**
     * <p>[概 要] 停電待ちフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmatiFlg 停電待ちフラグ
     */
    public void setTidenmatiFlg(int newTidenmatiFlg) {
        tidenmatiFlg = newTidenmatiFlg;
    }

    /**
     * <p>[概 要] 停電待ちフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電待ちフラグ
     */
    public int getTidenmatiFlg() {
        return tidenmatiFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskcFlg 停電マスク中フラグ
     */
    public void setTidenmskcFlg(int newTidenmskcFlg) {
        tidenmskcFlg = newTidenmskcFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中フラグ
     */
    public int getTidenmskcFlg() {
        return tidenmskcFlg;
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

    /**
     * <p>[概 要] 警報マスクフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public int getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskcFlg 警報マスク中フラグ
     */
    public void setKeihoMskcFlg(int newKeihoMskcFlg) {
        keihoMskcFlg = newKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中フラグ
     */
    public int getKeihoMskcFlg() {
        return keihoMskcFlg;
    }

    /**
     * <p>[概 要] Ｂ系マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkeiFlg Ｂ系マスク中フラグ
     */
    public void setBkeiFlg(int newBkeiFlg) {
        bkeiFlg = newBkeiFlg;
    }

    /**
     * <p>[概 要] Ｂ系マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系マスク中フラグ
     */
    public int getBkeiFlg() {
        return bkeiFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(int newSinsetuFlg) {
        sinsetuFlg = newSinsetuFlg;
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
     * <p>[概 要] ＲＥ試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResikenFlg ＲＥ試験中フラグ
     */
    public void setResikenFlg(int newResikenFlg) {
        resikenFlg = newResikenFlg;
    }

    /**
     * <p>[概 要] ＲＥ試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ試験中フラグ
     */
    public int getResikenFlg() {
        return resikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenFlg 装置試験中フラグ
     */
    public void setSikenFlg(int newSikenFlg) {
        sikenFlg = newSikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ
     */
    public int getSikenFlg() {
        return sikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsikenFlg 遠隔試験中フラグ
     */
    public void setEnsikenFlg(int newEnsikenFlg) {
        ensikenFlg = newEnsikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ
     */
    public int getEnsikenFlg() {
        return ensikenFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTushincFlg 通信異常マスク中フラグ
     */
    public void setTushincFlg(int newTushincFlg) {
        tushincFlg = newTushincFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中フラグ
     */
    public int getTushincFlg() {
        return tushincFlg;
    }

    /**
     * <p>[概 要] 放電待ちフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHoudenmatiFlg 放電待ちフラグ
     */
    public void setHoudenmatiFlg(int newHoudenmatiFlg) {
        houdenmatiFlg = newHoudenmatiFlg;
    }

    /**
     * <p>[概 要] 放電待ちフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電待ちフラグ
     */
    public int getHoudenmatiFlg() {
        return houdenmatiFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHoudenFlg 放電マスク中フラグ
     */
    public void setHoudenFlg(int newHoudenFlg) {
        houdenFlg = newHoudenFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ
     */
    public int getHoudenFlg() {
        return houdenFlg;
    }

    /**
     * <p>[概 要] 対応中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiocyuFlg 対応中フラグ
     */
    public void setTaiocyuFlg(int newTaiocyuFlg) {
        taiocyuFlg = newTaiocyuFlg;
    }

    /**
     * <p>[概 要] 対応中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応中フラグ
     */
    public int getTaiocyuFlg() {
        return taiocyuFlg;
    }

    /**
     * <p>[概 要] 抑止解除種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokukaisbtCd 抑止解除種別ＣＤ
     */
    public void setYokukaisbtCd(int newYokukaisbtCd) {
        yokukaisbtCd = newYokukaisbtCd;
    }

    /**
     * <p>[概 要] 抑止解除種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止解除種別ＣＤ
     */
    public int getYokukaisbtCd() {
        return yokukaisbtCd;
    }

    /**
     * <p>[概 要] 確認決定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokukaiMdt 確認決定日時
     */
    public void setYokukaiMdt(Date newYokukaiMdt) {
        yokukaiMdt = newYokukaiMdt;
    }

    /**
     * <p>[概 要] 確認決定日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認決定日時
     */
    public Date getYokukaiMdt() {
        return yokukaiMdt;
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット数
     */
    public void setUnitSu(int newUnitSu) {
        unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] ユニット数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数
     */
    public int getUnitSu() {
        return unitSu;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {
        kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {
        return kyoyuFlg;
    }

    /**
     * <p>[概 要] 配信対象区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMikakuFlg 配信対象区分
     */
    public void setMikakuFlg(int newMikakuFlg) {
        mikakuFlg = newMikakuFlg;
    }

    /**
     * <p>[概 要] 配信対象区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信対象区分
     */
    public int getMikakuFlg() {
        return mikakuFlg;
    }

    /**
     * <p>[概 要] 発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ＩＤ
     */
    public void setGenId(long newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] 発生警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ＩＤ
     */
    public long getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 復旧警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecvId 復旧警報ＩＤ
     */
    public void setRecvId(long newRecvId) {
        recvId = newRecvId;
    }

    /**
     * <p>[概 要] 復旧警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ＩＤ
     */
    public long getRecvId() {
        return recvId;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuGid 警報計測値グループＩＤ
     */
    public void setKeisokuGid(long newKeisokuGid) {
        keisokuGid = newKeisokuGid;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループＩＤ
     */
    public long getKeisokuGid() {
        return keisokuGid;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Date newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Date getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] 復旧・警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧・警報ID
     */
    public long getFukkyuKeihoId() {
        return fukkyuKeihoId;
    }

    /**
     * <p>[概 要] 復旧・警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFukkyuKeihoId 復旧・警報ID
     */
    public void setFukkyuKeihoId(long newFukkyuKeihoId) {
        this.fukkyuKeihoId = newFukkyuKeihoId;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoTaioFlg 自動対応管理フラグ
     */
    public void setAutoTaioFlg(int newAutoTaioFlg) {
        autoTaioFlg = newAutoTaioFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応管理フラグ
     */
    public int getAutoTaioFlg() {
        return autoTaioFlg;
    }

    /**
     * <p>[概 要] 発生中警報・ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoBlrankCd 発生中警報・ビルランクＣＤ
     */
    public void setKeihoBlrankCd(int newKeihoBlrankCd) {
        keihoBlrankCd = newKeihoBlrankCd;
    }

    /**
     * <p>[概 要] 発生中警報・ビルランクＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・ビルランクＣＤ
     */
    public int getKeihoBlrankCd() {
        return keihoBlrankCd;
    }

    /**
     * <p>[概 要] 発生中警報・設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoFloorCd 発生中警報・設置フロアＣＤ
     */
    public void setKeihoFloorCd(int newKeihoFloorCd) {
        keihoFloorCd = newKeihoFloorCd;
    }

    /**
     * <p>[概 要] 発生中警報・設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・設置フロアＣＤ
     */
    public int getKeihoFloorCd() {
        return keihoFloorCd;
    }

    /**
     * <p>[概 要] 発生中警報・設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoFloorNm 発生中警報・設置フロア名称
     */
    public void setKeihoFloorNm(String newKeihoFloorNm) {
        keihoFloorNm = newKeihoFloorNm;
    }

    /**
     * <p>[概 要] 発生中警報・設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・設置フロア名称
     */
    public String getKeihoFloorNm() {
        return keihoFloorNm;
    }

    /**
     * <p>[概 要] 発生中警報・対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoTaioubunruiCd 発生中警報・対応分類ＣＤ
     */
    public void setKeihoTaioubunruiCd(int newKeihoTaioubunruiCd) {
        keihoTaioubunruiCd = newKeihoTaioubunruiCd;
    }

    /**
     * <p>[概 要] 発生中警報・対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・対応分類ＣＤ
     */
    public int getKeihoTaioubunruiCd() {
        return keihoTaioubunruiCd;
    }

    /**
     * <p>[概 要] 発生中警報・対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoTaioubunruiNm 発生中警報・対応分類名称
     */
    public void setKeihoTaioubunruiNm(String newKeihoTaioubunruiNm) {
        keihoTaioubunruiNm = newKeihoTaioubunruiNm;
    }

    /**
     * <p>[概 要] 発生中警報・対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・対応分類名称
     */
    public String getKeihoTaioubunruiNm() {
        return keihoTaioubunruiNm;
    }

    /**
     * <p>[概 要] 発生中警報・情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoXferId 発生中警報・情報転送装置ＩＤ
     */
    public void setKeihoXferId(String newKeihoXferId) {
        keihoXferId = newKeihoXferId;
    }

    /**
     * <p>[概 要] 発生中警報・情報転送装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・情報転送装置ＩＤ
     */
    public String getKeihoXferId() {
        return keihoXferId;
    }

    /**
     * <p>[概 要] 発生中警報・Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMbFlg 発生中警報・Ｍ系・簡易ＲＥ識別フラグ
     */
    public void setKeihoMbFlg(int newKeihoMbFlg) {
        keihoMbFlg = newKeihoMbFlg;
    }

    /**
     * <p>[概 要] 発生中警報・Ｍ系・簡易ＲＥ識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報・Ｍ系・簡易ＲＥ識別フラグ
     */
    public int getKeihoMbFlg() {
        return keihoMbFlg;
    }

    /**
     * <p>[概 要] ＲＥ試験中フラグ（編集）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEditResikenFlg ＲＥ試験中フラグ（編集）
     */
    public void setEditResikenFlg(int newEditResikenFlg) {
        editResikenFlg = newEditResikenFlg;
    }

    /**
     * <p>[概 要] ＲＥ試験中フラグ（編集）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ試験中フラグ（編集）
     */
    public int getEditResikenFlg() {
        return editResikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグ（編集）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEditSikenFlg 装置試験中フラグ（編集）
     */
    public void setEditSikenFlg(int newEditSikenFlg) {
        editSikenFlg = newEditSikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグ（編集）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ（編集）
     */
    public int getEditSikenFlg() {
        return editSikenFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("keihoKeihoId = ").append(keihoKeihoId);
        sb.append(", keihorKeihoId = ").append(keihorKeihoId);
        sb.append(", keihoHoudenFlg = ").append(keihoHoudenFlg);
        sb.append(", keihoEnsikenFlg = ").append(keihoEnsikenFlg);
        sb.append(", keihoTidenmskcFlg = ").append(keihoTidenmskcFlg);
        sb.append(", keihoKeihoMskcFlg = ").append(keihoKeihoMskcFlg);
        sb.append(", keihoTushincFlg = ").append(keihoTushincFlg);
        sb.append(", keihoBlrankCd = ").append(keihoBlrankCd);
        sb.append(", keihoFloorCd = ").append(keihoFloorCd);
        sb.append(", keihoFloorNm = ").append(keihoFloorNm);
        sb.append(", keihoTaioubunruiCd = ").append(keihoTaioubunruiCd);
        sb.append(", keihoTaioubunruiNm = ").append(keihoTaioubunruiNm);
        sb.append(", keihoXferId = ").append(keihoXferId);
        sb.append(", keihoMbFlg = ").append(keihoMbFlg);
        sb.append(", fukkyuKeihoId = ").append(fukkyuKeihoId);
        sb.append(", heHuFlg = ").append(heHuFlg);
        sb.append(", khafuDt = ").append(khafuDt);
        sb.append(", sitenCd = ").append(sitenCd);
        sb.append(", sitenRid = ").append(sitenRid);
        sb.append(", eigyoCd = ").append(eigyoCd);
        sb.append(", eigyoRid = ").append(eigyoRid);
        sb.append(", scCd = ").append(scCd);
        sb.append(", scRid = ").append(scRid);
        sb.append(", billId = ").append(billId);
        sb.append(", billRid = ").append(billRid);
        sb.append(", blrankCd = ").append(blrankCd);
        sb.append(", floorCd = ").append(floorCd);
        sb.append(", floorNm = ").append(floorNm);
        sb.append(", sotiId = ").append(sotiId);
        sb.append(", ksouchiRid = ").append(ksouchiRid);
        sb.append(", sisnkaiBkRid = ").append(sisnkaiBkRid);
        sb.append(", sisnkaiSoCd = ").append(sisnkaiSoCd);
        sb.append(", sisnkaiSoRid = ").append(sisnkaiSoRid);
        sb.append(", sisnjghbCd = ").append(sisnjghbCd);
        sb.append(", sisnjgbuCd = ").append(sisnjgbuCd);
        sb.append(", sisnjgshCd = ").append(sisnjgshCd);
        sb.append(", sisnjgshRid = ").append(sisnjgshRid);
        sb.append(", mbFlg = ").append(mbFlg);
        sb.append(", keihouCd = ").append(keihouCd);
        sb.append(", keihouNm = ").append(keihouNm);
        sb.append(", keihousbtCd = ").append(keihousbtCd);
        sb.append(", keihousbtNm = ").append(keihousbtNm);
        sb.append(", tikitansisbtCd = ").append(tikitansisbtCd);
        sb.append(", keihodtSbt = ").append(keihodtSbt);
        sb.append(", keihoSibtCd = ").append(keihoSibtCd);
        sb.append(", keihoSistCd = ").append(keihoSistCd);
        sb.append(", taioubunruiCd = ").append(taioubunruiCd);
        sb.append(", taioubunruiNm = ").append(taioubunruiNm);
        sb.append(", tidenmskFlg = ").append(tidenmskFlg);
        sb.append(", tidenmatiFlg = ").append(tidenmatiFlg);
        sb.append(", tidenmskcFlg = ").append(tidenmskcFlg);
        sb.append(", keihoMskFlg = ").append(keihoMskFlg);
        sb.append(", keihoMskcFlg = ").append(keihoMskcFlg);
        sb.append(", bkeiFlg = ").append(bkeiFlg);
        sb.append(", sinsetuFlg = ").append(sinsetuFlg);
        sb.append(", resikenFlg = ").append(resikenFlg);
        sb.append(", sikenFlg = ").append(sikenFlg);
        sb.append(", ensikenFlg = ").append(ensikenFlg);
        sb.append(", tushincFlg = ").append(tushincFlg);
        sb.append(", houdenmatiFlg = ").append(houdenmatiFlg);
        sb.append(", houdenFlg = ").append(houdenFlg);
        sb.append(", taiocyuFlg = ").append(taiocyuFlg);
        sb.append(", yokukaisbtCd = ").append(yokukaisbtCd);
        sb.append(", yokukaiMdt = ").append(yokukaiMdt);
        sb.append(", unitSu = ").append(unitSu);
        sb.append(", kyoyuFlg = ").append(kyoyuFlg);
        sb.append(", mikakuFlg = ").append(mikakuFlg);
        sb.append(", genId = ").append(genId);
        sb.append(", recvId = ").append(recvId);
        sb.append(", shindanG = ").append(shindanG);
        sb.append(", keisokuGid = ").append(keisokuGid);
        sb.append(", recTimestamp = ").append(recTimestamp);
        sb.append(", recUpdateId = ").append(recUpdateId);
        sb.append(", autoTaioFlg = ").append(autoTaioFlg);
        sb.append(", editResikenFlg = ").append(editResikenFlg);
        sb.append(", editSikenFlg = ").append(editSikenFlg);

        return sb.toString();
    }
}

/*
 * $Log: KeihorBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
