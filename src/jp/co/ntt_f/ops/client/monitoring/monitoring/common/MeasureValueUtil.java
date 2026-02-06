package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.math.BigDecimal;
import java.text.DecimalFormat;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.SetteisbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;

/**
 * <p>[概 要] 計測値を編集するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/20 CWK2-0132 SI4 対応。
 *            2006/12/26 v2_2-28 変更。
 *            2007/04/16 CW22-0260 SIバグ修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2006/04/20 梶村 健太 CWK2-0132 SI4 バグ修正
 * @author 2006/12/26 李 可 v2_2-28 変更
 * @author 2007/04/16 山田 直樹 CW22-0260 SIバグ修正
 */
public final class MeasureValueUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasureValueUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 文字列設定値の定数です。
     */
    private static final String STR_SETUPVALUE_ONE = "設定値１";

    /**
     * 文字列設定値の定数です。
     */
    private static final String STR_SETUPVALUE_TWO = "設定値２";

    /**
     * 「時間しきい値設定値」に固定で入れる単位です。
     */
    private static final String STR_HOUR = "H";

    /**
     * 計測内容名称の文字列長です。
     */
    private static final int LEN_KEISOKUNM = 16;

    /**
     * 設定値識別名称の文字列長です。
     */
    private static final int LEN_SETTEISBTNM = 14;

    /**
     * 計測内容の文字列長です。
     */
    private static final int LEN_MEASCONTENT = 16;

    /**
     * 計測値の文字列長です。
     */
    private static final int LEN_MEASVALUE = 9;

    /**
     * 1時間を分に直した値です。
     */
    private static final int MINUTE = 60;

    //v2_2-28 追加開始
    /**
     * データ作成中の文字列です。
     */
    private static final String DATA_CREATING = "変更中";

    /**
     * 設定値解除の文字列です。
     */
    private static final String SETTEI_KAIJYO = "-";
    //v2_2-28 追加終了

    //CW22-0260 SI追加行
    /**
     * 表示不能時の文字列です。
     */
    private static final String DISP_BAD = "表示不能";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MeasureValueUtil() {
    }

    /**
     * <p>[概 要] 画面表示用計測内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params 計測値編集に必要な画面間パラメータ
     * @return 編集した計測内容
     */
    public static String[] getDispMeasValue(MeasureValueParameters params) {

        // 計測内容初期化
        String[] measValueDisp = {null, null};
        String[] measureContent = createMeasureContent(params);
        String[] measureValue = measureValue(params);

        for (int i = 0; i < measureContent.length; i++) {
            // 計測内容名称 または 計測値がnullの場合は処理しない
            if (measureContent[i] == null || measureValue[i] == null) {
                continue;
            }
            // 画面表示用計測値設定
            StringBuffer sb = new StringBuffer();
            // 計測内容設定
            sb.append(StringUtil.rightPadding(measureContent[i], PaddingCharConstants.PADDING_CHAR, LEN_MEASCONTENT));
            // 全角コロン設定
            sb.append(PaddingCharConstants.DOUBLE_COLON_CHAR);
            // 計測値設定
            sb.append(StringUtil.leftPadding(measureValue[i], PaddingCharConstants.PADDING_CHAR, LEN_MEASVALUE));
            measValueDisp[i] = sb.toString();
        }

        return measValueDisp;
    }

    /**
     * <p>[概 要] 計測内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドは警報確認詳細画面とi-modeで使用します。</p>
     * @param params 計測値編集に必要な画面間パラメータ
     * @return 編集した計測内容
     */
    public static String[] measureContent(MeasureValueParameters params) {

        return createMeasureContent(params);
    }

    /**
     * <p>[概 要] 計測値に単位を付与して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドは警報確認詳細画面とi-modeで使用します。</p>
     * @param params 計測値編集に必要な画面間パラメータ
     * @return 編集した計測値
     */
    public static String[] measureValue(MeasureValueParameters params) {

        String[] measValueDisp = createMeasureValue(params);

        // 計測値エラーコードが「計測不能」か「計測値異常」でない場合
        if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.MEASUREMENT_BAD
                && params.getMeasValueErrorCd() != KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE) {

            // 警報識別CDが「時間しきい値警報」の場合
            if (params.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {

                // 計測値 + " " + "H"固定
                measValueDisp[0] = StringUtil.leftPadding(measValueDisp[0],
                                                          PaddingCharConstants.PADDING_CHAR,
                                                          LEN_MEASVALUE)
                        + PaddingCharConstants.PADDING_CHAR
                        + STR_HOUR;

            } else {

                // 極性 + 計測値 + " " + 単位設定
                measValueDisp[0] = StringUtil.leftPadding(measValueDisp[0],
                                                          PaddingCharConstants.PADDING_CHAR,
                                                          LEN_MEASVALUE)
                        + PaddingCharConstants.PADDING_CHAR
                        + params.getUnit();
                //v2_2-28 変更開始
                if (params.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                    // 設定値設定
                    switch(params.getSetteiJyotaiSbtCd()) {
                    case 1:
                        measValueDisp[1] = StringUtil.leftPadding(DATA_CREATING,
                                                                  PaddingCharConstants.PADDING_CHAR,
                                                                  LEN_MEASVALUE);
                        break;
                    case 2:
                        measValueDisp[1] = StringUtil.leftPadding(SETTEI_KAIJYO,
                                                                  PaddingCharConstants.PADDING_CHAR,
                                                                  LEN_MEASVALUE);
                        break;
                    //CW22-0260 SI追加開始
                    case 3:
                        measValueDisp[1] = StringUtil.leftPadding(DISP_BAD,
                                                                  PaddingCharConstants.PADDING_CHAR,
                                                                  LEN_MEASVALUE);
                        break;
                    //CW22-0260 SI追加終了
                    default:      
                        break;
                    }
                }
                //v2_2-28 変更終了
            }
        }

        if (measValueDisp[1] != null) {

            // 警報識別CDが「時間しきい値警報」の場合
            if (params.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {

                // 計測値 + " " + "H"固定
                measValueDisp[1] = StringUtil.leftPadding(measValueDisp[1],
                                                          PaddingCharConstants.PADDING_CHAR,
                                                          LEN_MEASVALUE)
                        + PaddingCharConstants.PADDING_CHAR
                        + STR_HOUR;
            } else {

                // 極性 + 計測値 + " " + 単位設定
                measValueDisp[1] = StringUtil.leftPadding(measValueDisp[1],
                                                          PaddingCharConstants.PADDING_CHAR,
                                                          LEN_MEASVALUE)
                        + PaddingCharConstants.PADDING_CHAR
                        + params.getUnit();
                //v2_2-28 変更開始
                if (params.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                    // 設定値設定
                    switch(params.getSetteiJyotaiSbtCd()) {
                    case 1:
                        measValueDisp[1] = StringUtil.leftPadding(DATA_CREATING,
                                                                  PaddingCharConstants.PADDING_CHAR,
                                                                  LEN_MEASVALUE);
                        break;
                    case 2:
                        measValueDisp[1] = StringUtil.leftPadding(SETTEI_KAIJYO,
                                                                  PaddingCharConstants.PADDING_CHAR,
                                                                  LEN_MEASVALUE);
                        break;
                    //CW22-0260 SI追加開始
                    case 3:
                        measValueDisp[1] = StringUtil.leftPadding(DISP_BAD,
                                                                  PaddingCharConstants.PADDING_CHAR,
                                                                  LEN_MEASVALUE);
                        break;
                    //CW22-0260 SI追加終了
                    default:      
                        break;
                    }
                }
                //v2_2-28 変更終了
            }
        }
        return measValueDisp;
    }

    /**
     * <p>[概 要] 計測内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[詳 細] 特にありません。</p>
     * @param params 計測値編集に必要な画面間パラメータ
     * @return 編集した計測内容
     */
    private static String[] createMeasureContent(MeasureValueParameters params) {

        // 計測内容初期化
        String[] measValueDisp = {null, null};
        int index = 0;

        // 警報識別CDが「計測しきい値警報」の場合
        if (params.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {

            // 「検出値」固定
            measValueDisp[0] = STR_DETECTVALUE;
            // 設定値識別名称
            measValueDisp[1] = TextHelper.nullToQuestion(params.getSetteisbtNm(), LEN_SETTEISBTNM);

        // 警報識別CDが「時間しきい値警報」の場合
        } else if (params.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {

            if (params.getSetteisbtCd1() != SetteisbtCdConstants.NONE
                    && params.getTm1Value() != NullValueConstants.INT_NULL) {
                // 「設定値１」固定
                measValueDisp[index++] = STR_SETUPVALUE_ONE;
            }
            if (params.getSetteisbtCd2() != SetteisbtCdConstants.NONE
                    && params.getTm2Value() != NullValueConstants.INT_NULL) {
                // 「設定値２」固定
                measValueDisp[index++] = STR_SETUPVALUE_TWO;
            }

        } else {

            // CWK2-0132SI4 修正開始
            //// 計測値がnullの場合を考慮する。
            //if (params.getMeasValue() != null) {

            // 計測値エラーコードが正常以外、又は計測値がnullの場合
            if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL || params.getMeasValue() != null) {
            // CWK2-0132SI4 修正終了

                // 計測内容名称
                measValueDisp[0] = TextHelper.nullToQuestion(params.getKeisokuNm(), LEN_KEISOKUNM);
            }
        }
        return measValueDisp;
    }

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params 計測値編集に必要な画面間パラメータ
     * @return 編集した計測値
     */
    private static String[] createMeasureValue(MeasureValueParameters params) {

        String[] measValueDisp = {null, null};

        // 設備I/F種別が「SNMP装置」の場合
        if (params.getEquipIFKind() == SotiIfCdConstants.SNMP) {

            // 計測端子種別CDが「一般の計測値」の場合
            if (params.getKeisokutansisbtCd() == KeisokuTansiSbtCdConstants.GENERAL) {

                measValueDisp = formatGeneralMeasValueSnmp(params);

            // 計測端子種別CDが「時間の計測値」の場合
            } else if (params.getKeisokutansisbtCd() == KeisokuTansiSbtCdConstants.TIME) {

                measValueDisp = formatTimeMeasValueSnmp(params);

            // 上記以外
            } else {

                measValueDisp = formatGeneralMeasValueSnmp(params);
            }

        // 設備I/F種別が「SNMP装置」以外の場合
        } else {

            // 計測端子種別CDが「一般の計測値」の場合
            if (params.getKeisokutansisbtCd() == KeisokuTansiSbtCdConstants.GENERAL) {

                measValueDisp = formatGeneralMeasValueMureImre(params);

            // 計測端子種別CDが「時間の計測値」の場合
            } else if (params.getKeisokutansisbtCd() == KeisokuTansiSbtCdConstants.TIME) {

                measValueDisp = formatTimeMeasValueMureImre(params);

            // 上記以外
            } else {

                measValueDisp = formatGeneralMeasValueMureImre(params);
            }
        }
        return measValueDisp;
    }

    /**
     * <p>[概 要] 設備I/F種別がSNMPの場合の値を数値出力編集のフォーマットの文字列に編集し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params 計測値取得パラメータ
     * @return 文字列
     */
    private static String[] formatGeneralMeasValueSnmp(MeasureValueParameters params) {

        String[] measValueDisp = {null, null};
        int index = 0;

        switch (params.getKeihoSibtCd()) {

        // 警報識別CDが「計測しきい値警報」の場合
        case KeihoSibtCdConstants.MEAS_THRESHOLD:

            // 計測値
            if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {
                measValueDisp[0] = getKeisokuErrNm(params.getMeasValueErrorCd());
            } else {
                measValueDisp[0] = params.getPoleMark() + params.getMeasValue().toString();
            }
            // しきい値設定値
            measValueDisp[1] = params.getPoleMark() + params.getSikiValue().toString();
            break;

        // 警報識別CDが「時間しきい値警報」の場合
        case KeihoSibtCdConstants.TIME_THRESHOLD:

            if (params.getSetteisbtCd1() != SetteisbtCdConstants.NONE
                    && params.getTm1Value() != NullValueConstants.INT_NULL) {
                // 時間しきい値設定値１
                measValueDisp[index++] = formatGeneralMeasValueSnmp(params.getPoleMark(), params.getTm1Value());
            }
            if (params.getSetteisbtCd2() != SetteisbtCdConstants.NONE
                    && params.getTm2Value() != NullValueConstants.INT_NULL) {
                // 時間しきい値設定値２
                measValueDisp[index++] = formatGeneralMeasValueSnmp(params.getPoleMark(), params.getTm2Value());
            }
            break;

        // 警報識別CDが上記以外
        default:

            // 計測値
            if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {
                measValueDisp[0] = getKeisokuErrNm(params.getMeasValueErrorCd());
            } else {
                measValueDisp[0] = params.getPoleMark() + params.getMeasValue().toString();
            }
            break;
        }
        return measValueDisp;
    }

    /**
     * <p>[概 要] 設備I/F種別がSNMPの場合の値を数値出力編集のフォーマットの文字列に編集し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param poleMark 極性(" ", "-")
     * @param tmValue 値(正数又は負数の値)
     * @return 文字列
     */
    private static String formatGeneralMeasValueSnmp(String poleMark, int tmValue) {

        // 時間しきい値設定値がnullの場合
        if (tmValue == NullValueConstants.INT_NULL) {

            return "";
        }

        StringBuffer sb1 = new StringBuffer();
        sb1.append(poleMark);
        sb1.append(tmValue);

        return sb1.toString();
    }

    /**
     * <p>[概 要] 設備I/F種別がSNMPの場合の値を時間出力編集のフォーマットの文字列に編集し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params 計測値取得パラメータ
     * @return 文字列
     */
    private static String[] formatTimeMeasValueSnmp(MeasureValueParameters params) {

        String[] measValueDisp = {null, null};
        int index = 0;

        switch (params.getKeihoSibtCd()) {

        // 警報識別CDが「計測しきい値警報」の場合
        case KeihoSibtCdConstants.MEAS_THRESHOLD:

            // CWK2-0132SI4 修正開始
            //// 計測値
            //measValueDisp[0] = formatTimeThrhld(params.getPoleMark(), params.getMeasValue().intValue());
            //// しきい値設定値
            //measValueDisp[1] = formatTimeThrhld(params.getPoleMark(), params.getSikiValue().intValue());

            if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {

                // 計測値
                measValueDisp[0] = getKeisokuErrNm(params.getMeasValueErrorCd());
                // しきい値設定値
                measValueDisp[1] = getKeisokuErrNm(params.getMeasValueErrorCd());
            } else {

            	// 計測値
                measValueDisp[0] = formatTimeThrhld(params.getPoleMark(), params.getMeasValue().intValue());
                // しきい値設定値
                measValueDisp[1] = formatTimeThrhld(params.getPoleMark(), params.getSikiValue().intValue());
            }
            // CWK2-0132SI4 修正終了

            break;

        // 警報識別CDが「時間しきい値警報」の場合
        case KeihoSibtCdConstants.TIME_THRESHOLD:

            // CWK2-0132SI4 修正開始
            //if (params.getSetteisbtCd1() != SetteisbtCdConstants.NONE
            //        && params.getTm1Value() != NullValueConstants.INT_NULL) {
            //    // 時間しきい値１設定値
            //    measValueDisp[index++] = formatTimeThrhld(params.getPoleMark(), params.getTm1Value());
            //}
            //if (params.getSetteisbtCd2() != SetteisbtCdConstants.NONE
            //        && params.getTm2Value() != NullValueConstants.INT_NULL) {
            //    // 時間しきい値２設定値
            //    measValueDisp[index++] = formatTimeThrhld(params.getPoleMark(), params.getTm2Value());
            //}

            if (params.getSetteisbtCd1() != SetteisbtCdConstants.NONE
                    && params.getTm1Value() != NullValueConstants.INT_NULL) {

                if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {

                    // 時間しきい値１設定値
                    measValueDisp[index++] = getKeisokuErrNm(params.getMeasValueErrorCd());
                } else {

                    // 時間しきい値１設定値
                    measValueDisp[index++] = formatTimeThrhld(params.getPoleMark(), params.getTm1Value());
                }
            }

            if (params.getSetteisbtCd2() != SetteisbtCdConstants.NONE
                    && params.getTm2Value() != NullValueConstants.INT_NULL) {

                if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {

                    // 時間しきい値２設定値
                    measValueDisp[index++] = getKeisokuErrNm(params.getMeasValueErrorCd());
                } else {

                    // 時間しきい値２設定値
                    measValueDisp[index++] = formatTimeThrhld(params.getPoleMark(), params.getTm2Value());
                }
            }
            // CWK2-0132SI4 修正終了
            break;

        // 上記以外
        default:

            // 計測値が未設定の場合を考慮する
            if (params.getMeasValue() != null) {

                // CWK2-0132SI4 修正開始
                //// 計測値
                //measValueDisp[0] = formatTimeThrhld(params.getPoleMark(), params.getMeasValue().intValue());

                if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {

                    // 計測値
                    measValueDisp[0] = getKeisokuErrNm(params.getMeasValueErrorCd());
                } else {

                    // 計測値
                    measValueDisp[0] = formatTimeThrhld(params.getPoleMark(), params.getMeasValue().intValue());
                }
                // CWK2-0132SI4 修正終了
            }
            break;
        }
        return measValueDisp;
    }

    /**
     * <p>[概 要] 設備I/F種別がMURE/IMREの場合の値を数値出力編集のフォーマットの文字列に編集し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params 計測値取得パラメータ
     * @return 文字列
     */
    private static String[] formatGeneralMeasValueMureImre(MeasureValueParameters params) {

        String[] measValueDisp = {null, null};

        switch (params.getKeihoSibtCd()) {

        // 警報識別CDが「計測しきい値警報」の場合
        case KeihoSibtCdConstants.MEAS_THRESHOLD:

            // 計測値
            if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {
                measValueDisp[0] = getKeisokuErrNm(params.getMeasValueErrorCd());
            } else {
                measValueDisp[0] = params.getPoleMark() + new DecimalFormat("0.000").format(params.getMeasValue());
            }
            // しきい値設定値
            measValueDisp[1] = params.getPoleMark() + new DecimalFormat("0.000").format(params.getSikiValue());
            break;

        // 警報識別CDが「時間しきい値警報」の場合
        case KeihoSibtCdConstants.TIME_THRESHOLD:

            // 時間しきい値１設定値
            measValueDisp[0] = formatTimeThrhld(params.getPoleMark(), params.getTm1Value());
            // 時間しきい値２設定値
            measValueDisp[1] = formatTimeThrhld(params.getPoleMark(), params.getTm2Value());
            break;

        // 警報識別CDが上記以外
        default:

            // 計測値
            if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {
                measValueDisp[0] = getKeisokuErrNm(params.getMeasValueErrorCd());
            } else {
                measValueDisp[0] = params.getPoleMark() + new DecimalFormat("0.000").format(params.getMeasValue());
            }
            break;
        }
        return measValueDisp;
    }

    /**
     * <p>[概 要] 設備I/F種別がMURE/IMREの場合の値を時間出力編集のフォーマットの文字列に編集し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params 計測値取得パラメータ
     * @return 文字列
     */
    private static String[] formatTimeMeasValueMureImre(MeasureValueParameters params) {

        String[] measValueDisp = {null, null};
        int index = 0;

        switch (params.getKeihoSibtCd()) {

        // 警報識別CDが「計測しきい値警報」の場合
        case KeihoSibtCdConstants.MEAS_THRESHOLD:

            // CWK2-0132SI4 修正開始
            //// 計測値
            //measValueDisp[0] = formatTimeThrhld(params.getPoleMark(), params.getMeasValue().intValue());
            //// しきい値設定値
            //measValueDisp[1] = formatTimeThrhld(params.getPoleMark(), params.getSikiValue().intValue());

            if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {

                // 計測値
                measValueDisp[0] = getKeisokuErrNm(params.getMeasValueErrorCd());
                // しきい値設定値
                measValueDisp[1] = getKeisokuErrNm(params.getMeasValueErrorCd());
            } else {

                // 計測値
                measValueDisp[0] = formatTimeThrhld(params.getPoleMark(), params.getMeasValue().intValue());
                // しきい値設定値
                measValueDisp[1] = formatTimeThrhld(params.getPoleMark(), params.getSikiValue().intValue());
            }
            // CWK2-0132SI4 修正終了
            break;

        // 警報識別CDが「時間しきい値警報」の場合
        case KeihoSibtCdConstants.TIME_THRESHOLD:

            // CWK2-0132SI4 修正開始
            //if (params.getSetteisbtCd1() != SetteisbtCdConstants.NONE
            //        && params.getTm1Value() != NullValueConstants.INT_NULL) {
            //    // 時間しきい値設定値１
            //    measValueDisp[index++] = formatTimeThrhld(params.getPoleMark(), params.getTm1Value());
            //}
            //if (params.getSetteisbtCd2() != SetteisbtCdConstants.NONE
            //        && params.getTm2Value() != NullValueConstants.INT_NULL) {
            //    // 時間しきい値設定値２
            //    measValueDisp[index++] = formatTimeThrhld(params.getPoleMark(), params.getTm2Value());
            //}

            if (params.getSetteisbtCd1() != SetteisbtCdConstants.NONE
                    && params.getTm1Value() != NullValueConstants.INT_NULL) {

                if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {

                    // 時間しきい値設定値１
                    measValueDisp[index++] = getKeisokuErrNm(params.getMeasValueErrorCd());
                } else {

                    // 時間しきい値設定値１
                    measValueDisp[index++] = formatTimeThrhld(params.getPoleMark(), params.getTm1Value());
                }
            }
            if (params.getSetteisbtCd2() != SetteisbtCdConstants.NONE
                    && params.getTm2Value() != NullValueConstants.INT_NULL) {

                if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {

                    // 時間しきい値設定値２
                    measValueDisp[index++] = getKeisokuErrNm(params.getMeasValueErrorCd());
                } else {

                    // 時間しきい値設定値２
                    measValueDisp[index++] = formatTimeThrhld(params.getPoleMark(), params.getTm2Value());
                }
            }
            // CWK2-0132SI4 修正終了
            break;

        // 上記以外
        default:

            // 計測値が未設定の場合を考慮する
            if (params.getMeasValue() != null) {

                // CWK2-0132SI4 修正開始
                //// 計測値
                //measValueDisp[0] = formatTimeThrhld(params.getPoleMark(), params.getMeasValue().intValue());

                if (params.getMeasValueErrorCd() != KeisokuErrCdConstants.NORMAL) {

                    // 計測値
                    measValueDisp[0] = getKeisokuErrNm(params.getMeasValueErrorCd());
                } else {

                    // 計測値
                    measValueDisp[0] = formatTimeThrhld(params.getPoleMark(), params.getMeasValue().intValue());
                }
                // CWK2-0132SI4 修正終了
            }
            break;
        }
        return measValueDisp;
    }

    /**
     * <p>[概 要] 時間しきい値を時間出力編集のフォーマットの文字列に編集し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param poleMark 極性(" ", "-")
     * @param tmValue 値(正数又は負数の値)
     * @return 文字列
     */
    private static String formatTimeThrhld(String poleMark, int tmValue) {

        // 時間しきい値設定値がnullの場合
        if (tmValue == NullValueConstants.INT_NULL) {

            return "";
        }

        StringBuffer sb1 = new StringBuffer();
        sb1.append(poleMark == null ? " " : poleMark);
        sb1.append(Math.abs(tmValue) / MINUTE);
        sb1.append(":");
        sb1.append(new DecimalFormat("00").format(Math.abs(tmValue) % MINUTE));

        if (tmValue < 0) {
            if (sb1.charAt(0) == ' ') {
                sb1.replace(0, 1, "-");
            } else {
                sb1.insert(0, '-');
            }
        }
        return sb1.toString();
    }

    /**
     * <p>[概 要] 計測値エラー名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keisokuErrCd 計測値エラーコード
     * @return 計測値エラー名称
     */
    private static String getKeisokuErrNm(int keisokuErrCd) {

        String keisokuErrNm = null;

        switch (keisokuErrCd) {

        // 計測値エラーコードが "計測不能" の場合
        case KeisokuErrCdConstants.MEASUREMENT_BAD:

            // "計測不能" を返却
            keisokuErrNm = STR_MEASIMPO;
            break;

        // 計測値エラーコードが "計測値異常" の場合
        case KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE:

            // "計測値異常" を返却
            keisokuErrNm = STR_MEASVALUETRBL;
            break;

        // 上記以外
        default:

            // 空文字を返却
            StringUtil.toEmptyString(keisokuErrNm);
            break;
        }
        return keisokuErrNm;
    }

    /**
     * <p>[概 要] 計測値取得メソッドの引数を表現した内部クラスです。</p>
     * <p>[詳 細] 計測値取得メソッドを呼び出す場合は、このクラスのインスタンスを生成し渡します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7 </p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 大畑 康一
     */
    public static class MeasureValueParameters {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MeasureValueUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 計測値端子種別CDです。
         */
        private int keisokutansisbtCd = NullValueConstants.INT_NULL;

        /**
         * 計測値エラーコードです。
         */
        private int measValueErrorCd = NullValueConstants.INT_NULL;

        /**
         * 設備Ｉ／Ｆ種別です。
         */
        private int equipIFKind = NullValueConstants.INT_NULL;

        /**
         * 設定値識別名称です。
         */
        private String setteisbtNm = null;

        /**
         * 警報識別CDです。
         */
        private int keihoSibtCd = NullValueConstants.INT_NULL;

        /**
         * 計測内容名称です。
         */
        private String keisokuNm = null;

        /**
         * 極性です。
         */
        private String poleMark = null;

        /**
         * しきい値設定値です。
         */
        private BigDecimal sikiValue = null;

        /**
         * 計測値です。
         */
        private BigDecimal measValue = null;

        /**
         * 計測単位名称単位です。
         */
        private String unit = null;

        /**
         * 設定値識別ＣＤ１です。
         */
        private int setteisbtCd1 = NullValueConstants.INT_NULL;

        /**
         * 時間しきい値１設定値です。
         */
        private int tm1Value = NullValueConstants.INT_NULL;

        /**
         * 設定値識別ＣＤ２です。
         */
        private int setteisbtCd2 = NullValueConstants.INT_NULL;

        /**
         * 時間しきい値２設定値です。
         */
        private int tm2Value = NullValueConstants.INT_NULL;

        //v2_2-28 追加開始
        /**
         * 設定値状態識別CDです。
         */
        private int setteiJyotaiSbtCd = NullValueConstants.INT_NULL;
        //v2_2-28 追加終了

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public MeasureValueParameters() {
        }

        /**
         * <p>[概 要] 計測値端子種別CDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測値端子種別CD
         */
        public int getKeisokutansisbtCd() {
            return keisokutansisbtCd;
        }

        /**
         * <p>[概 要] 計測値端子種別CDを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeisokutansisbtCd 計測値端子種別CD
         */
        public void setKeisokutansisbtCd(int newKeisokutansisbtCd) {
            keisokutansisbtCd = newKeisokutansisbtCd;
        }

        /**
         * <p>[概 要] 設備Ｉ／Ｆ種別を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 設備Ｉ／Ｆ種別
         */
        public int getEquipIFKind() {
            return this.equipIFKind;
        }

        /**
         * <p>[概 要] 設備Ｉ／Ｆ種別を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipIFKind 設備Ｉ／Ｆ種別
         */
        public void setEquipIFKind(int newEquipIFKind) {
            this.equipIFKind = newEquipIFKind;
        }

        /**
         * <p>[概 要]警報識別CDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報識別CD
         */
        public int getKeihoSibtCd() {
            return keihoSibtCd;
        }

        /**
         * <p>[概 要] 警報識別CDを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihoSibtCd 警報識別CD
         */
        public void setKeihoSibtCd(int newKeihoSibtCd) {
            keihoSibtCd = newKeihoSibtCd;
        }

        /**
         * <p>[概 要] 計測内容名称を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測内容名称
         */
        public String getKeisokuNm() {
            return keisokuNm;
        }

        /**
         * <p>[概 要] 計測内容名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeisokuNm 計測内容名称
         */
        public void setKeisokuNm(String newKeisokuNm) {
            keisokuNm = newKeisokuNm;
        }

        /**
         * <p>[概 要] 設定値識別名称を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 設定値識別名称
         */
        public String getSetteisbtNm() {
            return setteisbtNm;
        }

        /**
         * <p>[概 要] 設定値識別名称を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSetteisbtNm 設定値識別名称
         */
        public void setSetteisbtNm(String newSetteisbtNm) {
            setteisbtNm = newSetteisbtNm;
        }

        /**
         * <p>[概 要] しきい値設定値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return しきい値設定値
         */
        public BigDecimal getSikiValue() {
            return sikiValue;
        }

        /**
         * <p>[概 要] しきい値設定値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSikiValue sikiValue しきい値設定値
         */
        public void setSikiValue(BigDecimal newSikiValue) {
            sikiValue = newSikiValue;
        }

        /**
         * <p>[概 要] 計測値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測値
         */
        public BigDecimal getMeasValue() {
            return this.measValue;
        }

        /**
         * <p>[概 要] 計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMeasValue 計測値
         */
        public void setMeasValue(BigDecimal newMeasValue) {
            this.measValue = newMeasValue;
        }

        /**
         * <p>[概 要] 計測値エラーコードを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 計測値エラーコード
         */
        public int getMeasValueErrorCd() {
            return this.measValueErrorCd;
        }

        /**
         * <p>[概 要] 計測値エラーコードを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMeasValueErrorCd 計測値エラーコード
         */
        public void setMeasValueErrorCd(int newMeasValueErrorCd) {
            this.measValueErrorCd = newMeasValueErrorCd;
        }

        /**
         * <p>[概 要] 極性記号を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 極性記号
         */
        public String getPoleMark() {
            return this.poleMark;
        }

        /**
         * <p>[概 要] 極性記号を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newPoleMark 極性記号
         */
        public void setPoleMark(String newPoleMark) {
            this.poleMark = newPoleMark;
        }

        /**
         * <p>[概 要] 単位を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 単位
         */
        public String getUnit() {
            return this.unit;
        }

        /**
         * <p>[概 要] 単位を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newUnit 単位
         */
        public void setUnit(String newUnit) {
            this.unit = newUnit;
        }

        /**
         * <p>[概 要] 設定値識別ＣＤ１を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 設定値識別ＣＤ１
         */
        public int getSetteisbtCd1() {
            return setteisbtCd1;
        }

        /**
         * <p>[概 要] 設定値識別ＣＤ１を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSetteisbtCd1 設定値識別ＣＤ１
         */
        public void setSetteisbtCd1(int newSetteisbtCd1) {
            setteisbtCd1 = newSetteisbtCd1;
        }

        /**
         * <p>[概 要] 時間しきい値１設定値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 時間しきい値１設定値
         */
        public int getTm1Value() {
            return tm1Value;
        }

        /**
         * <p>[概 要] 時間しきい値１設定値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTm1Value 時間しきい値１設定値
         */
        public void setTm1Value(int newTm1Value) {
            tm1Value = newTm1Value;
        }

        /**
         * <p>[概 要] 設定値識別ＣＤ２を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 設定値識別ＣＤ２
         */
        public int getSetteisbtCd2() {
            return setteisbtCd2;
        }

        /**
         * <p>[概 要] 設定値識別ＣＤ２を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSetteisbtCd2 設定値識別ＣＤ２
         */
        public void setSetteisbtCd2(int newSetteisbtCd2) {
            setteisbtCd2 = newSetteisbtCd2;
        }

        /**
         * <p>[概 要] 時間しきい値２設定値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 時間しきい値２設定値
         */
        public int getTm2Value() {
            return tm2Value;
        }

        /**
         * <p>[概 要] 時間しきい値２設定値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTm2Value 時間しきい値２設定値
         */
        public void setTm2Value(int newTm2Value) {
            tm2Value = newTm2Value;
        }

        /**
         * <p>[概 要] 設定値状態識別CDを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-28 追加。</p>
         * @param newsetteiJyotaiSbtCd 設定値状態識別CD
         */
        public void setSetteiJyotaiSbtCd(int newsetteiJyotaiSbtCd) {
            setteiJyotaiSbtCd = newsetteiJyotaiSbtCd;
        }

        /**
         * <p>[概 要] 設定値状態識別CDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-28 追加。</p>
         * @return 設定値状態識別CD
         */
        public int getSetteiJyotaiSbtCd() {
            return setteiJyotaiSbtCd;
        }

        /**
         * <p>[概 要] オブジェクトの文字列表現を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return このオブジェクトの文字列表現
         */
        public String toString() {

            StringBuffer sb = new StringBuffer();

            // 計測値端子種別CD
            sb.append("keisokutansisbtCd = ");
            sb.append(keisokutansisbtCd);
            // 計測値エラーコード
            sb.append(", measValueErrorCd = ");
            sb.append(measValueErrorCd);
            // 設備Ｉ／Ｆ種別
            sb.append(", equipIFKind = ");
            sb.append(equipIFKind);
            // 設定値識別名称
            sb.append(", setteisbtNm = ");
            sb.append(setteisbtNm);
            // 警報識別CD
            sb.append(", keihoSibtCd = ");
            sb.append(keihoSibtCd);
            // 計測内容名称
            sb.append(", keisokuNm = ");
            sb.append(keisokuNm);
            // 極性
            sb.append(", poleMark = ");
            sb.append(poleMark);
            // しきい値設定値
            sb.append(", sikiValue = ");
            sb.append(sikiValue);
            // 計測値
            sb.append(", measValue = ");
            sb.append(measValue);
            // 計測単位名称単位
            sb.append(", unit = ");
            sb.append(unit);
            // 設定値識別ＣＤ１
            sb.append(", setteisbtCd1 = ");
            sb.append(setteisbtCd1);
            // 時間しきい値１設定値
            sb.append(", tm1Value = ");
            sb.append(tm1Value);
            // 設定値識別ＣＤ２
            sb.append(", setteisbtCd2 = ");
            sb.append(setteisbtCd2);
            // 時間しきい値２設定値
            sb.append(", tm2Value = ");
            sb.append(tm2Value);
            //v2_2-28 追加開始
            // 設定値状態識別CD
            sb.append(", setteiJyotaiSbtCd = ");
            sb.append(setteiJyotaiSbtCd);
            //v2_2-28 追加終了

            return sb.toString();
        }
    }
}

/*
 * $Log: MeasureValueUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
