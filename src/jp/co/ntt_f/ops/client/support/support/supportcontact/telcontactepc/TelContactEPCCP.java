package jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactepc;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 電話連絡(電力会社)画面間遷移パラメータ情報を表現します。</p>
 * <p>[詳 細] 画面間の遷移パラメータ受け渡しを実装する場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川
 */
public class TelContactEPCCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEPCCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * 電話番号(会社昼間)です。
     */
    private String tel1;

    /**
     * 電話番号(会社夜間)です。
     */
    private String tel2;

    /**
     * 電話番号(携帯)です。
     */
    private String tel3;

    /**
     * 電話番号(自宅)です。
     */
    private String tel4;

    /**
     * 連絡先(会社名)です。
     */
    private String renrakuCompNm;

    /**
     * 連絡先(部署)です。
     */
    private String renrakuBumnNm;

    /**
     * 連絡相手名です。
     */
    private String renrakuAiteNm;

    /**
     * 電力会社IDです。
     */
    private String epcCompanyId = null;

    /**
     * ビルID(配列)です。
     */
    private String[] billIds = null;

    /**
     * 対応基本ID(配列)です。
     */
    private long[] taiouIds = null;

    /**
     * ビル情報リストです。
     */
    private List billInfo = null;

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社ＣＤです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ビル名称（混在）です。
     */
    private String billTaNm = null;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 設置フロア名称（混在）です。
     */
    private String floorTaNm = null;

    /**
     * 資産管理会社ＣＤ（装置・混在）です。
     */
    private int sisnkaiSotaCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称（混在）です。
     */
    private String sisnkaiTaNm = null;

    /**
     * 資産管理事業所ＣＤです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm = null;

    /**
     * 警報内容名称です。
     */
    private String keihouNm = null;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * 対応装置名称です。
     */
    private String taiouSotNm = null;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 画面IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ID
     */
    public String getGamenId() {
        return gamenId;
    }

    /**
     * <p>[概 要] 画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {
        gamenId = newGamenId;
    }

    /**
     * <p>[概 要] 電話番号(会社昼間)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号(会社昼間)
     */
    public String getTel1() {
        return tel1;
    }

    /**
     * <p>[概 要] 電話番号(会社昼間)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTel1 電話番号(会社昼間)
     */
    public void setTel1(String newTel1) {
        tel1 = newTel1;
    }

    /**
     * <p>[概 要] 電話番号(会社夜間)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号(会社夜間)
     */
    public String getTel2() {
        return tel2;
    }

    /**
     * <p>[概 要] 電話番号(会社夜間)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTel2 電話番号(会社夜間)
     */
    public void setTel2(String newTel2) {
        tel2 = newTel2;
    }

    /**
     * <p>[概 要] 電話番号(携帯)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号(携帯)
     */
    public String getTel3() {
        return tel3;
    }

    /**
     * <p>[概 要] 電話番号(携帯)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTel3 電話番号(携帯)
     */
    public void setTel3(String newTel3) {
        tel3 = newTel3;
    }

    /**
     * <p>[概 要] 電話番号(自宅)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号(自宅)
     */
    public String getTel4() {
        return tel4;
    }

    /**
     * <p>[概 要] 電話番号(自宅)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTel4 電話番号(自宅)
     */
    public void setTel4(String newTel4) {
        tel4 = newTel4;
    }

    /**
     * <p>[概 要] 連絡先(会社名)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先(会社名)
     */
    public String getRenrakuCompNm() {
        return renrakuCompNm;
    }

    /**
     * <p>[概 要] 連絡先(会社名)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuCompNm 連絡先(会社名)
     */
    public void setRenrakuCompNm(String newRenrakuCompNm) {
        renrakuCompNm = newRenrakuCompNm;
    }

    /**
     * <p>[概 要] 連絡先(部署)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先(部署)
     */
    public String getRenrakuBumnNm() {
        return renrakuBumnNm;
    }

    /**
     * <p>[概 要] 連絡先(部署)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuBumnNm 連絡先(部署)
     */
    public void setRenrakuBumnNm(String newRenrakuBumnNm) {
        renrakuBumnNm = newRenrakuBumnNm;
    }

    /**
     * <p>[概 要] 連絡相手名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡相手名
     */
    public String getRenrakuAiteNm() {
        return renrakuAiteNm;
    }

    /**
     * <p>[概 要] 連絡相手名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuAiteNm 連絡相手名
     */
    public void setRenrakuAiteNm(String newRenrakuAiteNm) {
        renrakuAiteNm = newRenrakuAiteNm;
    }

    /**
     * <p>[概 要] 電力会社IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社ID
     */
    public String getEpcCompanyId() {
        return epcCompanyId;
    }

    /**
     * <p>[概 要] 電力会社IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEpcCompanyId 電力会社ID
     */
    public void setEpcCompanyId(String newEpcCompanyId) {
        epcCompanyId = newEpcCompanyId;
    }

    /**
     * <p>[概 要] ビルID（配列）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID（配列）
     */
    public String[] getBillIds() {
        return billIds;
    }

    /**
     * <p>[概 要] ビルID（配列）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillIds ビルID（配列）
     */
    public void setBillIds(String[] newBillIds) {
        billIds = newBillIds;
    }

    /**
     * <p>[概 要] 対応基本ID（配列）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID（配列）
     */
    public long[] getTaiouIds() {
        return taiouIds;
    }

    /**
     * <p>[概 要] 対応基本ID（配列）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouIds 対応基本ID（配列）
     */
    public void setTaiouIds(long[] newTaiouIds) {
        taiouIds = newTaiouIds;
    }

    /**
     * <p>[概 要] ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    public List getBillInfo() {
        return billInfo;
    }

    /**
     * <p>[概 要] ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfo ヘッダ情報
     */
    public void setBillInfo(List newBillInfo) {
        billInfo = newBillInfo;
    }

    /**
     * <p>[概 要] ビル名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称（混在）
     */
    public String getBillTaNm() {
        return billTaNm;
    }

    /**
     * <p>[概 要] ビル名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTaNm ビル名称（混在）
     */
    public void setBillTaNm(String newBillTaNm) {
        billTaNm = newBillTaNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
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
     * <p>[概 要] 設置フロア名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称（混在）
     */
    public String getFloorTaNm() {
        return floorTaNm;
    }

    /**
     * <p>[概 要] 設置フロア名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorTaNm 設置フロア名称（混在）
     */
    public void setFloorTaNm(String newFloorTaNm) {
        floorTaNm = newFloorTaNm;
    }

    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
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
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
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
     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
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
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（装置・混在）
     */
    public int getSisnkaiSotaCd() {
        return sisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotaCd 資産管理会社ＣＤ（装置・混在）
     */
    public void setSisnkaiSotaCd(int newSisnkaiSotaCd) {
        sisnkaiSotaCd = newSisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（混在）
     */
    public String getSisnkaiTaNm() {
        return sisnkaiTaNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiTaNm 資産管理会社名称（混在）
     */
    public void setSisnkaiTaNm(String newSisnkaiTaNm) {
        sisnkaiTaNm = newSisnkaiTaNm;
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
        sitenCd = newSitenCd;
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
        eigyoCd = newEigyoCd;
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
        scCd = newScCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */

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
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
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
     * <p>[概 要] 対応装置名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置名称
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    /**
     * <p>[概 要] 対応装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotNm 対応装置名称
     */
    public void setTaiouSotNm(String newTaiouSotNm) {
        taiouSotNm = newTaiouSotNm;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {
        return sisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {
        sisnjgshNm = newSisnjgshNm;
    }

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
        billId = newBillId;
    }

    /**
     * <p>[概 要] sotiIdを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", tel1 = ");
        sb.append(tel1);
        sb.append(", tel2 = ");
        sb.append(tel2);
        sb.append(", tel3 = ");
        sb.append(tel3);
        sb.append(", tel4 = ");
        sb.append(tel4);
        sb.append(", renrakuCompNm = ");
        sb.append(renrakuCompNm);
        sb.append(", renrakuBumnNm = ");
        sb.append(renrakuBumnNm);
        sb.append(", renrakuAiteNm = ");
        sb.append(renrakuAiteNm);
        sb.append(", epcCompanyId = ");
        sb.append(epcCompanyId);
        sb.append(", billIds = ");
        sb.append(billIds);
        sb.append(", taiouIds = ");
        sb.append(taiouIds);
        sb.append(", billInfo = ");
        sb.append(billInfo);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", billTaNm = ");
        sb.append(billTaNm);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", floorTaNm = ");
        sb.append(floorTaNm);
        sb.append(", sisnkaiSotaCd = ");
        sb.append(sisnkaiSotaCd);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);
        sb.append(", billId = ");
        sb.append(billId);

        return sb.toString();
    }
}

/*
 * $Log: TelContactEPCCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
