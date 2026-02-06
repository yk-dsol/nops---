package jp.co.ntt_f.ops.client.support.eventhistory.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryDispFormat;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispAlarmCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.MeasureValue;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;

/**
 * <P>[概 要] イベント履歴検索表示の共通処理クラスです。</P>
 * <P>[詳 細] 特にありません。</P>
 * <P>[備 考] 特にありません。</P>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/05 CWK2-0066SI4 対応。</p>
 * <p>        2006/04/28 CWK2-0040 SI4 対応。</p>
 * <p>        2006/06/01 CWK2-0028PT2 対応。</p>
 * <p>        2006/06/02 CWK2-0088PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * @author 千葉 哲也 初版
 * @author 2006/04/05 千葉 哲也 CWK2-0066SI4 バグ修正
 * @author 2006/04/28 千葉 哲也 CWK2-0040SI4 診断情報修正
 * @author 2006/06/01 山口 優 CWK2-0028PT2 帳票出力項目追加
 * @author 2006/06/02 山口 優 CWK2-0088PT2 イベント区分表示内容変更対応
 */
public class EventHistoryComProcess {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryComProcess.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistoryDispAlarmCL.class);

    /**
     * 定数「－（全角）」です。
     */
    private static final String STR_NULL = "－";

    /**
     * ヘッダーの区切り文字です。
     */
    private static final String SEPARATOR_HEADER = ":";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private EventHistoryComProcess() { }

    /**
     * <p>[概 要] 警報履歴項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @return 詳細情報のリスト
     */
    public static List getDetails(EventHistorySrchDataBO dataBo) {

        // 詳細情報格納用です。
        List alDetails = new ArrayList();

        // イベント履歴中区分が診断情報「5」の場合
        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {

            // 診断情報項目の詳細情報を取得
            // CWK2-0040SI4 修正行
//            alDetails = getAlarmHistoryDIEventNaiyo(dataBo);
            alDetails.add(STR_NULL);
        // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
        } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {

            // 警報マスク履歴項目の詳細情報を取得
            alDetails = getAlarmHistoryDTDetails(dataBo);
        } else {
            // 計測情報を表示します。
            // 通信異常、試験情報（警報履歴）の以外の場合
            if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_COMMERR
                    && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
                    && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTRIREKI) {

                // 警報計測値情報がある場合
                if (dataBo.getMeasValInfoList() != null && dataBo.getMeasValInfoList().size() > 0) {

                    // 計測情報の見出し追加
                    alDetails.add("計測情報：");

                    // 警報識別CDが２、３の場合
                    if (dataBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                        || dataBo.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                        // 警報計測値履歴を設定します。
                        MeasureValue.setEventMeasValInfo(dataBo, alDetails);
                    // 地気変化の場合
                    } else {
                        // 地気変化を設定します。
                        MeasureValue.setEventJikiValInfo(dataBo, alDetails);
                    }
                    // 時間しきい値を設定します。
                    MeasureValue.setEventHistoryTimeSiki(dataBo, alDetails);
                }
            }

            // Ｍ系・簡易ＲＥ識別フラグを設定します。
            StringBuffer strbNaiyo = new StringBuffer("Ｍ／Ｂ").append(SEPARATOR_HEADER);
            if (dataBo.getMbFlg() == MbFlgConstants.BKUPRE) {
                strbNaiyo.append("Ｂ系");
            } else if (dataBo.getMbFlg() == MbFlgConstants.M) {
                strbNaiyo.append("Ｍ系");
            } else {
                strbNaiyo.append(STR_NULL);
            }
            alDetails.add(strbNaiyo.toString());
        }

        // 詳細情報を返します
        return alDetails;
    }


    /**
     * <p>[概 要] 警報履歴項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 印刷用時の編集用です。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @return 詳細情報のリスト
     */
    public static List getPrintDetails(EventHistorySrchDataBO dataBo) {

        // 詳細情報格納用です。
        List alDetails = new ArrayList();

        // イベント履歴中区分が診断情報「5」の場合
        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {

            // 診断情報項目の詳細情報を取得
            // CWK2-0040SI4 修正行
//            alDetails = getAlarmHistoryDIEventNaiyo(dataBo);
            alDetails.add(STR_NULL);
        // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
        } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {

            // 警報マスク履歴項目の詳細情報を取得
            alDetails = getAlarmHistoryDTDetails(dataBo);
        } else {
            // 計測情報を表示します。
            // 通信異常、試験情報（警報履歴）の以外の場合
            if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_COMMERR
                    && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
                    && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTRIREKI) {

                // 警報計測値情報がある場合
                if (dataBo.getMeasValInfoList() != null && dataBo.getMeasValInfoList().size() > 0) {

                    // CWK2-0028PT2 追加開始
                    List altWK = new ArrayList();
                    // 計測情報の見出し追加
                    altWK.add("計測情報：");
                    altWK.add("");
                    alDetails.add(altWK);
                    // CWK2-0028PT2 追加終了

                    // 警報識別CDが２、３の場合
                    if (dataBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                        || dataBo.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                        // 警報計測値履歴を設定します。
                        MeasureValue.setPrintEventMeasValInfo(dataBo, alDetails);
                    // 地気変化の場合
                    } else {
                        // 地気変化を設定します。
                        MeasureValue.setPrintEventJikiValInfo(dataBo, alDetails);
                    }
                    // 時間しきい値を設定します。
                    MeasureValue.setPrintEventHistoryTimeSiki(dataBo, alDetails);
                }
            }

            // CWK2-0028PT2 追加開始
            // Ｍ系・簡易ＲＥ識別フラグを設定します。
            StringBuffer strbNaiyo = new StringBuffer("Ｍ／Ｂ").append(SEPARATOR_HEADER);
            if (dataBo.getMbFlg() == MbFlgConstants.BKUPRE) {
                strbNaiyo.append("Ｂ系");
            } else if (dataBo.getMbFlg() == MbFlgConstants.M) {
                strbNaiyo.append("Ｍ系");
            } else {
                strbNaiyo.append(STR_NULL);
            }
            List altWK2 = new ArrayList();
            altWK2.add(strbNaiyo.toString());
            altWK2.add("");
            alDetails.add(altWK2);
            // CWK2-0028PT2 追加終了
        }

        // 詳細情報を返します
        return alDetails;
    }

    /**
     * <p>[概 要] 警報履歴項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ファイル出力の編集用です。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @return 詳細情報のリスト
     */
    public static String getFileDetails(EventHistorySrchDataBO dataBo) {

        // 詳細情報格納用です。
        List alDetails = new ArrayList();
        StringBuffer sbReturn = new StringBuffer();

        // 計測情報を表示します。
        // 通信異常、試験情報（警報履歴）の以外の場合
        if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_COMMERR
                && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
                && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTRIREKI) {

            // 警報計測値情報がある場合
            if (dataBo.getMeasValInfoList() != null && dataBo.getMeasValInfoList().size() > 0) {

                // 警報識別CDが２、３の場合
                if (dataBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                    || dataBo.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                    // 警報計測値履歴を設定します。
                    MeasureValue.setEventMeasValInfo(dataBo, alDetails);
                // 地気変化の場合
                } else {
                    // 地気変化を設定します。
                    MeasureValue.setEventJikiValInfo(dataBo, alDetails);
                }
                // 時間しきい値を設定します。
                MeasureValue.setEventHistoryTimeSiki(dataBo, alDetails);
            }
        }

        // 文字列にして返却
        for (int i = 0; i < alDetails.size(); i++) {
            sbReturn.append(alDetails.get(i)).append("\r\n");
        }

        // 文字が取得できない場合はハイフンを挿入
        if (sbReturn.length() <= 0) {
            sbReturn.append(STR_NULL);
        } else {
            // 最後の改行文字を削除
            sbReturn.delete(sbReturn.length() - 2, sbReturn.length());
        }

        // 詳細情報を返します
        return sbReturn.toString();
    }

    /**
     * <p>[概 要] 警報履歴項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @return 詳細情報の配列
     */
    public static List getStrDetails(EventHistorySrchDataBO dataBo) {

        // 詳細情報格納用です。
        List alDetails = new ArrayList();

        // イベント履歴中区分が診断情報「5」の場合
        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {

            // 診断情報項目の詳細情報を取得
            // CWK2-0040SI4 修正行
//            alDetails = getAlarmHistoryDIEventNaiyo(dataBo);
            alDetails.add(STR_NULL);
        // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
        } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {

            // 警報マスク履歴項目の詳細情報を取得
            alDetails = getAlarmHistoryDTDetails(dataBo);
        } else {
            // 計測情報を表示します。
            // 通信異常、試験情報（警報履歴）の以外の場合
            if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_COMMERR
                    && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
                    && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTRIREKI) {

                // 警報計測値情報がある場合
                if (dataBo.getMeasValInfoList() != null && dataBo.getMeasValInfoList().size() > 0) {

                    // 計測情報の見出し追加
                    alDetails.add("計測情報：");

                    // 警報識別CDが２、３の場合
                    if (dataBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                        || dataBo.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                        // 警報計測値履歴を設定します。
                        MeasureValue.setEventMeasValInfo(dataBo, alDetails);
                    // 地気変化の場合
                    } else {
                        // 地気変化を設定します。
                        MeasureValue.setEventJikiValInfo(dataBo, alDetails);
                    }
                    // 時間しきい値を設定します。
                    MeasureValue.setEventHistoryTimeSiki(dataBo, alDetails);
                }
            }
        }

        // 詳細情報を返します
        return alDetails;
    }

    /**
     * <p>[概 要] 診断情報項目の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4 対応により削除。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @return 詳細情報の配列
     */
