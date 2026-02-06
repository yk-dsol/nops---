package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報条件受信情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MacroKeihjRecvBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihjRecvBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * マクロ警報ＩＤです。
     */
    private String macroKeihoId;

    /**
     *発生・復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報日時識別です。
     */
    private KeihodtSbt keihodtSbt = KeihodtSbt.NULL;

    /**
     * センタ接続装置ＩＤです。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * 情報転送装置ＩＤです。
     */
    private XferId xferId = XferId.NULL;

    /**
     * 警報ＩＤです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 登録日時です。
     */
    private Timestamp tourokuMdt;

    /**
     * 警報計測値グループＩＤです。
     */
    private long keisokuGid = NullValueConstants.LONG_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroKeihjRecvBO() {
        super();
    }

    /**
     * <p>[概 要] マクロ警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報ＩＤ
     */
    public String getMacroKeihoId() {
        return macroKeihoId;
    }

    /**
     * <p>[概 要] マクロ警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroKeihoId マクロ警報ＩＤ
     */
    public void setMacroKeihoId(String newMacroKeihoId) {
        macroKeihoId = newMacroKeihoId;
    }

    /**
     * <p>[概 要] 発生復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {
        heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public KeihodtSbt getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(KeihodtSbt newKeihodtSbt) {
        keihodtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(CenterDivId newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public XferId getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(XferId newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ＩＤ
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 登録日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録日時
     */
    public Timestamp getTourokuMdt() {
        return tourokuMdt;
    }

    /**
     * <p>[概 要] 登録日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTourokuMdt 登録日時
     */
    public void setTourokuMdt(Timestamp newTourokuMdt) {
        tourokuMdt = newTourokuMdt;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループＩＤ
     */
    public long getKeisokuGid() {
        return keisokuGid;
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
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("macroKeihoId = ");
        sb.append(macroKeihoId);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", keihodtSbt = ");
        sb.append(keihodtSbt);
        sb.append(", centerDivId; = ");
        sb.append(centerDivId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", tourokuMdt = ");
        sb.append(tourokuMdt);
        sb.append(", keisokuGid = ");
        sb.append(keisokuGid);

        return sb.toString();
    }

}

/*
 * $Log: MacroKeihjRecvBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
