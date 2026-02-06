package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;

/**
 * <p>[概 要] 機器設置ビル管理のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwKikiBillBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKikiBillBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     *  レコードIDです。
     */
    private String recId;

    /**
     *  タイムスタンプです。
     */
    private String timestamp;

    /**
     *  削除済フラグです。
     */
    private String deleteFlg;

    /**
     *  ブロック支店コードです。
     */
    private String sitenCd;

    /**
     *  県域支店コードです。
     */
    private String eigyoCd;

    /**
     *  サービスセンタコードです。
     */
    private String scCd;

    /**
     *  ビルグループID(レコードID)です。
     */
    private String billgrpId;

    /**
     *  敷地コードです。
     */
    private String sikitiCd;

    /**
     *  棟コードです。
     */
    private String touCd;

    /**
     *  ビル名称です。
     */
    private String billNm;

    /**
     *  読み仮名です。
     */
    private String billKana;

    /**
     *  所在地です。
     */
    private String syozaiNm;

    /**
     *  所在地読み仮名です。
     */
    private String syozaiKana;

    /**
     *  緯度です。
     */
    private String ido;

    /**
     *  経度です。
     */
    private String keido;

    /**
     *  連絡先(TEL)です。
     */
    private String renrakuTel1;

    /**
     *  他ビル収容連絡先(TEL)です。
     */
    private String renrakuTel2;

    /**
     *  代表電話番号です。
     */
    private String mainTel;

    /**
     *  設備保有フラグです。
     */
    private String setubiFlg;

    /**
     *  ビルランクコードです。
     */
    private String blrankCd;

    /**
     *  ビル形態コードです。
     */
    private String blkeitaiCd;

    /**
     *  周波数帯域コードです。
     */
    private String hzBandCd;

    /**
     *  資産管理会社コードです。
     */
    private String sisnkaiCd;

    /**
     *  資産管理事業本部コードです。
     */
    private String sisnjghbCd;

    /**
     *  資産管理事業部コードです。
     */
    private String sisnjgbuCd;

    /**
     *  資産管理事業所コードです。
     */
    private String sisnjgshCd;

    /**
     *  設備保守契約区分コードです。
     */
    private String hosykbnCd;

    /**
     *  設備保守契約詳細コードです。
     */
    private String hosysyosaiCd;

    /**
     *  契約装置品名グループコードです。
     */
    private String kyksotigrpCd;

    /**
     *  契約装置品名コードです。
     */
    private String kyksotiCd;

    /**
     *  電力会社ID(レコードID)です。
     */
    private String denryokuId;

    /**
     *  要請者パターンIDです。
     */
    private String renPtnId1;

    /**
     *  駆付者パターンIDです。
     */
    private String renPtnId2;

    /**
     *  その他パターンIDです。
     */
    private String renPtnId3;

    /**
     *  予備1です。
     */
    private String yobi1;

    /**
     *  予備2です。
     */
    private String yobi2;

    /**
     *  登録ユーザＩＤです。
     */
    private String insertUid;

    /**
     *  登録日時です。
     */
    private String insertDt;

    /**
     *  更新ユーザＩＤです。
     */
    private String updateUid;

    /**
     *  更新日時です。
     */
    private String updateDt;

    /**
     * <p>[概 要] 機器設置ビル管理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成要求管理テーブル格納クラス
     */
    public TwKikiBillBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] レコードID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecId レコードID
     */
    public void setRecId(String newRecId) {
        this.recId = newRecId;
    }

    /**
     * <p>[概 要] レコードID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコードID
     */
    public String getRecId() {
        return this.recId;
    }

    /**
     * <p>[概 要] タイムスタンプ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimestamp タイムスタンプ
     */
    public void setTimestamp(String newTimestamp) {
        this.timestamp = newTimestamp;
    }

    /**
     * <p>[概 要] タイムスタンプ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムスタンプ
     */
    public String getTimestamp() {
        return this.timestamp;
    }

    /**
     * <p>[概 要] 削除済フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDeleteFlg 削除済フラグ
     */
    public void setDeleteFlg(String newDeleteFlg) {
        this.deleteFlg = newDeleteFlg;
    }

    /**
     * <p>[概 要] 削除済フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除済フラグ
     */
    public String getDeleteFlg() {
        return this.deleteFlg;
    }

    /**
     * <p>[概 要] ブロック支店コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店コード
     */
    public void setSitenCd(String newSitenCd) {
        this.sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店コード
     */
    public String getSitenCd() {
        return this.sitenCd;
    }

    /**
     * <p>[概 要] 県域支店コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店コード
     */
    public void setEigyoCd(String newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店コード
     */
    public String getEigyoCd() {
        return this.eigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタコード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタコード
     */
    public void setScCd(String newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタコード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコード
     */
    public String getScCd() {
        return this.scCd;
    }

    /**
     * <p>[概 要] ビルグループID(レコードID) を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillgrpId ビルグループID(レコードID)
     */
    public void setBillgrpId(String newBillgrpId) {
        this.billgrpId = newBillgrpId;
    }

    /**
     * <p>[概 要] ビルグループID(レコードID) を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルグループID(レコードID)
     */
    public String getBillgrpId() {
        return this.billgrpId;
    }

    /**
     * <p>[概 要] 敷地コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikitiCd 敷地コード
     */
    public void setSikitiCd(String newSikitiCd) {
        this.sikitiCd = newSikitiCd;
    }

    /**
     * <p>[概 要] 敷地コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 敷地コード
     */
    public String getSikitiCd() {
        return this.sikitiCd;
    }

    /**
     * <p>[概 要] 棟コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTouCd 棟コード
     */
    public void setTouCd(String newTouCd) {
        this.touCd = newTouCd;
    }

    /**
     * <p>[概 要] 棟コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 棟コード
     */
    public String getTouCd() {
        return this.touCd;
    }

    /**
     * <p>[概 要] ビル名称 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        this.billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビル名称 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return this.billNm;
    }

    /**
     * <p>[概 要] 読み仮名 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKana 読み仮名
     */
    public void setBillKana(String newBillKana) {
        this.billKana = newBillKana;
    }

    /**
     * <p>[概 要] 読み仮名 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 読み仮名
     */
    public String getBillKana() {
        return this.billKana;
    }

    /**
     * <p>[概 要] 所在地 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyozaiNm 所在地
     */
    public void setSyozaiNm(String newSyozaiNm) {
        this.syozaiNm = newSyozaiNm;
    }

    /**
     * <p>[概 要] 所在地 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所在地
     */
    public String getSyozaiNm() {
        return this.syozaiNm;
    }

    /**
     * <p>[概 要] 所在地読み仮名 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyozaiKana 所在地読み仮名
     */
    public void setSyozaiKana(String newSyozaiKana) {
        this.syozaiKana = newSyozaiKana;
    }

    /**
     * <p>[概 要] 所在地読み仮名 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所在地読み仮名
     */
    public String getSyozaiKana() {
        return this.syozaiKana;
    }

    /**
     * <p>[概 要] 緯度 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIdo 緯度
     */
    public void setIdo(String newIdo) {
        this.ido = newIdo;
    }

    /**
     * <p>[概 要] 緯度 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 緯度
     */
    public String getIdo() {
        return this.ido;
    }

    /**
     * <p>[概 要] 経度 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeido 経度
     */
    public void setKeido(String newKeido) {
        this.keido = newKeido;
    }

    /**
     * <p>[概 要] 経度 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 経度
     */
    public String getKeido() {
        return this.keido;
    }

    /**
     * <p>[概 要] 連絡先(TEL) を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuTel1 連絡先(TEL)
     */
    public void setRenrakuTel1(String newRenrakuTel1) {
        this.renrakuTel1 = newRenrakuTel1;
    }

    /**
     * <p>[概 要] 連絡先(TEL) を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先(TEL)
     */
    public String getRenrakuTel1() {
        return this.renrakuTel1;
    }

    /**
     * <p>[概 要] 他ビル収容連絡先(TEL) を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuTel2 他ビル収容連絡先(TEL)
     */
    public void setRenrakuTel2(String newRenrakuTel2) {
        this.renrakuTel2 = newRenrakuTel2;
    }

    /**
     * <p>[概 要] 他ビル収容連絡先(TEL) を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 他ビル収容連絡先(TEL)
     */
    public String getRenrakuTel2() {
        return this.renrakuTel2;
    }

    /**
     * <p>[概 要] 代表電話番号 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMainTel 代表電話番号
     */
    public void setMainTel(String newMainTel) {
        this.mainTel = newMainTel;
    }

    /**
     * <p>[概 要] 代表電話番号 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代表電話番号
     */
    public String getMainTel() {
        return this.mainTel;
    }

    /**
     * <p>[概 要] 設備保有フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiFlg 設備保有フラグ
     */
    public void setSetubiFlg(String newSetubiFlg) {
        this.setubiFlg = newSetubiFlg;
    }

    /**
     * <p>[概 要] 設備保有フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備保有フラグ
     */
    public String getSetubiFlg() {
        return this.setubiFlg;
    }

    /**
     * <p>[概 要] ビルランクコード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクコード
     */
    public void setBlrankCd(String newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビルランクコード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクコード
     */
    public String getBlrankCd() {
        return this.blrankCd;
    }

    /**
     * <p>[概 要] ビル形態コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlkeitaiCd ビル形態コード
     */
    public void setBlkeitaiCd(String newBlkeitaiCd) {
        this.blkeitaiCd = newBlkeitaiCd;
    }

    /**
     * <p>[概 要] ビル形態コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル形態コード
     */
    public String getBlkeitaiCd() {
        return this.blkeitaiCd;
    }

    /**
     * <p>[概 要] 周波数帯域コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzBandCd 周波数帯域コード
     */
    public void setHzBandCd(String newHzBandCd) {
        this.hzBandCd = newHzBandCd;
    }

    /**
     * <p>[概 要] 周波数帯域コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 周波数帯域コード
     */
    public String getHzBandCd() {
        return this.hzBandCd;
    }

    /**
     * <p>[概 要] 資産管理会社コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社コード
     */
    public void setSisnkaiCd(String newSisnkaiCd) {
        this.sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コード
     */
    public String getSisnkaiCd() {
        return this.sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部コード
     */
    public void setSisnjghbCd(String newSisnjghbCd) {
        this.sisnjghbCd = newSisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部コード
     */
    public String getSisnjghbCd() {
        return this.sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部コード
     */
    public void setSisnjgbuCd(String newSisnjgbuCd) {
        this.sisnjgbuCd = newSisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業部コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部コード
     */
    public String getSisnjgbuCd() {
        return this.sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所コード
     */
    public void setSisnjgshCd(String newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所コード
     */
    public String getSisnjgshCd() {
        return this.sisnjgshCd;
    }

    /**
     * <p>[概 要] 設備保守契約区分コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHosykbnCd 設備保守契約区分コード
     */
    public void setHosykbnCd(String newHosykbnCd) {
        this.hosykbnCd = newHosykbnCd;
    }

    /**
     * <p>[概 要] 設備保守契約区分コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備保守契約区分コード
     */
    public String getHosykbnCd() {
        return this.hosykbnCd;
    }

    /**
     * <p>[概 要] 設備保守契約詳細コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHosysyosaiCd 設備保守契約詳細コード
     */
    public void setHosysyosaiCd(String newHosysyosaiCd) {
        this.hosysyosaiCd = newHosysyosaiCd;
    }

    /**
     * <p>[概 要] 設備保守契約詳細コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備保守契約詳細コード
     */
    public String getHosysyosaiCd() {
        return this.hosysyosaiCd;
    }

    /**
     * <p>[概 要] 契約装置品名グループコード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyksotigrpCd 契約装置品名グループコード
     */
    public void setKyksotigrpCd(String newKyksotigrpCd) {
        this.kyksotigrpCd = newKyksotigrpCd;
    }

    /**
     * <p>[概 要] 契約装置品名グループコード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 契約装置品名グループコード
     */
    public String getKyksotigrpCd() {
        return this.kyksotigrpCd;
    }

    /**
     * <p>[概 要] 契約装置品名コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyksotiCd 契約装置品名コード
     */
    public void setKyksotiCd(String newKyksotiCd) {
        this.kyksotiCd = newKyksotiCd;
    }

    /**
     * <p>[概 要] 契約装置品名コード を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 契約装置品名コード
     */
    public String getKyksotiCd() {
        return this.kyksotiCd;
    }

    /**
     * <p>[概 要] 電力会社ID(レコードID) を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDenryokuId 電力会社ID(レコードID)
     */
    public void setDenryokuId(String newDenryokuId) {
        this.denryokuId = newDenryokuId;
    }

    /**
     * <p>[概 要] 電力会社ID(レコードID) を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社ID(レコードID)
     */
    public String getDenryokuId() {
        return this.denryokuId;
    }

    /**
     * <p>[概 要] 要請者パターンID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenPtnId1 要請者パターンID
     */
    public void setRenPtnId1(String newRenPtnId1) {
        this.renPtnId1 = newRenPtnId1;
    }

    /**
     * <p>[概 要] 要請者パターンID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要請者パターンID
     */
    public String getRenPtnId1() {
        return this.renPtnId1;
    }

    /**
     * <p>[概 要] 駆付者パターンID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenPtnId2 駆付者パターンID
     */
    public void setRenPtnId2(String newRenPtnId2) {
        this.renPtnId2 = newRenPtnId2;
    }

    /**
     * <p>[概 要] 駆付者パターンID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付者パターンID
     */
    public String getRenPtnId2() {
        return this.renPtnId2;
    }

    /**
     * <p>[概 要] その他パターンID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenPtnId3 その他パターンID
     */
    public void setRenPtnId3(String newRenPtnId3) {
        this.renPtnId3 = newRenPtnId3;
    }

    /**
     * <p>[概 要] その他パターンID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return その他パターンID
     */
    public String getRenPtnId3() {
        return this.renPtnId3;
    }

    /**
     * <p>[概 要] 予備1 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYobi1 予備1
     */
    public void setYobi1(String newYobi1) {
        this.yobi1 = newYobi1;
    }

    /**
     * <p>[概 要] 予備1 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備1
     */
    public String getYobi1() {
        return this.yobi1;
    }

    /**
     * <p>[概 要] 予備2 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYobi2 予備2
     */
    public void setYobi2(String newYobi2) {
        this.yobi2 = newYobi2;
    }

    /**
     * <p>[概 要] 予備2 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備2
     */
    public String getYobi2() {
        return this.yobi2;
    }

    /**
     * <p>[概 要] 登録ユーザＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInsertUid 登録ユーザＩＤ
     */
    public void setInsertUid(String newInsertUid) {
        this.insertUid = newInsertUid;
    }

    /**
     * <p>[概 要] 登録ユーザＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ユーザＩＤ
     */
    public String getInsertUid() {
        return this.insertUid;
    }

    /**
     * <p>[概 要] 登録日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInsertDt 登録日時
     */
    public void setInsertDt(String newInsertDt) {
        this.insertDt = newInsertDt;
    }

    /**
     * <p>[概 要] 登録日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録日時
     */
    public String getInsertDt() {
        return this.insertDt;
    }

    /**
     * <p>[概 要] 更新ユーザＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateUid 更新ユーザＩＤ
     */
    public void setUpdateUid(String newUpdateUid) {
        this.updateUid = newUpdateUid;
    }

    /**
     * <p>[概 要] 更新ユーザＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新ユーザＩＤ
     */
    public String getUpdateUid() {
        return this.updateUid;
    }

    /**
     * <p>[概 要] 更新日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateDt 更新日時
     */
    public void setUpdateDt(String newUpdateDt) {
        this.updateDt = newUpdateDt;
    }

    /**
     * <p>[概 要] 更新日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新日時
     */
    public String getUpdateDt() {
        return this.updateDt;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("recId= ");
        sb.append(recId);
        sb.append(", timestamp = ");
        sb.append(timestamp);
        sb.append(", deleteFlg = ");
        sb.append(deleteFlg);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billgrpId = ");
        sb.append(billgrpId);
        sb.append(", sikitiCd = ");
        sb.append(sikitiCd);
        sb.append(", touCd = ");
        sb.append(touCd);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKana = ");
        sb.append(billKana);
        sb.append(", syozaiNm = ");
        sb.append(syozaiNm);
        sb.append(", syozaiKana = ");
        sb.append(syozaiKana);
        sb.append(", ido = ");
        sb.append(ido);
        sb.append(", keido = ");
        sb.append(keido);
        sb.append(", renrakuTel1 = ");
        sb.append(renrakuTel1);
        sb.append(", renrakuTel2 = ");
        sb.append(renrakuTel2);
        sb.append(", mainTel = ");
        sb.append(mainTel);
        sb.append(", setubiFlg = ");
        sb.append(setubiFlg);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", blkeitaiCd = ");
        sb.append(blkeitaiCd);
        sb.append(", hzBandCd = ");
        sb.append(hzBandCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnjghbCd = ");
        sb.append(sisnjghbCd);
        sb.append(", sisnjgbuCd = ");
        sb.append(sisnjgbuCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", hosykbnCd = ");
        sb.append(hosykbnCd);
        sb.append(", hosysyosaiCd = ");
        sb.append(hosysyosaiCd);
        sb.append(", kyksotigrpCd = ");
        sb.append(kyksotigrpCd);
        sb.append(", kyksotiCd = ");
        sb.append(kyksotiCd);
        sb.append(", denryokuId = ");
        sb.append(denryokuId);
        sb.append(", renPtnId1 = ");
        sb.append(renPtnId1);
        sb.append(", renPtnId2 = ");
        sb.append(renPtnId2);
        sb.append(", renPtnId3 = ");
        sb.append(renPtnId3);
        sb.append(", yobi1 = ");
        sb.append(yobi1);
        sb.append(", yobi2 = ");
        sb.append(yobi2);
        sb.append(", insertUid = ");
        sb.append(insertUid);
        sb.append(", insertDt = ");
        sb.append(insertDt);
        sb.append(", updateUid = ");
        sb.append(updateUid);
        sb.append(", updateDt = ");
        sb.append(updateDt);

        return sb.toString();
    }

}

/*
 * $Log: TwKikiBillBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
