package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.util.ArrayList;
//CWK2-0054FC 追加
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWK2-0089 SI3 リソース改善 削除
//import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0089 SI3 リソース改善 削除開始
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0089 SI3 リソース改善 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
//CW22-0202SI 追加行
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportStatusChgAndDelBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
//CWK2-0089 SI3 リソース改善 削除
//import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CW22-0211SI 追加行
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;

/**
 * <p>[概 要] 対応基本・履歴情報ステータス変更・削除ビジネスロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/20 CWK2-0089SI3 リソース改善対応。
 *            2006/03/31 CWK2-0127SI4 対応。
 *            2006/05/18 CWK2-0054FC  対応。
 *            2006/06/03 CWK2-0083PT2 対応。
 *            2006/06/12 CWK2-0158PT2 対応。
 *            2006/09/11 CWK2-0092FC2 対応。
 *            2007/02/08 v2_2-50 変更。
 *            2007/03/12 CW22-0176SI 対応。
 *            2007/03/20 CW22-0202SI 対応。
 *            2007/03/21 CW22-0211SI 対応。
 *            2007/03/27 CW22-0179SI 対応。
 *            2007/03/27 CW22-0248SI 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/02/20 内海 淳   CWK2-0089SI3 リソース改善対応
 * @author 2006/03/31 内海 淳   CWK2-0127SI4 対応
 * @author 2006/05/18 内海 淳   CWK2-0054FC  対応
 * @author 2006/06/03 内海 淳   CWK2-0083PT2 対応
 * @author 2006/06/12 藤本 勇人 CWK2-0158PT2 対応
 * @author 2006/09/11 山口 優   CWK2-0092FC2 対応
 * @author 2007/02/08 小西仁志 v2_2-50変更
 * @author 2007/03/12 小西仁志 CW22-0176SI 対応
 * @author 2007/03/20 寺下 真理子 CW22-0202SI 対応
 * @author 2007/03/21 松島 寿  CW22-0211SI 対応
 * @author 2007/03/27 松島 寿  CW22-0179SI 対応
 * @author 2007/03/27 松島 寿  CW22-0248SI 対応
 */
public class SComSupportStatusChgAndDelBC
        extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportStatusChgAndDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本・履歴情報ステータス変更・削除ビジネスロジック";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportStatusChgAndDelBC";

    //CWK2-0054FC 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("",
            "SComSupportStatusChgAndDelBC");
    //CWK2-0054FC 追加終了

    /**
     * ヒント句です。
     */
    private static final String HINT_DEL = DBUtil.createDelHint("",
            "SComSupportStatusChgAndDelBC");

    /**
     * ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("",
            "SComSupportStatusChgAndDelBC");

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
        getMessageHandlingHelper(SComSupportStatusChgAndDelBC.class);

    //v2_2-50追加開始
    // CW22-0179SI 削除開始
    ///**
    // * 更新権限なしの場合に出力するダイアログのメッセージ ID です。
    // */
    //private static final String UPDATE_ERROR_DIALOG = "CF15017";
    // CW22-0179SI 削除終了

    /**
     * ＤＢ更新競合の場合に出力するダイアログのメッセージ ID です。
     */
    private static final String LOCK_ERROR_DIALOG = "CF15016";

    /**
     * 該当データ無しの場合に出力するダイアログのメッセージ ID です。
     */
    private static final String DATA_ERROR_DIALOG = "CF15010";

    /**
     * システムエラーの場合に出力するダイアログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * 激甚切替中エラーの場合に出力するダイアログのメッセージ ID です。
     */
    private static final String SVRE_ERROR_DIALOG = "CZ00116";

    /**
     * ＤＢ更新エラーの場合に出力するダイアログのメッセージ ID です。
     */
    private static final String DB_ERROR_DIALOG = "CZ00101";

    /**
     * Oracle RDBMS エラーメッセージに含まれるエラーコードの長さです。
     */
    private static final int ERROR_CODE_LENGTH = 9;
    //v2_2-50追加終了

    /**
     * パラメータ不正の場合のメッセージIDです。
     */
    private static final String ERROR_ID_PARAM = "CZ00122";

    /**
     * DB更新競合の場合のメッセージIDです。
     */
    private static final String ERROR_ID_LOCK = "CZ00120";

    /**
     * DBエラーの場合のメッセージIDです。
     */
    private static final String ERROR_ID_DB = "CZ00101";

    /**
     * 既に削除されていた場合のメッセージIDです。
     */
    private static final String ERROR_ID_DEL = "CZ00121";

    /**
     * 重複エラーメッセージIDです。
     */
    private static final String TYOUFUKU_ERROR = "CF16011";

    //CWK2-0089 SI3 リソース改善 追加開始
    /**
     * システムエラーメッセージIDです。
     */
    private static final String SYSTEM_ERROR = "CZ00102";
    //CWK2-0089 SI3 リソース改善 追加終了

    //v2_2-50追加開始
    //CW22-0202SI 削除開始
    ///**
    // *  ＳＣ引継ぎ状態：引継ぎ済み
    // */
    //private static final String SC_SAIHIKITSUGI_NAME = "再";
    //CW22-0202SI 削除終了

    /**
     *  ＳＣ引継ぎ状態：再引継ぎ
     */
    private static final int SC_SAIHIKITSUGI = 2;
    //v2_2-50追加終了

    //CW22-0202SI 追加開始
    /**
     *  ＳＣ引継ぎ状態：再引継ぎ
     */
    private static final String SC_SAIHIKITSUGI_FLG = "2";
    //CW22-0202SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     */
    public SComSupportStatusChgAndDelBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 対応基本・履歴情報ステータス変更・削除を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SComSupportStatusChgAndDelBO reqBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (reqBO.isSingleTransactionFlg()) {
            doSingleTransaction(context);
        } else {
            doOneByOne(context);
        }
    }

    /**
     * <p>[概 要] 対応基本・履歴情報ステータス変更・削除を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doOneByOne(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SComSupportStatusChgAndDelBO reqBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SComSupportStatusChgAndDelBO resBO = new SComSupportStatusChgAndDelBO(reqBO);

        try {
            // 処理結果
            int ngcount = 0;

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.FIN) {
                // 対応完了の場合

                long[] idList = reqBO.getTaiouIdList();
                String[] noList = reqBO.getTaiouNoList();
                List okList = new ArrayList();
                List ngList = new ArrayList();
                String ngListText = "";
                if (idList == null || idList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                } else if (idList.length == 1) {
                    try {
                        supportEnd(context);
                    } finally {
                        resBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    }
                    return;
                }

                if (reqBO.getTaiouEndNm() == null) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                }

                for (int i = 0; i < idList.length; i++) {
                    boolean okFlag = false;
                    SComSupportStatusChgAndDelBO req = new SComSupportStatusChgAndDelBO(reqBO);
                    req.setTaiouIdList(new long[]{idList[i]});
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                    try {
                        supportEnd(context);
                        conn.commit();
                        okFlag = true;
                    } catch (Exception e) {
                        // 結果格納BO
                        AbstractCsMessage res = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                        if (res != null) {
                            String errCd = res.getProcessResult();
                            if (errCd != null) {
                                if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED)
                                    || errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_DELETED)) {
                                    okFlag = true;
                                }
                            }
                        }
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (Exception ee) {
                                //CWK2-0089 SI3 リソース改善 追加
                                writeWarningLog(SYSTEM_ERROR, req.getUserId(), ee);
                            }
                        }
                    }
                    if (okFlag) {
                        okList.add(new Long(idList[i]));
                    } else {
                        ngcount++;
                        if (ngcount % 10 == 0) {
                            ngListText = ngListText + "\n";
                        }
                        ngList.add(new Long(idList[i]));
                        if (noList != null && noList.length > i && noList[i] != null) {
                            ngListText = ngListText + "," + noList[i];
                        } else {
                            ngListText = ngListText + "," + idList[i];
                        }
                    }
                }
                resBO.setOkList(okList);
                resBO.setNgList(ngList);
                if (!ngList.isEmpty()) {
                    resBO.setProcessResult(ProcessResultConstants.ERROR);
                    resBO.setDialogMessageId("CF12005");
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage("CF12005",
                            new String[]{"[" + ngListText.substring(1) + "]\n"}));
                    throw new EscapeBusinessComponentException();
                }

            } else if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.RESET) {
                // 再対応の場合

                long[] idList = reqBO.getTaiouIdList();
                String[] noList = reqBO.getTaiouNoList();
                List okList = new ArrayList();
                List ngList = new ArrayList();
                String ngListText = "";
                if (idList == null || idList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                }

                for (int i = 0; i < idList.length; i++) {
                    if (MHH.isDebug()) {
                        MHH.debug("「対応基本ID」:" + idList[i]);
                        //CWK2-0127SI4 修正開始
                        //MHH.debug("「対応基本NO」:" + noList[i]);
                        if (noList != null) {
                            MHH.debug("「対応基本NO」:" + noList[i]);
                        }
                        //CWK2-0127SI4 修正終了
                    }
                    boolean okFlag = false;
                    SComSupportStatusChgAndDelBO req = new SComSupportStatusChgAndDelBO(reqBO);
                    req.setTaiouIdList(new long[]{idList[i]});
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                    try {
                        supportRedo(context);
                        conn.commit();
                        okFlag = true;
                    } catch (Exception e) {
                        // 結果格納BO
                        AbstractCsMessage res = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                        if (res != null) {
                            String errCd = res.getProcessResult();
                            if (errCd != null) {
                                if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED)
                                    || errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_DELETED)) {
                                    okFlag = true;
                                }
                            }
                        }
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (Exception ee) {
                                //CWK2-0089 SI3 リソース改善 追加
                                writeWarningLog(SYSTEM_ERROR, req.getUserId(), ee);
                            }
                        }
                    }
                    if (okFlag) {
                        okList.add(new Long(idList[i]));
                    } else {
                        ngcount++;
                        if (ngcount % 10 == 0) {
                            ngListText = ngListText + "\n";
                        }
                        ngList.add(new Long(idList[i]));
                        if (noList != null && noList.length > i && noList[i] != null) {
                            ngListText = ngListText + "," + noList[i];
                        } else {
                            ngListText = ngListText + "," + idList[i];
                        }
                    }
                }
                resBO.setOkList(okList);
                resBO.setNgList(ngList);
                if (!ngList.isEmpty()) {
                    resBO.setProcessResult(ProcessResultConstants.ERROR);
                    resBO.setDialogMessageId("CF12006");
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage("CF12006",
                            new String[]{"[" + ngListText.substring(1) + "]\n"}));
                    throw new EscapeBusinessComponentException();
                }

            } else if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.DELETE) {
                // 対応削除の場合

                long[] idList = reqBO.getTaiouIdList();
                String[] noList = reqBO.getTaiouNoList();
                List okList = new ArrayList();
                List ngList = new ArrayList();
                String ngListText = "";

                if (idList == null || idList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                } else if (idList.length == 1) {
                    try {
                        supportBasicDelete(context);
                    } finally {
                        resBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    }
                    return;
                }

                for (int i = 0; i < idList.length; i++) {
                    boolean okFlag = false;
                    SComSupportStatusChgAndDelBO req = new SComSupportStatusChgAndDelBO(reqBO);
                    req.setTaiouIdList(new long[]{idList[i]});
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                    try {
                        supportBasicDelete(context);
                        conn.commit();
                        okFlag = true;
                    } catch (Exception e) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (Exception ee) {
                                //CWK2-0089 SI3 リソース改善 追加
                                writeWarningLog(SYSTEM_ERROR, req.getUserId(), ee);
                            }
                        }
                    }
                    if (okFlag) {
                        okList.add(new Long(idList[i]));
                    } else {
                        ngcount++;
                        if (ngcount % 10 == 0) {
                            ngListText = ngListText + "\n";
                        }
                        ngList.add(new Long(idList[i]));
                        if (noList != null && noList.length > i && noList[i] != null) {
                            ngListText = ngListText + "," + noList[i];
                        } else {
                            ngListText = ngListText + "," + idList[i];
                        }
                    }
                }
                resBO.setOkList(okList);
                resBO.setNgList(ngList);
                if (!ngList.isEmpty()) {
                    resBO.setProcessResult(ProcessResultConstants.ERROR);
                    resBO.setDialogMessageId("CF12008");
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage("CF12008",
                            new String[]{"[" + ngListText.substring(1) + "]\n"}));
                    throw new EscapeBusinessComponentException();
                }

            } else if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.DELETE_R) {
                // 対応履歴削除の場合

                long[] idList = reqBO.getTaiouRidList();
                List okList = new ArrayList();
                List ngList = new ArrayList();
                if (idList == null || idList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                } else if (idList.length == 1) {
                    try {
                        supportHistoryDelete(context);
                    } finally {
                        resBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    }
                    return;
                }

                for (int i = 0; i < idList.length; i++) {
                    boolean okFlag = false;
                    SComSupportStatusChgAndDelBO req = new SComSupportStatusChgAndDelBO(reqBO);
                    req.setTaiouRidList(new long[]{idList[i]});
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                    try {
                        supportHistoryDelete(context);
                        conn.commit();
                        okFlag = true;
                    } catch (Exception e) {
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (Exception ee) {
                                //CWK2-0089 SI3 リソース改善 追加
                                writeWarningLog(SYSTEM_ERROR, req.getUserId(), ee);
                            }
                        }
                    }
                    if (okFlag) {
                        okList.add(new Long(idList[i]));
                    } else {
                        ngList.add(new Long(idList[i]));
                    }
                }
                resBO.setOkList(okList);
                resBO.setNgList(ngList);
                if (!ngList.isEmpty()) {
                    resBO.setProcessResult(ProcessResultConstants.ERROR);
                    resBO.setDialogMessageId("CF15006");
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage("CF15006",
                        new String[]{"" + idList.length, "" + ngList.size()}));
                    throw new EscapeBusinessComponentException();
                }
            } else if (reqBO.getReqSbtCd() == 0) {
                // 記事・停電原因一括更新

                long[] idList = reqBO.getTaiouIdList();
                String[] noList = reqBO.getTaiouNoList();
                List okList = new ArrayList();
                List ngList = new ArrayList();
                String ngListText = "";

                if (idList == null || idList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                } else if (idList.length == 1) {
                    try {
                        kijiUpdate(context);
                    } finally {
                        resBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    }
                    return;
                }

                for (int i = 0; i < idList.length; i++) {
                    boolean okFlag = false;
                    SComSupportStatusChgAndDelBO req = new SComSupportStatusChgAndDelBO(reqBO);
                    req.setTaiouIdList(new long[]{idList[i]});
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                    try {
                        kijiUpdate(context);
                        conn.commit();
                        okFlag = true;
                    } catch (Exception e) {
                        // 結果格納BO
                        AbstractCsMessage res = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                        if (res != null) {
                            String errCd = res.getProcessResult();
                            if (errCd != null) {
                                if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED)
                                    || errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_DELETED)) {
                                    okFlag = true;
                                }
                            }
                        }
                        if (conn != null) {
                            try {
                                conn.rollback();
                            } catch (Exception ee) {
                                //CWK2-0089 SI3 リソース改善 追加
                                writeWarningLog(SYSTEM_ERROR, req.getUserId(), ee);
                            }
                        }
                    }
                    if (okFlag) {
                        okList.add(new Long(idList[i]));
                    } else {
                        ngcount++;
                        if (ngcount % 10 == 0) {
                            ngListText = ngListText + "\n";
                        }
                        ngList.add(new Long(idList[i]));
                        if (noList != null && noList.length > i && noList[i] != null) {
                            ngListText = ngListText + "," + noList[i];
                        } else {
                            ngListText = ngListText + "," + idList[i];
                        }
                    }
                }
                resBO.setOkList(okList);
                resBO.setNgList(ngList);
                if (!ngList.isEmpty()) {
                    resBO.setProcessResult(ProcessResultConstants.ERROR);
                    resBO.setDialogMessageId("CF12007");
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage("CF12007",
                            new String[]{"[" + ngListText.substring(1) + "]\n"}));
                    throw new EscapeBusinessComponentException();
                }
            //v2_2-50変更開始
            //}
            } else if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.UPDATE) {
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, getUpdateBO(reqBO));
                String errorCode = new String();
                try {
                    IBusinessComponent bc = new SComSupportBasicEntryBC(context);
                    bc.action();
                    //CW22-0176SI修正開始
                    // 結果格納BO
                    //SComSupportBasicEntryBO resCom =
                    //   (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    //if (resCom != null) {
                    //    if (!ProcessResultConstants.ERROR.equals(resCom.getProcessResult())) {
                    //        //処理が正常に行われた場合
                    //        SupportBasicOutputBO[] taiouDataList = reqBO.getTaiouDataList();
                    //        taiouDataList[0].setScHikitugiFlg(SC_SAIHIKITSUGI);
                    //        taiouDataList[0].setScHikitugiFlgNm(SC_SAIHIKITSUGI_NAME);
                    //        resBO = new SComSupportStatusChgAndDelBO(reqBO);
                    //    } else {
                    //        //エラーが発生している場合
                    //        throw new EscapeBusinessComponentException();
                    //    }
                    //}
                //} catch (EscapeBusinessComponentException e) {
                //    //結果格納BO
                //    SComSupportBasicEntryBO errBO =
                //        (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                //    resBO.setProcessResult(ProcessResultConstants.ERROR);
                //    switch (errBO.getErrorNaiyo()) {
                //    //エラー内容を判断してエラーメッセージを設定する。
                //    case SComSupportBasicEntryBO.ERROR_NAIYO_LOCK:
                //        resBO.setDialogMessageId(LOCK_ERROR_DIALOG);
                //        resBO.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR_DIALOG));
                //        break;
                //    case SComSupportBasicEntryBO.ERROR_NAIYO_DB:
                //        resBO.setDialogMessageId(UPDATE_ERROR_DIALOG);
                //        resBO.setDialogMessage(MessageHandlerUtil.getMessage(UPDATE_ERROR_DIALOG));
                //        break;
                //    case SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE:
                //        resBO.setDialogMessageId(DATA_ERROR_DIALOG);
                //        resBO.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ERROR_DIALOG));
                //        break;
                //    default:
                //        resBO.setDialogMessageId(errBO.getDialogMessageId());
                //        resBO.setDialogMessage(errBO.getDialogMessage());
                //    }
                //    throw e;
                } catch (BusinessComponentException e) {
                    if (e.getMessage() != null) {
                        //ＳＱＬエラーコード設定
                        errorCode = new String(e.getMessage().substring(0, ERROR_CODE_LENGTH));
                    }

                } finally {
                    // 結果格納BO
                    SComSupportBasicEntryBO resCom =
                        (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                    if (resCom != null) {
                        if (!ProcessResultConstants.ERROR.equals(resCom.getProcessResult())) {
                            //処理が正常に行われた場合

                            //CW22-0202SI 追加開始
                            //SC再引継ぎ名称です。
                            String scHikitugiFlgNm = null;
                            try {
                                //SC再引継ぎ名称を取得します。
                                //汎用コードマスタクラスを使用してタイマー値を取得します。
                                scHikitugiFlgNm = MultipurpCodeManager.getMultipurpCode(conn,
                                                                                 MultipurpCodeManager.SC_TRANSFER_FLG,
                                                                                 SC_SAIHIKITSUGI_FLG,
                                                                                 MultipurpCodeManager.CODE_PROP_NM);

                            } catch (SQLException e) {
                                throw new BusinessComponentException(e.getMessage(), e);
                            }
                            //CW22-0202SI 追加終了

                            SupportBasicOutputBO[] taiouDataList = reqBO.getTaiouDataList();
                            taiouDataList[0].setScHikitugiFlg(SC_SAIHIKITSUGI);
                            //CW22-0202SI 修正開始
                            //taiouDataList[0].setScHikitugiFlgNm(SC_SAIHIKITSUGI_NAME);
                            taiouDataList[0].setScHikitugiFlgNm(scHikitugiFlgNm);
                            //CW22-0202SI 修正終了
                            resBO = new SComSupportStatusChgAndDelBO(reqBO);

                        } else {
                            resBO.setProcessResult(ProcessResultConstants.ERROR);

                            switch (resCom.getErrorNaiyo()) {
                            //エラー内容を判断してエラーメッセージを設定する
                            case SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE:
                                resBO.setDialogMessageId(SYSTEM_ERROR_DIALOG);
                                resBO.setDialogMessage(MessageHandlerUtil.getMessage(SYSTEM_ERROR_DIALOG));
                                break;
                            case SComSupportBasicEntryBO.ERROR_NAIYO_SVRE:
                                resBO.setDialogMessageId(SVRE_ERROR_DIALOG);
                                resBO.setDialogMessage(MessageHandlerUtil.getMessage(SVRE_ERROR_DIALOG));
                                break;
                            // CW22-0179SI 削除開始
                            //case SComSupportBasicEntryBO.ERROR_NAIYO_UPD_AUTH_NONE:
                            //    resBO.setDialogMessageId(UPDATE_ERROR_DIALOG);
                            //    resBO.setDialogMessage(MessageHandlerUtil.getMessage(UPDATE_ERROR_DIALOG));
                            //    // CW22-0211SI 追加行
                            //    resBO.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                            //    break;
                            // CW22-0179SI 削除終了
                            case SComSupportBasicEntryBO.ERROR_NAIYO_LOCK:
                                resBO.setDialogMessageId(LOCK_ERROR_DIALOG);
                                resBO.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR_DIALOG));
                                // CW22-0211SI 追加行
                                resBO.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                                break;
                            case SComSupportBasicEntryBO.ERROR_NAIYO_DB:
                                resBO.setDialogMessageId(DB_ERROR_DIALOG);
                                resBO.setDialogMessage(MessageHandlerUtil.getMessage(
                                        DB_ERROR_DIALOG, new String[]{"" + errorCode}));
                                break;
                            case SComSupportBasicEntryBO.ERROR_NAIYO_SYSTEM:
                                resBO.setDialogMessageId(SYSTEM_ERROR_DIALOG);
                                resBO.setDialogMessage(MessageHandlerUtil.getMessage(SYSTEM_ERROR_DIALOG));
                                break;
                            case SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE:
                                resBO.setDialogMessageId(DATA_ERROR_DIALOG);
                                resBO.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ERROR_DIALOG));
                                // CW22-0211SI 追加行
                                resBO.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                                break;
                            default:
                                resBO.setDialogMessageId(resCom.getDialogMessageId());
                                resBO.setDialogMessage(resCom.getDialogMessage());
                            }

                            //エラーが発生している場合
                            throw new EscapeBusinessComponentException();
                        }
                    }
                }
                //CW22-0176SI修正終了
            }
            //v2_2-50変更終了
            // 結果正常
            resBO.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }
    }

    /**
     * <p>[概 要] 対応基本・履歴情報ステータス変更・削除を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doSingleTransaction(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SComSupportStatusChgAndDelBO reqBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.FIN) {
            // 対応完了の場合
            supportEnd(context);
        } else if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.RESET) {
            // 再対応の場合
            supportRedo(context);
        } else if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.DELETE) {
            // 対応削除の場合
            supportBasicDelete(context);
        } else if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.DELETE_R) {
            // 対応履歴削除の場合
            supportHistoryDelete(context);
        } else if (reqBO.getReqSbtCd() == 0) {
            // 記事・停電原因の場合
            kijiUpdate(context);
        }
    }

    /**
     * <p>[概 要] 対応履歴情報削除を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void supportHistoryDelete(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SComSupportStatusChgAndDelBO reqBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SComSupportStatusChgAndDelBO resBO = new SComSupportStatusChgAndDelBO(reqBO);
        List list = new ArrayList();

        try {

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.DELETE_R) {
                // 対応履歴削除の場合

                long[] ridList = reqBO.getTaiouRidList();
                if (ridList == null || ridList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                }
                for (int i = 0; i < ridList.length; i++) {
                    list.add(new Long(ridList[i]));
                }

                try {
                    SComDBAccessDAO dao = new SComDBAccessDAO();

                    //CWK2-0054FC 修正開始
                    //String sql = "SELECT A_TAIOU_RID " + "FROM E_TAIOUR "
                    //        + "WHERE ("
                    //        + appendListCondition("A_TAIOU_RID", ridList)
                    //        + ") " + "FOR UPDATE NOWAIT ";
                    String sql = "SELECT " + HINT_SEL + " A_TAIOU_ID, A_TAIOU_RID "
                            + "FROM E_TAIOUR "
                            + "WHERE (" + appendListCondition("A_TAIOU_RID", ridList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    SComDBAccessBO bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    //CWK2-0054FC 追加開始
                    List resultList = bo.getResultList();
                    //CWK2-0054FC 追加終了

                    // 関連ファイル情報更新
                    //CWK2-0054FC 修正開始
                    //sql = "SELECT A_TAIOU_RID FROM " + "E_TAIO_TENP "
                    //        + "WHERE ("
                    //        + appendListCondition("A_TAIOU_RID", ridList)
                    //        + ") " + "FOR UPDATE NOWAIT ";
                    sql = "SELECT " + HINT_SEL + " A_TAIOU_RID "
                            + "FROM E_TAIO_TENP "
                            + "WHERE (" + appendListCondition("A_TAIOU_RID", ridList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    sql = "UPDATE " + HINT_UPD + "E_TAIO_TENP "
                            + "SET A_TAIOU_RID = NULL, "
                            + "A_REC_TIMESTAMP = sysdate, "
                            + "A_REC_UPDATE_ID = '" + reqBO.getPersonalUserId()
                            + "' " + "WHERE ("
                            + appendListCondition("A_TAIOU_RID", ridList)
                            + ") AND A_REN_HAISN_S_ID IS NOT NULL ";

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.update(conn, bo);

                    // 関連ファイル情報削除
                    sql = "DELETE " + HINT_DEL + "FROM E_TAIO_TENP "
                            + "WHERE ("
                            + appendListCondition("A_TAIOU_RID", ridList)
                            + ") AND A_REN_HAISN_S_ID IS NULL ";

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);

                    // 対応履歴削除処理
                    sql = "DELETE " + HINT_DEL + "FROM E_TAIOUR " + "WHERE ("
                            + appendListCondition("A_TAIOU_RID", ridList)
                            + ") ";

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);

                    //CWK2-0054FC 追加開始
                    // 対応進捗更新処理
                    List taiouIdList = convertTaiouIdList(resultList);
                    long taiouId = NullValueConstants.LONG_NULL;
                    SComSupportProgressChangeBO supportProgressChangeBo = null;
                    SComSupportProgressChangeBC supportProgressChangeBc = null;

                    //CWK2-0158PT2 修正開始
                    //　対応基本リストが存在する場合は進捗更新を行う
                    if (taiouIdList != null && taiouIdList.size() > 0) {

                        long [] taiouIdlst = new long [taiouIdList.size()];
                        for (int i = 0; i < taiouIdList.size(); i++) {
                            taiouIdlst[i] = Long.parseLong(taiouIdList.get(i).toString());
                        }

                        sql = "SELECT " + HINT_SEL + " A_TAIOU_ID  "
                        + "FROM E_TAIOU "
                        + "WHERE (" + appendListCondition("A_TAIOU_ID", taiouIdlst) + ") "
                        + "FOR UPDATE NOWAIT";

                        bo = new SComDBAccessBO();
                        bo.setSql(sql);
                        dao.select(conn, bo);

                        for (int i = 0; i < taiouIdList.size(); i++) {
                            taiouId = Long.parseLong(taiouIdList.get(i).toString());

                            supportProgressChangeBo = new SComSupportProgressChangeBO(reqBO);
                            supportProgressChangeBo.setTaiouId(taiouId);
                            context.put(SComSupportProgressChangeBO.REQUEST_MESSAGE_KEY, supportProgressChangeBo);
                            supportProgressChangeBc = new SComSupportProgressChangeBC(context);
                            supportProgressChangeBc.action();
                        }
                        //CWK2-0054FC 追加終了
                    }
                    //CWK2-0158PT2 修正終了

                } catch (SQLException e) {
                    if (e.getErrorCode() == 54) {
                        resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_LOCK_FAIL);
                        resBO.setDialogMessageId(ERROR_ID_LOCK);
                        resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_LOCK));
                        throw new EscapeBusinessComponentException();
                    } else {
                        throw e;
                    }
                }
            }

            // 結果正常
            resBO.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (SQLException e) {
            resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_DB_FAIL);
            resBO.setDialogMessageId(ERROR_ID_DB);
            resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_DB, new String[]{"" + e.getErrorCode()}));
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (resBO.isProcessResultNormal()) {
                resBO.setOkList(list);
            } else {
                resBO.setNgList(list);
            }
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }
    }

    /**
     * <p>[概 要] 対応基本削除を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void supportBasicDelete(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SComSupportStatusChgAndDelBO reqBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SComSupportStatusChgAndDelBO resBO = new SComSupportStatusChgAndDelBO(reqBO);
        List list = new ArrayList();

        try {

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.DELETE) {
                // 対応削除の場合

                long[] idList = reqBO.getTaiouIdList();
                if (idList == null || idList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                }
                for (int i = 0; i < idList.length; i++) {
                    list.add(new Long(idList[i]));
                }

                try {
                    SComDBAccessDAO dao = new SComDBAccessDAO();
                    //CWK2-0054FC 修正開始
                    //String sql = "SELECT " + " A_TAIOU_ID " + "FROM E_TAIOU "
                    //        + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    String sql = "SELECT " + HINT_SEL + " A_TAIOU_ID "
                            + "FROM E_TAIOU "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    SComDBAccessBO bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    // メーカ公開情報削除
                    //CWK2-0054FC 修正開始
                    //sql = "SELECT A_TAIOU_ID FROM E_MAKERKOUKAI " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    sql = "SELECT " + HINT_SEL + " A_TAIOU_ID "
                            + "FROM E_MAKERKOUKAI "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    //CWK2-0054FC 修正開始
                    //sql = "DELETE FROM E_MAKERKOUKAI " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") ";
                    sql = "DELETE " + HINT_DEL + " FROM E_MAKERKOUKAI "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ")";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);

                    // 故障カード情報削除
                    //CWK2-0054FC 修正開始
                    //sql = "SELECT A_TAIOU_ID FROM E_KOSYO " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    sql = "SELECT " + HINT_SEL + " A_TAIOU_ID FROM E_KOSYO "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    //CWK2-0054FC 修正開始
                    //sql = "DELETE FROM E_KOSYO " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") ";
                    sql = "DELETE " + HINT_DEL + " FROM E_KOSYO "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ")";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);

                    // アラーム設定情報削除
                    //CWK2-0054FC 修正開始
                    //sql = "SELECT A_TAIOU_ID FROM E_ALM " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    sql = "SELECT " + HINT_SEL + " A_TAIOU_ID FROM E_ALM "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    sql = "DELETE " + HINT_DEL + "FROM E_ALM " + "WHERE ("
                            + appendListCondition("A_TAIOU_ID", idList) + ") ";

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);

                    // 関連ファイル情報更新
                    //CWK2-0054FC 修正開始
                    //sql = "SELECT A_TAIOU_RID " + "FROM E_TAIO_TENP "
                    //        + "WHERE A_TAIOU_RID IN "
                    //        + "(SELECT A_TAIOU_RID FROM E_TAIOUR " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList)
                    //        + ")) AND A_REN_HAISN_S_ID IS NOT NULL "
                    //        + "FOR UPDATE NOWAIT ";
                    sql = "SELECT " + HINT_SEL + " A_TAIOU_RID "
                            + "FROM E_TAIO_TENP "
                            + "WHERE A_TAIOU_RID IN "
                            + "(SELECT " + HINT_SEL + " A_TAIOU_RID FROM E_TAIOUR "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList)
                            + ")) AND A_REN_HAISN_S_ID IS NOT NULL "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    //CWK2-0054FC 修正開始
                    //sql = "UPDATE " + "E_TAIO_TENP "
                    //        + "SET A_TAIOU_RID = NULL, "
                    //        + "A_REC_TIMESTAMP = sysdate, "
                    //        + "A_REC_UPDATE_ID = '" + reqBO.getPersonalUserId()
                    //        + "' " + "WHERE A_TAIOU_RID IN "
                    //        + "(SELECT A_TAIOU_RID FROM E_TAIOUR " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList)
                    //        + ")) AND A_REN_HAISN_S_ID IS NOT NULL ";
                    sql = "UPDATE " + HINT_UPD + " E_TAIO_TENP "
                            + "SET A_TAIOU_RID = NULL, "
                            + "A_REC_TIMESTAMP = sysdate, "
                            + "A_REC_UPDATE_ID = '" + reqBO.getPersonalUserId() + "' "
                            + "WHERE A_TAIOU_RID IN "
                            + "(SELECT " + HINT_SEL + " A_TAIOU_RID FROM E_TAIOUR "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList)
                            + ")) AND A_REN_HAISN_S_ID IS NOT NULL";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.update(conn, bo);

                    // 関連ファイル情報削除
                    //CWK2-0054FC 修正開始
                    //sql = "SELECT A_TAIOU_RID " + "FROM E_TAIO_TENP "
                    //        + "WHERE A_TAIOU_RID IN "
                    //        + "(SELECT A_TAIOU_RID FROM E_TAIOUR " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList)
                    //        + ")) AND A_REN_HAISN_S_ID IS NULL "
                    //        + "FOR UPDATE NOWAIT ";
                    sql = "SELECT " + HINT_SEL + " A_TAIOU_RID "
                            + "FROM E_TAIO_TENP "
                            + "WHERE A_TAIOU_RID IN "
                            + "(SELECT " + HINT_SEL + " A_TAIOU_RID FROM E_TAIOUR "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList)
                            + ")) AND A_REN_HAISN_S_ID IS NULL "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    //CWK2-0054FC 修正開始
                    //sql = "DELETE " + "FROM E_TAIO_TENP "
                    //        + "WHERE A_TAIOU_RID IN "
                    //        + "(SELECT A_TAIOU_RID FROM E_TAIOUR " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList)
                    //        + ")) AND A_REN_HAISN_S_ID IS NULL ";
                    sql = "DELETE " + HINT_DEL + " FROM E_TAIO_TENP "
                            + "WHERE A_TAIOU_RID IN "
                            + "(SELECT " + HINT_SEL + " A_TAIOU_RID FROM E_TAIOUR "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList)
                            + ")) AND A_REN_HAISN_S_ID IS NULL";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);

                    // 対応履歴情報削除
                    //CWK2-0054FC 修正開始
                    //sql = "SELECT A_TAIOU_ID FROM E_TAIOUR " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    sql = "SELECT " + HINT_SEL + " A_TAIOU_ID FROM E_TAIOUR "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    //CWK2-0054FC 修正開始
                    //sql = "DELETE FROM E_TAIOUR " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") ";
                    sql = "DELETE " + HINT_DEL + " FROM E_TAIOUR "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ")";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);

                    // 対応基本情報削除
                    //CWK2-0054FC 修正開始
                    //sql = "DELETE FROM E_TAIOU " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") ";
                    sql = "DELETE " + HINT_DEL + " FROM E_TAIOU "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ")";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);

                } catch (SQLException e) {
                    if (e.getErrorCode() == 54) {
                        resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_LOCK_FAIL);
                        resBO.setDialogMessageId(ERROR_ID_LOCK);
                        resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_LOCK));
                        throw new EscapeBusinessComponentException();
                    } else {
                        throw e;
                    }
                }

            }

            // 結果正常
            resBO.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (SQLException e) {
            resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_DB_FAIL);
            resBO.setDialogMessageId(ERROR_ID_DB);
            resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_DB, new String[]{"" + e.getErrorCode()}));
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (resBO.isProcessResultNormal()) {
                resBO.setOkList(list);
            } else {
                resBO.setNgList(list);
            }
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }
    }    /**
     * <p>[概 要] 再対応を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void supportRedo(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SComSupportStatusChgAndDelBO reqBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SComSupportStatusChgAndDelBO resBO = new SComSupportStatusChgAndDelBO(reqBO);
        List list = new ArrayList();

        try {
            // 処理結果
            int count = 0;

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.RESET) {
                // 再対応の場合

                long[] idList = reqBO.getTaiouIdList();
                if (idList == null || idList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                }
                for (int i = 0; i < idList.length; i++) {
                    list.add(new Long(idList[i]));
                }
                if (MHH.isDebug()) {
                    MHH.debug("再対応前");
                }
                try {
                    SComDBAccessDAO dao = new SComDBAccessDAO();
                    //CWK2-0054FC 修正開始
                    //String sql = "SELECT " + " A_TAIOU_ID, "
                    //        + "A_HATU_DT, "         // 発生日時
                    //        + "A_JOHOKBN_CD, "      // 情報区分ＣＤ
                    //        + "A_TAIOU_YUSEN_CD, "  // 対応優先ＣＤ
                    //        + "A_KEIHOUSBT_CD, "    // 警報種別ＣＤ
                    //        + "A_SOTI_ID, "         // 監視装置ＩＤ
                    //        + "A_BILL_ID "          // ビルＩＤ
                    //        + "FROM E_TAIOU "
                    //        + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    String sql = "SELECT " + HINT_SEL + " A_TAIOU_ID, "
                            + "A_HATU_DT, "         // 発生日時
                            + "A_JOHOKBN_CD, "      // 情報区分ＣＤ
                            + "A_TAIOU_YUSEN_CD, "  // 対応優先ＣＤ
                            + "A_KEIHOUSBT_CD, "    // 警報種別ＣＤ
                            + "A_SOTI_ID, "         // 監視装置ＩＤ
                            + "A_BILL_ID "          // ビルＩＤ
                            + "FROM E_TAIOU "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    SComDBAccessBO bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    count = bo.getResultCount();
                    if (count == 0) {
                        resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED);
                        resBO.setDialogMessageId(ERROR_ID_DEL);
                        resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_DEL));
                        throw new EscapeBusinessComponentException();
                    }

                    // 結果情報を取得する。
                    List resetLst = bo.getResultList();
                    if (MHH.isDebug()) {
                        MHH.debug(resetLst.size() + "件データを取得しました。");
                    }

                    String taiouId = "";
                    String hatuDt = "";
                    int johokbnCd = NullValueConstants.INT_NULL;
                    String taiouYusenCd = "";
                    String keihousbtCd = "";
                    String sotiId = "";
                    int wkKeihousbtCd = NullValueConstants.INT_NULL;

                    for (int i = 0; i < resetLst.size(); i++) {

                        if (resetLst.get(i) != null) {

                            Map resetMap = (Map) resetLst.get(i);

                            taiouId = resetMap.get("A_TAIOU_ID").toString();              // 対応基本ＩＤ
                            hatuDt = resetMap.get("A_HATU_DT").toString();                // 発生日時
                            johokbnCd = new Integer(resetMap.get("A_JOHOKBN_CD").toString()).intValue();  // 情報区分ＣＤ
                            taiouYusenCd = resetMap.get("A_TAIOU_YUSEN_CD").toString();   // 対応優先ＣＤ
                            if (resetMap.get("A_KEIHOUSBT_CD") != null) {
                                keihousbtCd = resetMap.get("A_KEIHOUSBT_CD").toString();      // 警報種別ＣＤ
                                wkKeihousbtCd = new Integer(keihousbtCd).intValue();
                            } else {
                                wkKeihousbtCd = NullValueConstants.INT_NULL;
                            }
                            //CWK2-0083PT2 削除開始
                            //if (resetMap.get("A_SOTI_ID") != null) {
                            //    sotiId = resetMap.get("A_SOTI_ID").toString();                // 監視装置ＩＤ
                            //} else if (resetMap.get("A_BILL_ID") != null) {
                            //    sotiId = resetMap.get("A_BILL_ID").toString();                // ビルＩＤ
                            //} else {
                            //    sotiId = "";
                            //}
                            //CWK2-0083PT2 削除終了

                            String hatuDtWk = hatuDt.substring(0, 4) + hatuDt.substring(5, 7) + hatuDt.substring(8, 10);

                            // 監視対象の場合のみユニーク項目を更新する。
                            if (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                    || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
                                //CWK2-0083PT2 追加開始
                                if (wkKeihousbtCd  == KeihouSbtCdConstants.POWER_FAILURE) {
                                    if (resetMap.get("A_BILL_ID") != null) {
                                        sotiId = resetMap.get("A_BILL_ID").toString();                // 監視装置ＩＤ
                                    }
                                } else {
                                    if (resetMap.get("A_SOTI_ID") != null) {
                                        sotiId = resetMap.get("A_SOTI_ID").toString();                // 監視装置ＩＤ
                                    }
                                }
                                //CWK2-0083PT2 追加終了
                                //CWK2-0054FC 修正開始
                                //sql = "UPDATE E_TAIOU "
                                //    + "SET A_TAIOU_JYOUTAI = A_TAIOCYU_FLG, "
                                //    + "A_HATU_YMD = TO_DATE( '" + hatuDtWk + "', 'YYYYMMDD' ), "  // 発生日
                                //    + "A_MNGUNIT_CD = '" + editPtn(johokbnCd,
                                //                               new Integer(taiouYusenCd).intValue(),
                                //                               wkKeihousbtCd) + "', " // パターンＣＤ
                                //    + "A_MNGOBJ_ID = '" + sotiId + "', "                           // 対象ＩＤ
                                //    + "A_REC_TIMESTAMP = sysdate, "
                                //    + "A_REC_UPDATE_ID = '" + reqBO.getPersonalUserId() + "' "
                                //    + "WHERE A_TAIOU_ID = " + taiouId + " ";
                                sql = "UPDATE " + HINT_UPD + " E_TAIOU "
                                    + "SET A_TAIOU_JYOUTAI = A_TAIOCYU_FLG, "
                                    + "A_HATU_YMD = TO_DATE( '" + hatuDtWk + "', 'YYYYMMDD' ), "  // 発生日
                                    + "A_MNGUNIT_CD = '" + editPtn(johokbnCd,
                                                               new Integer(taiouYusenCd).intValue(),
                                                               wkKeihousbtCd) + "', " // パターンＣＤ
                                    + "A_MNGOBJ_ID = '" + sotiId + "', "                           // 対象ＩＤ
                                    + "A_REC_TIMESTAMP = sysdate, "
                                    + "A_REC_UPDATE_ID = '" + reqBO.getPersonalUserId() + "' "
                                    + "WHERE A_TAIOU_ID = " + taiouId;
                                //CWK2-0054FC 修正終了
                            } else {
                                //CWK2-0054FC 修正開始
                                //sql = "UPDATE E_TAIOU "
                                //    + "SET A_TAIOU_JYOUTAI = A_TAIOCYU_FLG, "
                                //    + "A_REC_TIMESTAMP = sysdate, "
                                //    + "A_REC_UPDATE_ID = '" + reqBO.getPersonalUserId() + "' "
                                //    + "WHERE A_TAIOU_ID = " + taiouId + " ";
                                sql = "UPDATE " + HINT_UPD + " E_TAIOU "
                                    + "SET A_TAIOU_JYOUTAI = A_TAIOCYU_FLG, "
                                    + "A_REC_TIMESTAMP = sysdate, "
                                    + "A_REC_UPDATE_ID = '" + reqBO.getPersonalUserId() + "' "
                                    + "WHERE A_TAIOU_ID = " + taiouId;
                                //CWK2-0054FC 修正終了
                            }
                            bo = new SComDBAccessBO();
                            bo.setSql(sql);
                            dao.update(conn, bo);
                        }
                    }
                } catch (SQLException e) {
                    if (MHH.isDebug()) {
                        MHH.debug("再対応時にExceptionが発生。");
                    }
                    if (e.getErrorCode() == 54) {
                        resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_LOCK_FAIL);
                        resBO.setDialogMessageId(ERROR_ID_LOCK);
                        resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_LOCK));
                        throw new EscapeBusinessComponentException();
                    } else {
                        throw e;
                    }
                }
            }

            // 結果正常
            resBO.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (SQLException e) {
            resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_DB_FAIL);
            resBO.setDialogMessageId(ERROR_ID_DB);
            resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_DB, new String[]{"" + e.getErrorCode()}));
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (resBO.isProcessResultNormal()) {
                resBO.setOkList(list);
            } else {
                resBO.setNgList(list);
            }
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }
    }

    /**
     * <p>[概 要] 対応完了を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void supportEnd(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SComSupportStatusChgAndDelBO reqBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SComSupportStatusChgAndDelBO resBO = new SComSupportStatusChgAndDelBO(reqBO);
        List list = new ArrayList();

        try {
            // 処理結果
            int count = 0;

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (reqBO.getReqSbtCd() == SupportInfoReqSbtCdConstants.FIN) {
                // 対応完了の場合

                long[] idList = reqBO.getTaiouIdList();
                if (idList == null || idList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                }
                for (int i = 0; i < idList.length; i++) {
                    list.add(new Long(idList[i]));
                }

                if (reqBO.getTaiouEndNm() == null) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                }

                try {
                    SComDBAccessDAO dao = new SComDBAccessDAO();
                    //CWK2-0054FC 修正開始
                    //String sql = "SELECT " + " A_TAIOU_ID " + "FROM E_TAIOU "
                    //        + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    String sql = "SELECT " + HINT_SEL + " A_TAIOU_ID "
                            + "FROM E_TAIOU "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    SComDBAccessBO bo = new SComDBAccessBO();
                    bo.setSql(sql);

                    dao.select(conn, bo);

                    count = bo.getResultCount();
                    if (count == 0) {
                        resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED);
                        resBO.setDialogMessageId(ERROR_ID_DEL);
                        resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_DEL));
                        throw new EscapeBusinessComponentException();
                    }

                    //CWK2-0054FC 修正開始
                    //sql = "UPDATE E_TAIOU " + "SET A_TAIOU_JYOUTAI = "
                    //        + TaiouJyoutaiCdConstants.FIN + ", "
                    //        + "A_KEIZOKU_FLG = " + KeizokuFlgConstants.OFF
                    //        + ", ";
                    sql = "UPDATE " + HINT_UPD + " E_TAIOU "
                            + "SET A_TAIOU_JYOUTAI = " + TaiouJyoutaiCdConstants.FIN + ", "
                            + "A_KEIZOKU_FLG = " + KeizokuFlgConstants.OFF
                            + ", ";
                    //CWK2-0054FC 修正終了
                    if (reqBO.getTaiouEndKnm() != null) {
                        sql = sql + "A_TAIOU_END_KNM = '"
                                + reqBO.getTaiouEndKnm() + "', ";
                    } else {
                        sql = sql + "A_TAIOU_END_KNM = null, ";
                    }
                    if (reqBO.getTaiouEndBnm() != null) {
                        sql = sql + "A_TAIOU_END_BNM = '"
                                + reqBO.getTaiouEndBnm() + "', ";
                    } else {
                        sql = sql + "A_TAIOU_END_BNM = null, ";
                    }
                    if (reqBO.getTaiouEndNm() != null) {
                        sql = sql + "A_TAIOU_END_NM = '"
                                + reqBO.getTaiouEndNm() + "', ";
                    } else {
                        sql = sql + "A_TAIOU_END_NM = null, ";
                    }
                    sql = sql + "A_JOHOSBT_FLG = "
                            + JohoSbtFlgConstants.FLAG_OFF + ", "
                            + "A_TAIOU_KAN_MDT = sysdate, "
                            + "A_HATU_YMD = NULL, "        // 発生日：NULL
                            + "A_MNGUNIT_CD = NULL, "           // パターンＣＤ：NULL
                            + "A_MNGOBJ_ID = NULL, "        // 対象ＩＤ：NULL
                            + "A_REC_TIMESTAMP = sysdate, "
                            + "A_REC_UPDATE_ID = '" + reqBO.getPersonalUserId()
                            + "' " + "WHERE ("
                            + appendListCondition("A_TAIOU_ID", idList) + ") ";

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.update(conn, bo);
                    count = bo.getResultCount();

                    // アラーム設定情報削除
                    //CWK2-0054FC 修正開始
                    //sql = "SELECT A_TAIOU_ID FROM E_ALM " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    sql = "SELECT " + HINT_SEL + " A_TAIOU_ID FROM E_ALM "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    //CWK2-0054FC 修正開始
                    //sql = "DELETE FROM E_ALM " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") ";
                    sql = "DELETE " + HINT_DEL + " FROM E_ALM "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ")";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);
                    count += bo.getResultCount();

                    // メーカ公開情報削除
                    //CWK2-0054FC 修正開始
                    //sql = "SELECT A_TAIOU_ID FROM E_MAKERKOUKAI " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    sql = "SELECT " + HINT_SEL + " A_TAIOU_ID FROM E_MAKERKOUKAI "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了
                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.select(conn, bo);

                    //CWK2-0054FC 修正開始
                    //sql = "DELETE FROM E_MAKERKOUKAI " + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList) + ") ";
                    sql = "DELETE " + HINT_DEL + " FROM E_MAKERKOUKAI "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ")";
                    //CWK2-0054FC 修正終了

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.delete(conn, bo);

                } catch (SQLException e) {
                    if (e.getErrorCode() == 54) {
                        resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_LOCK_FAIL);
                        resBO.setDialogMessageId(ERROR_ID_LOCK);
                        resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_LOCK));
                        throw new EscapeBusinessComponentException();
                    } else {
                        throw e;
                    }
                }
            }

            // 結果正常
            resBO.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (SQLException e) {
            resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_DB_FAIL);
            resBO.setDialogMessageId(ERROR_ID_DB);
            resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_DB, new String[]{"" + e.getErrorCode()}));
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (resBO.isProcessResultNormal()) {
                resBO.setOkList(list);
            } else {
                resBO.setNgList(list);
            }
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }
    }

    /**
     * <p>[概 要] 記事・停電原因更新を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void kijiUpdate(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SComSupportStatusChgAndDelBO reqBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SComSupportStatusChgAndDelBO resBO = new SComSupportStatusChgAndDelBO(reqBO);
        List list = new ArrayList();

        try {
            // 処理結果
            int count = 0;

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (reqBO.getReqSbtCd() == 0) {
                // 記事・停電原因の場合

                long[] idList = reqBO.getTaiouIdList();
                if (idList == null || idList.length < 1) {
                    resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_PARAM));
                    throw new EscapeBusinessComponentException();
                }
                for (int i = 0; i < idList.length; i++) {
                    list.add(new Long(idList[i]));
                }

                try {
                    SComDBAccessDAO dao = new SComDBAccessDAO();
                    //CWK2-0054FC 修正開始
                    //String sql = "SELECT A_TAIOU_ID FROM E_TAIOU "
                    //        + "WHERE ("
                    //        + appendListCondition("A_TAIOU_ID", idList)
                    //        + ") "
                    //        + "FOR UPDATE NOWAIT ";
                    String sql = "SELECT " + HINT_SEL + " A_TAIOU_ID FROM E_TAIOU "
                            + "WHERE (" + appendListCondition("A_TAIOU_ID", idList) + ") "
                            + "FOR UPDATE NOWAIT";
                    //CWK2-0054FC 修正終了

                    SComDBAccessBO bo = new SComDBAccessBO();
                    bo.setSql(sql);

                    dao.select(conn, bo);

                    count = bo.getResultCount();
                    if (count == 0) {
                        resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED);
                        resBO.setDialogMessageId(ERROR_ID_DEL);
                        resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_DEL));
                        throw new EscapeBusinessComponentException();
                    }

                    sql = "UPDATE " + HINT_UPD + "E_TAIOU "
                            + "SET  ";

                    if (reqBO.isTidenGein()) {
                        if (reqBO.getTidenGein() != null) {
                            sql = sql + "A_TIDEN_GEIN_CD = '" + reqBO.getTidenGein() + "', ";
                        } else {
                            sql = sql + "A_TIDEN_GEIN_CD = null, ";
                        }
                    }

                    if (reqBO.isSyukeiKbn()) {
                        if (reqBO.getSyukeiKbn() != null) {
                            sql = sql + "A_SYUKEI_KBN = '" + reqBO.getSyukeiKbn() + "', ";
                        } else {
                            sql = sql + "A_SYUKEI_KBN = null, ";
                        }
                    }

                    if (reqBO.isKiji400()) {
                        if (reqBO.getKiji400() != null) {
                            sql = sql + "A_KIJI_400 = '" + reqBO.getKiji400() + "', ";
                        } else {
                            sql = sql + "A_KIJI_400 = null, ";
                        }
                    }

                    sql = sql + "A_REC_TIMESTAMP = sysdate, "
                            + "A_REC_UPDATE_ID = '" + reqBO.getPersonalUserId() + "' "
                            + "WHERE ("
                            + appendListCondition("A_TAIOU_ID", idList)
                            + ") ";

                    bo = new SComDBAccessBO();
                    bo.setSql(sql);
                    dao.update(conn, bo);
                    count = bo.getResultCount();

                } catch (SQLException e) {
                    if (e.getErrorCode() == 54) {
                        resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_LOCK_FAIL);
                        resBO.setDialogMessageId(ERROR_ID_LOCK);
                        resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_LOCK));
                        throw new EscapeBusinessComponentException();
                    } else {
                        throw e;
                    }
                }
            }

            // 結果正常
            resBO.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (SQLException e) {
            resBO.setProcessResult(SComSupportStatusChgAndDelBO.ERROR_DB_FAIL);
            resBO.setDialogMessageId(ERROR_ID_DB);
            resBO.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_DB, new String[]{"" + e.getErrorCode()}));
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (resBO.isProcessResultNormal()) {
                resBO.setOkList(list);
            } else {
                resBO.setNgList(list);
            }
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }
    }

    /**
     * <p>[概 要] リストで渡って来た条件をIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param list 追加する条件
     * @return リストに追加する条件
     */
    private String appendListCondition(String columnName, long[] list) {

        if (list == null || list.length < 1) {
            return "";
        }

        // リストの内容が250件以上あった場合はORでつなぎます。
        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " IN (");

        for (int i = 0; i < list.length; i++) {

            buf.append(list[i]);

            if (i != 0 && i % 248 == 0 && i != (list.length - 1)) {
                buf.append(") OR " + columnName + " IN (");
            } else if (i == (list.length - 1)) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
    }

    /**
     * <p>[概 要] パターンＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param johokbnCd 情報区分ＣＤ
     * @param taiouYusenCd 対応優先ＣＤ
     * @param keihousbtCd 警報種別ＣＤ
     * @return パターンＣＤ
     */
    private int editPtn(int johokbnCd, int taiouYusenCd, int keihousbtCd) {

        int mngunitCd = 1;

        // 情報区分ＣＤが監視装置の場合
        if (JohoKbnCdConstants.BL_MONITOR_ON == johokbnCd
            || JohoKbnCdConstants.EXBIZ_MONITOR_ON == johokbnCd) {
            // 対応優先ＣＤが２（保全）の場合
            if (TaiouYusenCdConstants.PRESERVATION == taiouYusenCd) {
                mngunitCd = 2;
            // 対応優先ＣＤが２（保全）以外の場合
            } else {
                // 警報種別ＣＤが停電の場合
                if (KeihouSbtCdConstants.POWER_FAILURE == keihousbtCd) {
                    mngunitCd = 3;
                // 警報種別ＣＤが停電以外の場合
                } else {
                    mngunitCd = 4;
                }
            }
        }
        return mngunitCd;

    }

    /**
     * <p>[概 要] 対応基本TBLの更新用パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50 追加</p>
     * @param reqData データBO
     * @return BO
     */
    private SComSupportBasicEntryBO getUpdateBO(SComSupportStatusChgAndDelBO reqData)  {
        // 対応基本TBL更新用BO
        SComSupportBasicEntryBO reqBo = new SComSupportBasicEntryBO();
        SupportBasicOutputBO[] taiouDataList = reqData.getTaiouDataList();

        reqBo.setTaiouId(taiouDataList[0].getTaiouId());
        reqBo.setTaiouNo(taiouDataList[0].getTaiouNo());
        reqBo.setSitenCd(taiouDataList[0].getSitenCd());
        reqBo.setSitenRid(taiouDataList[0].getSitenRid());
        reqBo.setEigyoCd(taiouDataList[0].getEigyoCd());
        reqBo.setEigyoRid(taiouDataList[0].getEigyoRid());
        reqBo.setScCd(taiouDataList[0].getScCd());
        reqBo.setScRid(taiouDataList[0].getScRid());
        reqBo.setScHikitugiFlg(taiouDataList[0].getScHikitugiFlg());
        reqBo.setBillId(taiouDataList[0].getBillId());
        reqBo.setBillRid(taiouDataList[0].getBillRid());
        reqBo.setBillNm(taiouDataList[0].getBillTaNm());
        reqBo.setSisnkaiBiCd(taiouDataList[0].getSisnkaiCd());
        reqBo.setSisnkaiBkRid(taiouDataList[0].getSisnkaiBkRid());
        reqBo.setFloorCd(taiouDataList[0].getFloorCd());
        reqBo.setFloorNm(taiouDataList[0].getFloorTaNm());
        reqBo.setSotiId(taiouDataList[0].getSotiId());
        reqBo.setKsouchiRid(taiouDataList[0].getKsouchiRid());
        reqBo.setTaiouSotNm(taiouDataList[0].getTaiouSotNm());
        reqBo.setSisnjgshCd(taiouDataList[0].getSisnjgshCd());
        reqBo.setKeihouNm(taiouDataList[0].getKeihouTaNm());
        reqBo.setTaioubunruiNm(taiouDataList[0].getTaioubunruiNm());
        reqBo.setKeihousbtNm(taiouDataList[0].getKeihousbtNm());
        reqBo.setOpcHyoujiFlg(OpcHyoujiFlgConstants.HYOUJI);    // 表示設定
        reqBo.setOpcSbtCd(reqData.getOpcSbtCd());
        reqBo.setReqSbtCd(reqData.getReqSbtCd());
        reqBo.setCallOrigin(reqData.getCallOrigin());
        reqBo.setDesisionType(reqData.getDesisionType());

        // CW22-0248SI 追加行
        reqBo.setPersonalUserId(reqData.getPersonalUserId());

        return reqBo;

    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
//
//        //CWK2-0158PT2 修正開始
//        if (e != null && e instanceof EscapeBusinessComponentException) {
//            return;
//        }
//        //CWK2-0158PT2 修正終了
//
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
    }

    //CWK2-0089 SI3 リソース改善 削除開始
    ///**
    // * <p>[概 要] ログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0089 SI3 リソース改善対応により削除。</p>
    // * @param context 共有オブジェクト格納オブジェクト
    // * @param logLevel ログレベル
    // * @param msgId ログ出力メッセージID
    // * @param msgValues ログ出力編集パラメータ
    // */
    //private void writeLog(BusinessComponentContext context,
    //        int logLevel,
    //        String msgId,
    //        Object[] msgValues) {
    //    AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
    //    AbstractLogHelper logHelper = null;
    //    if (logLevel == MessageHandler.FATAL) {
    //        logHelper = new FatalErrorLogHelper();
    //    } else if (logLevel == MessageHandler.ERROR) {
    //        logHelper = new ErrorLogHelper();
    //    } else if (logLevel == MessageHandler.WARNING) {
    //        logHelper = new WarningLogHelper();
    //    } else if (logLevel == MessageHandler.INFO) {
    //        logHelper = new InformationLogHelper();
    //    } else {
    //        return;
    //    }
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(req.getUserId());
    //    logHelper.setMessageId(msgId);
    //    if (msgValues != null) {
    //        logHelper.setMessageValues(msgValues);
    //    }
    //    logHelper.writeLog();
    //}
    //CWK2-0089 SI3 リソース改善 削除終了

    //CWK2-0089 SI3 リソース改善 削除開始
    ///**
    // * <p>[概 要] ログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0089 SI3 リソース改善対応により削除。</p>
    // * @param context 共有オブジェクト格納オブジェクト
    // * @param logLevel ログレベル
    // * @param msgId ログ出力メッセージID
    // */
    //private void writeLog(BusinessComponentContext context,
    //        int logLevel,
    //        String msgId) {
    //    writeLog(context, logLevel, msgId, null);
    //}
    //CWK2-0089 SI3 リソース改善 削除終了

    //CWK2-0089 SI3 リソース改善 追加開始
    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0089 SI3 リソース改善対応により追加。</p>
     * @param messageId メッセージＩＤ
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String messageId, String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }
    //CWK2-0089 SI3 リソース改善 追加終了

    //CWK2-0054FC 追加開始
    /**
     * <p>[概 要] 対応基本IDのリスト生成を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0054FC リソース改善対応により追加。</p>
     * @param lstResultList 検索結果
     * @return 対応基本IDリスト
     */
    private List convertTaiouIdList(List lstResultList) {
        List lstReturn = new ArrayList();
        if (lstResultList == null) {
            return lstReturn;
        }
        for (int i = 0; i < lstResultList.size(); i++) {
            lstReturn.add(((HashMap)lstResultList.get(i)).get("A_TAIOU_ID").toString());
        }
        // 重複する対応基本IDをマージする。
        for (int i = 0; i < lstReturn.size(); i++) {

            Object tempValue = lstReturn.get(i);
            // 要素を返却用リストに追加
            if (!lstReturn.contains(tempValue)) {
                lstReturn.add(tempValue);
            }
        }
        return lstReturn;
    }
    //CWK2-0054FC 追加終了

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: SComSupportStatusChgAndDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
