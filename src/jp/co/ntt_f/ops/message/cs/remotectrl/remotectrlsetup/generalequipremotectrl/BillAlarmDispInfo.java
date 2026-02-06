package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル警報表示情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2007/01/30 v2_2-15 変更</p>
 * <p>[履 歴] 2008/09/03 故障管理ID:0000529 対応</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2007/01/30 服部 俊平 v2_2-15 変更
 * @author 2008/09/03 原口 雅則 故障管理ID:0000529 対応
 */
public final class BillAlarmDispInfo implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillAlarmDispInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 発生/復旧区分（復旧）を示します。
     */
    public static final String HEHUKBN_HU = "復旧";

    /**
     * 発生/復旧区分（発生）を示します。
     */
    public static final String HEHUKBN_HE = "発生";

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 監視装置名称(共有)です。
     */
    private String sotNm1 = null;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2 = null;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNm = null;

    /**
     * 警報発生/復旧日時です。
     */
    private String khafuDt = null;

    /**
     * 発生/復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 発生/復旧区分です。
     */
    private String heHuKbn = null;

    /**
     * 機器品名ＣＤです。
     */
    // 故障管理ID:0000529 修正行
    //private int kikiCd = NullValueConstants.INT_NULL;
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社ＣＤです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm = null;

    /**
     * 共有フラグ名称です。
     */
    private String commonFlgNm = null;

    //v2_2-15 追加開始
    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;
    //v2_2-15 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BillAlarmDispInfo() {

    }


    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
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
     * <p>[概 要] 監視装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(共有)
     */
    public String getSotNm1() {

        return sotNm1;
    }


    /**
     * <p>[概 要] 監視装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称(共有)
     */
    public void setSotNm1(String newSotNm1) {

        sotNm1 = newSotNm1;
    }


    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {

        return sotNm2;
    }


    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {

        sotNm2 = newSotNm2;
    }


    /**
     * <p>[概 要] 監視装置IDを返します。</p>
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

        sotiId = newSotiId;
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
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {

        return keihousbtCd;
    }


    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {

        keihousbtCd = newKeihousbtCd;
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
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {

        return taioubunruiCd;
    }


    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {

        taioubunruiCd = newTaioubunruiCd;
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
     * <p>[概 要] 警報内容CDを返します。</p>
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

        keihouCd = newKeihouCd;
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
     * <p>[概 要] 警報発生/復旧日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生/復旧日時
     */
    public String getKhafuDt() {

        return khafuDt;
    }


    /**
     * <p>[概 要] 警報発生/復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKhafuDt 警報発生/復旧日時
     */
    public void setKhafuDt(String newKhafuDt) {

        khafuDt = newKhafuDt;
    }


    /**
     * <p>[概 要] 発生/復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生/復旧フラグ
     */
    public int getHeHuFlg() {

        return heHuFlg;
    }


    /**
     * <p>[概 要] 発生/復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生/復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {

        heHuFlg = newHeHuFlg;
    }


    /**
     * <p>[概 要] 発生/復旧区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生/復旧区分
     */
    public String getHeHuKbn() {

        return heHuKbn;
    }


    /**
     * <p>[概 要] 発生/復旧区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuKbn 発生/復旧区分
     */
    public void setHeHuKbn(String newHeHuKbn) {

        heHuKbn = newHeHuKbn;
    }


    /**
     * <p>[概 要] 機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    // 故障管理ID:0000529 修正行
    //public int getKikiCd() {
    public long getKikiCd() {

        return kikiCd;
    }


    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名ＣＤ
     */
    // 故障管理ID:0000529 修正行
    //public void setKikiCd(int newKikiCd) {
    public void setKikiCd(long newKikiCd) {

        kikiCd = newKikiCd;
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
     * <p>[概 要] 資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public int getSisnkaiCd() {

        return sisnkaiCd;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    public void setSisnkaiCd(int newSisnkaiCd) {

        sisnkaiCd = newSisnkaiCd;
    }


    /**
     * <p>[概 要] 共有フラグ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ名称
     */
    public String getCommonFlgNm() {

        return commonFlgNm;
    }


    /**
     * <p>[概 要] 共有フラグ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommonFlgNm 共有フラグ名称
     */
    public void setCommonFlgNm(String newCommonFlgNm) {

        commonFlgNm = newCommonFlgNm;
    }


    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/30 v2_2-15 追加</p>
     * @return 警報日時識別
     */
    public int getKeihodtSbt() {

        return keihodtSbt;
    }


    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/30 v2_2-15 追加</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {

        keihodtSbt = newKeihodtSbt;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();
        sb.append("floorCd[" + index + "] = ");
        sb.append(floorCd);
        sb.append(", floorNm[" + index + "] = ");
        sb.append(floorNm);
        sb.append(", sotNm1[" + index + "] = ");
        sb.append(sotNm1);
        sb.append(", sotNm2[" + index + "] = ");
        sb.append(sotNm2);
        sb.append(", sotiId[" + index + "] = ");
        sb.append(sotiId);
        sb.append(", goki[" + index + "] = ");
        sb.append(goki);
        sb.append(", keihousbtCd[" + index + "] = ");
        sb.append(keihousbtCd);
        sb.append(", keihousbtNm[" + index + "] = ");
        sb.append(keihousbtNm);
        sb.append(", taioubunruiCd[" + index + "] = ");
        sb.append(taioubunruiCd);
        sb.append(", taioubunruiNm[" + index + "] = ");
        sb.append(taioubunruiNm);
        sb.append(", keihouCd[" + index + "] = ");
        sb.append(keihouCd);
        sb.append(", keihouNm[" + index + "] = ");
        sb.append(keihouNm);
        sb.append(", khafuDt[" + index + "] = ");
        sb.append(khafuDt);
        sb.append(", heHuFlg[" + index + "] = ");
        sb.append(heHuFlg);
        sb.append(", heHuKbn[" + index + "] = ");
        sb.append(heHuKbn);
        sb.append(", kikiCd[" + index + "] = ");
        sb.append(kikiCd);
        sb.append(", sisnkaiCd[" + index + "] = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnkaiNm[" + index + "] = ");
        sb.append(sisnkaiNm);
        sb.append(", commonFlgNm[" + index + "] = ");
        sb.append(commonFlgNm);
        //v2_2-15 追加開始
        sb.append(", keihodtSbt[" + index + "] = ");
        sb.append(keihodtSbt);
        //v2_2-15 追加終了
        return sb.toString();
    }

}

/*
 * $Log: BillAlarmDispInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

