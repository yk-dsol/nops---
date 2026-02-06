package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.groundchg;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;


/**
 * <p>[概 要] 地気作業情報用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2008/01/11 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2008/01/11 李 哲換 v3_2-35 変更
 */
final class GroundWorkInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GroundWorkInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報情報（地気）です。
     */
    private GroundAlarmInfoBO groundAlarmInfoBO;

    /**
     * 警報情報（地気）（時間しきい値１）情報です。
     */
    private GroundAlarmInfoBO tm1GroundAlarmInfoBO;

    /**
     * 警報情報（地気）（時間しきい値２）情報です。
     */
    private GroundAlarmInfoBO tm2GroundAlarmInfoBO;

    /**
     * 地気端子番号です。
     */
    private short chikiTermNo = NullValueConstants.SHORT_NULL;

    /**
     * 時間しきい値１対象フラグです。
     */
    private int tm1Flg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値２対象フラグです。
     */
    private int tm2Flg = NullValueConstants.INT_NULL;;

    //v3_2-35 追加開始
    /**
     * 資産管理会社CD(ビル)です。
     */
    private short sisnkaiBillCd = NullValueConstants.SHORT_NULL;
     //v3_2-35 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GroundWorkInfoBO() {
        super();
    }

    /**
     * <p>[概 要] 警報情報（地気）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報（地気）
     */
    public GroundAlarmInfoBO getGroundAlarmInfoBO() {
        return groundAlarmInfoBO;
    }

    /**
     * <p>[概 要] 警報情報（地気）（時間しきい値１）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報（地気）（時間しきい値１）
     */
    public GroundAlarmInfoBO getTm1GroundAlarmInfoBO() {
        return tm1GroundAlarmInfoBO;
    }

    /**
     * <p>[概 要] 警報情報（地気）（時間しきい値２）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報（地気）（時間しきい値２）
     */
    public GroundAlarmInfoBO getTm2GroundAlarmInfoBO() {
        return tm2GroundAlarmInfoBO;
    }

    /**
     * <p>[概 要] 地気端子番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子番号
     */
    public short getChikiTermNo() {
        return chikiTermNo;
    }

    /**
     * <p>[概 要] 時間しきい値１対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１対象フラグ
     */
    public int getTm1Flg() {
        return tm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値２対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２対象フラグ
     */
    public int getTm2Flg() {
        return tm2Flg;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/08　v3_2-35 追加</p>
     * @return 資産管理会社CD(ビル)
    */
    public short getSisnkaiBillCd() {
          return sisnkaiBillCd;
    }

    /**
     * <p>[概 要] 警報情報（地気）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroundAlarmInfoBO 警報情報（地気）
     */
    public void setGroundAlarmInfoBO(GroundAlarmInfoBO newGroundAlarmInfoBO) {
        groundAlarmInfoBO = newGroundAlarmInfoBO;
    }

    /**
     * <p>[概 要] 警報情報（地気）（時間しきい値１）情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1GroundAlarmInfoBO 警報情報（地気）（時間しきい値１）情報
     */
    public void setTm1GroundAlarmInfoBO(GroundAlarmInfoBO newTm1GroundAlarmInfoBO) {
        tm1GroundAlarmInfoBO = newTm1GroundAlarmInfoBO;
    }

    /**
     * <p>[概 要] 警報情報（地気）（時間しきい値２）情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2GroundAlarmInfoBO 警報情報（地気）（時間しきい値２）情報
     */
    public void setTm2GroundAlarmInfoBO(GroundAlarmInfoBO newTm2GroundAlarmInfoBO) {
        tm2GroundAlarmInfoBO = newTm2GroundAlarmInfoBO;
    }

    /**
     * <p>[概 要] 地気端子番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiTermNo 地気端子番号
     */
    public void setChikiTermNo(short newChikiTermNo) {
        chikiTermNo = newChikiTermNo;
    }

    /**
     * <p>[概 要] 時間しきい値１対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Flg 時間しきい値１対象フラグ
     */
    public void setTm1Flg(int newTm1Flg) {
        tm1Flg = newTm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値２対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Flg 時間しきい値２対象フラグ
     */
    public void setTm2Flg(int newTm2Flg) {
        tm2Flg = newTm2Flg;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/08　v3_2-35 追加</p>
     * @param newSisnkaiBillCd 資産管理会社CD(ビル)
     */
    public void setSisnkaiBillCd(short newSisnkaiBillCd) {
          this.sisnkaiBillCd = newSisnkaiBillCd;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("groundAlarmInfoBO = [");
        sb.append(groundAlarmInfoBO);
        sb.append("],");
        sb.append("tm1GroundAlarmInfoBO = [");
        sb.append(tm1GroundAlarmInfoBO);
        sb.append("],");
        sb.append("tm2GroundAlarmInfoBO = [");
        sb.append(tm2GroundAlarmInfoBO);
        sb.append("]");
        sb.append("chikiTermNo = [");
        sb.append(chikiTermNo);
        sb.append("]");
        sb.append("tm1Flg = [");
        sb.append(tm1Flg);
        sb.append("]");
        sb.append("tm2Flg = [");
        sb.append(tm2Flg);
        sb.append("]");
        //v3_2-35 追加開始
        sb.append("SisnkaiBillCd = [");
        sb.append(sisnkaiBillCd);
        sb.append("]");
        //v3_2-35 追加終了
        return sb.toString();
    }

}

/*
 * $Log: GroundWorkInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

