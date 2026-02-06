package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報履歴情報取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 */
public final class KeihorInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置 ID です。
     */
    private String xferId = null;

    /**
     * 簡易REID です。
     */
    private String kanniReId = null;

    /**
     * 検索範囲日時です。
     */
    private String srchRangeDate = null;

    /**
     * 発生・復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 発生・復旧日時です。
     */
    private Timestamp khafuDt = null;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihorInfoGetBO() {
    }

    /**
     * <p>[概 要] 情報転送装置 ID を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置 ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置 ID
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 簡易REID を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易REID
     */
    public String getKanniReId() {
        return kanniReId;
    }

    /**
     * <p>[概 要] 簡易REID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniReId 簡易REID
     */
    public void setKanniReId(String newKanniReId) {
        kanniReId = newKanniReId;
    }

    /**
     * <p>[概 要] 検索範囲日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索範囲日時
     */
    public String getSrchRangeDate() {
        return srchRangeDate;
    }

    /**
     * <p>[概 要] 検索範囲日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrchRangeDate 検索範囲日時
     */
    public void setSrchRangeDate(String newSrchRangeDate) {
        srchRangeDate = newSrchRangeDate;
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
        heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧日時
     */
    public Timestamp getKhafuDt() {
        return khafuDt;
    }

    /**
     * <p>[概 要] 発生・復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKhafuDt 発生・復旧日時
     */
    public void setKhafuDt(Timestamp newKhafuDt) {
        khafuDt = newKhafuDt;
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
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {
        keihodtSbt = newKeihodtSbt;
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
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 情報転送装置 ID
        sb.append("xferId = ");
        sb.append(xferId);
        // 簡易RE ID
        sb.append(", kanniReId = ");
        sb.append(kanniReId);
        // 検索範囲日時
        sb.append(", srchRangeDate = ");
        sb.append(srchRangeDate);
        // 発生・復旧フラグ
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        // 発生・復旧日時
        sb.append(", khafuDt = ");
        sb.append(khafuDt);
        // 警報日時識別
        sb.append(", keihodtSbt = ");
        sb.append(keihodtSbt);
        // 警報種別名称
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);

        return sb.toString();
    }
}

/*
 * $Log: KeihorInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
