package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.ServcntInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 試験結果検索結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class SystemAlarmTestRsltSrchRsltBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestRsltSrchRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サービスセンタ情報です。
     */
    private ServcntInfoBO servcntInfoBO = null;

    /**
     * 情報転送装置情報です。
     */
    private InfoTransEquipInfoBO infoTransEquipInfoBO = null;

    /**
     * 状態種別フラグです。
     */
    private int jyotaisbtFlg = NullValueConstants.INT_NULL;

    /**
     * 試験結果Ｍ系ＣＤです。
     */
    private int sikenkmCd = NullValueConstants.INT_NULL;

    /**
     * 試験結果Ｂ系ＣＤです。
     */
    private int sikenkbCd = NullValueConstants.INT_NULL;

    /**
     * エラーＣＤです。
     */
    private String errorCd;

    /**
     * 試験要求開始日時です。
     */
    private Timestamp sikenYokyuDt = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmTestRsltSrchRsltBO() {

    }


    /**
     * <p>[概 要] サービスセンタ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ情報
     */
    public ServcntInfoBO getServcntInfoBO() {

        return servcntInfoBO;
    }


    /**
     * <p>[概 要] サービスセンタ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServcntInfoBO サービスセンタ情報
     */
    public void setServcntInfoBO(ServcntInfoBO newServcntInfoBO) {

        servcntInfoBO = newServcntInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置情報
     */
    public InfoTransEquipInfoBO getInfoTransEquipInfoBO() {

        return infoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoBO 情報転送装置情報
     */
    public void setInfoTransEquipInfoBO(InfoTransEquipInfoBO newInfoTransEquipInfoBO) {

        infoTransEquipInfoBO = newInfoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 状態種別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態種別フラグ
     */
    public int getJyotaisbtFlg() {
        return jyotaisbtFlg;
    }


    /**
     * <p>[概 要] 状態種別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaisbtFlg 状態種別フラグ
     */
    public void setJyotaisbtFlg(int newJyotaisbtFlg) {
        jyotaisbtFlg = newJyotaisbtFlg;
    }


    /**
     * <p>[概 要] 試験結果Ｍ系ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果Ｍ系ＣＤ
     */
    public int getSikenkmCd() {
        return sikenkmCd;
    }


    /**
     * <p>[概 要] 試験結果Ｍ系ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkmCd 試験結果Ｍ系ＣＤ
     */
    public void setSikenkmCd(int newSikenkmCd) {
        sikenkmCd = newSikenkmCd;
    }


    /**
     * <p>[概 要] 試験結果Ｂ系ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果Ｂ系ＣＤ
     */
    public int getSikenkbCd() {
        return sikenkbCd;
    }


    /**
     * <p>[概 要] 試験結果Ｂ系ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkbCd 試験結果Ｂ系ＣＤ
     */
    public void setSikenkbCd(int newSikenkbCd) {
        sikenkbCd = newSikenkbCd;
    }


    /**
     * <p>[概 要] エラーＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーＣＤ
     */
    public String getErrorCd() {
        return errorCd;
    }


    /**
     * <p>[概 要] エラーＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーＣＤ
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }


    /**
     * <p>[概 要] 試験要求開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験要求開始日時
     */
    public Timestamp getSikenYokyuDt() {
        return sikenYokyuDt;
    }


    /**
     * <p>[概 要] 試験要求開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenYokyuDt 試験要求開始日時
     */
    public void setSikenYokyuDt(Timestamp newSikenYokyuDt) {
        sikenYokyuDt = newSikenYokyuDt;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("servcntInfoBO = ");
        sb.append(servcntInfoBO);
        sb.append(", infoTransEquipInfoBO = ");
        sb.append(infoTransEquipInfoBO);
        sb.append(", jyotaisbtFlg = ");
        sb.append(jyotaisbtFlg);
        sb.append(", sikenkmCd = ");
        sb.append(sikenkmCd);
        sb.append(", sikenkbCd = ");
        sb.append(sikenkbCd);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", sikenYokyuDt = ");
        sb.append(sikenYokyuDt);

        return sb.toString();
    }
}

/*
 * $Log: SystemAlarmTestRsltSrchRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */