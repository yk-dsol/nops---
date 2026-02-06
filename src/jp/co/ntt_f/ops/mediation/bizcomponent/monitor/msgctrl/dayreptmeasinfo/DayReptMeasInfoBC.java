package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.dayreptmeasinfo;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0124 FC2 削除行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.util.misc.MeasValChgGet;
// CWK2-0111 FC 追加開始
import jp.co.ntt_f.ops.message.eis.common.items.DetectTime;
// CWK2-0111 FC 追加終了
import jp.co.ntt_f.ops.message.eis.common.items.MeasInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.DayReptMeasInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.mure.group.MaxMinValMeasInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.DayReptInfoExtrMsgBO;
import jp.co.ntt_f.ops.message.eis.node.group.DayReptInfoExtrMsgGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DayReptInfoExtrMsgGroupList;
import jp.co.ntt_f.ops.message.eis.node.group.MaxMinKeisokuGroup;
import jp.co.ntt_f.ops.message.eis.node.group.MaxMinKeisokuGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuNo;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 日報計測情報処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 日報計測情報処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/08 CWK2-0200 PT 対応。
 *            2006/03/27 CWK2-0023 SI4 対応。
 *            2006/05/15 CWK2-0111 FC 対応。
 *            2006/09/13 CWK2-0124 FC2 対応。
 *            2007/02/05 CWK2-0047 S後 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/03/27 藤本 薫 CWK2-0023 SI4 バグ修正
 * @author 2006/05/15 梅崎 聡 CWK2-0111 FC バグ修正
 * @author 2006/09/13 山口 優 CWK2-0124 FC2 ログ改善
 * @author 2007/02/05 野崎 啓史 CWK2-0047 S後 故障対応
 */
final class DayReptMeasInfoBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptMeasInfoBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "A1853";

    /**
     * 実行機能名（処理名）：日報計測情報機能
     */
    private static final String FUNCTION_NAME = "日報計測情報処理";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージ ID です。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

   /**
     * DB 検索結果なしのメッセージ ID です。
     */
    private static final String ERR_DB = "LZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptMeasInfoBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "DayReptMeasInfoBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * 計測値の初期値です。
     */
    private static final String KEISOKU_DEFAULT = "0";


// CWK2-0111 FC 追加開始
    /**
     * 計測値の初期値です。
     */
    private static final String KEISOKUTIME_DEFAULT = "0000";
// CWK2-0111 FC 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptMeasInfoBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public DayReptMeasInfoBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 日報計測情報電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage = (IValidatable) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        DayReptMeasInfoMsgBO recvBO = (DayReptMeasInfoMsgBO) receivedMessage;
        ProcResult result = recvBO.getProcResult();

        if (result.isNormal()) {

            // 日報計測情報電文（正常）
            if (!receivedMessage.isValid()) {
                // 不正電文の場合は処理異常ログを出力し処理終了
                writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
                throw new EscapeBusinessComponentException();
            }
        } else if (result.isAbnormal()) {

            // 日報計測情報電文（ＮＧ）
            if (!recvBO.getCommonHeader().isValid()
                            || !recvBO.getReUaNo().isValid()
                            || !recvBO.getTteikokuValClockInfo().isValid()
                            || !recvBO.getProcResult().isValid()
                            || !recvBO.getErrCd().isValid()) {
                writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
                throw new EscapeBusinessComponentException();
            }
        }
    }

    /**
     * <p>[概 要] 日報計測情報処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 日報計測情報処理に失敗した場合
     * @throws EscapeBusinessComponentException 日報計測情報処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 日報計測情報電文取得
        DayReptMeasInfoMsgBO recvBO = (DayReptMeasInfoMsgBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("日報計測情報電文：" + recvBO.toString());
        }

        try {

            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String centerDivId = recvBO.getCenterDivId().getValue(); // センタ接続装置 ID を取得
            int reUaNo = recvBO.getReUaNo().getValue(); // RE・UA 番号を取得

            // 情報転送装置 ID 取得
            String xferId = getXferId(conn, centerDivId, reUaNo, GenyouFlgConstants.FLAG_ON);
            if (xferId == null) {

                // 該当データ無しの場合エラーログを出力して当処理を終了
                // CWK2-0124 FC2 修正開始
//                writeDBErrorLog(FUNCTION_NAME, recvBO.getUserId(), "E_XFER",
//                                "A_CENTER_DIV_ID = " + centerDivId
//                              + ", A_XFERUA_NO = " + reUaNo
//                              + ", A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
                writeDBWarningLog(FUNCTION_NAME, recvBO.getUserId(), "E_XFER",
                        "A_CENTER_DIV_ID = " + centerDivId
                      + ", A_XFERUA_NO = " + reUaNo
                      + ", A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
                // CWK2-0124 FC2 修正終了
                throw new EscapeBusinessComponentException();
            }

            // 計測情報取得
            MeasInfoGetBO measInfoGetBO = new MeasInfoGetBO();
            measInfoGetBO.setXferId(xferId);

            MeasInfoGetDAO measInfoGetDAO = new MeasInfoGetDAO(recvBO.getUserId());
            if (MHH.isDebug()) {
                MHH.debug("計測情報の取得条件：" + measInfoGetBO.toString());
            }

            // 検索結果は複数レコード
            List rsltList = (List) measInfoGetDAO.select(conn, measInfoGetBO);

            if (rsltList.isEmpty()) {

                // 該当データ無しの場合エラーログを出力して当処理を終了
                // CWK2-0124 FC2 修正開始
//                writeDBErrorLog(FUNCTION_NAME, recvBO.getUserId(), "E_KEISOKU",
//                                "A_XFER_ID = " + xferId);
                writeDBWarningLog(FUNCTION_NAME, recvBO.getUserId(), "E_KEISOKU",
                        "A_XFER_ID = " + xferId);
                // CWK2-0124 FC2 修正終了
                throw new EscapeBusinessComponentException();
            }
            // レコードが取得されたかどうかのチェック
            int maxSize = Math.max(recvBO.getTeikokuValInfoList().size(), recvBO
                            .getMaxMinValMeasInfoGroupList().size());
            for (int i = 0; i < maxSize; i++) {
                boolean getFlg = false;
                int keisokuno = 0;
                if ((i < recvBO.getTeikokuValInfoList().size())
                                && ((MeasInfo) recvBO.getTeikokuValInfoList().get(i))
                                .isAvailable()) {
                    for (int j = 0; j < rsltList.size(); j++) {
                        keisokuno = ((MeasInfoGetBO) rsltList.get(j)).getKeisokuno();
                        if ((i + 1) == keisokuno) {
                            getFlg = true;
                            break;
                        }
                    }
                    if (!getFlg) {
                        // 該当データ無しの場合デバッグログを出力
                        if (MHH.isDebug()) {
                            MHH.debug(FUNCTION_NAME + "| 該当する計測端子が存在しません。"
                                + "| E_KEISOKU, E_KEISOKU_TANI, A_XFER_ID = " + xferId + ", A_KEISOKU_NO = " + (i + 1));
                        }
                        // EscapeBusinessComponentExceptionは、スローしません。
                        // 処理を継続します。
                    }
                }
                boolean maxMinFlg = false;
                int maxMinKeisokuno = 0;
                if (i < recvBO.getMaxMinValMeasInfoGroupList().size()
                    && (((MaxMinValMeasInfoGroup) recvBO.getMaxMinValMeasInfoGroupList()
                        .get(i)).getMax().isAvailable() || ((MaxMinValMeasInfoGroup) recvBO
                        .getMaxMinValMeasInfoGroupList().get(i)).getMin().isAvailable())) {
                    for (int j = 0; j < rsltList.size(); j++) {
                        maxMinKeisokuno = ((MeasInfoGetBO) rsltList.get(j)).getKeisokuno();
                        if ((i + 1) == maxMinKeisokuno) {
                            maxMinFlg = true;
                            break;
                        }
                    }
                    if (!maxMinFlg) {
                        // 該当データ無しの場合デバッグログを出力
                        if (MHH.isDebug()) {
                            MHH.debug(FUNCTION_NAME + "| 該当する計測端子が存在しません。"
                                + "| E_KEISOKU, E_KEISOKU_TANI, A_XFER_ID = " + xferId + ", A_KEISOKU_NO = " + (i + 1));
                        }
                        // EscapeBusinessComponentExceptionは、スローしません。
                        // 処理を継続します。
                    }
                }
            }
            // 日報情報採取電文
            DayReptInfoExtrMsgBO sendBO = new DayReptInfoExtrMsgBO();
            DayReptInfoExtrMsgGroupList sendGroupList = new DayReptInfoExtrMsgGroupList();
            MaxMinKeisokuGroupList maxMinKeisokuGroupList = new MaxMinKeisokuGroupList();

            MeasInfoGetBO record = null;
            String measVal;
            BigDecimal chgaftermeasval; // 端子変換後の計測値
            byte keisokuErrCd = 0; // 計測値エラーコード
            byte maxKeisokuErrCd = 0; // 最大値計測値エラーコード
            String max;
            BigDecimal chgAfterMax; // 端子変換後の最大値
            byte minKeisokuErrCd = 0; // 最小値計測値エラーコード
            String min;
            BigDecimal chgAfterMin; // 端子変換後の最小値

            // 検索結果レコードごと(計測端子番号ごと)の処理
            for (int i = 0; i < rsltList.size(); i++) {

                // CWK2-0111 FC 追加開始
                chgAfterMax = null;
                chgAfterMin = null;
                // CWK2-0111 FC 追加終了

                record = (MeasInfoGetBO) rsltList.get(i);
                if (MHH.isDebug()) {
                    MHH.debug("計測情報：" + record.toString());
                }
                // 日報情報採取電文・定刻計測情報（繰り返し部）
                DayReptInfoExtrMsgGroup sendGroup = new DayReptInfoExtrMsgGroup();

                String strChgaftermeasval = KEISOKU_DEFAULT;
                if (recvBO.getProcResult().isNormal()) {
                    // 正常応答時

                    if (recvBO.getReStat().isNowCommError()) {
                        // 現在ＲＥ通信異常発生中の場合
                        sendGroup.setKeisokuErrCd(KeisokuErrCd.COMM_TRBL);
                        sendGroup.setKeisoku(new Keisoku(KEISOKU_DEFAULT));
                    } else {

                        String strChgAfterMaxVal = KEISOKU_DEFAULT;
                        String strChgAfterMinVal = KEISOKU_DEFAULT;
                        // 日報情報採取電文・繰り返し部のリストのインデックス
                        int index = record.getKeisokuno() - 1;

                        // CWK2-0111 FC 削除開始
//                      if (record.getKeisokuno() <= recvBO.getTeikokuValInfoList()
//                                      .size()) {
//                          // 定刻計測情報が通知された場合
                        // CWK2-0111 FC 削除終了

                            // CWK2-0111 FC 修正開始
//                          measVal = recvBO.getTeikokuValInfoList().get(index)
//                                          .toString();
//                          if (MHH.isDebug()) {
//                              MHH.debug("計測端子番号： " + (record.getKeisokuno())
//                                              + ", 計測情報： " + measVal);
//                          }
                            if (record.getKeisokuno() <= recvBO.getTeikokuValInfoList().size()) {
                                // 定刻計測情報が通知された場合
                                measVal = recvBO.getTeikokuValInfoList().get(index)
                                                .toString();
                                if (MHH.isDebug()) {
                                    MHH.debug("計測端子番号： " + (record.getKeisokuno())
                                                    + ", 計測情報： " + measVal);
                                }
                            } else {
                                // 定刻計測情報が通知されなかった場合
                                measVal = KEISOKU_DEFAULT;
                                if (MHH.isDebug()) {
                                    MHH.debug("計測端子番号： " + (record.getKeisokuno())
                                                + ", 計測情報通知なし");
                                }
                            }
                            // CWK2-0111 FC 修正終了

                            // 計測端子変換取得
                            MeasValChgGet measValChg = new MeasValChgGet();
                            keisokuErrCd = (byte) measValChg.chgMeasInfo(record
                                            .getKeisokutansisbtCd(), record.getBairitu(),
                                            record.getHosei(), record.getKyokusei(),
                                            measVal);
                            chgaftermeasval = measValChg.getchgaftermeasval();
                            if (chgaftermeasval != null) {
                                // CWK2-0023 SI4 修正開始
                                // strChgaftermeasval = record.getKyokusei().equals(KyokuseiConstants.MINUS)
                                //               ? chgaftermeasval.abs().toString() : chgaftermeasval.toString();
                                strChgaftermeasval = chgaftermeasval.toString();
                                // CWK2-0023 SI4 修正終了
                            }

                            sendGroup.setKeisoku(new Keisoku(strChgaftermeasval));
                            sendGroup.setKeisokuErrCd(new KeisokuErrCd(keisokuErrCd));

                        // CWK2-0111 FC 削除開始
//                      } else {
//                          // 定刻計測情報が通知されなかった場合
//
//                          if (MHH.isDebug()) {
//                              MHH.debug("計測端子番号： " + (record.getKeisokuno())
//                                              + ", 計測情報通知なし");
//                          }
//                          sendGroup.setKeisoku(new Keisoku(KEISOKU_DEFAULT));
//                          sendGroup.setKeisokuErrCd(KeisokuErrCd.NON_GET);
//                      }
                        // CWK2-0111 FC 削除終了

                        if (recvBO.getMaxMinValMeasInfoGroupList().size() != 0) {
                            // 最大最小値計測情報が０件以外の場合

                            // 日報情報採取電文・最大最小値計測情報（繰り返し部）
                            MaxMinKeisokuGroup maxMinGroup = new MaxMinKeisokuGroup();

                            // CWK2-0111 FC 削除開始
                            //if (record.getKeisokuno() <= recvBO
                            //                .getMaxMinValMeasInfoGroupList().size()) {
                            //    // 最大最小値計測情報が通知された場合
                            // CWK2-0111 FC 削除終了

                                // CWK2-0111 FC 修正開始
                                //// 最大値
                                //max = ((MaxMinValMeasInfoGroup) recvBO
                                //                .getMaxMinValMeasInfoGroupList().get(index))
                                //                .getMax().toString();
                                //// 計測端子変換取得
                                //MeasValChgGet maxValChg = new MeasValChgGet();
                                //maxKeisokuErrCd = (byte) maxValChg.chgMeasInfo(record.
                                //                getKeisokutansisbtCd(), record.getBairitu(),
                                //                record.getHosei(), record
                                //                .getKyokusei(), max);
                                //chgAfterMax = maxValChg.getchgaftermeasval();
                                // 最大値
                                if (record.getKeisokuno() <= recvBO
                                                .getMaxMinValMeasInfoGroupList().size()) {
                                    // 最大最小値計測情報が通知された場合
                                    max = ((MaxMinValMeasInfoGroup) recvBO
                                                    .getMaxMinValMeasInfoGroupList().get(index))
                                                    .getMax().toString();
                                } else {
                                    // 最大最小値計測情報が通知されなかった場合
                                    max = KEISOKU_DEFAULT;
                                }
                                // 計測端子変換取得
                                // CWK2-0047S後 削除行
                                //if (!KEISOKU_DEFAULT.equals(max)) {
                                    MeasValChgGet maxValChg = new MeasValChgGet();
                                    maxKeisokuErrCd = (byte) maxValChg.chgMeasInfo(record.
                                                    getKeisokutansisbtCd(), record.getBairitu(),
                                                    record.getHosei(), record
                                                    .getKyokusei(), max);
                                    chgAfterMax = maxValChg.getchgaftermeasval();
                                // CWK2-0047S後 削除行
                                //}
                                // CWK2-0111 FC 修正終了
                                if (chgAfterMax != null) {
                                    // CWK2-0023 SI4 修正開始
                                    // strChgAfterMaxVal = record.getKyokusei().equals(KyokuseiConstants.MINUS)
                                    //               ? chgAfterMax.abs().toString() : chgAfterMax.toString();
                                    strChgAfterMaxVal = chgAfterMax.toString();
                                    // CWK2-0023 SI4 修正終了
                                }
                                maxMinGroup.setMaxKeisokuErrCd(new KeisokuErrCd(maxKeisokuErrCd));
                                // CWK2-0111 FC 修正開始
                                //maxMinGroup.setMax(new Keisoku(strChgAfterMaxVal));
                                //maxMinGroup.setMaxHm(((MaxMinValMeasInfoGroup) recvBO
                                //                .getMaxMinValMeasInfoGroupList().get(index))
                                //                .getMaxHm());
                                // CWK2-0047S後 削除開始
                                //if (record.getKeisokuno() <= recvBO
                                //                .getMaxMinValMeasInfoGroupList().size()) {
                                //    // 最大最小値計測情報が通知された場合
                                //    maxMinGroup.setMax(new Keisoku(strChgAfterMaxVal));
                                //} else {
                                //    // 最大最小値計測情報が通知されなかった場合
                                //    maxMinGroup.setMax(new Keisoku(KEISOKU_DEFAULT));
                                //}
                                //if (!KEISOKU_DEFAULT.equals(maxMinGroup.getMax().toString())) {
                                //    maxMinGroup.setMaxHm(((MaxMinValMeasInfoGroup) recvBO
                                //                    .getMaxMinValMeasInfoGroupList().get(index))
                                //                    .getMaxHm());
                                //} else {
                                //    maxMinGroup.setMaxHm(new DetectTime(KEISOKUTIME_DEFAULT));
                                //}
                                // CWK2-0047S後 削除終了
                                // CWK2-0111 FC 修正終了

                                // CWK2-0111 FC 修正開始
                                //// 最小値
                                //min = ((MaxMinValMeasInfoGroup) recvBO
                                //                .getMaxMinValMeasInfoGroupList().get(index))
                                //                .getMin().toString();
                                //// 計測端子変換取得
                                //MeasValChgGet minValChg = new MeasValChgGet();
                                //minKeisokuErrCd = (byte) minValChg.chgMeasInfo(record.
                                //                getKeisokutansisbtCd(), record.getBairitu(),
                                //                record.getHosei(), record
                                //                .getKyokusei(), min);
                                //chgAfterMin = minValChg.getchgaftermeasval();
                                // 最小値
                                if (record.getKeisokuno() <= recvBO
                                                .getMaxMinValMeasInfoGroupList().size()) {
                                    // 最大最小値計測情報が通知された場合
                                    min = ((MaxMinValMeasInfoGroup) recvBO
                                                    .getMaxMinValMeasInfoGroupList().get(index))
                                                    .getMin().toString();
                                } else {
                                    // 最大最小値計測情報が通知されなかった場合
                                    min = KEISOKU_DEFAULT;
                                }
                                // 計測端子変換取得
                                // CWK2-0047S後 削除行
                                //if (!KEISOKU_DEFAULT.equals(min)) {
                                    MeasValChgGet minValChg = new MeasValChgGet();
                                    minKeisokuErrCd = (byte) minValChg.chgMeasInfo(record.
                                                    getKeisokutansisbtCd(), record.getBairitu(),
                                                    record.getHosei(), record
                                                    .getKyokusei(), min);
                                    chgAfterMin = minValChg.getchgaftermeasval();
                                // CWK2-0047S後 削除行
                                //}
                                // CWK2-0111 FC 修正終了
                                if (chgAfterMin != null) {
                                    // CWK2-0023 SI4 修正開始
                                    // strChgAfterMinVal = record.getKyokusei().equals(KyokuseiConstants.MINUS)
                                    //               ? chgAfterMin.abs().toString() : chgAfterMin.toString();
                                    strChgAfterMinVal = chgAfterMin.toString();
                                    // CWK2-0023 SI4 修正終了
                                }
                                maxMinGroup.setMinKeisokuErrCd(new KeisokuErrCd(minKeisokuErrCd));
                                // CWK2-0111 FC 修正開始
                                //maxMinGroup.setMin(new Keisoku(strChgAfterMinVal));
                                //maxMinGroup.setMinHm(((MaxMinValMeasInfoGroup) recvBO
                                //                .getMaxMinValMeasInfoGroupList().get(index))
                                //                .getMinHm());
                                // CWK2-0047S後 削除開始
                                //if (record.getKeisokuno() <= recvBO
                                //                .getMaxMinValMeasInfoGroupList().size()) {
                                //    // 最大最小値計測情報が通知された場合
                                //    maxMinGroup.setMin(new Keisoku(strChgAfterMinVal));
                                //} else {
                                //    // 最大最小値計測情報が通知されなかった場合
                                //    maxMinGroup.setMin(new Keisoku(KEISOKU_DEFAULT));
                                //}
                                //if (!KEISOKU_DEFAULT.equals(maxMinGroup.getMin().toString())) {
                                //    maxMinGroup.setMinHm(((MaxMinValMeasInfoGroup) recvBO
                                //                    .getMaxMinValMeasInfoGroupList().get(index))
                                //                    .getMinHm());
                                //} else {
                                //    maxMinGroup.setMinHm(new DetectTime(KEISOKUTIME_DEFAULT));
                                //}
                                // CWK2-0047S後 削除終了
                                // CWK2-0111 FC 修正終了
                                // CWK2-0047S後 追加開始
                                // 最大値を設定
                                maxMinGroup.setMax(new Keisoku(strChgAfterMaxVal));
                                // 最小値を設定
                                maxMinGroup.setMin(new Keisoku(strChgAfterMinVal));
                                if (record.getKeisokuno() <= recvBO.getMaxMinValMeasInfoGroupList().size()) {
                                    // 最大最小値計測情報が通知された場合
                                    // 最大値時刻を設定
                                    maxMinGroup.setMaxHm(((MaxMinValMeasInfoGroup) recvBO
                                            .getMaxMinValMeasInfoGroupList().get(index))
                                            .getMaxHm());
                                    // 最小値時刻を設定
                                    maxMinGroup.setMinHm(((MaxMinValMeasInfoGroup) recvBO
                                            .getMaxMinValMeasInfoGroupList().get(index))
                                            .getMinHm());
                                } else {
                                    // 最大最小値計測情報が通知されなかった場合
                                    // デフォルトの最大値時刻を設定
                                    maxMinGroup.setMaxHm(new DetectTime(KEISOKUTIME_DEFAULT));
                                    // デフォルトの最小値時刻を設定
                                    maxMinGroup.setMinHm(new DetectTime(KEISOKUTIME_DEFAULT));
                                }
                                // CWK2-0047S後 追加終了
                            // CWK2-0111 FC 削除開始
//                          } else {
//                              // 最大最小値計測情報が通知されなかった場合
//                              maxMinGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
//                              maxMinGroup.setMax(new Keisoku(KEISOKU_DEFAULT));
//                              maxMinGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
//                              maxMinGroup.setMin(new Keisoku(KEISOKU_DEFAULT));
//                          }
                            // CWK2-0111 FC 削除終了
                            maxMinKeisokuGroupList.add(maxMinGroup);
                        }
                    }
                } else if (recvBO.getProcResult().isAbnormal()) {
                    // NG 応答時
                    sendGroup.setKeisokuErrCd(KeisokuErrCd.RGLT);
                    sendGroup.setKeisoku(new Keisoku(KEISOKU_DEFAULT));
                }
                sendGroup.setSotiId(new SotiId(record.getSotiId()));
                sendGroup.setKeisokuNo(new KeisokuNo((short) record.getKeisokuno()));
                sendGroupList.add(sendGroup);
            }
            sendBO.setCenterDivId(recvBO.getCenterDivId());
            sendBO.setReUaNo(recvBO.getReUaNo());
            sendBO.setTeikokuValClockInfo(recvBO.getTteikokuValClockInfo());
            sendBO.setProcResult(recvBO.getProcResult());
            sendBO.setErrCd(recvBO.getErrCd());
            if (recvBO.getProcResult().isNormal()) {
                sendBO.setReStat(recvBO.getReStat());
            }
            sendBO.setGroupList(sendGroupList);
            sendBO.setMaxMinValClockInfo(recvBO.getMaxMinValClockInfo());
            sendBO.setMaxMinKeisokuGroupList(maxMinKeisokuGroupList);

            // 東西 OPC 識別 CD は MURE/IMRE から受信した電文から (ヘルパーメソッド経由で)
            // 取得します。
            sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
            sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            if (MHH.isDebug()) {
                MHH.debug("日報情報採取電文：" + sendBO.toString());
            }
            // 計測情報収集サーバへ電文を送信
            sendToMeasurementServer(recvBO.getIpAddress(), sendBO);

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractMureMessage req = (AbstractMureMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報転送装置 IDを取得します。</p>
     * <p>[詳 細] 情報転送装置テーブルを検索します。</p>
     * <p>[備 考] 情報転送装置テーブルから取得できない場合は明示的に null を返却します。</p>
     * @param conn データベースコネクション
     * @param centerDivId センタ接続装置 ID
     * @param xferuaNo 情報転送装置 ID
     * @param genyouFlg 現用フラグ
     * @return 情報転送装置 ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String getXferId(DBConnection conn, String centerDivId, int xferuaNo,
                    int genyouFlg) throws SQLException {

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);

        selClause.setDistinct(true);
        selClause.column("A_XFER_ID");

        // 検索条件
        where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
        where.intColumn("A_XFERUA_NO").equal(xferuaNo);
        where.intColumn("A_GENYOU_FLG").equal(genyouFlg);

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_XFER",
                        selClause, where, hintClauseSel).iterator();
        String xferId = null;
        if (it.hasNext()) {
            HashMap data = (HashMap) it.next();
            xferId = ((String) data.get("A_XFER_ID"));
        }
        return xferId;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     */
    private static void writeErrorLogMsg(String functionName, String userId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0124 FC2 対応により削除。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     * @param table テーブル名
     * @param key 検索キー
     */
//    private static void writeDBErrorLog(String functionName, String userId, String table,
//                    String key) {
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(functionName);
//        logHelper.setUserId(userId);
//        logHelper.setMessageId(ERR_DB);
//        logHelper.setMessageValues(new Object[] {table, key});
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0124 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザ ID
     * @param table テーブル名
     * @param key 検索キー
     */
    private static void writeDBWarningLog(String functionName, String userId, String table,
                    String key) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_DB);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }
}

/*
 * $Log: DayReptMeasInfoBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
