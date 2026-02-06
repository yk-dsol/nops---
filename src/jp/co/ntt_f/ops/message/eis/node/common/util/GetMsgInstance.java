package jp.co.ntt_f.ops.message.eis.node.common.util;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.node.group.BkupREAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MURECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.RECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.SubstrtTrblAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.UNITCommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;

/**
 * <p>[概 要] 電文種別を元に該当する警報情報グループのインスタンスを生成します。
 *            該当するオブジェクトのインスタンスの判定を行います。<br>
 *            通信サーバより電文受信時、リスト内に複数の種類の電文オブジェクトが格納されていた場合に
 *            使用されます。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class GetMsgInstance {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetMsgInstance.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private GetMsgInstance() {
    }

    /**
     * <p>[概 要] GroundAlarmInfoGroupBO(警報情報(地気))であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     * @return GroundAlarmInfoGroupBO(警報情報(地気))なら true、そうでなければ false
     */
    public static final boolean isGroundAlarmInfo(MsgKind msgKind) {
        return msgKind.isGroundInit()
            || msgKind.isGroundChg()
            || msgKind.isSnmpGroundChg()
            || msgKind.isSnmpTrap()
            || msgKind.isTimeThrhld()
            || msgKind.isMacroKeiho();
    }

    /**
     * <p>[概 要] MeasAlarmInfoGroupBO(警報情報(計測))であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     * @return MeasAlarmInfoGroupBO(警報情報(計測))なら true、そうでなければ false
     */
    public static final boolean isMeasAlarmInfo(MsgKind msgKind) {
        return msgKind.isMeasInit()
            || msgKind.isMeasChg()
            || msgKind.isSnmpMeasChg();
    }

    /**
     * <p>[概 要] MURECommAlarmInfoBO(警報情報(MURE通信異常))であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     * @return MURECommAlarmInfoBO(警報情報(MURE通信異常))なら true、そうでなければ false
     */
    public static final boolean isMURECommAlarmInfo(MsgKind msgKind) {
        return msgKind.isMureComm();
    }

    /**
     * <p>[概 要] RECommAlarmInfoBO(警報情報(RE通信異常))であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     * @return RECommAlarmInfoBO(警報情報(RE通信異常))なら true、そうでなければ false
     */
    public static final boolean isRECommAlarmInfo(MsgKind msgKind) {
        return msgKind.isREComm()
            || msgKind.isRegulation();
    }

    /**
     * <p>[概 要] UNITCommAlarmInfoBO(警報情報(UNIT通信異常))であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     * @return UNITCommAlarmInfoBO(警報情報(UNIT通信異常))なら true、そうでなければ false
     */
    public static final boolean isUNITCommAlarmInfo(MsgKind msgKind) {
        return msgKind.isUnitComm();
    }

    /**
     * <p>[概 要] SubstrtTrblAlarmInfoBO(警報情報(基板異常))であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     * @return SubstrtTrblAlarmInfoBO(警報情報(基板異常))なら true、そうでなければ false
     */
    public static final boolean isSubstrtTrblAlarmInfo(MsgKind msgKind) {
        return msgKind.isSubstrtTrbl();
    }

    /**
     * <p>[概 要] BkupREAlarmInfoBO(警報情報(簡易ＲＥ))であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     * @return BkupREAlarmInfoBO(警報情報(簡易ＲＥ))なら true、そうでなければ false
     */
    public static final boolean isBkupREAlarmInfo(MsgKind msgKind) {
        return msgKind.isBkupREGroundChg();
    }

    /**
     * <p>[概 要] 電文種別に対応する警報情報のインスタンスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     * @return AbstractCompositeItem 警報情報
     * @throws IllegalArgumentException 電文種別が不正の場合
     */
    public static final AbstractCompositeItem getInstance(MsgKind msgKind) {

        AbstractCompositeItem items;

        // GroundAlarmInfoGroupBO(警報情報(地気))を返す。
        if (isGroundAlarmInfo(msgKind)) {
            items = new GroundAlarmInfoBO();

        // MeasAlarmInfoGroupBO(警報情報(計測))を返す。
        } else if (isMeasAlarmInfo(msgKind)) {
            items = new MeasAlarmInfoBO();

        // MURECommAlarmInfoBO(警報情報(MURE通信異常))を返す。
        } else if (isMURECommAlarmInfo(msgKind)) {
            items = new MURECommAlarmInfoBO();

        // RECommAlarmInfoBO(警報情報(RE通信異常))を返す。
        } else if (isRECommAlarmInfo(msgKind)) {
            items = new RECommAlarmInfoBO();

        // UNITCommAlarmInfoBO(警報情報(UNIT通信異常))を返す。
        } else if (isUNITCommAlarmInfo(msgKind)) {
            items = new UNITCommAlarmInfoBO();

        // SubstrtTrblAlarmInfoBO(警報情報(基板異常))を返す。
        } else if (isSubstrtTrblAlarmInfo(msgKind)) {
            items = new SubstrtTrblAlarmInfoBO();

        // BkupREAlarmInfoBO(警報情報(簡易ＲＥ))を返す。
        } else if (isBkupREAlarmInfo(msgKind)) {
            items = new BkupREAlarmInfoBO();

        } else {
            // 対象の警報情報が見つからなかった場合。
            throw new IllegalArgumentException("Invalid : msgKind = " + msgKind.getValue());
        }

        return items;
    }

}

/*
 * $Log: GetMsgInstance.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
