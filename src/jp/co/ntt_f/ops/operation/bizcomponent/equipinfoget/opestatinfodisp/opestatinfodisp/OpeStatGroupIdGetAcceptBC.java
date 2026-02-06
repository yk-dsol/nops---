package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect.OpeStatGroupIdGetReqBC;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqStartOpeStatGet;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ResStartOpeStatGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態グループＩＤ取得受付処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/10 CWK2-0009 SP 対応。<br>
 *            2006/05/23 CWK2-0056 PT2 対応。<br>
 *            2006/08/17 CWK2-0034 FC2 対応。<br>
 *            2017/05/15 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/10 伊藤 正顕 CWK2-0009 SP 故障対応
 * @author 2006/05/23 野崎 啓史 CWK2-0056 PT2 故障対応
 * @author 2006/08/17 野崎 啓史 CWK2-0034 FC2 故障対応
 * @author 2017/05/15 李 恵真 III-V1-5-1 変更
 */
public class OpeStatGroupIdGetAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGroupIdGetAcceptBC.java,v 1.3 2017/05/16 07:48:56 h-lee Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatGroupIdGetAcceptBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態グループＩＤ取得受付処理ビジネスコンポネント";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0902";

    // III-V1-5-1 変更開始
    ///**
    // * 激甚状態フラグです。
    // */
    //private boolean gekijinFlg = false;

    /**
     * 自サーバが運用中サイトのサーバであるかを表すフラグです。
     */
    private boolean isOperatingSite = false;
    //III-V1-5-1 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public OpeStatGroupIdGetAcceptBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態グループＩＤ取得受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {


        MHH.debug("運転状態グループＩＤ取得受付処理ビジネスコンポネント開始");

        try {
            // 運転状態取得開始要求電文取得
            ReqStartOpeStatGet reqStartOpeStatGet = (ReqStartOpeStatGet) context
                            .get(IRmiMessage.REQUEST_MESSAGE_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // III-V1-5-1 変更開始
            //// 激甚状態を取得
            //int gekijin = OpcStateManager.getGekijinFlg(conn, Integer.parseInt(reqStartOpeStatGet.getOpcSbtCd()));
            //if (MHH.isDebug()) {
            //MHH.debug("激甚状態 [ " + gekijin + "]");
            //}

            //if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
            //   || (gekijin == GekijinFlgConstants.RETURN_RECEIPT)) {
                //// 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
            // 自サーバが運用中サイトサーバであるかをチェック
            isOperatingSite = OperatingSiteStateManager.isOperatingSite(conn);
            if(!isOperatingSite) {
                // 自サーバは運用中サイトのサーバではない場合
            // III-V1-5-1 変更終了

                // エラーログ出力
                // CWK2-0034FC2 修正開始
                //OpeStatGetLogUtil.writeErrorLog(FUNCTION_NAME,
                //        reqStartOpeStatGet.getUserId(),
                //        OpeStatGetLogUtil.GEKIJIN_STAT_ERROR);
                OpeStatGetLogUtil.writeInfoLog(FUNCTION_NAME,
                        reqStartOpeStatGet.getUserId(),
                        OpeStatGetLogUtil.GEKIJIN_STAT_ERROR);
                // CWK2-0034FC2 修正終了
                // III-V1-5-1 削除行
                //gekijinFlg = true;
                throw new EscapeBusinessComponentException();
            }

            // 運転状態取得開始応答電文取得
            ResStartOpeStatGet resStartOpeStatGet = (ResStartOpeStatGet) context
                            .get(IRmiMessage.RESPONSE_MESSAGE_KEY);

            if (MHH.isDebug()) {
                MHH.debug("運転状態取得開始要求電文 [" + reqStartOpeStatGet.toString() + "]");
            }

            // 運転状態グループＩＤ取得要求電文
            OpeStatGroupIdGetReqMsgBO requestBO = new OpeStatGroupIdGetReqMsgBO();

            // 電文ＩＤを設定
            requestBO.setMessageId(null);
            // 東西ＯＰＣ識別ＣＤを設定
            requestBO.setOpcSbtCd(Integer.parseInt(reqStartOpeStatGet.getOpcSbtCd()));
            // ユーザＩＤを設定
            requestBO.setUserId(reqStartOpeStatGet.getUserId());
            // 個人ユーザＩＤを設定
            requestBO.setPersonalUserId(reqStartOpeStatGet.getUserId());
            // 個人氏名（漢字）を設定
            requestBO.setPersonalUserName(reqStartOpeStatGet.getUserName());
            // 会社を設定
            requestBO.setCompanyNm(reqStartOpeStatGet.getCompanyNm());
            // 部署を設定
            requestBO.setBusyoNm(reqStartOpeStatGet.getBusyoNm());
            // 送信元機能名を設定
            requestBO.setSenderFunctionName(reqStartOpeStatGet.getFrameId());
            // 送信元ＩＰアドレスを設定
            requestBO.setSenderIpAddress(reqStartOpeStatGet.getIpAddress());
            // 送信元機能ID
            requestBO.setSenderFunctionId(FUNCTION_ID);

            // セッションＩＤを設定
            requestBO.setSessionId(reqStartOpeStatGet.getSessionId());
            // 画面ＩＤを設定
            requestBO.setGamenId(reqStartOpeStatGet.getFrameId());
            // 保守Ｗｅｂ識別フラグを設定
            requestBO.setHwebFlg(HWebFlgConstants.FLAG_ON);
            // 処理番号を設定
            requestBO.setShoriNo(reqStartOpeStatGet.getShoriNo());
            // 監視装置ＩＤを設定
            requestBO.setSotiId(reqStartOpeStatGet.getSotiId());
            //CWK2-0009SP 追加開始
            // 上限値チェック要否フラグ
            requestBO.setLimitCheckFlg(true);
            //CWK2-0009SP 追加終了

            if (MHH.isDebug()) {
                MHH.debug("運転状態グループＩＤ取得要求電文 [" + requestBO.toString() + "]");
            }

            // 要求電文をコンポーネントコンテキストに格納
            context.put(OpeStatGroupIdGetReqMsgBO.PARAM_KEY, requestBO);

            // 運転状態グループＩＤ取得応答電文
            OpeStatGroupIdGetReplyMsgBO responseBO
                            = new OpeStatGroupIdGetReplyMsgBO(requestBO);
            responseBO.setSenderFunctionId(FUNCTION_ID);
            responseBO.setSenderFunctionName(FUNCTION_NAME);
            context.put(OpeStatGroupIdGetReplyMsgBO.PARAM_KEY, responseBO);


            // 運転状態グループＩＤ取得処理(運転状態情報表示(外部接続)機能)ビジネスコンポネント
            OpeStatGroupIdGetReqBC bc = new OpeStatGroupIdGetReqBC(context);
            bc.action();

            // 運転状態取得開始応答電文を設定
            resStartOpeStatGet = getResStartOpeStatGet(context);
            // 応答電文をコンポーネントコンテキストに格納
            context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, resStartOpeStatGet);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (BusinessComponentException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {

            // 運転状態取得開始応答電文を設定
            ResStartOpeStatGet resStartOpeStatGet = getResStartOpeStatGet(context);
            // 応答電文をコンポーネントコンテキストに格納
            context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, resStartOpeStatGet);

            throw e;
        }
        MHH.debug("運転状態グループＩＤ取得受付処理ビジネスコンポネント終了");

    }


    /**
     * <p>[概 要] 運転状態取得開始応答電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 運転状態取得開始応答電文
     */
    private ResStartOpeStatGet getResStartOpeStatGet(BusinessComponentContext context) {

        // 運転状態取得開始応答電文取得
        ResStartOpeStatGet resStartOpeStatGet = (ResStartOpeStatGet) context
                                        .get(IRmiMessage.RESPONSE_MESSAGE_KEY);
        
        // III-V1-5-1 変更開始
        //if(gekijinflg) {
             //// 激甚状態エラーの場合
        if (!isOperatingSite) {
            //自サーバが運用中サイトサーバではない場合
       // III-V1-5-1 変更終了     
            resStartOpeStatGet.editAsFatalErrorMessage();
            return resStartOpeStatGet;
        }

        // 運転状態グループＩＤ取得応答電文を取得
        OpeStatGroupIdGetReplyMsgBO responseBO = (OpeStatGroupIdGetReplyMsgBO) context
                            .get(OpeStatGroupIdGetReplyMsgBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態グループＩＤ取得応答電文 [" + responseBO.toString() + "]");
        }

        // 運転状態取得開始応答電文を設定
        // ステータスを設定
        if (responseBO.isProcessResultNormal()) {
            // 運転状態グループＩＤ取得応答電文(共通部)・処理結果が
            // 正常の場合、“正常”を設定
            resStartOpeStatGet.setStat(ResStartOpeStatGet.STAT_NORMAL);
        } else {
            // 異常の場合、“異常”を設定
            resStartOpeStatGet.setStat(ResStartOpeStatGet.STAT_ABORTED);
        }

        // エラー内容を設定
        if (responseBO.getShoriKekka() == OpeStatGroupIdGetReplyMsgBO.SHORIKEKKA_YOKYU) {
            // 運転状態グループＩＤ取得応答電文・処理結果が
            // “既に要求中”の場合、“正常”を設定
            resStartOpeStatGet.setErrorNaiyo(ResStartOpeStatGet.ERRORNAIYO_NORMAL);

        } else if (responseBO.getShoriKekka() == OpeStatGroupIdGetReplyMsgBO.SHORIKEKKA_DI) {
            // 運転状態グループＩＤ取得応答電文・処理結果が
            // “ＤＩ発生中(2)”の場合、“ＤＩ発生中(1)”を設定
            resStartOpeStatGet.setErrorNaiyo(ResStartOpeStatGet.ERRORNAIYO_DI);

        //CWK2-0009SP 追加開始
        } else if (responseBO.getShoriKekka() == OpeStatGroupIdGetReplyMsgBO.DISPLAY_LIMIT_ERROR
                || responseBO.getShoriKekka() == OpeStatGroupIdGetReplyMsgBO.REQUEST_LIMIT_ERROR) {
            // 運転状態グループＩＤ取得応答電文・処理結果が
            // “表示上限エラー”、“要求上限エラー”の場合、“同時実行要求数オーバ(7)”を設定
            // CWK2-0056PT2 削除開始
            // resStartOpeStatGet.setStat(ResStartOpeStatGet.STAT_NORMAL);
            // CWK2-0056PT2 削除終了
            resStartOpeStatGet.setErrorNaiyo(ResStartOpeStatGet.ERRORNAIYO_REQUEST_OVER);
        //CWK2-0009SP 追加終了

        } else {
            // 上記以外の場合、運転状態グループＩＤ取得応答電文・処理結果を設定
            if (responseBO.getShoriKekka() != NullValueConstants.INT_NULL) {
                resStartOpeStatGet.setErrorNaiyo(Integer.toString(responseBO.getShoriKekka()));
            }
        }

        // 要求管理ＩＤを設定
        if (responseBO.getYoukyukId() != NullValueConstants.LONG_NULL) {
            resStartOpeStatGet.setYoukyukId(
                    StringUtil.leftPadding(Long.toString(responseBO.getYoukyukId()),
                                            "0", 16));
        }

        // 運転状態グループＩＤを設定
        if (responseBO.getUntngId() != NullValueConstants.LONG_NULL) {
            resStartOpeStatGet.setUntngId(
                    StringUtil.leftPadding(Long.toString(responseBO.getUntngId()),
                                            "0", 16));
        }

        if (MHH.isDebug()) {
            MHH.debug("運転状態取得開始応答電文 [" + resStartOpeStatGet.toString() + "]");
        }


        return resStartOpeStatGet;

    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: OpeStatGroupIdGetAcceptBC.java,v $
 * Revision 1.3  2017/05/16 07:48:56  h-lee
 * III-V1-5-1 変更CDレビュー反映（1. JavaDoc修正　2.　コメント修正　3.不要処理削除)
 *
 */