//    public static List getAlarmHistoryDIEventNaiyo(EventHistorySrchDataBO dataBo) {
//
//        // 詳細情報格納用です。
//        List alEventNaiyo = new ArrayList();
//
//        // 診断情報情報がない場合
//        if (dataBo.getSindan1() == null || StringUtil.rtrim(dataBo.getSindan1()).equals("")) {
//            alEventNaiyo.add(EventHistoryDispFormat.STR_NULL);
//        } else {
//            String[] strArray = StringSplitter.split(
//                    dataBo.getSindan1(), EventHistoryDispFormat.MAX_ROW_STR_LEN, "\n\r");
//
//            for (int i = 0; i < strArray.length; i++) {
//                // 詳細情報に診断情報リストを設定
//                alEventNaiyo.add(strArray[i]);
//            }
//        }
//        // 詳細情報を返却
//        return alEventNaiyo;
//    }

    /**
     * <p>[概 要] 警報履歴項目(試験情報)の詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @return 詳細情報のリスト
     */
    public static List getAlarmHistoryDTDetails(EventHistorySrchDataBO dataBo) {
        // 詳細情報格納用です。
        List alDetails = new ArrayList();

        // 状態区分CDが設定日時「0」の場合
        if (dataBo.getJyotaiKbnCd() == JyotaiKbnCdConstants.SETUP) {
            alDetails.add("警報マスク状態：警報マスク開始");
        // 上記以外の場合(状態区分CDが解除日時「1」の場合)
        } else if (dataBo.getJyotaiKbnCd() == JyotaiKbnCdConstants.CANCEL) {
            alDetails.add("警報マスク状態：警報マスク終了");
        } else {
            alDetails.add(EventHistoryDispFormat.replaceFull(null, 14));
        }

        return alDetails;
    }

    /**
     * <p>[概 要] イベント区分（検索条件）の編集。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp     イベント履歴表示画面間パラメータ
     * @return 編集後の返却用文字列
     */
    public static String getEventKbn(EventHistoryDispCP cp) {

        // 各区分が設定済みか否か
        boolean[] isEditing = {false, false, false};
        // 返却文字列
        String rtnStr = new String("");
        // 大中小区分を示す値
        final int iKbnL = 0;
        final int iKbnM = 1;
        final int iKbnS = 2;

        // 大区分「警報」が設定されている場合...
        if (cp.getAlarmSrchFlg() || cp.getSindanSrchFlg() || cp.getTestSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbnL, isEditing);
            rtnStr = rtnStr + "警報";
            isEditing[iKbnL] = true;

            // 中区分「故障」が設定されている場合...
            if (cp.getTroubleSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbnM, isEditing);
                rtnStr = rtnStr + "故障";
                isEditing[iKbnM] = true;

                // 小区分が設定されている場合...
                if (cp.getTroubleSrchType() != null) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbnS, isEditing);
                    rtnStr = rtnStr + cp.getTroubleSSrchNm();
                    isEditing[iKbnS] = true;
                }

                // 中区分「Ｂ系含む」が設定されている場合...
                if (cp.getTeiDenBSrchFlg()) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbnS, isEditing);
                    rtnStr = rtnStr + "Ｂ系含む";
                    isEditing[iKbnS] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbnS]) {
                    rtnStr = rtnStr + "）";
                    isEditing[iKbnS] = false;
                }
            }

            // 中区分「停電」が設定されている場合...
            if (cp.getTeiDenSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbnM, isEditing);
                rtnStr = rtnStr + "停電";
                isEditing[iKbnM] = true;

                // 中区分「Ｂ系含む」が設定されている場合...
                if (cp.getTeiDenBSrchFlg()) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbnS, isEditing);
                    rtnStr = rtnStr + "Ｂ系含む";
                    isEditing[iKbnS] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbnS]) {
                    rtnStr = rtnStr + "）";
                    isEditing[iKbnS] = false;
                }
            }

            // 中区分「しきい値」が設定されている場合...
            if (cp.getSikiSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbnM, isEditing);
                rtnStr = rtnStr + "しきい値";
                isEditing[iKbnM] = true;

                // 小区分が設定されている場合...
                if (cp.getSikiSrchType() != null) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbnS, isEditing);
                    rtnStr = rtnStr + cp.getSikiSSrchNm();
                    isEditing[iKbnS] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbnS]) {
                    rtnStr = rtnStr + "）";
                    isEditing[iKbnS] = false;
                }
            }

            // 中区分「通信異常」が設定されている場合...
            if (cp.getCommErrSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbnM, isEditing);
                rtnStr = rtnStr + "通信異常";
                isEditing[iKbnM] = true;

                // 小区分が設定されている場合...
                if (cp.getCommErrSrchType() != null) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbnS, isEditing);
                    rtnStr = rtnStr + cp.getCommErrSSrchNm();
                    isEditing[iKbnS] = true;
                }

                // 中区分「業務規制含む」が設定されている場合...
                if (cp.getCommErrBSrchFlg()) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbnS, isEditing);
                    rtnStr = rtnStr + "業務規制含む";
                    isEditing[iKbnS] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbnS]) {
                    rtnStr = rtnStr + "）";
                    isEditing[iKbnS] = false;
                }
            }

            // 中区分「診断情報」が設定されている場合...
            if (cp.getSindanSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbnM, isEditing);
                rtnStr = rtnStr + "診断情報";
                isEditing[iKbnM] = true;
            }

            // 中区分「試験情報」が設定されている場合...
            if (cp.getTestSrchFlg()) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbnM, isEditing);
                rtnStr = rtnStr + "試験情報";
                isEditing[iKbnM] = true;
            }

            isEditing[iKbnM] = false;
        }

        // 大区分「対応」が設定されている場合...
        if (cp.getTaiouSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbnL, isEditing);
            rtnStr = rtnStr + "対応";
            isEditing[iKbnL] = true;

            // 中区分が設定されている場合...
            if (cp.getTaiouMSrchType() != null) {

                // 返却文字列に中区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbnM, isEditing);
                rtnStr = rtnStr + cp.getTaiouMSrchNm();
                isEditing[iKbnM] = true;

                // 小区分が設定されている場合...
                if (cp.getTaiouSSrchType() != null) {

                    // 返却文字列に小区分名称を付加する
                    rtnStr = addEventKbnSeparator(rtnStr, iKbnS, isEditing);
                    rtnStr = rtnStr + cp.getTaiouSSrchNm();
                    isEditing[iKbnS] = true;
                }

                // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
                if (isEditing[iKbnS]) {
                    rtnStr = rtnStr + "）";
                    isEditing[iKbnS] = false;
                }
            }
            isEditing[iKbnM] = false;
        }

        // 大区分「連絡情報配信」が設定されている場合...
        if (cp.getContactSrchFlg()) {

            // 返却文字列に大区分名称・中区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbnL, isEditing);
            rtnStr = rtnStr + "連絡･情報配信：電話／ＦＡＸ／メール";
            isEditing[iKbnL] = true;

            // 小区分が設定されている場合...
            if (cp.getContactSrchType() != null) {

                // 返却文字列に小区分名称を付加する
                rtnStr = addEventKbnSeparator(rtnStr, iKbnS, isEditing);
                rtnStr = rtnStr + cp.getContactSSrchNm();
                isEditing[iKbnS] = true;
            }

            // 小区分が設定済みの場合、中小区分の区切り文字（閉じ）を付加する
            if (isEditing[iKbnS]) {
                rtnStr = rtnStr + "）";
                isEditing[iKbnS] = false;
            }
        }

        // 大区分「遠隔制御」が設定されている場合...
        if (cp.getRemoteSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbnL, isEditing);
            rtnStr = rtnStr + "遠隔制御";
            isEditing[iKbnL] = true;

            // 中区分が設定されている場合...
            if (cp.getRemoteSrchType() != null) {

                // 返却文字列に中区分名称を付加する
               rtnStr = addEventKbnSeparator(rtnStr, iKbnM, isEditing);
               rtnStr = rtnStr + cp.getRemoteMSrchNm();
               isEditing[iKbnM] = true;
            }
            isEditing[iKbnM] = false;
        }

        // 大区分「操作」が設定されている場合...
        if (cp.getEventSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbnL, isEditing);
            rtnStr = rtnStr + "操作";
            isEditing[iKbnL] = true;

            // 中区分が設定されている場合...
            if (cp.getEventSrchType() != null) {

                // 返却文字列に中区分名称を付加する
               rtnStr = addEventKbnSeparator(rtnStr, iKbnM, isEditing);
               rtnStr = rtnStr + cp.getEventMSrchNm();
               isEditing[iKbnM] = true;
            }
            isEditing[iKbnM] = false;
        }

        // 大区分「警報試験」が設定されている場合...
        if (cp.getSysAlarmSrchFlg()) {

            // 返却文字列に大区分名称を付加する
            rtnStr = addEventKbnSeparator(rtnStr, iKbnL, isEditing);
            // CWK2-0088PT2 修正行
//            rtnStr = rtnStr + "警報試験";
            rtnStr = rtnStr + "システム警報試験";
            isEditing[iKbnL] = true;
        }

        return rtnStr;
    }

    /**
     * <p>[概 要] イベント区分（検索条件）を列挙する際の区切り文字の追加。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rtnStr     編集中の返却用文字列
     * @param iKbn       現在編集対象としている区分（0:大区分 1:中区分 2:小区分）
     * @param isEditing  現在の編集状況（引数 0:大区分 1:中区分 2:小区分）
     * @return 編集後の返却用文字列
     */
    public static String addEventKbnSeparator(String rtnStr, int iKbn, boolean[] isEditing) {

        switch(iKbn) {

        // 大区分編集中の場合...
        case 0:

            // 大区分が設定済みの場合、半角空白を付加する

            if (isEditing[0]) {
                rtnStr = rtnStr + ' ';
            }
            break;

        // 中区分編集中の場合...
        case 1:

            // 中区分が設定済みの場合、中中区分の区切り文字を付加する
            // 中区分が未設定の場合、大中区分の区切り文字を付加する
            if (isEditing[1]) {
                rtnStr = rtnStr + '，';
            } else {
                rtnStr = rtnStr + '：';
            }
            break;

        // 小区分編集中の場合...
        case 2:

            // 小区分が設定済みの場合、小小区分の区切り文字を付加する
            // 小区分が未設定の場合、中小区分の区切り文字を付加する
            if (isEditing[2]) {
                rtnStr = rtnStr + '，';
            } else {
                rtnStr = rtnStr + '（';
            }
            break;

        // いずれにも当てはまらない場合...
        default:
            // 処理なし
            break;
        }

        return rtnStr;
    }

    /**
     * <p>[概 要] 警報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * @param outbreakList      発生警報リスト
     * @param restorationList   復旧警報リスト
     * @param sindanTempList    診断情報（親監視装置）リスト
     * @param sindanKoTempList  診断情報（子監視装置）リスト
     * @param maskTempList      警報マスクリスト
     * @param ListCLNm 一覧パターン 警報、複合
     * @return 編集後のリスト
     */
    // CWK2-0040SI4 修正行
