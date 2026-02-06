package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// v3_1-56 追加行
import jp.co.ntt_f.ops.common.constants.OBLineFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 情報転送装置情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56,v3_2-365 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2007/11/08 原口 雅則 v3_1-56,v3_2-365 変更
 */
public final class InfoTransEquipInfoBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置ＩＤです。
     */
    private String xferId;

    /**
     * 情報転送装置履歴ＩＤです。
     */
    private long xferRid = NullValueConstants.LONG_NULL;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * ビル履歴ＩＤです。
     */
    private long billRid = NullValueConstants.LONG_NULL;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル読み仮名名称です。
     */
    private String billKnm;

    /**
     * ビルランクＣＤです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビルランク記号です。
     */
    private String blrankNm;

    /**
     * 資産管理会社ＣＤ（ビル）です。
     */
    private int sisnkaiBiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社履歴ＩＤ（ビル）です。
     */
    private long sisnkaiBiRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 機器品名ＣＤです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 情報転送装置名称（共有）です。
     */
    private String xferCnm;

    /**
     * 情報転送装置名称（個別）です。
     */
    private String xferKnm;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社ＣＤ（装置）です。
     */
    private int sisnkaiSoCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社履歴ＩＤ（装置）です。
     */
    private long sisnkaiSoRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理事業所ＣＤです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所履歴ＩＤです。
     */
    private long sisnjgshRid = NullValueConstants.LONG_NULL;

    // v3_1-56 追加開始
    /**
     * 簡易ＲＥＩＤです。
     */
    private String kanniReId = null;

    /**
     * 旧Ｂ系接続有無です。
     */
    private int obLineFlg = NullValueConstants.INT_NULL;

    /**
     * ＲＥ種別ＣＤです。
     */
    private int resbtCd = NullValueConstants.INT_NULL;
    // v3_1-56 追加終了

    // v3_2-365 追加開始
    /**
     * 特異情報ＩＤ（県域）です。
     */
    private long tokuiIdEigyo = NullValueConstants.LONG_NULL;

    /**
     * 特異情報ＩＤ（サービスセンタ）です。
     */
    private long tokuiIdSc = NullValueConstants.LONG_NULL;

    /**
     * 特異情報ＩＤ（ビル）です。
     */
    private long tokuiIdBill = NullValueConstants.LONG_NULL;

    /**
     * 特異情報ＩＤ（情報転送装置）です。
     */
    private long tokuiIdXfer = NullValueConstants.LONG_NULL;

    /**
     * 特異情報ＩＤ（ＳＩＲＵ）です。
     */
    private long tokuiIdSiru = NullValueConstants.LONG_NULL;

    /**
     * 特異情報フラグ（ビル）です。
     */
    private int tokuiInfoFlgBill = NullValueConstants.INT_NULL;

    /**
     * 特異情報フラグ（情報転送装置）です。
     */
    private int tokuiInfoFlgXfer = NullValueConstants.INT_NULL;

    /**
     * 特異情報フラグ（ＳＩＲＵ）です。
     */
    private int tokuiInfoFlgSiru = NullValueConstants.INT_NULL;
    // v3_2-365 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InfoTransEquipInfoBO() {

    }


    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getXferId() {
        return xferId;
    }


    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }


    /**
     * <p>[概 要] 情報転送装置履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置履歴ＩＤ
     */
    public long getXferRid() {
        return xferRid;
    }


    /**
     * <p>[概 要] 情報転送装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferRid 情報転送装置履歴ＩＤ
     */
    public void setXferRid(long newXferRid) {
        xferRid = newXferRid;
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
     * <p>[概 要] ビル履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ＩＤ
     */
    public long getBillRid() {
        return billRid;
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
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }


    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }


    /**
     * <p>[概 要] ビル読み仮名名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名名称
     */
    public String getBillKnm() {
        return billKnm;
    }


    /**
     * <p>[概 要] ビル読み仮名名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名名称
     */
    public void setBillKnm(String newBillKnm) {
        billKnm = newBillKnm;
    }


    /**
     * <p>[概 要] ビルランクＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public int getBlrankCd() {
        return blrankCd;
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
     * <p>[概 要] ビルランク記号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    public String getBlrankNm() {
        return blrankNm;
    }


    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankNm ビルランク記号
     */
    public void setBlrankNm(String newBlrankNm) {
        blrankNm = newBlrankNm;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（ビル）
     */
    public int getSisnkaiBiCd() {
        return sisnkaiBiCd;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBiCd 資産管理会社ＣＤ（ビル）
     */
    public void setSisnkaiBiCd(int newSisnkaiBiCd) {
        sisnkaiBiCd = newSisnkaiBiCd;
    }


    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ（ビル）
     */
    public long getSisnkaiBiRid() {
        return sisnkaiBiRid;
    }


    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBiRid 資産管理会社履歴ＩＤ（ビル）
     */
    public void setSisnkaiBiRid(long newSisnkaiBiRid) {
        sisnkaiBiRid = newSisnkaiBiRid;
    }


    /**
     * <p>[概 要] 資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnkaiNm() {
        return sisnkaiNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        sisnkaiNm = newSisnkaiNm;
    }


    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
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
     * <p>[概 要] 機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public long getKikiCd() {
        return kikiCd;
    }


    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名ＣＤ
     */
    public void setKikiCd(long newKikiCd) {
        kikiCd = newKikiCd;
    }


    /**
     * <p>[概 要] 情報転送装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置名称（共有）
     */
    public String getXferCnm() {
        return xferCnm;
    }


    /**
     * <p>[概 要] 情報転送装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferCnm 情報転送装置名称（共有）
     */
    public void setXferCnm(String newXferCnm) {
        xferCnm = newXferCnm;
    }


    /**
     * <p>[概 要] 情報転送装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置名称（個別）
     */
    public String getXferKnm() {
        return xferKnm;
    }


    /**
     * <p>[概 要] 情報転送装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferKnm 情報転送装置名称（個別）
     */
    public void setXferKnm(String newXferKnm) {
        xferKnm = newXferKnm;
    }


    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }


    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（装置）
     */
    public int getSisnkaiSoCd() {
        return sisnkaiSoCd;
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
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ（装置）
     */
    public long getSisnkaiSoRid() {
        return sisnkaiSoRid;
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
     * <p>[概 要] 資産管理事業所履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ＩＤ
     */
    public long getSisnjgshRid() {
        return sisnjgshRid;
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
     * <p>[概 要] 簡易ＲＥＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return kanniReId 簡易ＲＥＩＤ
     */
    public String getKanniReId() {
        return kanniReId;
    }

    /**
     * <p>[概 要] 簡易ＲＥＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newKanniReId 簡易ＲＥＩＤ
     */
    public void setKanniReId(String newKanniReId) {
        kanniReId = newKanniReId;
    }

    /**
     * <p>[概 要] 旧Ｂ系接続有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return obLineFlg 旧Ｂ系接続有無
     */
    public int getObLineFlg() {
        return obLineFlg;
    }

    /**
     * <p>[概 要] 旧Ｂ系接続有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newObLineFlg 旧Ｂ系接続有無
     */
    public void setObLineFlg(int newObLineFlg) {
        obLineFlg = newObLineFlg;
    }

    /**
     * <p>[概 要] ＲＥ種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return ＲＥ種別ＣＤ
     */
    public int getResbtCd() {
        return resbtCd;
    }

    /**
     * <p>[概 要] ＲＥ種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newResbtCd ＲＥ種別ＣＤ
     */
    public void setResbtCd(int newResbtCd) {
        resbtCd = newResbtCd;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（県域）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報ＩＤ（県域）
     */
    public long getTokuiIdEigyo() {
        return tokuiIdEigyo;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（県域）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @param newTokuiIdEigyo 特異情報ＩＤ（県域）
     */
    public void setTokuiIdEigyo(long newTokuiIdEigyo) {
        tokuiIdEigyo = newTokuiIdEigyo;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（サービスセンタ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報ＩＤ（サービスセンタ）
     */
    public long getTokuiIdSc() {
        return tokuiIdSc;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（サービスセンタ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @param newTokuiIdSc 特異情報ＩＤ（サービスセンタ）
     */
    public void setTokuiIdSc(long newTokuiIdSc) {
        tokuiIdSc = newTokuiIdSc;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（ビル）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報ＩＤ（ビル）
     */
    public long getTokuiIdBill() {
        return tokuiIdBill;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @param newTokuiIdBill 特異情報ＩＤ（ビル）
     */
    public void setTokuiIdBill(long newTokuiIdBill) {
        tokuiIdBill = newTokuiIdBill;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（情報転送装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報ＩＤ（情報転送装置）
     */
    public long getTokuiIdXfer() {
        return tokuiIdXfer;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（情報転送装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @param newTokuiIdXfer 特異情報ＩＤ（情報転送装置）
     */
    public void setTokuiIdXfer(long newTokuiIdXfer) {
        tokuiIdXfer = newTokuiIdXfer;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（ＳＩＲＵ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報ＩＤ（ＳＩＲＵ）
     */
    public long getTokuiIdSiru() {
        return tokuiIdSiru;
    }

    /**
     * <p>[概 要] 特異情報ＩＤ（ＳＩＲＵ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @param newTokuiIdSiru 特異情報ＩＤ（ＳＩＲＵ）
     */
    public void setTokuiIdSiru(long newTokuiIdSiru) {
        tokuiIdSiru = newTokuiIdSiru;
    }

    /**
     * <p>[概 要] 特異情報フラグ（ビル）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報フラグ（ビル）
     */
    public int getTokuiInfoFlgBill() {
        return tokuiInfoFlgBill;
    }

    /**
     * <p>[概 要] 特異情報フラグ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @param newTokuiInfoFlgBill 特異情報フラグ（ビル）
     */
    public void setTokuiInfoFlgBill(int newTokuiInfoFlgBill) {
        tokuiInfoFlgBill = newTokuiInfoFlgBill;
    }

    /**
     * <p>[概 要] 特異情報フラグ（情報転送装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報フラグ（情報転送装置）
     */
    public int getTokuiInfoFlgXfer() {
        return tokuiInfoFlgXfer;
    }

    /**
     * <p>[概 要] 特異情報フラグ（情報転送装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @param newTokuiInfoFlgXfer 特異情報フラグ（情報転送装置）
     */
    public void setTokuiInfoFlgXfer(int newTokuiInfoFlgXfer) {
        tokuiInfoFlgXfer = newTokuiInfoFlgXfer;
    }

    /**
     * <p>[概 要] 特異情報フラグ（ＳＩＲＵ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報フラグ（ＳＩＲＵ）
     */
    public int getTokuiInfoFlgSiru() {
        return tokuiInfoFlgSiru;
    }

    /**
     * <p>[概 要] 特異情報フラグ（ＳＩＲＵ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @param newTokuiInfoFlgSiru 特異情報フラグ（ＳＩＲＵ）
     */
    public void setTokuiInfoFlgSiru(int newTokuiInfoFlgSiru) {
        tokuiInfoFlgSiru = newTokuiInfoFlgSiru;
    }

    /**
     * <p>[概 要] Ｂ系種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return Ｂ系種別
     */
    public String getBkeiSbt() {

        if (kanniReId != null && !"".equals(kanniReId.trim())) {
            return "SIRU";
        }
        if (obLineFlg == OBLineFlgConstants.FLAG_ON) {
            return "TBSE-B";
        }
        return "－";
    }

    /**
     * <p>[概 要] システム警報試験対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return システム警報試験対象なら true システム警報試験対象外なら false
     */
    public boolean isSystemAlarmTestTargetFlg() {

        return (resbtCd != NullValueConstants.INT_NULL)
        && (((kanniReId != null) && !"".equals(kanniReId.trim()))
        || (obLineFlg == OBLineFlgConstants.FLAG_ON));
    }

    /**
     * <p>[概 要] 特異情報フラグ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報有りの場合 true 特異情報無しの場合 false
     */
    public boolean isTokuiInfoBill() {
        return ((tokuiIdEigyo != NullValueConstants.LONG_NULL)
                || (tokuiIdSc != NullValueConstants.LONG_NULL)
                || (tokuiIdBill != NullValueConstants.LONG_NULL));
    }

    /**
     * <p>[概 要] 特異情報フラグ（情報転送装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報有りの場合 true 特異情報無しの場合 false
     */
    public boolean isTokuiInfoXfer() {
        return (tokuiIdXfer != NullValueConstants.LONG_NULL);
    }

    /**
     * <p>[概 要] 特異情報フラグ（ＳＩＲＵ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @return 特異情報有りの場合 true 特異情報無しの場合 false
     */
    public boolean isTokuiInfoSiru() {
        return (tokuiIdSiru != NullValueConstants.LONG_NULL);
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("[xferId = ");
        sb.append(xferId);
        sb.append(", xferRid = ");
        sb.append(xferRid);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billRid = ");
        sb.append(billRid);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKnm = ");
        sb.append(billKnm);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", blrankNm = ");
        sb.append(blrankNm);
        sb.append(", sisnkaiBiCd = ");
        sb.append(sisnkaiBiCd);
        sb.append(", sisnkaiBiRid = ");
        sb.append(sisnkaiBiRid);
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", xferCnm = ");
        sb.append(xferCnm);
        sb.append(", xferKnm = ");
        sb.append(xferKnm);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sisnkaiSoCd = ");
        sb.append(sisnkaiSoCd);
        sb.append(", sisnkaiSoRid = ");
        sb.append(sisnkaiSoRid);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshRid = ");
        sb.append(sisnjgshRid);
        // v3_1-56 追加開始
        sb.append(", kanniReId = ");
        sb.append(kanniReId);
        sb.append(", obLineFlg = ");
        sb.append(obLineFlg);
        sb.append(", resbtCd = ");
        sb.append(resbtCd);
        // v3_1-56 追加終了
        // v3_2-365 追加開始
        sb.append(", tokuiIdEigyo = ");
        sb.append(tokuiIdEigyo);
        sb.append(", tokuiIdSc = ");
        sb.append(tokuiIdSc);
        sb.append(", tokuiIdBill = ");
        sb.append(tokuiIdBill);
        sb.append(", tokuiIdXfer = ");
        sb.append(tokuiIdXfer);
        sb.append(", tokuiIdSiru = ");
        sb.append(tokuiIdSiru);
        sb.append(", tokuiInfoFlgBill = ");
        sb.append(tokuiInfoFlgBill);
        sb.append(", tokuiInfoFlgXfer = ");
        sb.append(tokuiInfoFlgXfer);
        sb.append(", tokuiInfoFlgSiru = ");
        sb.append(tokuiInfoFlgSiru);
        // v3_2-365 追加終了
        sb.append("]");

        return sb.toString();

    }

}

/*
 * $Log: InfoTransEquipInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */