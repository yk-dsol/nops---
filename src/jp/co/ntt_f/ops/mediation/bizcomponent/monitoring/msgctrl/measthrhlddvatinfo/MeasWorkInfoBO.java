package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.measthrhlddvatinfo;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測作業情報用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MeasWorkInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasWorkInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測端子番号です。
     */
    private short keisokuNo = NullValueConstants.SHORT_NULL;

    /**
     * 計測共通情報です。
     */
    private MeasCommonInfoSelectBO measCommonInfoBO;

    /**
     * 監視上限しきい値情報です。
     */
    private ThrhldInfoSelectBO knUpThrhldInfoBO;

    /**
     * 監視下限しきい値情報です。
     */
    private ThrhldInfoSelectBO knDnThrhldInfoBO;

    /**
     * 保全上限しきい値情報です。
     */
    private ThrhldInfoSelectBO hzUpThrhldInfoBO;

    /**
     * 保全下限しきい値情報です。
     */
    private ThrhldInfoSelectBO hzDnThrhldInfoBO;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasWorkInfoBO() {
        super();
    }

    /**
     * <p>[概 要] 計測端子番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子番号
     */
    public short getKeisokuNo() {
        return keisokuNo;
    }

    /**
     * <p>[概 要] 計測共通情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測共通情報
     */
    public MeasCommonInfoSelectBO getMeasCommonInfoBO() {
        return measCommonInfoBO;
    }

    /**
     * <p>[概 要] 監視上限しきい値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視上限しきい値情報
     */
    public ThrhldInfoSelectBO getKnUpThrhldInfoBO() {
        return knUpThrhldInfoBO;
    }

    /**
     * <p>[概 要] 監視下限しきい値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視下限しきい値情報
     */
    public ThrhldInfoSelectBO getKnDnThrhldInfoBO() {
        return knDnThrhldInfoBO;
    }

    /**
     * <p>[概 要] 保全上限しきい値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全上限しきい値情報
     */
    public ThrhldInfoSelectBO getHzUpThrhldInfoBO() {
        return hzUpThrhldInfoBO;
    }

    /**
     * <p>[概 要] 保全下限しきい値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保全下限しきい値情報
     */
    public ThrhldInfoSelectBO getHzDnThrhldInfoBO() {
        return hzDnThrhldInfoBO;
    }

    /**
     * <p>[概 要] 計測端子番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNo 計測端子番号
     */
    public void setKeisokuNo(short newKeisokuNo) {
        keisokuNo = newKeisokuNo;
    }

    /**
     * <p>[概 要] 計測共通情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasCommonInfoBO 計測共通情報
     */
    public void setMeasCommonInfoSelectBO(MeasCommonInfoSelectBO newMeasCommonInfoBO) {
        measCommonInfoBO = newMeasCommonInfoBO;
    }

    /**
     * <p>[概 要] 監視上限しきい値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnUpThrhldInfoBO 監視上限しきい値情報
     */
    public void setKnUpThrhldInfoBO(ThrhldInfoSelectBO newKnUpThrhldInfoBO) {
        knUpThrhldInfoBO = newKnUpThrhldInfoBO;
    }

    /**
     * <p>[概 要] 監視下限しきい値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKnDnThrhldInfoBO 監視下限しきい値情報
     */
    public void setKnDnThrhldInfoBO(ThrhldInfoSelectBO newKnDnThrhldInfoBO) {
        knDnThrhldInfoBO = newKnDnThrhldInfoBO;
    }

    /**
     * <p>[概 要] 保全上限しきい値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzUpThrhldInfoBO 保全上限しきい値情報
     */
    public void setHzUpThrhldInfoBO(ThrhldInfoSelectBO newHzUpThrhldInfoBO) {
        hzUpThrhldInfoBO = newHzUpThrhldInfoBO;
    }

    /**
     * <p>[概 要] 保全下限しきい値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHzDnThrhldInfoBO 保全下限しきい値情報
     */
    public void setHzDnThrhldInfoBO(ThrhldInfoSelectBO newHzDnThrhldInfoBO) {
        hzDnThrhldInfoBO = newHzDnThrhldInfoBO;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("keisokuNo = [");
        sb.append(keisokuNo);
        sb.append("],");
        sb.append("measCommonInfoBO = [");
        sb.append(measCommonInfoBO);
        sb.append("],");
        sb.append("knUpThrhldInfoBO = [");
        sb.append(knUpThrhldInfoBO);
        sb.append("],");
        sb.append("knDnThrhldInfoBO = [");
        sb.append(knDnThrhldInfoBO);
        sb.append("],");
        sb.append("hzUpThrhldInfoBO = [");
        sb.append(hzUpThrhldInfoBO);
        sb.append("],");
        sb.append("hzDnThrhldInfoBO = [");
        sb.append(hzDnThrhldInfoBO);
        sb.append("]");

        return sb.toString();
    }

}

/*
 * $Log: MeasWorkInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