//    public static ArrayList setKeihoList(ArrayList outbreakList, ArrayList restorationList,
//                                            ArrayList sindanTempList, ArrayList maskTempList) {
    public static ArrayList setKeihoList(ArrayList outbreakList, ArrayList restorationList,
                    ArrayList sindanTempList, ArrayList sindanKoTempList, ArrayList maskTempList, String ListCLNm) {

        // 結果返却用リスト
        ArrayList tmpKeihoList = new ArrayList();

        // 発生、復旧警報が存在する場合
        if ((outbreakList != null && outbreakList.size() > 0)
                || (restorationList != null && restorationList.size() > 0)) {
            // 復旧警報にソート区分を設定。
            setSortKeyRestorationData(outbreakList, restorationList);
        }
        // リストを結合
        if ((outbreakList != null && outbreakList.size() > 0)) {
            tmpKeihoList.addAll(outbreakList);      // 発生警報
        }
        if ((restorationList != null && restorationList.size() > 0)) {
            tmpKeihoList.addAll(restorationList);   // 復旧警報
        }
        // CWK2-0040SI4 修正開始
//        if (sindanTempList != null && sindanTempList.size() > 0) {
//            tmpKeihoList.addAll(sindanTempList);    // 診断情報
//        }
        if (sindanTempList != null && sindanTempList.size() > 0
                || sindanKoTempList != null && sindanKoTempList.size() > 0) {
            // 診断情報の設定
            tmpKeihoList.addAll(setSindanList(sindanTempList, sindanKoTempList, ListCLNm));
        }
        // CWK2-0040SI4 修正終了
        if (maskTempList != null && maskTempList.size() > 0) {
            tmpKeihoList.addAll(maskTempList);      // 警報マスク
        }

        return tmpKeihoList;
    }

    /**
     * <p>[概 要] 発生警報に紐付く復旧警報リストのソートキーを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * @param outbreakList 発生警報のリスト
     * @param restorationList 復旧警報のリスト
     */
    public static void setSortKeyRestorationData(ArrayList outbreakList, ArrayList restorationList) {

        boolean isBreak = false;
        int iOutbreakCnt = outbreakList.size();
        EventHistorySrchDataBO outbreakBo = null;
        EventHistorySrchDataBO restorationBo = null;

        // 復旧警報を取得します。
        for (int i = 0; i < restorationList.size(); i++) {
            isBreak = false;
            restorationBo = (EventHistorySrchDataBO)restorationList.get(i);

            // 発生警報を取得します。
            for (int j = 0; j < iOutbreakCnt; j++) {
                outbreakBo = (EventHistorySrchDataBO)outbreakList.get(j);

                // 発生の復旧警報IDが復旧の警報IDと合致するデータ
                if (outbreakBo.getRecvId() == restorationBo.getKeihoId()) {
                    // 復旧警報リストソートキーの設定
                    // CWK2-0040SI4 修正開始
//                    restorationBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                            outbreakBo.getEventDt(), outbreakBo.getKeihoId(),
//                            EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, HeHuFlgConstants.RESTORATION));

                    restorationBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                            outbreakBo.getEventDt(), outbreakBo.getKeihoId(),
                            EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, HeHuFlgConstants.RESTORATION,
                            EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                            EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                    // CWK2-0040SI4 修正終了
                    isBreak = true;
                    break;
                }
            }
            // 発生の復旧警報ID対する復旧の警報IDが存在しない場合
            if (!isBreak) {
                // 復旧警報リストソートキーの設定
                // CWK2-0040SI4 修正開始
//                restorationBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                        restorationBo.getEventDt(), restorationBo.getKeihoId(),
//                        EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, HeHuFlgConstants.RESTORATION));

                restorationBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                        restorationBo.getEventDt(), restorationBo.getKeihoId(),
                        EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, HeHuFlgConstants.RESTORATION,
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
            }
        }
    }

    /**
     * <p>[概 要] 診断情報（親監視装置）、診断情報（子監視装置）のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @param sindanTempList    診断情報（親監視装置）リスト
     * @param sindanKoTempList  診断情報（子監視装置）リスト
     * @param ListCLNm 一覧パターン 警報、複合
     * @return 編集後のリスト
     */
    public static ArrayList setSindanList(ArrayList sindanTempList, ArrayList sindanKoTempList, String ListCLNm) {

        ArrayList tmpSindanList = new ArrayList();

//        if (sindanKoTempList != null && sindanKoTempList.size() > 0) {
//            // 子監視装置のソートキーの設定
//            setSortKeySindanData(sindanTempList, sindanKoTempList, ListCLNm);
//        }

        // リストを結合
        if ((sindanTempList != null && sindanTempList.size() > 0)) {
            tmpSindanList.addAll(sindanTempList);    // 診断情報（親監視装置）
        }
        if ((sindanKoTempList != null && sindanKoTempList.size() > 0)) {
            tmpSindanList.addAll(sindanKoTempList);  // 診断情報（子監視装置）
        }

        return tmpSindanList;
    }

    /**
     * <p>[概 要] 診断情報のソートキーを追加します。</p>
     * <p>[詳 細] 子監視装置のソートキーに親監視装置の日付を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @param sindanOyaList 診断情報（親監視装置）のリスト
     * @param sindanKoaList 診断情報（子監視装置）のリスト
     * @param ListCLNm 一覧パターン 警報、複合
     */
    public static void setSortKeySindanData(ArrayList sindanOyaList, ArrayList sindanKoaList, String ListCLNm) {

        EventHistorySrchDataBO sindanOyaBO = null;
        EventHistorySrchDataBO sindanKoBO = null;

        // 親監視装置を取得します。
        for (int i = 0; i < sindanOyaList.size(); i++) {
            sindanOyaBO = (EventHistorySrchDataBO)sindanOyaList.get(i);

            // 子監視装置を取得します。
            for (int j = 0; j < sindanKoaList.size(); j++) {
                sindanKoBO = (EventHistorySrchDataBO)sindanKoaList.get(j);

                // 親監視装置の診断グループ識別、親監視装置が子監視装置と一致する場合
                if (sindanOyaBO.getShindanG().equals(sindanKoBO.getShindanG())
                        && sindanOyaBO.getSotiId().equals(sindanKoBO.getSotiId())) {

                    if (ListCLNm.equals(EventHistorySrchDataBO.LIST_PTN_ALARM)) {
                        // 警報フォーマット
                        // 子監視装置リストソートキーの設定（親のイベント日付を設定する）
                        sindanKoBO.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                                sindanOyaBO.getEventDt(), EventHistorySrchDataBO.S_KBN_KEIHO_ID,
                                EventHistorySrchDataBO.S_KBN_BRN_SINDAN, HeHuFlgConstants.RESTORATION,
                                sindanKoBO.getShindanG(), sindanKoBO.getSotiId(), sindanKoBO.getKoSotiId()));
                    } else {
                        // 複合フォーマット
                        // 子監視装置リストソートキーの設定（親のイベント日付を設定する）
                        sindanKoBO.setSortKey(EventHistoryDispFormat.getMultSortKey(
                                sindanOyaBO.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SINDAN,
                                EventHistorySrchDataBO.S_KBN_TAIOU_ID, sindanKoBO.getEventDt(),
                                sindanKoBO.getShindanG(), sindanKoBO.getSotiId(), sindanKoBO.getKoSotiId()));
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 対応基本、対応履歴のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * @param taiouList  対応基本リスト
     * @param taiouRList 対応履歴リスト
     * @return 編集後のリスト
     */
    public static ArrayList setTaiouList(ArrayList taiouList, ArrayList taiouRList) {

        ArrayList tmpTaiouList = new ArrayList();

        // 対応履歴にソート区分を設定。
        setSortKeySupportHistoryData(taiouList, taiouRList);

        // リストを結合
        if ((taiouList != null && taiouList.size() > 0)) {
            tmpTaiouList.addAll(taiouList);     // 対応基本
        }
        if ((taiouRList != null && taiouRList.size() > 0)) {
            tmpTaiouList.addAll(taiouRList);    // 対応履歴
        }

        return tmpTaiouList;
    }

    /**
     * <p>[概 要] 対応基本に紐付く対応履歴のソートキーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * @param supportInfoList 対応基本のリスト
     * @param supportHistoryList 対応履歴のリスト
     */
    public static void setSortKeySupportHistoryData(ArrayList supportInfoList, ArrayList supportHistoryList) {

        boolean isBreak = false;
        int iSupportCnt = supportInfoList.size();
        EventHistorySrchDataBO dataBo = null;
        EventHistorySrchDataBO historyBo = null;

        // 対応履歴のデータを取得します。
        for (int i = 0; i < supportHistoryList.size(); i++) {
            historyBo = (EventHistorySrchDataBO)supportHistoryList.get(i);
            isBreak = false;

            // 対応基本のデータを取得します。
            for (int j = 0; j < iSupportCnt; j++) {
                dataBo = (EventHistorySrchDataBO)supportInfoList.get(j);

                // 対応基本IDが基本と履歴で同じ場合は対応基本の情報を元にソートキーを設定します。
                if (dataBo.getTaiouId() == historyBo.getTaiouId()) {
                    // 対応履歴リストソートキーの設定
                    // CWK2-0040SI4 修正開始
//                    historyBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                            dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOUR,
//                            dataBo.getTaiouId(), historyBo.getEventDt()));
                    historyBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                            dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOUR,
                            dataBo.getTaiouId(), historyBo.getEventDt(),
                            EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                            EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                    // CWK2-0040SI4 修正終了
                    isBreak = true;
                    break;
                }
            }
            // 対応履歴に対する対応基本が存在しない場合
            if (!isBreak) {
                // 対応履歴リストソートキーの設定
                // CWK2-0040SI4 修正開始
//                historyBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        historyBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOUR,
//                        historyBo.getTaiouId(), historyBo.getEventDt()));
                historyBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        historyBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOUR,
                        historyBo.getTaiouId(), historyBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
            }
        }
    }

    /**
     * <p>[概 要] リストをソートキー順で並び替えします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * @param list 並び替えをするリスト
     * @return 並び替え後のリスト
     */
    public static ArrayList sortDataList(ArrayList list) {
        EventHistorySrchDataBO dataBo = null;
        int length = list.size();
        Object[][] array = new Object[length][2];

        // ソート用に配列に格納します。
        for (int i = 0; i < length; i++) {
            dataBo = (EventHistorySrchDataBO)list.get(i);

            // ソートキーを１番目設定。
            array[i][0] = dataBo.getSortKey();
            // BOを２番目に格納する。
            array[i][1] = dataBo;
        }

        EventComparator comparator = new EventComparator();
        // ソート実施
        Arrays.sort(array, comparator);

        // ソート結果をリストに設定します。
        list = new ArrayList();
        for (int i = 0; i < array.length; i++) {
            list.add(array[i][1]);
        }
        return list;
    }

    /**
     * <p>[概 要] ソート処理のためにComparatorクラスを拡張したクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
     * @author 千葉 哲也 初版
     */
    private static class EventComparator implements Comparator {

        /** ソート対象のカラムの位置 */
        private int index = 0;

        /**
         * <p>[概 要] ソート用のインデックスを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newIndex ソート対象のインデックス
         */
        public void setIndex(int newIndex) {
            this.index = newIndex;
        }

        /**
         * <p>[概 要] ２つのオブジェクトの順序を比較します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param o1 比較対象の最初のオブジェクト
         * @param o2 比較対象の2番目のオブジェクト
         * @return 最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は 0、
         * 最初の引数が 2 番目の引数より大きい場合は正の整数
         */
        public int compare(Object o1 , Object o2) {
            Object[] obj1 = (Object[]) o1;
            Object[] obj2 = (Object[]) o2;

            String str1 = (String)obj1[index];
            String str2 = (String)obj2[index];
            return (str1.compareTo(str2));
        }
    }
}
/*
 * $Log: EventHistoryComProcess.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */