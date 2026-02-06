package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfo;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoSrchRsltBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class OpeStatInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得処理ビジネスコンポネント";

    /**
     * 処理結果（運転情報複数採取中）です。
     */
    private static final String RESULT_PLURAL = "0002";

    /**
     * 運転情報複数採取中の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CC05002 = "CC05002";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public OpeStatInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 運転状態情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        try {
            MHH.debug("運転状態情報取得処理ビジネスコンポネント開始");

            // 運転状態情報取得要求電文取得
            OpeStatInfoGetReqMsgBO requestBO = (OpeStatInfoGetReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 運転状態情報取得応答電文取得
            OpeStatInfoGetReplyMsgBO responseBO = (OpeStatInfoGetReplyMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // select データアクセスオブジェクト
            AbstractSelectDAO selectDAO;

            // select 結果のコレクション
            List result;

            // データアクセスオブジェクトの作成
            selectDAO = new OpeStatInfoGetCompChkDAO(requestBO.getUserId());

            // パラメータの作成
            OpeStatSrchReqBO paramBO = new OpeStatSrchReqBO();
            paramBO.setUntngId(requestBO.getUntngId());

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得完了チェック実行パラメータ [" + paramBO.toString() + "]");
            }

            MHH.debug("運転状態情報取得完了チェック 開始");

            // 運転状態情報取得完了チェック実行
            result = (List) selectDAO.select(conn, paramBO);

            MHH.debug("運転状態情報取得完了チェック 終了");

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得完了チェック結果 [" + result.toString() + "]");
            }

            int size = result.size();

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得完了チェック 件数[" + size + "]");
            }

            if (size == 0) {
                // 該当データなしの場合

                // 処理結果(正常)を設定
                responseBO.setProcessResult(ProcessResultConstants.NORMAL);

                // 継続フラグ(継続あり)を設定
                responseBO.setKizokuFlg(Integer.toString(KizokuFlgConstants.FLAG_ON));
                // 運転状態情報検索結果・運転状態情報件数(0件)を設定
                OpeStatInfoSrchRsltBO opeStatInfoSrchRsltBO
                                        = new OpeStatInfoSrchRsltBO();
                opeStatInfoSrchRsltBO.setOpeStatInfoNum(0);
                responseBO.setOpeStatInfoSrchRsltBO(opeStatInfoSrchRsltBO);

                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                throw new EscapeBusinessComponentException();
            }

            OpeStatInfoGetCompChkRsltBO opeStatInfoGetCompChkRslt
                                = (OpeStatInfoGetCompChkRsltBO)result.get(0);

            if (!opeStatInfoGetCompChkRslt.getErrorCd().equals(ErrorCdConstants.NORMAL)) {
                // 運転状態情報取得完了チェック結果・エラーＣＤが正常以外の場合

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessage(opeStatInfoGetCompChkRslt.getMessageNyu());
                responseBO.setProcessResult(ProcessResultConstants.ERROR);

                // 継続フラグ(継続なし)を設定
                responseBO.setKizokuFlg(Integer.toString(KizokuFlgConstants.FLAG_OFF));
                // エラーＣＤを設定
                responseBO.setErrorCd(opeStatInfoGetCompChkRslt.getErrorCd());
                // 運転状態情報検索結果・運転状態情報件数(0件)を設定
                OpeStatInfoSrchRsltBO opeStatInfoSrchRsltBO
                                        = new OpeStatInfoSrchRsltBO();
                opeStatInfoSrchRsltBO.setOpeStatInfoNum(0);
                responseBO.setOpeStatInfoSrchRsltBO(opeStatInfoSrchRsltBO);

                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();

            }


            // データアクセスオブジェクトの作成
            selectDAO = new OpeStatInfoGetDAO(requestBO.getUserId());

            // パラメータの作成
            paramBO = new OpeStatSrchReqBO();
            paramBO.setUntngId(requestBO.getUntngId());
            paramBO.setTime(opeStatInfoGetCompChkRslt.getTime());

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得実行パラメータ [" + paramBO.toString() + "]");
            }

            MHH.debug("運転状態情報取得 開始");

            // 運転状態情報取得実行
            result = (List) selectDAO.select(conn, paramBO);

            MHH.debug("運転状態情報取得 終了");

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得 結果 [" + result.toString() + "]");
            }

            size = result.size();

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得 件数[" + size + "]");
            }

            // 継続フラグ(継続なし)を設定
            responseBO.setKizokuFlg(Integer.toString(KizokuFlgConstants.FLAG_OFF));
            // エラーＣＤを設定
            responseBO.setErrorCd(opeStatInfoGetCompChkRslt.getErrorCd());

            OpeStatInfoSrchRsltBO opeStatInfoSrchRsltBO
                                            = new OpeStatInfoSrchRsltBO();
            // 運転状態情報検索結果・運転状態情報件数を設定
            opeStatInfoSrchRsltBO.setOpeStatInfoNum(size);

            // 運転状態情報検索結果・運転状態情報を設定
            OpeStatInfo[] opeStatInfo = new OpeStatInfo[size];
            for (int i = 0; i < size; i++) {
                opeStatInfo[i] = (OpeStatInfo)result.get(i);
            }
            opeStatInfoSrchRsltBO.setOpeStatInfo(opeStatInfo);

            responseBO.setOpeStatInfoSrchRsltBO(opeStatInfoSrchRsltBO);


            // データアクセスオブジェクトの作成
            selectDAO = new DuringOpeStatInfoPluralExtrDAO(requestBO.getUserId());

            if (MHH.isDebug()) {
                MHH.debug("運転状態複数採取中チェックパラメータ [" + requestBO.toString() + "]");
            }

            MHH.debug("運転状態複数採取中チェック 開始");

            // 運転状態複数採取中チェック実行
            result = (List) selectDAO.select(conn, requestBO);

            MHH.debug("運転状態複数採取中チェック 終了");

            size = ((Integer) result.get(0)).intValue();

            if (MHH.isDebug()) {
                MHH.debug("運転状態複数採取中チェック 件数[" + size + "]");
            }
            if (1 < size) {
                // 件数 > 1の場合

                // 結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CC05002);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CC05002));
                // 処理結果(運転情報複数採取中)を設定
                responseBO.setProcessResult(RESULT_PLURAL);

                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                throw new EscapeBusinessComponentException();
            }

            // 処理結果(正常)を設定
            responseBO.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

            // 処理正常終了

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }

        MHH.debug("運転状態情報取得処理ビジネスコンポネント終了");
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
 * $Log: OpeStatInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */