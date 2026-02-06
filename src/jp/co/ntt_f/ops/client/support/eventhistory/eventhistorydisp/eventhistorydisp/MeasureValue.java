package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistoryTimeSikiGetBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventMeasValInfoGetBO;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryDispFormat;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SetteisbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 計測値を編集するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - なし。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/09 CWK2-0153FC 対応。</p>
 *            2007/01/11 v2_2-28 変更
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦 初版
 * @author 2006/06/09 山口 優 CWK2-0153FC 計測値表示バグ対応
 * @author 2006/01/11 松島 寿
 */
public final class MeasureValue {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasureValue.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 文字列計測不能の定数です。
     */
    private static final String STR_MEASIMPO = "計測不能";

    /**
     * 文字列計測値異常の定数です。
     */
    private static final String STR_MEASVALUETRBL = "計測値異常";

    /**
     * 文字列検出値の定数です。
     */
    private static final String STR_DETECTVALUE = "検出値";

    /**
     * 時間単位の定数です。
     */
    private static final String UNITTIME = "H";

    /**
     * 定数０です。
     */
    private static final int ZERO = 0;

    /**
     * 値無しの定数です。
     */
    private static final int NOVALUE = 0;

    /**
     * 負(-)を示す定数です。
     */
    private static final String FLG_MINUS = "-";

    // v2_2-28 追加開始
    /**
     * 設定値状態識別がデータ作成中です。
     */
    private static final int SETTEI_JYOTAI_SAKUSEICHU = 1;

    /**
     * 設定値状態識別が設定値解除です。
     */
    private static final int SETTEI_JYOTAI_KAIJO = 2;
    // v2_2-28 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MeasureValue() { }

    /**
     * <p>[概 要] 計測値のデータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measValueDistingCd   設定値識別ＣＤ
     * @param measValueDistingName 設定値識別名称
     * @param alarmDistingCd       警報識別ＣＤ
     * @param measContent          計測内容
     * @return measContentDisp     編集した計測内容
     */
    public static String measureContent(int measValueDistingCd, String measValueDistingName,
            int alarmDistingCd, String measContent) {
        String measValueDisp = new String();
        //設定値
        if (alarmDistingCd == KeihoSibtCdConstants.MEAS_THRESHOLD
            || alarmDistingCd == KeihoSibtCdConstants.TIME_THRESHOLD) {
            //検出値（値無し）
            if (measValueDistingCd == NOVALUE) {
                measValueDisp = STR_DETECTVALUE;
            //設定値１、設定値２、設定値（上限）、設定値（下限）
            } else if (measValueDistingCd ==  SetteisbtCdConstants.SET_1
                    || measValueDistingCd == SetteisbtCdConstants.SET_2
                    || measValueDistingCd == SetteisbtCdConstants.SET_MAX
                    || measValueDistingCd == SetteisbtCdConstants.SET_MIN) {
                measValueDisp = measValueDistingName;
            }
        //計測値
        } else {
            measValueDisp = measContent;
        }
        return measValueDisp;
    }

    /**
     * <p>[概 要] 計測内容のデータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measValueErrorCd   計測値エラーコード
     * @param equipIFKind        設備Ｉ／Ｆ種別
     * @param poleMark           極性記号
     * @param measValue          計測値
     * @param unit               単位
     * @return measValueDisp     編集した計測値
     */
    public static String measureValue(int measValueErrorCd, int equipIFKind,
            String poleMark, BigDecimal measValue, String unit) {
        StringBuffer measValueDisp = new StringBuffer();

        //計測不能
        if (measValueErrorCd == KeisokuErrCdConstants.MEASUREMENT_BAD) {
            measValueDisp.append(STR_MEASIMPO);
        //計測値異常
        } else if (measValueErrorCd == KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE) {
            measValueDisp.append(STR_MEASVALUETRBL);
        } else {
            //極性(－)
            if (poleMark.equals(FLG_MINUS)) {
                measValueDisp.append(FLG_MINUS);
            }
            //時間
            if (unit.equals(UNITTIME)) {
                int hour = (measValue.intValue()) / 60;
                String minuts = new DecimalFormat("00").format((measValue.intValue()) % 60);
                measValueDisp.append(hour).append(":").append(minuts);
            //時間以外
            } else {
                //MURE/IMRE
                if (equipIFKind != SotiIfCdConstants.SNMP) {
                    measValueDisp.append(new DecimalFormat("0.000").format(measValue));
                //SNMP
                } else {
                    measValueDisp.append(measValue);
                }
            }
        }
        return measValueDisp.toString();
    }

    /**
     * <p>[概 要] 計測値を画面用表示にして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measContentDisp  計測内容
     * @param measValueDisp    計測値
     * @param unit             単位
     * @return measValueDisp   編集した計測値
     */
    public static String dispMeasValue(String measContentDisp, String measValueDisp, String unit) {

        int iValLen = 9;
        StringBuffer dispMeasValue = new StringBuffer();

        // 表示形式を設定
        if (STR_MEASIMPO.equals(measValueDisp) || STR_MEASVALUETRBL.equals(measValueDisp)) {
            dispMeasValue.append(StringUtil.rightPadding(measContentDisp, " ", 16)).append(":")
                            .append(StringUtil.leftPadding(measValueDisp, " ", iValLen));
        } else {
            dispMeasValue.append(StringUtil.rightPadding(measContentDisp, " ", 16)).append(":")
                            .append(StringUtil.leftPadding(measValueDisp, " ", iValLen)).append(" ").append(unit);
        }
        return dispMeasValue.toString();
    }

    /**
     * <p>[概 要] 計測値に単位を付加して固定長で返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measValueDisp    計測値
     * @param unit             単位
     * @return unitAddition    単位を付加した計測値
     */
    public static String unitAddition(String measValueDisp, String unit) {
        String unitAddition = new String();
        final int bitValue = 10;
        if (STR_MEASIMPO.equals(measValueDisp) || STR_MEASVALUETRBL.equals(measValueDisp)) {
            unitAddition = StringUtil.leftPadding(measValueDisp, " ", bitValue);
        } else {
            unitAddition = StringUtil.leftPadding(measValueDisp, " ", bitValue) + " " + unit;
        }

        return unitAddition;
    }

    /**
     * <p>[概 要] 警報履歴項目の警報計測値履歴を設定します。</p>
     * <p>[詳 細] 地気変化の警報計測値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo イベント種別のリスト
     */
    public static void setEventJikiValInfo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        Iterator itrTimeSiki = dataBo.getMeasValInfoList().iterator();
        while (itrTimeSiki.hasNext()) {
            Object itrNext = itrTimeSiki.next();
            // 警報計測値履歴の場合です。
            if (itrNext instanceof EventMeasValInfoGetBO) {
                EventMeasValInfoGetBO measValBo = (EventMeasValInfoGetBO)itrNext;
                // 計測内容取得
                String mContent = measureContent(
                        measValBo.getSetteisbtCd(),
                        EventHistoryDispFormat.replaceFull(measValBo.getSetteisbtNm(), 7),
                        ZERO,
                        EventHistoryDispFormat.replaceFull(measValBo.getKeisokuNm(), 7));

                // 計測値取得
                String mValue = null;
                // 計測値が取得できない場合は、変換処理をおこないません。
                // CWK2-0153FC 修正開始
//                if (measValBo.getKeisoku() == null) {
                if (measValBo.getKeisoku() == null
                        && (measValBo.getKeisokuErrCd() == KeisokuErrCdConstants.INITIAL_VALUE
                        || measValBo.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL)) {
                // CWK2-0153FC 修正終了
                    mValue = EventHistoryDispFormat.replaceFull(null, 7);
                } else {
                    // 計測値取得
                    mValue = measureValue(
                        measValBo.getKeisokuErrCd(),
                        // CWK2-0153FC 修正開始
//                        ZERO,
                        dataBo.getSotiIfCd(),
                        // CWK2-0153FC 修正終了
                        measValBo.getKyokusei(),
                        measValBo.getKeisoku(),
                        measValBo.getKeisokutaniNm());
                }
                // 計測値画面表示用
                strbNaiyo.append(dispMeasValue(mContent, mValue,
                        EventHistoryDispFormat.replaceFull(measValBo.getKeisokutaniNm(), 7)));

                // イベント種別に設定します。
                alEventNaiyo.add(strbNaiyo.toString());
                strbNaiyo.delete(0, strbNaiyo.length());

            }
        }
    }

    /**
     * <p>[概 要] 警報履歴項目の警報計測値履歴を設定します。</p>
     * <p>[詳 細] 計測しきい値の警報計測値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo イベント種別のリスト
     */
    public static void setEventMeasValInfo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        Iterator itrTimeSiki = dataBo.getMeasValInfoList().iterator();

        itrTimeSiki.hasNext();
        Object itrNext = itrTimeSiki.next();
        // 警報計測値履歴の場合です。
        if (itrNext instanceof EventMeasValInfoGetBO) {
            EventMeasValInfoGetBO measValBo = (EventMeasValInfoGetBO)itrNext;
            // 計測内容取得（１行目）
            String mContent = measureContent(
                    measValBo.getSetteisbtCd(),
                    EventHistoryDispFormat.replaceFull(measValBo.getSetteisbtNm(), 7),
                    ZERO,
                    EventHistoryDispFormat.replaceFull(measValBo.getKeisokuNm(), 7));

            // 計測値取得
            String mValue = null;
            // 計測値が取得できない場合は、変換処理をおこないません。
            // CWK2-0153FC 修正開始
//            if (measValBo.getKeisoku() == null) {
//                mValue = EventHistoryDispFormat.replaceFull(null, 7);
//            } else {
//                // 計測値取得
//                mValue = measureValue(
//                    measValBo.getKeisokuErrCd(),
//                    ZERO,
//                    measValBo.getKyokusei(),
//                    measValBo.getKeisoku(),
//                    measValBo.getKeisokutaniNm());
//            }
            if (measValBo.getKeisoku() == null
                    && (measValBo.getKeisokuErrCd() == KeisokuErrCdConstants.INITIAL_VALUE
                    || measValBo.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL)) {
                mValue = EventHistoryDispFormat.replaceFull(null, 7);
            } else {
                // 計測値取得
                mValue = measureValue(
                        measValBo.getKeisokuErrCd(),
                        dataBo.getSotiIfCd(),
                        measValBo.getKyokusei(),
                        measValBo.getKeisoku(),
                        measValBo.getKeisokutaniNm());
            }
            // CWK2-0153FC 修正終了
            // 計測値画面表示用
            strbNaiyo.append(dispMeasValue(mContent, mValue,
                    EventHistoryDispFormat.replaceFull(measValBo.getKeisokutaniNm(), 7)));

            // イベント種別に設定します。
            alEventNaiyo.add(strbNaiyo.toString());
            strbNaiyo.delete(0, strbNaiyo.length());

            // 設定値識別内容取得（２行目）
            mContent = measureContent(
                    measValBo.getSetteisbtCd(),
                    EventHistoryDispFormat.replaceFull(measValBo.getSetteisbtNm(), 7),
                    KeihoSibtCdConstants.MEAS_THRESHOLD,
                    EventHistoryDispFormat.replaceFull(measValBo.getKeisokuNm(), 7));

            // 計測値取得
            mValue = null;
            // 計測値が取得できない場合は、変換処理をおこないません。
            // CWK2-0153FC 修正開始
//            if (measValBo.getKeisoku() == null) {
//                mValue = EventHistoryDispFormat.replaceFull(null, 7);
//            } else {
//                // しきい値取得
//                mValue = measureValue(
//                    ZERO,
//                    ZERO,
//                    measValBo.getKyokusei(),
//                    measValBo.getSikiValue(),
//                    measValBo.getKeisokutaniNm());
//            }
            if (measValBo.getSikiValue() == null) {
                mValue = EventHistoryDispFormat.replaceFull(null, 7);
            } else {
                // しきい値取得
                // v2_2-28 変更開始
                //mValue = measureValue(
                //    ZERO,
                //    dataBo.getSotiIfCd(),
                //    measValBo.getKyokusei(),
                //    measValBo.getSikiValue(),
                //    measValBo.getKeisokutaniNm());
                if (measValBo.getSetteiJyotaiSbtCd() == SETTEI_JYOTAI_SAKUSEICHU
                        || measValBo.getSetteiJyotaiSbtCd() == SETTEI_JYOTAI_KAIJO) {
                    // 設定値状態識別CDがデータ作成中である場合
                    mValue =  measValBo.getSetteiJyotaiSbtNm().toString();
                } else {
                    mValue = measureValue(
                        ZERO,
                        dataBo.getSotiIfCd(),
                        measValBo.getKyokusei(),
                        measValBo.getSikiValue(),
                        measValBo.getKeisokutaniNm());
                }
                // v2_2-28 変更終了

            }
            // CWK2-0153FC 修正終了
            // 計測値画面表示用
            // v2_2-28 変更開始
            //strbNaiyo.append(dispMeasValue(mContent, mValue,
            //        EventHistoryDispFormat.replaceFull(measValBo.getKeisokutaniNm(), 7)));
            if (measValBo.getSetteiJyotaiSbtCd() == SETTEI_JYOTAI_SAKUSEICHU
                    || measValBo.getSetteiJyotaiSbtCd() == SETTEI_JYOTAI_KAIJO) {
                strbNaiyo.append(dispMeasValue(mContent, mValue, ""));
            } else {
                strbNaiyo.append(dispMeasValue(mContent, mValue,
                    EventHistoryDispFormat.replaceFull(measValBo.getKeisokutaniNm(), 7)));
            }
            // v2_2-28 変更終了

            // イベント種別に設定します。
            alEventNaiyo.add(strbNaiyo.toString());
            strbNaiyo.delete(0, strbNaiyo.length());
        }
    }

    /**
     * <p>[概 要] 警報履歴項目の時間しきい値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo イベント種別のリスト
     */
    public static void setEventHistoryTimeSiki(EventHistorySrchDataBO dataBo, List alEventNaiyo) {
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        Iterator itrTimeSiki = dataBo.getMeasValInfoList().iterator();
        while (itrTimeSiki.hasNext()) {
            Object itrNext = itrTimeSiki.next();
            // 警報計測値履歴の場合です。
            if (itrNext instanceof EventHistoryTimeSikiGetBO) {
                EventHistoryTimeSikiGetBO timeSikiBo = (EventHistoryTimeSikiGetBO)itrNext;

                strbNaiyo.delete(0, strbNaiyo.length());
                // 時間しきい値1を設定します。
                // 計測内容取得
                String mContent = measureContent(
                        SetteisbtCdConstants.SET_1,
                        EventHistoryDispFormat.replaceFull(timeSikiBo.getSetteisbtNm1(), 2),
                        KeihoSibtCdConstants.TIME_THRESHOLD,
                        "");
                // 計測値取得
                String mValue = null;
                String unit = null;
                // 計測値が取得できない場合は、変換処理をおこないません。
                if (timeSikiBo.getTm1Value() == NullValueConstants.INT_NULL) {
                    mValue = EventHistoryDispFormat.replaceFull(null, 7);
                    unit = EventHistoryDispFormat.replaceFull(null, 1);
                } else {
                    unit = UNITTIME;
                    // 計測値取得
                    mValue = measureValue(
                            ZERO, ZERO, "",
                            new BigDecimal(timeSikiBo.getTm1Value()),
                            unit);
                }

                // 計測値画面表示用
                strbNaiyo.append(dispMeasValue(mContent, mValue, unit));

                // イベント種別に設定します。
                alEventNaiyo.add(strbNaiyo.toString());
                strbNaiyo.delete(0, strbNaiyo.length());

                // 時間しきい値2を設定します。
                // 計測内容取得
                mContent = measureContent(
                        SetteisbtCdConstants.SET_2,
                        EventHistoryDispFormat.replaceFull(timeSikiBo.getSetteisbtNm2(), 2),
                        KeihoSibtCdConstants.TIME_THRESHOLD,
                        "");

                // 計測値取得
                mValue = null;
                unit = null;
                // 計測値が取得できない場合は、変換処理をおこないません。
                if (timeSikiBo.getTm2Value() == NullValueConstants.INT_NULL) {
                    mValue = EventHistoryDispFormat.replaceFull(null, 7);
                    unit = EventHistoryDispFormat.replaceFull(null, 1);
                } else {
                    unit = UNITTIME;
                    // 計測値取得
                    mValue = measureValue(
                            ZERO, ZERO, "",
                            new BigDecimal(timeSikiBo.getTm2Value()),
                            unit);
                }
                // 計測値画面表示用
                strbNaiyo.append(dispMeasValue(mContent, mValue, unit));

                // イベント種別に設定します。
                alEventNaiyo.add(strbNaiyo.toString());
            }
        }
    }


    /**
     * <p>[概 要] 警報履歴項目の警報計測値履歴を設定します。</p>
     * <p>[詳 細] 地気変化の警報計測値を設定します。</p>
     * <p>[備 考] 印刷用時の編集用です。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo イベント種別のリスト
     */
    public static void setPrintEventJikiValInfo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        ArrayList alWK = null;
        Iterator itrTimeSiki = dataBo.getMeasValInfoList().iterator();
        StringBuffer strbNaiyo = new StringBuffer();

        while (itrTimeSiki.hasNext()) {
            alWK = new ArrayList();
            strbNaiyo.delete(0, strbNaiyo.length());
            Object itrNext = itrTimeSiki.next();
            // 警報計測値履歴の場合です。
            if (itrNext instanceof EventMeasValInfoGetBO) {
                EventMeasValInfoGetBO measValBo = (EventMeasValInfoGetBO)itrNext;
                // 計測内容取得
                String mContent = measureContent(
                        measValBo.getSetteisbtCd(),
                        EventHistoryDispFormat.replaceFull(measValBo.getSetteisbtNm(), 7),
                        ZERO,
                        EventHistoryDispFormat.replaceFull(measValBo.getKeisokuNm(), 7));

                // 計測値取得
                String mValue = null;
                // 計測値が取得できない場合は、変換処理をおこないません。
                // CWK2-0153FC 修正開始
//                if (measValBo.getKeisoku() == null) {
                if (measValBo.getKeisoku() == null
                        && (measValBo.getKeisokuErrCd() == KeisokuErrCdConstants.INITIAL_VALUE
                        || measValBo.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL)) {
                // CWK2-0153FC 修正終了
                    mValue = EventHistoryDispFormat.replaceFull(null, 7);
                } else {
                    // 計測値取得
                    mValue = measureValue(
                        measValBo.getKeisokuErrCd(),
                        // CWK2-0153FC 修正開始
//                        ZERO,
                        dataBo.getSotiIfCd(),
                        // CWK2-0153FC 修正終了
                        measValBo.getKyokusei(),
                        measValBo.getKeisoku(),
                        measValBo.getKeisokutaniNm());
                }
                // 計測値画面表示用
                strbNaiyo.append(dispMeasValue(mContent, mValue,
                        EventHistoryDispFormat.replaceFull(measValBo.getKeisokutaniNm(), 7)));

                // イベント種別に設定します。
                alWK.add(strbNaiyo.toString());
                alWK.add("");
                alEventNaiyo.add(alWK);
            }
        }
    }

    /**
     * <p>[概 要] 警報履歴項目の警報計測値履歴を設定します。</p>
     * <p>[詳 細] 計測しきい値の警報計測値を設定します。</p>
     * <p>[備 考] 印刷用時の編集用です。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo イベント種別のリスト
     */
    public static void setPrintEventMeasValInfo(EventHistorySrchDataBO dataBo, List alEventNaiyo) {

        ArrayList alWK = null;
        Iterator itrTimeSiki = dataBo.getMeasValInfoList().iterator();

        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        itrTimeSiki.hasNext();
        Object itrNext = itrTimeSiki.next();
        // 警報計測値履歴の場合です。
        if (itrNext instanceof EventMeasValInfoGetBO) {
            EventMeasValInfoGetBO measValBo = (EventMeasValInfoGetBO)itrNext;
            alWK = new ArrayList();

            // 計測内容取得（１行目）
            String mContent = measureContent(
                    measValBo.getSetteisbtCd(),
                    EventHistoryDispFormat.replaceFull(measValBo.getSetteisbtNm(), 7),
                    ZERO,
                    EventHistoryDispFormat.replaceFull(measValBo.getKeisokuNm(), 7));

            // 計測値取得
            String mValue = null;
            // 計測値が取得できない場合は、変換処理をおこないません。
            // CWK2-0153FC 修正開始
//            if (measValBo.getKeisoku() == null) {
//                mValue = EventHistoryDispFormat.replaceFull(null, 7);
//            } else {
//                // 計測値取得
//                mValue = measureValue(
//                    measValBo.getKeisokuErrCd(),
//                    ZERO,
//                    measValBo.getKyokusei(),
//                    measValBo.getKeisoku(),
//                    measValBo.getKeisokutaniNm());
//            }
            if (measValBo.getKeisoku() == null
                    && (measValBo.getKeisokuErrCd() == KeisokuErrCdConstants.INITIAL_VALUE
                    || measValBo.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL)) {
                mValue = EventHistoryDispFormat.replaceFull(null, 7);
            } else {
                // 計測値取得
                mValue = measureValue(
                    measValBo.getKeisokuErrCd(),
                    dataBo.getSotiIfCd(),
                    measValBo.getKyokusei(),
                    measValBo.getKeisoku(),
                    measValBo.getKeisokutaniNm());
            }
            // CWK2-0153FC 修正終了
            strbNaiyo.append(dispMeasValue(mContent, mValue,
                    EventHistoryDispFormat.replaceFull(measValBo.getKeisokutaniNm(), 7)));

            alWK.add(strbNaiyo.toString());
            alWK.add("");
            alEventNaiyo.add(alWK);

            alWK = new ArrayList();
            strbNaiyo.delete(0, strbNaiyo.length());

            // 設定値識別内容取得（２行目）
            mContent = measureContent(
                    measValBo.getSetteisbtCd(),
                    EventHistoryDispFormat.replaceFull(measValBo.getSetteisbtNm(), 7),
                    KeihoSibtCdConstants.MEAS_THRESHOLD,
                    EventHistoryDispFormat.replaceFull(measValBo.getKeisokuNm(), 7));

            // 計測値取得
            mValue = null;
            // 計測値が取得できない場合は、変換処理をおこないません。
            // CWK2-0153FC 修正開始
//            if (measValBo.getKeisoku() == null) {
//                mValue = EventHistoryDispFormat.replaceFull(null, 7);
//            } else {
//                // しきい値取得
//                mValue = measureValue(
//                    ZERO,
//                    ZERO,
//                    measValBo.getKyokusei(),
//                    measValBo.getSikiValue(),
//                    measValBo.getKeisokutaniNm());
//            }
            if (measValBo.getSikiValue() == null) {
                mValue = EventHistoryDispFormat.replaceFull(null, 7);
            } else {
                // しきい値取得
                // v2_2-28 変更開始
                //mValue = measureValue(
                //   ZERO,
                //    dataBo.getSotiIfCd(),
                //    measValBo.getKyokusei(),
                //    measValBo.getSikiValue(),
                //    measValBo.getKeisokutaniNm());
                if (measValBo.getSetteiJyotaiSbtCd() == SETTEI_JYOTAI_SAKUSEICHU
                        || measValBo.getSetteiJyotaiSbtCd() == SETTEI_JYOTAI_KAIJO) {
                    mValue = measValBo.getSetteiJyotaiSbtNm().toString();
                } else {
                    mValue = measureValue(
                            ZERO,
                            dataBo.getSotiIfCd(),
                            measValBo.getKyokusei(),
                            measValBo.getSikiValue(),
                            measValBo.getKeisokutaniNm());
                }
                // v2_2-28 変更終了
            }
            // CWK2-0153FC 修正終了
            // v2_2-28 変更開始
            //strbNaiyo.append(dispMeasValue(mContent, mValue,
            //        EventHistoryDispFormat.replaceFull(measValBo.getKeisokutaniNm(), 7)));
            if (measValBo.getSetteiJyotaiSbtCd() == SETTEI_JYOTAI_SAKUSEICHU
                    || measValBo.getSetteiJyotaiSbtCd() == SETTEI_JYOTAI_KAIJO) {
                strbNaiyo.append(dispMeasValue(mContent, mValue, ""));
            } else {
                strbNaiyo.append(dispMeasValue(mContent, mValue,
                        EventHistoryDispFormat.replaceFull(measValBo.getKeisokutaniNm(), 7)));
            }
            // v2_2-28 変更終了

            alWK.add(strbNaiyo.toString());
            alWK.add("");
            alEventNaiyo.add(alWK);
        }
    }

    /**
     * <p>[概 要] 警報履歴項目の時間しきい値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 印刷用時の編集用です。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo イベント種別のリスト
     */
    public static void setPrintEventHistoryTimeSiki(EventHistorySrchDataBO dataBo, List alEventNaiyo) {
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        ArrayList alWK = null;
        Iterator itrTimeSiki = dataBo.getMeasValInfoList().iterator();
        while (itrTimeSiki.hasNext()) {
            Object itrNext = itrTimeSiki.next();
            alWK = new ArrayList();
            strbNaiyo.delete(0, strbNaiyo.length());
            // 警報計測値履歴の場合です。
            if (itrNext instanceof EventHistoryTimeSikiGetBO) {
                EventHistoryTimeSikiGetBO timeSikiBo = (EventHistoryTimeSikiGetBO)itrNext;

                // 時間しきい値1を設定します。
                // 計測内容取得
                String mContent = measureContent(
                        SetteisbtCdConstants.SET_1,
                        EventHistoryDispFormat.replaceFull(timeSikiBo.getSetteisbtNm1(), 2),
                        KeihoSibtCdConstants.TIME_THRESHOLD,
                        "");

                // 計測値取得
                String mValue = null;
                String unit = null;
                // 計測値が取得できない場合は、変換処理をおこないません。
                if (timeSikiBo.getTm1Value() == NullValueConstants.INT_NULL) {
                    mValue = EventHistoryDispFormat.replaceFull(null, 7);
                    unit = EventHistoryDispFormat.replaceFull(null, 1);
                } else {
                    unit = UNITTIME;
                    // 計測値取得
                    mValue = measureValue(
                            ZERO, ZERO, "",
                            new BigDecimal(timeSikiBo.getTm1Value()),
                            unit);
                }
                // 計測値画面表示用
                strbNaiyo.append(dispMeasValue(mContent, mValue, unit));

                alWK.add(strbNaiyo.toString());
                alWK.add("");
                alEventNaiyo.add(alWK);
                alWK = new ArrayList();
                strbNaiyo.delete(0, strbNaiyo.length());

                // 時間しきい値2を設定します。
                // 計測内容取得
                mContent = measureContent(
                        SetteisbtCdConstants.SET_2,
                        EventHistoryDispFormat.replaceFull(timeSikiBo.getSetteisbtNm2(), 2),
                        KeihoSibtCdConstants.TIME_THRESHOLD,
                        "");

                // 計測値取得
                mValue = null;
                unit = null;
                // 計測値が取得できない場合は、変換処理をおこないません。
                if (timeSikiBo.getTm2Value() == NullValueConstants.INT_NULL) {
                    mValue = EventHistoryDispFormat.replaceFull(null, 7);
                    unit = EventHistoryDispFormat.replaceFull(null, 1);
                } else {
                    unit = UNITTIME;
                    // 計測値取得
                    mValue = measureValue(
                            ZERO, ZERO, "",
                            new BigDecimal(timeSikiBo.getTm2Value()),
                            unit);
                }
                // 計測値画面表示用
                strbNaiyo.append(dispMeasValue(mContent, mValue, unit));

                // イベント種別に設定します。
                alWK.add(strbNaiyo.toString());
                alWK.add("");
                alEventNaiyo.add(alWK);
            }
        }
    }
}

/*
 * $Log: MeasureValue.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */