package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CW22-0211SI 追加開始
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0140SP 追加
import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
// v2_2-23 追加行
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileInfoBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本登録共通クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/16 CWK2-0039PT 対応。
 *            2006/02/16 CWK2-0089 SI3 リソース改善対応。
 *            2006/03/29 CWK2-0122 SI4 対応。
 *            2006/04/28 CWK2-0140SP 対応。
 *            2006/06/14 CWK2-0128PT2 対応。
 *            2006/08/01 CWK2-0028MA 対応。
 *            2007/01/11 v2_2-32 変更。
 *            2007/01/25 v2_2-23 変更。
 *            2007/03/12 CW22-0177SI,CW22-0175SI 対応。
 *            2007/03/20 CW22-0202SI 対応。
 *            2007/03/21 CW22-0211SI 対応。
 *            2007/03/23 CW22-0238SI 対応。
 *            2007/03/27 CW22-0178SI 対応。
 *            2008/02/19 v3_2-035 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/02/16 内海 淳 CWK2-0089 SI3 リソース改善対応
 * @author 2006/03/29 武正 貴嗣 CWK2-0122 SI4 対応
 * @author 2006/04/28 内海 淳 CWK2-0140SP 対応
 * @author 2006/06/14 内海 淳 CWK2-0128PT2 対応
 * @author 2006/08/01 内海 淳 CWK2-0028MA 対応
 * @author 2007/01/11 田中 正晃 v2_2-32 変更
 * @author 2007/01/25 田中 正晃 v2_2-23 変更
 * @author 2007/03/12 小西仁志 CW22-0177SI,CW22-0175SI 対応
 * @author 2007/03/20 寺下 真理子 CW22-0202SI 対応
 * @author 2007/03/21 松島 寿 CW22-0211SI 対応
 * @author 2007/03/23 寺下 真理子 CW22-0235SI 対応
 * @author 2007/03/27 松島 寿 CW22-0178SI 対応
 * @author 2008/02/19 李 哲換 v3_2-035 変更
 */
public class SComSupportEntryBC
        extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応基本登録共通クラス";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "SComSupportEntryBC");

    /**
     * DBでNullをせってい。
     */
    public static final int DB_INT_NULL = -1;

    /**
     * DBでNullをせってい。
     */
    public static final String DB_STRING_NULL = "";

    //CW22-0177SI修正開始
    /**
     * システムエラーメッセージIDです。
     */
    private static final String SYS_ERROR = "CZ00102";

    // CW22-0178SI 削除開始
    ///**
    // * 更新権限なしエラーメッセージIDです。
    // */
    //private static final String SQL_ERROR_SC = "CF00013";
    // CW22-0178SI 削除終了

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。(SC再引継ぎ)
     */
    private static final String LOCK_ERROR_SC = "CF00012";

    /**
     * 該当データ削除され済みエラーメッセージIDです。(SC再引継ぎ)
     */
    private static final String DATA_DELETED_ERROR_SC = "CF00011";
    //CW22-0177SI修正終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SComSupportEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComSupportEntryBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応基本TBLの登録,更新を制御します。</p>
     * <p>[詳 細] 要求種別コードが”登録”の時登録を行い。”更新”のとき更新を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void callOldBC(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // リクエストBO
        SupportEntryReqBO req = (SupportEntryReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        SupportEntryResBO res = new SupportEntryResBO(req);
        res.setProcessResult(ProcessResultConstants.NORMAL);

        // 対応基本TBL登録･更新,対応履歴登録・更新用BO
        SComSupportBasicEntryBO reqBo = null;
        // v2_2-50 変更開始
        if (SupportInfoReqSbtCdConstants.SC_UPDATE == (req.getReqSbtCd())) {
            //CW22-0177SI修正開始
            //for (int i = 0; i < req.getScData().length; i++) {
            //    try {
            try {
                ArrayList errorList = new ArrayList();
                ArrayList errorMessList = new ArrayList();
                for (int i = 0; i < req.getScData().length; i++) {
            //CW22-0177SI修正終了
                    //CW22-0202SI 修正開始
                    //reqBo = getOldBO(context, req.getScData()[i], req.getUserKbnCd());
                    reqBo = getScOldBO(context, req.getScData()[i]);
                    //CW22-0202SI 修正終了
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
                    // 呼出共通ビジネスコンポーネント
                    IBusinessComponent bc = null;
                    bc = new SComSupportBasicEntryBC(context);
                    // 共通ビジネスコンポーネント呼出
                    try {
                        bc.action();
                    //CW22-0177SI,CW22-0175SI修正開始
                    //} finally {
                    //    // 結果格納BO
                    //    SComSupportBasicEntryBO resCom =
                    //       (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    //    if (resCom != null) {
                    //        res = new SupportEntryResBO(resCom);
                    //        res.setTaiouNo(resCom.getTaiouNo());
                    //        if (resCom.getTourokuPtn() == SComSupportBasicEntryBO.TOUROKU_PTN_TAIOU) {
                    //           res.setBasicNewFlg(SupportEntryResBO.BASIC_NEW_FLG_ON);
                    //        } else {
                    //            res.setBasicNewFlg(SupportEntryResBO.BASIC_NEW_FLG_OFF);
                    //        }
                    //        // 警報種別名称、対応分類名称を設定します。
                    //        res.setKeihousbtNm(reqBo.getKeihousbtNm());
                    //        res.setTaioubunruiNm(reqBo.getTaioubunruiNm());
                    //        // ビル資産管理会社履歴IDを設定します。
                    //        res.setSisnkaiBkRid(reqBo.getSisnkaiBkRid());
                    //        res.setTaiouId(resCom.getTaiouId());
                    //        res.setTaiouRid(resCom.getTaiouRId());
                    //        //メッセージIDを設定します。
                    //        res.setMessageId(req.getMessageId());
                    //        if (MHH.isDebug()) {
                    //            MHH.debug("SComSupportBasicEntryBO = " + res.toString());
                    //        }
                    //    }
                    //}
                    } catch (EscapeBusinessComponentException e) {
                    } catch (BusinessComponentException e) {
                    } catch (Exception e) {
                    } finally {
                        // 結果格納BO
                        SComSupportBasicEntryBO resCom =
                           (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                        if (resCom != null) {
                            res = new SupportEntryResBO(resCom);
                            res.setTaiouNo(resCom.getTaiouNo());
                            if (resCom.getTourokuPtn() == SComSupportBasicEntryBO.TOUROKU_PTN_TAIOU) {
                                res.setBasicNewFlg(SupportEntryResBO.BASIC_NEW_FLG_ON);
                            } else {
                                res.setBasicNewFlg(SupportEntryResBO.BASIC_NEW_FLG_OFF);
                            }
                            // 警報種別名称、対応分類名称を設定します。
                            res.setKeihousbtNm(reqBo.getKeihousbtNm());
                            res.setTaioubunruiNm(reqBo.getTaioubunruiNm());
                            // ビル資産管理会社履歴IDを設定します。
                            res.setSisnkaiBkRid(reqBo.getSisnkaiBkRid());
                            res.setTaiouId(resCom.getTaiouId());
                            res.setTaiouRid(resCom.getTaiouRId());
                            //メッセージIDを設定します。
                            res.setMessageId(req.getMessageId());
                            if (MHH.isDebug()) {
                                MHH.debug("SComSupportBasicEntryBO = " + res.toString());
                            }
                        }

                        if (resCom != null && ProcessResultConstants.ERROR.equals(resCom.getProcessResult())) {
                            errorList.add(resCom.getDialogMessageId());
                            errorMessList.add(resCom.getDialogMessage());
                        }

                        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                    }
                }

                if (errorList.size() > 0) {
                    //エラーを優先順位の高いものに差し替える
                    if (errorList.contains(SYS_ERROR)) {
                        res.setDialogMessageId(SYS_ERROR);
                        res.setDialogMessage(MessageHandlerUtil.getMessage(SYS_ERROR));
                    // CW22-0178SI 削除開始
                    //} else if (errorList.contains(SQL_ERROR_SC)) {
                        //res.setDialogMessageId(SQL_ERROR_SC);
                        //res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR_SC));
                        //// CW22-0211SI 追加開始
                        //res.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                    // CW22-0178SI 削除終了
                    } else if (errorList.contains(SQL_ERROR)) {
                        res.setDialogMessageId(SQL_ERROR);
                        res.setDialogMessage((String)errorMessList.get(
                                errorList.indexOf(SQL_ERROR)));

                    } else if (errorList.contains(LOCK_ERROR_SC)) {
                        res.setDialogMessageId(LOCK_ERROR_SC);
                        res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR_SC));
                        // CW22-0211SI 追加開始
                        res.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                    } else if (errorList.contains(DATA_DELETED_ERROR_SC)) {
                        res.setDialogMessageId(DATA_DELETED_ERROR_SC);
                        res.setDialogMessage(MessageHandlerUtil.getMessage(DATA_DELETED_ERROR_SC));
                        // CW22-0211SI 追加開始
                        res.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                    } else {
                        res.setDialogMessageId(SYS_ERROR);
                        res.setDialogMessage(MessageHandlerUtil.getMessage(SYS_ERROR));
                    }

                    if (errorList.size() == req.getScData().length) {
                        //全てエラーの場合
                        res.setProcessResult(ProcessResultConstants.ERROR);
                        throw new EscapeBusinessComponentException();
                    }

                    res.setProcessResult(ProcessResultConstants.NORMAL);

                }
                //CW22-0177SI,CW22-0175SI修正終了

                } catch (EscapeBusinessComponentException e) {
                    throw e;
                } catch (BusinessComponentException e) {
                    throw e;
                } catch (Exception e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                } finally {
                    // CW22-0238 追加開始
                    res.setOpcSbtCd(req.getOpcSbtCd());
                    // CW22-0238 追加終了
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                }
        } else {
            try {
                reqBo = getOldBO(context, req.getEntryData(), req.getUserKbnCd());
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
                // 呼出共通ビジネスコンポーネント
                IBusinessComponent bc = null;
                if (SupportInfoReqSbtCdConstants.INSERT == (reqBo.getReqSbtCd())) {
                    // 要求種別コード＝「対応情報・登録」
                    bc = new SComSupportBasicEntryBC(context);
                } else if (SupportInfoReqSbtCdConstants.UPDATE == (reqBo.getReqSbtCd())) {
                    // 要求種別コード＝「対応情報・更新」
                    bc = new SComSupportBasicEntryBC(context);
                } else if (SupportInfoReqSbtCdConstants.INSERT_R == (reqBo.getReqSbtCd())) {
                    // 要求種別コード＝「対応履歴・登録」
                    bc = new SComSupportHistoryEntryBC(context);
                } else if (SupportInfoReqSbtCdConstants.UPDATE_R == (reqBo.getReqSbtCd())) {
                    // 要求種別コード＝「対応履歴・更新」
                    bc = new SComSupportHistoryEntryBC(context);
                }
                // 共通ビジネスコンポーネント呼出
                try {
                    bc.action();
                } finally {
                    // 結果格納BO
                    SComSupportBasicEntryBO resCom =
                       (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    if (resCom != null) {
                        res = new SupportEntryResBO(resCom);
                        res.setTaiouNo(resCom.getTaiouNo());
                        if (resCom.getTourokuPtn() == SComSupportBasicEntryBO.TOUROKU_PTN_TAIOU) {
                            res.setBasicNewFlg(SupportEntryResBO.BASIC_NEW_FLG_ON);
                        } else {
                            res.setBasicNewFlg(SupportEntryResBO.BASIC_NEW_FLG_OFF);
                        }
                        // 警報種別名称、対応分類名称を設定します。
                        res.setKeihousbtNm(reqBo.getKeihousbtNm());
                        res.setTaioubunruiNm(reqBo.getTaioubunruiNm());
                        // ビル資産管理会社履歴IDを設定します。
                        res.setSisnkaiBkRid(reqBo.getSisnkaiBkRid());
                        res.setTaiouId(resCom.getTaiouId());
                        res.setTaiouRid(resCom.getTaiouRId());
                        // CW22-0211SI 追加行
                        // ダイアログメッセージ種別を設定します。
                        res.setDialogMessageKind(resCom.getDialogMessageKind());
                        if (MHH.isDebug()) {
                            MHH.debug("SComSupportBasicEntryBO = " + res.toString());
                        }
                    }
                }
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            } catch (EscapeBusinessComponentException e) {
                throw e;
            } catch (BusinessComponentException e) {
                throw e;
            } catch (Exception e) {
                throw new BusinessComponentException(e.getMessage(), e);
            } finally {
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            }
        }
//        try {
//            reqBo = getOldBO(context);
//            // ビジネスオブジェクトの格納
//            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
//
//            // 呼出共通ビジネスコンポーネント
//            IBusinessComponent bc = null;
//            if (SupportInfoReqSbtCdConstants.INSERT == (reqBo.getReqSbtCd())) {
//                // 要求種別コード＝「対応情報・登録」
//                bc = new SComSupportBasicEntryBC(context);
//            } else if (SupportInfoReqSbtCdConstants.UPDATE == (reqBo.getReqSbtCd())) {
//                // 要求種別コード＝「対応情報・更新」
//                bc = new SComSupportBasicEntryBC(context);
//            } else if (SupportInfoReqSbtCdConstants.INSERT_R == (reqBo.getReqSbtCd())) {
//                // 要求種別コード＝「対応履歴・登録」
//                bc = new SComSupportHistoryEntryBC(context);
//            } else if (SupportInfoReqSbtCdConstants.UPDATE_R == (reqBo.getReqSbtCd())) {
//                // 要求種別コード＝「対応履歴・更新」
//                bc = new SComSupportHistoryEntryBC(context);
//            }
//
//            // 共通ビジネスコンポーネント呼出
//            try {
//                bc.action();
//            } finally {
//                // 結果格納BO
//                SComSupportBasicEntryBO resCom = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                if (resCom != null) {
//                    res = new SupportEntryResBO(resCom);
//                    res.setTaiouNo(resCom.getTaiouNo());
//                    if (resCom.getTourokuPtn() == SComSupportBasicEntryBO.TOUROKU_PTN_TAIOU) {
//                        res.setBasicNewFlg(SupportEntryResBO.BASIC_NEW_FLG_ON);
//                    } else {
//                        res.setBasicNewFlg(SupportEntryResBO.BASIC_NEW_FLG_OFF);
//                    }
//
//                    // 警報種別名称、対応分類名称を設定します。
//                    res.setKeihousbtNm(reqBo.getKeihousbtNm());
//                    res.setTaioubunruiNm(reqBo.getTaioubunruiNm());
//                    // ビル資産管理会社履歴IDを設定します。
//                    res.setSisnkaiBkRid(reqBo.getSisnkaiBkRid());
//                    //CWK2-0028MA 追加開始
//                    res.setTaiouId(resCom.getTaiouId());
//                    res.setTaiouRid(resCom.getTaiouRId());
//                    //CWK2-0028MA 追加終了
//
//                    if (MHH.isDebug()) {
//                        MHH.debug("SComSupportBasicEntryBO = " + res.toString());
//                    }
//                }
//            }
//            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//
//        } catch (EscapeBusinessComponentException e) {
//            throw e;
//        } catch (BusinessComponentException e) {
//            throw e;
//        } catch (Exception e) {
//            throw new BusinessComponentException(e.getMessage(), e);
//        } finally {
//            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
//            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//        }
        // v2_2-50 変更終了
    }

    /**
     * <p>[概 要] 対応基本TBLの登録,更新を制御します。</p>
     * <p>[詳 細] 要求種別コードが”登録”の時登録を行い。”更新”のとき更新を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @param reqData データBO
     * @param userKbnCd ユーザ区分コード
     * @return BO
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws SQLException コンポーネント実行例外
     */
    // v2_2-23 変更開始
    //private SComSupportBasicEntryBO getOldBO(BusinessComponentContext context) throws BusinessComponentException,
            //EscapeBusinessComponentException, SQLException {
    private SComSupportBasicEntryBO getOldBO(
            BusinessComponentContext context, SupportEntryBO reqData, int userKbnCd)
            throws BusinessComponentException,
            EscapeBusinessComponentException, SQLException {
    // v2_2-23 変更終了

        // リクエストBO
        SupportEntryReqBO req = (SupportEntryReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // データBO
        // v2_2-50 削除行
        //SupportEntryBO reqData = req.getEntryData();
        // データコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 対応基本TBL登録･更新,対応履歴登録・更新用BO
        SComSupportBasicEntryBO reqBo = new SComSupportBasicEntryBO(req);

        reqBo.setUserKbn(req.getUserKbnCd());
        reqBo.setHaUserKbnCd(reqData.getHaUserkbnCd());

        reqBo.setHaSitenCd(reqData.getHaSitenCd());

        reqBo.setTaiouId(reqData.getTaiouId());
        reqBo.setTaiouRId(reqData.getTaiouRid());
        reqBo.setTaiouMdt(reqData.getTaiouMdt());

        reqBo.setJohokbnCd(reqData.getJohokbnCd());
        reqBo.setJohosbtCd(reqData.getJohosbtCd());
        reqBo.setTaiouYusenCd(reqData.getTaiouYusenCd());
        reqBo.setSitenCd(reqData.getSitenCd());

        reqBo.setEigyoCd(reqData.getEigyoCd());
        reqBo.setScCd(reqData.getScCd());
        reqBo.setBillId(reqData.getBillId());
        reqBo.setBillNm(reqData.getBillTaNm());

        reqBo.setFloorCd(reqData.getFloorCd());
        reqBo.setFloorNm(reqData.getFloorTaNm());
        reqBo.setSotiId(reqData.getSotiId());
        reqBo.setTaiouSotNm(reqData.getTaiouSotNm());
        reqBo.setSotNm2(reqData.getSotNm2());

        reqBo.setGoki(reqData.getGoki());
        reqBo.setKeihoId(reqData.getKeihoId());
        reqBo.setKeihousbtCd(reqData.getKeihousbtCd());
        reqBo.setKeihoSibtCd(reqData.getKeihoSibtCd());
        reqBo.setKeihoSistCd(reqData.getKeihoSistCd());
        reqBo.setKeihouCd(reqData.getKeihouCd());
        reqBo.setKeihouNm(reqData.getKeihouTaNm());

        reqBo.setTaioubunruiCd(reqData.getTaioubunruiCd());
        reqBo.setRenHaisnSId(reqData.getRenHaisnSId());
        reqBo.setSisnjgshCd(reqData.getSisnjgshCd());
        reqBo.setSisnjgshNm(reqData.getSisnjgshNm());

        reqBo.setSisnkaiSoCd(reqData.getSisnkaiSotaCd());

        reqBo.setSisnkaiTaNm(reqData.getSisnkaiTaNm());

        reqBo.setSyukeiKbn(reqData.getSyukeiKbn());
        reqBo.setHeHuFlg(reqData.getHeHuFlg());

        reqBo.setHatuDt(reqData.getHatuDt());
        reqBo.setHukuDt(reqData.getHukuDt());

        reqBo.setSyukeiKbn(reqData.getSyukeiKbn());
        reqBo.setKiji400(reqData.getKiji400());
        reqBo.setMakerNum(reqData.getMakerNum());
        reqBo.setMakerKbnFlg(reqData.getMakerKbnFlg());
        reqBo.setMakerCd(reqData.getMakerCd());
        reqBo.setMakerNm(reqData.getMakerNm());

        reqBo.setFdcInfoNum(reqData.getFdcInfoNum());

        reqBo.setFdcCd(reqData.getFdcCd());
        reqBo.setCardNo(reqData.getCardNo());
        reqBo.setSophiaCardNo(reqData.getSophiaCardNo());
        reqBo.setFdcId(reqData.getFdcId());

        reqBo.setTaiouHakkouKnm(reqData.getTaiouHakkouKnm());
        reqBo.setTaiouHakkouBnm(reqData.getTaiouHakkouBnm());
        reqBo.setTaiouHakkouNm(reqData.getTaiouHakkouNm());
        reqBo.setTaiouEndKnm(reqData.getTaiouEndKnm());
        reqBo.setTaiouEndBnm(reqData.getTaiouEndBnm());
        reqBo.setTaiouEndNm(reqData.getTaiouEndNm());
        reqBo.setTidenGain(reqData.getTidenGeinCd());

        reqBo.setJisya(reqData.getJisya());
        reqBo.setJiBmn(reqData.getJibmn());
        reqBo.setTaiouNm(reqData.getTaiouNm());

        reqBo.setTaiouKbn(reqData.getTaiouKbn());

        reqBo.setRenrakuDom(reqData.getRenrakuDom());
        reqBo.setRenrakuSCd(reqData.getRenrakusCd());
        reqBo.setRenrakuKeka(reqData.getRenrakuKeka());

        reqBo.setNgYouin(reqData.getNgYouin());
        reqBo.setAudiCompNm(reqData.getAudiCompNm());
        reqBo.setAudiBumnNm(reqData.getAudiBumnNm());
        reqBo.setAudiTaioTaNm(reqData.getAudiTaioTaNm());
        reqBo.setAudiTel(reqData.getAudiTel());
        reqBo.setTaiouNaiyo(reqData.getTaiouNaiyo());
        // v2_2-32 追加行
        reqBo.setScHikitugiFlg(reqData.getScHikitugiFlg());
        // v3_2-035 追加行
        // 対応分類名称
        reqBo.setTaioubunruiNm(reqData.getTaioubunruiNm());

        // v2_2-23 追加開始
        // 災害対策用端末、情報表示端末の場合はＯＰＣ表示フラグは非表示に設定。
        if (userKbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.INFO_TERMINAL_USER) {
            reqBo.setOpcHyoujiFlg(OpcHyoujiFlgConstants.HIHYOUJI);
        // 監視端末、統制措置者端末、お客様監視端末の場合はＯＰＣ表示フラグは表示に設定。
        } else {
            reqBo.setOpcHyoujiFlg(OpcHyoujiFlgConstants.HYOUJI);
        }
        // v2_2-23 追加終了
        //CWK2-0140SP 追加
        // v2_2-23 削除行
        //reqBo.setOpcHyoujiFlg(OpcHyoujiFlgConstants.HYOUJI);    // 表示設定

        // 関連ファイル関連
        // CWK2-0122SI4 修正開始
        if (!reqData.isRelatedFileFlg()) {
            if (reqData.getTempFileFlg() != null) {
                // 関連ファイル情報数
                int iTaiouTenpInfoNum = reqData.getTempFileFlg().length;
                List lstTempFileList = new ArrayList();
                SComRelatedFileInfoBO fileInfoBO = null;

                String[] strAddDeleteFlg = reqData.getTempFileFlg();
                String[] strTaiouTenpNm = reqData.getTempFileName();
                byte[][] strMainBodyOfObject = reqData.getTempFile();
                long[] strTaiouTenpRid = reqData.getTempFileRid();

                for (int i = 0; i < iTaiouTenpInfoNum; i++) {
                    fileInfoBO = new SComRelatedFileInfoBO();

                    fileInfoBO.setAddDelFlg(strAddDeleteFlg[i]);
                    if ("1".equals(strAddDeleteFlg[i])) {
                        // 登録時処理
                        // フルパスからファイル名を取得する
                        String strFullPath = strTaiouTenpNm[i];
                        int iLastIndex = 0;
                        if ((iLastIndex = strFullPath.lastIndexOf("\\")) != -1) {
                            // WindowsPathの場合
                            fileInfoBO.setTempFileNm(strFullPath.substring(iLastIndex + 1,
                                    strFullPath.length()));
                        } else if ((iLastIndex = strFullPath.lastIndexOf("/")) != -1) {
                            // UnixPathの場合
                            fileInfoBO.setTempFileNm(strFullPath.substring(iLastIndex + 1,
                                    strFullPath.length()));
                        }
                        fileInfoBO.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
                        fileInfoBO.setTempFilePath(strFullPath); // フルパスを設定する。
                        fileInfoBO.setTempFile(strMainBodyOfObject[i]); // 添付ファイルを設定する。
                        fileInfoBO.setTempFileSize(strMainBodyOfObject[i].length); // 添付ファイルサイズを設定する。
                    } else if ("0".equals(strAddDeleteFlg[i])) {
                        // 削除時処理
                        fileInfoBO.setAddDelFlg(SComRelatedFileInfoBO.DEL_FLG);
                        fileInfoBO.setTaiouTenpRid(strTaiouTenpRid[i]); // 関連ファイルIDを設定する。
                    }

                    lstTempFileList.add(fileInfoBO);
                }
                // 関連ファイル情報数設定
                reqBo.setTempFileNum(iTaiouTenpInfoNum);
                // 関連ファイル情報設定
                reqBo.setTempFileList(lstTempFileList);
            } else {
                reqBo.setTempFileNum(0);
            }
        } else {
            // 関連ファイル情報数
            int iTaiouTenpInfoNum = reqData.getTempFileFlg().length;
            List lstTempFileList = new ArrayList();
            SComRelatedFileInfoBO fileInfoBO = null;

            String[] strAddDeleteFlg = reqData.getTempFileFlg();
            String[] strTaiouTenpNm = reqData.getTempFileName();
            String[] strTaiouTenpPath = reqData.getTempFilePath();
            byte[][] strMainBodyOfObject = reqData.getTempFile();
            long[] strTaiouTenpRid = reqData.getTempFileRid();
            int tempCnt = iTaiouTenpInfoNum - strTaiouTenpPath.length;

            for (int i = 0; i < iTaiouTenpInfoNum; i++) {
                fileInfoBO = new SComRelatedFileInfoBO();

                fileInfoBO.setAddDelFlg(strAddDeleteFlg[i]);
                if ("1".equals(strAddDeleteFlg[i])) {
                    // 登録時処理
                    fileInfoBO.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
                    fileInfoBO.setTempFileNm(strTaiouTenpNm[i]);
                    // CWK2-0122SI4 修正開始
                    if (i >=  tempCnt) {
//                        fileInfoBO.setTempFilePath(strTaiouTenpPath[i]); // フルパスを設定する。
                        fileInfoBO.setTempFilePath(strTaiouTenpPath[i - tempCnt]); // フルパスを設定する。
                    }
                    // CWK2-0122SI4 修正終了
                    fileInfoBO.setTempFile(strMainBodyOfObject[i]); // 添付ファイルを設定する。
                    fileInfoBO.setTempFileSize(strMainBodyOfObject[i].length); // 添付ファイルサイズを設定する。
                } else if ("0".equals(strAddDeleteFlg[i])) {
                    // 削除時処理
                    fileInfoBO.setAddDelFlg(SComRelatedFileInfoBO.DEL_FLG);
                    fileInfoBO.setTaiouTenpRid(strTaiouTenpRid[i]); // 関連ファイルIDを設定する。
                }

                lstTempFileList.add(fileInfoBO);
            }
            // 関連ファイル情報数設定
            reqBo.setTempFileNum(iTaiouTenpInfoNum);
            // 関連ファイル情報設定
            reqBo.setTempFileList(lstTempFileList);
        }
        // CWK2-0122SI4 修正終了
        reqBo.setReqSbtCd(req.getReqSbtCd());
        reqBo.setCallOrigin(req.getCallOrigin());

        // 警報履歴判定
        if (reqBo.getKeihoId() == NullValueConstants.LONG_NULL
                || reqBo.getKeihoId() == DB_INT_NULL) {
            // 警報ＩＤが設定されていない場合は、手入力とします。
            // 手入力の場合、以下の項目の削除を行います。
            reqBo.setKeihouCd(NullValueConstants.INT_NULL);
            reqBo.setKeihoSibtCd(NullValueConstants.INT_NULL);
            reqBo.setKeihoSistCd(NullValueConstants.INT_NULL);
        }

        // 最新名称情報取得
        setRidNms(conn, reqBo);
        // v3_2-035 修正行
        //Map wkmap = getNms(conn, reqBo.getKeihousbtCd(), reqBo.getTaioubunruiCd());
        Map wkmap = getNms(conn, reqBo.getKeihousbtCd());
        if (wkmap != null) {
            // 警報種別名称
            reqBo.setKeihousbtNm((String) wkmap.get("A_KEIHOUSBT_NM"));
            //v3_2-035 削除行
            // 対応分類名称
            //reqBo.setTaioubunruiNm((String) wkmap.get("A_TAIOUBUNRUI_NM"));
        }

        // null値更新判定情報設定
        setNullValue(reqBo);

        // 基本情報登録項目を、履歴項目へコピーを行う。
        if (reqBo.getReqSbtCd() == SupportInfoReqSbtCdConstants.INSERT
                || reqBo.getReqSbtCd() == SupportInfoReqSbtCdConstants.UPDATE) {
            // 対応基本登録変更画面より遷移した場合は、対応発行者情報のコピーを行う。
            if (reqBo.getCallOrigin() == SComSupportBasicEntryBO.CALL_ORIGIN_INDIVIDUAL) {
                // 対応者発行者情報コピー(履歴追加時の対応基本と同じ対応者情報を設定する)
                reqBo.setTaiouNm(reqBo.getTaiouHakkouNm());
                reqBo.setJisya(reqBo.getTaiouHakkouKnm());
                reqBo.setJiBmn(reqBo.getTaiouHakkouBnm());
            }
        }

        // 履歴情報更新時の、対象外項目をクリアする。
        //CWK2-0128PT2 修正開始
        //if (reqBo.getReqSbtCd() == SupportInfoReqSbtCdConstants.UPDATE_R) {
        //    clearUpdateR(reqBo);
        //}
        clearUpdateR(reqBo);
        //CWK2-0128PT2 修正終了
        return reqBo;

    }

    /**
     * <p>[概 要] 対応基本TBLの登録,更新を制御します。</p>
     * <p>[詳 細] 要求種別コードが”登録”の時登録を行い。”更新”のとき更新を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0202SI 対応により追加。</p>
     * @param context リクエストオブジェクト
     * @param reqData データBO
     * @return BO
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws SQLException コンポーネント実行例外
     */
    private SComSupportBasicEntryBO getScOldBO(
            BusinessComponentContext context, SupportEntryBO reqData)
            throws BusinessComponentException,
            EscapeBusinessComponentException, SQLException {

        // リクエストBO
        SupportEntryReqBO req = (SupportEntryReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 対応基本TBL登録･更新,対応履歴登録・更新用BO
        SComSupportBasicEntryBO reqBo = new SComSupportBasicEntryBO(req);

        reqBo.setTaiouId(reqData.getTaiouId());
        reqBo.setScHikitugiFlg(reqData.getScHikitugiFlg());
        reqBo.setReqSbtCd(req.getReqSbtCd());
        reqBo.setCallOrigin(req.getCallOrigin());

        return reqBo;
    }

    /**
     * <p>[概 要] 対応基本TBLの登録,更新を制御します。</p>
     * <p>[詳 細] 要求種別コードが”登録”の時登録を行い。”更新”のとき更新を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // リクエストBO
        SupportEntryReqBO reqBo = (SupportEntryReqBO) componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        SupportEntryResBO resBo = new SupportEntryResBO(reqBo);

        // レスポンスBO
        resBo.setProcessResult(ProcessResultConstants.NORMAL);
        resBo.setErrorNaiyo(SupportEntryResBO.ERROR_NAIYO_NORMAL);

        // コンテキストに登録
        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

        // 既存BCを呼出
        callOldBC(componentContext);

    }

    /**
     * <p>[概 要] エリア名称情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo データBO
     * @throws SQLException SQL例外
     */
    private void setRidNms(DBConnection conn, SComSupportBasicEntryBO reqBo) throws SQLException {

        // 名称取得用DAO
        SComItemNameSetDAO nameDao;
        // IDに紐づく名称を取得します。
        nameDao = new SComItemNameSetDAO();
        SComSupportBasicEntryBO nmBo = null;

        nmBo = (SComSupportBasicEntryBO)((ArrayList)nameDao.select(conn, reqBo)).get(0);
        // パラメータ未設定項目について、ＤＢから取得した値で設定します。

        // エリア区分履歴ID
        if (reqBo.getSitenCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getSitenCd() != DB_INT_NULL) {
                if (nmBo.getSitenRid() != NullValueConstants.LONG_NULL) {
                    reqBo.setSitenRid(nmBo.getSitenRid());
                } else {
                    reqBo.setSitenRid(DB_INT_NULL);
                }
            } else {
                reqBo.setSitenRid(DB_INT_NULL);
            }
        } else {
            reqBo.setSitenRid(NullValueConstants.LONG_NULL);
        }
        // 県域履歴ID
        if (reqBo.getEigyoCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getEigyoCd() != DB_INT_NULL) {
                if (nmBo.getEigyoRid() != NullValueConstants.LONG_NULL) {
                    reqBo.setEigyoRid(nmBo.getEigyoRid());
                } else {
                    reqBo.setEigyoRid(DB_INT_NULL);
                }
            } else {
                reqBo.setEigyoRid(DB_INT_NULL);
            }
        } else {
            reqBo.setEigyoRid(NullValueConstants.LONG_NULL);
        }
        // サービスセンタ履歴ID
        if (reqBo.getScCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getScCd() != DB_INT_NULL) {
                if (nmBo.getScRid() != NullValueConstants.LONG_NULL) {
                    reqBo.setScRid(nmBo.getScRid());
                } else {
                    reqBo.setScRid(DB_INT_NULL);
                }
            } else {
                reqBo.setScRid(DB_INT_NULL);
            }
        } else {
            reqBo.setScRid(DB_INT_NULL);
        }
        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
            // ビル情報の検索は 業拡対象外 以外の場合
            // ビル履歴ID、ビル名称、資産管理会社履歴ID（ビル）
            if (reqBo.getBillId() != null) {
                if (reqBo.getBillId().length() != 0) {
                    if (nmBo.getBillNm() != null) {
                        reqBo.setBillNm(nmBo.getBillNm());
                    } else {
                        reqBo.setBillNm(DB_STRING_NULL);
                    }
                    if (nmBo.getBillRid() != NullValueConstants.LONG_NULL) {
                        reqBo.setBillRid(nmBo.getBillRid());
                    } else {
                        reqBo.setBillRid(DB_INT_NULL);
                    }
                    if (nmBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
                        reqBo.setSisnkaiBkRid(nmBo.getSisnkaiBkRid());
                    } else {
                        reqBo.setSisnkaiBkRid(DB_INT_NULL);
                    }
                    if (nmBo.getTokuteiOnFlg() != NullValueConstants.INT_NULL) {
                        reqBo.setTokuteiOnFlg(nmBo.getTokuteiOnFlg());
                    } else {
                        reqBo.setTokuteiOnFlg(DB_INT_NULL);
                    }
                } else {
                    reqBo.setBillNm(DB_STRING_NULL);
                    reqBo.setBillRid(DB_INT_NULL);
                    reqBo.setSisnkaiBkRid(DB_INT_NULL);
                    reqBo.setTokuteiOnFlg(DB_INT_NULL);
                }
            } else {
                // ビルＩＤが設定されずにビル名称が設定されている場合は、手入力処理を行う。
                reqBo.setBillRid(DB_INT_NULL);
                reqBo.setSisnkaiBkRid(DB_INT_NULL);
                reqBo.setTokuteiOnFlg(DB_INT_NULL);
            }
        //CWK2-0128PT2 追加開始
        } else {
            // 業拡監視対象外の場合はビル履歴ＩＤ、資産管理会社履歴ＩＤ（ビル）、特定作業中フラグをクリアする。
            reqBo.setBillRid(DB_INT_NULL);
            reqBo.setSisnkaiBkRid(DB_INT_NULL);
            reqBo.setTokuteiOnFlg(DB_INT_NULL);
        //CWK2-0128PT2 追加終了
        }
        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF
               && reqBo.getJohokbnCd() != JohoKbnCdConstants.BL_MONITOR_OFF) {
            // 監視設備情報の検索は 業拡対象外 以外の場合
            // 監視装置履歴ID、対応装置名称、監視装置名称、号器、フロアCD、フロア名称
            if (reqBo.getSotiId() != null) {
                // 監視装置履歴ＩＤ
                if (reqBo.getSotiId().length() != 0) {
                    if (nmBo.getKsouchiRid() != NullValueConstants.LONG_NULL) {
                        reqBo.setKsouchiRid(nmBo.getKsouchiRid());
                    } else {
                        reqBo.setKsouchiRid(DB_INT_NULL);
                    }
                    if (nmBo.getTaiouSotNm() != null) {
                        reqBo.setTaiouSotNm(nmBo.getTaiouSotNm());
                    } else {
                        reqBo.setTaiouSotNm(DB_STRING_NULL);
                    }
                    if (nmBo.getSotNm2() != null) {
                        reqBo.setSotNm2(nmBo.getSotNm2());
                    } else {
                        reqBo.setSotNm2(DB_STRING_NULL);
                    }
                    if (nmBo.getGoki() != NullValueConstants.INT_NULL) {
                        reqBo.setGoki(nmBo.getGoki());
                    } else {
                        reqBo.setGoki(DB_INT_NULL);
                    }
                    if (nmBo.getTaiouSotiSbtCd() != NullValueConstants.INT_NULL) {
                        reqBo.setTaiouSotiSbtCd(nmBo.getTaiouSotiSbtCd());
                    } else {
                        reqBo.setTaiouSotiSbtCd(DB_INT_NULL);
                    }
                    if (nmBo.getUnitSu() != NullValueConstants.INT_NULL) {
                        reqBo.setUnitSu(nmBo.getUnitSu());
                    } else {
                        reqBo.setUnitSu(DB_INT_NULL);
                    }
                    if (nmBo.getSisnjghbCd() != NullValueConstants.INT_NULL) {
                        reqBo.setSisnjghbCd(nmBo.getSisnjghbCd());
                    } else {
                        reqBo.setSisnjghbCd(DB_INT_NULL);
                    }
                    if (nmBo.getSisnjgbuCd() != NullValueConstants.INT_NULL) {
                        reqBo.setSisnjgbuCd(nmBo.getSisnjgbuCd());
                    } else {
                        reqBo.setSisnjgbuCd(DB_INT_NULL);
                    }
                } else {
                    reqBo.setKsouchiRid(DB_INT_NULL);
                    reqBo.setTaiouSotNm(DB_STRING_NULL);
                    reqBo.setSotNm2(DB_STRING_NULL);
                    reqBo.setGoki(DB_INT_NULL);
                    reqBo.setTaiouSotiSbtCd(DB_INT_NULL);
                    reqBo.setUnitSu(DB_INT_NULL);
                    reqBo.setSisnjghbCd(DB_INT_NULL);
                    reqBo.setSisnjgbuCd(DB_INT_NULL);
                }
            } else {
                reqBo.setKsouchiRid(DB_INT_NULL);
                reqBo.setTaiouSotiSbtCd(DB_INT_NULL);
                reqBo.setUnitSu(DB_INT_NULL);
                reqBo.setSisnjghbCd(DB_INT_NULL);
                reqBo.setSisnjgbuCd(DB_INT_NULL);
            }
        } else {
            // 監視対象外の場合は 対応装置種別「未設定」固定。
            reqBo.setTaiouSotiSbtCd(TaiouSotiSbtCdConstants.YET);
        }
        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF
                && reqBo.getJohokbnCd() != JohoKbnCdConstants.BL_MONITOR_OFF) {
            // フロア情報の検索は 業拡対象外 以外の場合
            // フロアCD
            if (reqBo.getFloorCd() != NullValueConstants.INT_NULL) {
                if (reqBo.getFloorCd() != DB_INT_NULL) {
                    if (nmBo.getFloorNm() != null) {
                        reqBo.setFloorNm(nmBo.getFloorNm());
                    } else {
                        reqBo.setFloorNm(DB_STRING_NULL);
                    }
                } else {
                    reqBo.setFloorNm(DB_STRING_NULL);
                }
            } else {
                reqBo.setFloorNm(DB_STRING_NULL);
            }
        }
        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
            // 資産管理会社情報の検索は 業拡対象外 以外の場合
            // 資産管理会社履歴ID、資産管理会社名称
            if (reqBo.getSisnkaiSoCd() != NullValueConstants.INT_NULL) {
                if (reqBo.getSisnkaiSoCd() != DB_INT_NULL) {
                    if (nmBo.getSisnkaiSoRid() != NullValueConstants.LONG_NULL) {
                        reqBo.setSisnkaiSoRid(nmBo.getSisnkaiSoRid());
                    } else {
                        reqBo.setSisnkaiSoRid(DB_INT_NULL);
                    }
                    if (nmBo.getSisnkaiTaNm() != null) {
                        reqBo.setSisnkaiTaNm(nmBo.getSisnkaiTaNm());
                    } else {
                        reqBo.setSisnkaiTaNm(DB_STRING_NULL);
                    }
                } else {
                    reqBo.setSisnkaiSoRid(DB_INT_NULL);
                    reqBo.setSisnkaiTaNm(DB_STRING_NULL);
                }
            } else {
                reqBo.setSisnkaiSoRid(DB_INT_NULL);
            }
        //CWK2-0128PT2 追加開始
        } else {
            reqBo.setSisnkaiSoCd(DB_INT_NULL);
            reqBo.setSisnkaiSoRid(DB_INT_NULL);
        //CWK2-0128PT2 追加終了
        }
        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
            // 資産管理事業所情報の検索は 業拡対象外 以外の場合
            // 資産管理事業所履歴ID、資産管理事業所名称
            if (reqBo.getSisnjgshCd() != NullValueConstants.INT_NULL) {
                if (reqBo.getSisnjgshCd() != DB_INT_NULL) {
                    if (nmBo.getSisnjgshRid() != NullValueConstants.LONG_NULL) {
                        reqBo.setSisnjgshRid(nmBo.getSisnjgshRid());
                    } else {
                        reqBo.setSisnjgshRid(DB_INT_NULL);
                    }
                    if (nmBo.getSisnjgshNm() != null) {
                        reqBo.setSisnjgshNm(nmBo.getSisnjgshNm());
                    } else {
                        reqBo.setSisnjgshNm(DB_STRING_NULL);
                    }
                } else {
                    reqBo.setSisnjgshRid(DB_INT_NULL);
                    reqBo.setSisnjgshNm(DB_STRING_NULL);
                }
            } else {
                reqBo.setSisnjgshRid(DB_INT_NULL);
            }
        //CWK2-0128PT2 追加開始
        } else {
            reqBo.setSisnjgshCd(DB_INT_NULL);
            reqBo.setSisnjgshRid(DB_INT_NULL);
        //CWK2-0128PT2 追加終了
        }
        // 警報内容名称
        if (reqBo.getKeihouCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getKeihouCd() != DB_INT_NULL) {
                if (reqBo.getKeihouNm() == null
                        || reqBo.getKeihouNm() == DB_STRING_NULL) {
                    if (nmBo.getKeihouNm() != null) {
                        reqBo.setKeihouNm(nmBo.getKeihouNm());
                    } else {
                        reqBo.setKeihouNm(DB_STRING_NULL);
                    }
                }
            } else {
                reqBo.setKeihouNm(DB_STRING_NULL);
            }
        } else {
            // 警報内容名称に設定されている値を有効にする。
        }

        if (MHH.isDebug()) {
            MHH.debug("##名称取得処理【正常終了】");
        }

    }

    /**
     * <P>[概 要] Objectからlongへ変換する関数です。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param obj 編集元データ
     * @return 編集済みデータ
     */
    private long transObj2Long(Object obj) {

        long rtnLong = NullValueConstants.LONG_NULL;
        if (obj != null) {
            rtnLong = Long.parseLong(obj.toString());
        }
        return rtnLong;
    }

    /**
     * <p>[概 要] DB検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sql SQL
     * @return 検索結果
     * @throws SQLException SQL例外
     */
    private List searchDb(DBConnection conn, String sql) throws SQLException {
        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        //CWK2-0089 SI3 リソース改善 修正開始
        //// リトライ回数
        //// デフォルトリトライしない
        //int kaisyu = 1;
        //if (sql.toUpperCase().indexOf("FOR UPDATE") > 0) {
        //    // 排他ロックの場合、3回リトライ
        //    kaisyu = 3;
        //}
        //// リトライ間隔：1秒
        //int sleep = 1000;
        //for (int i = 0; i < kaisyu; i++) {
        //    try {
        //        // 処理実行
        //        dao.select(conn, bo);
        //        break;
        //    } catch (SQLException e) {
        //        if (i == kaisyu - 1) {
        //            throw e;
        //        }
        //        try {
        //            Thread.sleep(sleep);
        //        } catch (Exception ee) {
        //        }
        //    }
        //}
        //
        //return bo.getResultList();

        // 処理実行
        dao.select(conn, bo);

        return bo.getResultList();
        //CWK2-0089 SI3 リソース改善 修正終了
    }

    /**
     * <p>[概 要] 警報種別名称を取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-035 修正</p>
     * @param conn DBコネクション
     * @param keihousbtCd 警報種別CD
     * @return 検索結果
     * @throws SQLException SQL例外
     */
    //private Map getNms(DBConnection conn, int keihousbtCd, int taioubunruiCd) throws SQLException {
    private Map getNms(DBConnection conn, int keihousbtCd) throws SQLException {

        // CD存在：警報種別名称、対応分類名称検索
        //v3_2-035 修正開始
        //String sql = "SELECT " + HINT_SEL + " A.A_KEIHOUSBT_CD, " + "A.A_KEIHOUSBT_NM, "
        //        + "B.A_TAIOUBUNRUI_CD, " + "B.A_TAIOUBUNRUI_NM "
        //        + "FROM E_KEIHOUSBT A,E_TAIO_BUNRUI B, " + "(SELECT "
        //        + keihousbtCd + " As A_KEIHOUSBT_CD," + taioubunruiCd
        //        + " As A_TAIOUBUNRUI_CD FROM DUAL) C "
        //        + "WHERE A.A_KEIHOUSBT_CD(+) = C.A_KEIHOUSBT_CD "
        //        + "AND B.A_TAIOUBUNRUI_CD(+) = C.A_TAIOUBUNRUI_CD ";
        String sql = "SELECT " + HINT_SEL + " A.A_KEIHOUSBT_CD, " + " A.A_KEIHOUSBT_NM "
                + "FROM E_KEIHOUSBT A, " + "(SELECT "
                + keihousbtCd + " As A_KEIHOUSBT_CD"
                + " FROM DUAL) C "
                + "WHERE A.A_KEIHOUSBT_CD(+) = C.A_KEIHOUSBT_CD ";

        List list = searchDb(conn, sql);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Map) list.get(0);
    }

    /**
     * <p>[概 要] エリア名称情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo データBO
     */
    private void setNullValue(SComSupportBasicEntryBO dataBo) {

        if (dataBo.getUserKbn() == NullValueConstants.INT_NULL) {
            dataBo.setUserKbn(DB_INT_NULL);
        }
        if (dataBo.getHaUserKbnCd() == NullValueConstants.INT_NULL) {
            dataBo.setHaUserKbnCd(DB_INT_NULL);
        }
        if (dataBo.getHaSitenCd() == NullValueConstants.INT_NULL) {
            dataBo.setHaSitenCd(DB_INT_NULL);
        }
        if (dataBo.getTaiouId() == NullValueConstants.LONG_NULL) {
            dataBo.setTaiouId(DB_INT_NULL);
        }
        if (dataBo.getTaiouRId() == NullValueConstants.LONG_NULL) {
            dataBo.setTaiouRId(DB_INT_NULL);
        }
        if (dataBo.getJohokbnCd() == NullValueConstants.INT_NULL) {
            dataBo.setJohokbnCd(DB_INT_NULL);
        }
        if (dataBo.getJohosbtCd() == NullValueConstants.INT_NULL) {
            dataBo.setJohosbtCd(DB_INT_NULL);
        }
        if (dataBo.getTaiouYusenCd() == NullValueConstants.INT_NULL) {
            dataBo.setTaiouYusenCd(DB_INT_NULL);
        }
        if (dataBo.getSitenCd() == NullValueConstants.INT_NULL) {
            dataBo.setSitenCd(DB_INT_NULL);
        }
        if (dataBo.getEigyoCd() == NullValueConstants.INT_NULL) {
            dataBo.setEigyoCd(DB_INT_NULL);
        }
        if (dataBo.getScCd() == NullValueConstants.INT_NULL) {
            dataBo.setScCd(DB_INT_NULL);
        }
        if (dataBo.getBillId() == null) {
            dataBo.setBillId(DB_STRING_NULL);
        }
        if (dataBo.getBillNm() == null) {
            dataBo.setBillNm(DB_STRING_NULL);
        }
//        if (dataBo.getFloorCd() == NullValueConstants.INT_NULL) {
//            dataBo.setFloorCd(DB_INT_NULL);
//        }
        if (dataBo.getFloorNm() == null) {
            dataBo.setFloorNm(DB_STRING_NULL);
        }
        if (dataBo.getSotiId() == null) {
            dataBo.setSotiId(DB_STRING_NULL);
        }
        if (dataBo.getTaiouSotNm() == null) {
            dataBo.setTaiouSotNm(DB_STRING_NULL);
        }
//        if (dataBo.getSotNm2() == null) {
//            dataBo.setSotNm2(DB_STRING_NULL);
//        }
        if (dataBo.getGoki() == NullValueConstants.INT_NULL) {
            dataBo.setGoki(DB_INT_NULL);
        }
        if (dataBo.getKeihoId() == NullValueConstants.LONG_NULL) {
            dataBo.setKeihoId(DB_INT_NULL);
        }
        if (dataBo.getKeihousbtCd() == NullValueConstants.INT_NULL) {
            dataBo.setKeihousbtCd(DB_INT_NULL);
        }
        if (dataBo.getKeihoSibtCd() == NullValueConstants.INT_NULL) {
            dataBo.setKeihoSibtCd(DB_INT_NULL);
        }
        if (dataBo.getkeihoSistCd() == NullValueConstants.INT_NULL) {
            dataBo.setKeihoSistCd(DB_INT_NULL);
        }
        if (dataBo.getKeihouCd() == NullValueConstants.INT_NULL) {
            dataBo.setKeihouCd(DB_INT_NULL);
        }
        if (dataBo.getKeihouNm() == null) {
            dataBo.setKeihouNm(DB_STRING_NULL);
        }
        if (dataBo.getTaioubunruiCd() == NullValueConstants.INT_NULL) {
            dataBo.setTaioubunruiCd(DB_INT_NULL);
        }
        if (dataBo.getRenHaisnSId() == NullValueConstants.LONG_NULL) {
            dataBo.setRenHaisnSId(DB_INT_NULL);
        }
        if (dataBo.getSisnjgshCd() == NullValueConstants.INT_NULL) {
            dataBo.setSisnjgshCd(DB_INT_NULL);
        }
        if (dataBo.getSisnjgshNm() == null) {
            dataBo.setSisnjgshNm(DB_STRING_NULL);
        }
        if (dataBo.getSisnkaiSoCd() == NullValueConstants.INT_NULL) {
            dataBo.setSisnkaiSoCd(DB_INT_NULL);
        }
        if (dataBo.getSisnkaiTaNm() == null) {
            dataBo.setSisnkaiTaNm(DB_STRING_NULL);
        }
        if (dataBo.getSyukeiKbn() == null) {
            dataBo.setSyukeiKbn(DB_STRING_NULL);
        }
        if (dataBo.getHeHuFlg() == NullValueConstants.INT_NULL) {
            dataBo.setHeHuFlg(DB_INT_NULL);
        }
        if (dataBo.getSyukeiKbn() == null) {
            dataBo.setSyukeiKbn(DB_STRING_NULL);
        }
        if (dataBo.getKiji400() == null) {
            dataBo.setKiji400(DB_STRING_NULL);
        }
        if (dataBo.getTaiouHakkouKnm() == null) {
            dataBo.setTaiouHakkouKnm(DB_STRING_NULL);
        }
        if (dataBo.getTaiouHakkouBnm() == null) {
            dataBo.setTaiouHakkouBnm(DB_STRING_NULL);
        }
        if (dataBo.getTaiouHakkouNm() == null) {
            dataBo.setTaiouHakkouNm(DB_STRING_NULL);
        }
        if (dataBo.getTaiouEndKnm() == null) {
            dataBo.setTaiouEndKnm(DB_STRING_NULL);
        }
        if (dataBo.getTaiouEndBnm() == null) {
            dataBo.setTaiouEndBnm(DB_STRING_NULL);
        }
        if (dataBo.getTaiouEndNm() == null) {
            dataBo.setTaiouEndNm(DB_STRING_NULL);
        }
        if (dataBo.getTidenGain() == NullValueConstants.INT_NULL) {
            dataBo.setTidenGain(DB_INT_NULL);
        }
        if (dataBo.getJisya() == null) {
            dataBo.setJisya(DB_STRING_NULL);
        }
        if (dataBo.getJiBmn() == null) {
            dataBo.setJiBmn(DB_STRING_NULL);
        }
        if (dataBo.getTaiouNm() == null) {
            dataBo.setTaiouNm(DB_STRING_NULL);
        }
//        if (dataBo.getTaiouKbn() == NullValueConstants.INT_NULL) {
//            dataBo.setTaiouKbn(DB_INT_NULL);
//        }
        if (dataBo.getRenrakuDom() == NullValueConstants.INT_NULL) {
            dataBo.setRenrakuDom(DB_INT_NULL);
        }
        if (dataBo.getRenrakuSCd() == NullValueConstants.INT_NULL) {
            dataBo.setRenrakuSCd(DB_INT_NULL);
        }
        if (dataBo.getRenrakuKeka() == NullValueConstants.INT_NULL) {
            dataBo.setRenrakuKeka(DB_INT_NULL);
        }
        if (dataBo.getNgYouin() == null) {
            dataBo.setNgYouin(DB_STRING_NULL);
        }
        if (dataBo.getAudiCompNm() == null) {
            dataBo.setAudiCompNm(DB_STRING_NULL);
        }
        if (dataBo.getAudiBumnNm() == null) {
            dataBo.setAudiBumnNm(DB_STRING_NULL);
        }
        if (dataBo.getAudiTaioTaNm() == null) {
            dataBo.setAudiTaioTaNm(DB_STRING_NULL);
        }
        if (dataBo.getAudiTel() == null) {
            dataBo.setAudiTel(DB_STRING_NULL);
        }
        if (dataBo.getTaiouNaiyo() == null) {
            dataBo.setTaiouNaiyo(DB_STRING_NULL);
        }
        // 警報種別名称
        if (dataBo.getKeihousbtNm() == null) {
            dataBo.setKeihousbtNm(DB_STRING_NULL);
        }
        // 対応分類名称
        if (dataBo.getTaioubunruiNm() == null) {
            dataBo.setTaioubunruiNm(DB_STRING_NULL);
        }
        // 復旧日時
        if (dataBo.getHukuDt() == null) {
            dataBo.setHukuDt(new Timestamp(0));
        }
    }

    /**
     * <p>[概 要] 対応履歴変更処理にて更新不可となる項目に初期値を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo データBO
     */
    private void clearUpdateR(SComSupportBasicEntryBO dataBo) {

        //CWK2-0128PT2 追加開始
        if (dataBo.getReqSbtCd() == SupportInfoReqSbtCdConstants.UPDATE_R) {
        //CWK2-0128PT2 追加終了
            dataBo.setSitenCd(NullValueConstants.INT_NULL);
            dataBo.setSitenRid(NullValueConstants.LONG_NULL);
            dataBo.setSitenNm(null);
            dataBo.setEigyoCd(NullValueConstants.INT_NULL);
            dataBo.setEigyoRid(NullValueConstants.LONG_NULL);
            dataBo.setEigyoNm(null);
            dataBo.setScCd(NullValueConstants.INT_NULL);
            dataBo.setScRid(NullValueConstants.LONG_NULL);
            dataBo.setScNm(null);
            dataBo.setBillId(null);
            dataBo.setBillRid(NullValueConstants.LONG_NULL);
            dataBo.setBillNm(null);
            //CWK2-0128PT2 追加
            dataBo.setTokuteiOnFlg(NullValueConstants.INT_NULL);
            dataBo.setFloorCd(NullValueConstants.INT_NULL);
            dataBo.setFloorNm(null);
            dataBo.setTaiouSotiSbtCd(NullValueConstants.INT_NULL);
            dataBo.setSotiId(null);
            dataBo.setKsouchiRid(NullValueConstants.LONG_NULL);
            dataBo.setTaiouSotNm(null);
            dataBo.setSotNm2(null);
            dataBo.setGoki(NullValueConstants.INT_NULL);
            dataBo.setSisnkaiBkRid(NullValueConstants.LONG_NULL);
            dataBo.setSisnkaiSoCd(NullValueConstants.INT_NULL);
            dataBo.setSisnkaiSoRid(NullValueConstants.LONG_NULL);
            dataBo.setSisnkaiTaNm(null);
            dataBo.setSisnjgshCd(NullValueConstants.INT_NULL);
            dataBo.setSisnjgshRid(NullValueConstants.LONG_NULL);
            dataBo.setSisnjgshNm(null);
            dataBo.setTidenmskFlg(NullValueConstants.INT_NULL);
            dataBo.setTidenmskcFlg(NullValueConstants.INT_NULL);
            dataBo.setKeihoMskFlg(NullValueConstants.INT_NULL);
            dataBo.setKeihoMskcFlg(NullValueConstants.INT_NULL);
            dataBo.setBkeiFlg(NullValueConstants.INT_NULL);
            dataBo.setSinsetuFlg(NullValueConstants.INT_NULL);
            dataBo.setResikenFlg(NullValueConstants.INT_NULL);
            dataBo.setSikenFlg(NullValueConstants.INT_NULL);
            dataBo.setEnsikenFlg(NullValueConstants.INT_NULL);
            dataBo.setTushincFlg(NullValueConstants.INT_NULL);
            dataBo.setHoudenFlg(NullValueConstants.INT_NULL);
            dataBo.setKeihouCd(NullValueConstants.INT_NULL);
            dataBo.setKeihouNm(null);
            //CWK2-0128PT2 追加開始
            dataBo.setUnitSu(NullValueConstants.INT_NULL);
            dataBo.setSisnjghbCd(NullValueConstants.INT_NULL);
            dataBo.setSisnjgbuCd(NullValueConstants.INT_NULL);
            //CWK2-0128PT2 追加終了
        //CWK2-0128PT2 追加開始
        } else if (dataBo.getReqSbtCd() == SupportInfoReqSbtCdConstants.UPDATE) {
            if (dataBo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
                    || dataBo.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
                dataBo.setSitenCd(NullValueConstants.INT_NULL);
                dataBo.setSitenRid(NullValueConstants.LONG_NULL);
                dataBo.setSitenNm(null);
                dataBo.setEigyoCd(NullValueConstants.INT_NULL);
                dataBo.setEigyoRid(NullValueConstants.LONG_NULL);
                dataBo.setEigyoNm(null);
                dataBo.setScCd(NullValueConstants.INT_NULL);
                dataBo.setScRid(NullValueConstants.LONG_NULL);
                dataBo.setScNm(null);
                dataBo.setBillRid(NullValueConstants.LONG_NULL);
                dataBo.setBillNm(null);
                dataBo.setSisnkaiBkRid(NullValueConstants.LONG_NULL);
                dataBo.setTokuteiOnFlg(NullValueConstants.INT_NULL);
                dataBo.setFloorCd(NullValueConstants.INT_NULL);
                dataBo.setFloorNm(null);
                dataBo.setTaiouSotiSbtCd(NullValueConstants.INT_NULL);
                dataBo.setKsouchiRid(NullValueConstants.LONG_NULL);
                dataBo.setTaiouSotNm(null);
                dataBo.setSotNm2(null);
                dataBo.setGoki(NullValueConstants.INT_NULL);
                dataBo.setUnitSu(NullValueConstants.INT_NULL);
                dataBo.setSisnjghbCd(NullValueConstants.INT_NULL);
                dataBo.setSisnjgbuCd(NullValueConstants.INT_NULL);
            }
        }
        //CWK2-0128PT2 追加終了
    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SComSupportEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
