package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SikenKBCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestRsltGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestRsltGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] システム警報試験結果取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/7 CWK2-0084 SI4 対応。
 *            2006/4/25 CWK2-0131 SI4 対応。
 *            2006/05/17 伊藤正顕 CWK2-0260SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/4/7 藤本 薫 CWK2-0084 SI4 バグ修正
 * @author 2006/4/25 梅崎 聡 CWK2-0131 SI4 故障対応
 * @author 2006/05/17 伊藤正顕 CWK2-0260SI4 故障改修
 */
public class SystemAlarmTestRsltGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestRsltGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestRsltGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システム警報試験結果取得処理ビジネスコンポネント";

    /**
     * 処理結果（継続）です。
     */
    private static final String RESULT_KIZOKU = "0001";

    //CWK2-0260SI4 追加開始
    /**
     * 処理結果（継続）です。
     */
    private static final String RESULT_CONFLCT = "0002";
    //CWK2-0260SI4 追加終了

    /**
     * 起動タイミング（試験結果待ちタイムアウト）です。
     */
    private static final int KIDOTIMING_TIMEOUT = 2;

    /**
     * 新Ｂ系接続有無フラグ（無）です。
     */
    private static final int NBLINE_FLAG_OFF = 0;

    /**
     * 新Ｂ系接続有無フラグ（有）です。
     */
    private static final int NBLINE_FLAG_ON = 1;

    /**
     * 試験結果ＣＤ（通信異常）です。
     */
    private static final int SIKENKCD_COMMTRBL = 9;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public SystemAlarmTestRsltGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] システム警報試験結果取得処理を実行します。</p>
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
            MHH.debug("システム警報試験結果取得処理ビジネスコンポネント開始");

            // システム警報試験結果取得要求電文取得
            SystemAlarmTestRsltGetReqMsgBO requestBO
                = (SystemAlarmTestRsltGetReqMsgBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // システム警報試験結果取得応答電文取得
            SystemAlarmTestRsltGetReplyMsgBO responseBO
                = (SystemAlarmTestRsltGetReplyMsgBO) context
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // select データアクセスオブジェクト
            AbstractSelectDAO selectDAO;

            // select 結果のコレクション
            List result;

            // データアクセスオブジェクトの作成
            selectDAO = new SystemAlarmTestRsltGetDAO(requestBO.getUserId());

            // パラメータの作成
            SystemAlarmTestRsltSrchReqBO paramBO = new SystemAlarmTestRsltSrchReqBO();
            // CWK2-0084 SI4 修正開始
            // paramBO.setXferId(requestBO.getXferId());
            // paramBO.setSikenYokyuDt(requestBO.getSikenYokyuDt());
            paramBO.setSytskId(requestBO.getSytskId());
            // CWK2-0084 SI4 修正終了

            if (MHH.isDebug()) {
                MHH.debug("試験結果取得パラメータ [" + paramBO.toString() + "]");
            }

            MHH.debug("試験結果取得 開始");

            // 試験結果取得実行
            result = (List) selectDAO.select(conn, paramBO);

            MHH.debug("試験結果取得 終了");

            if (MHH.isDebug()) {
                MHH.debug("試験結果取得結果 " + result.toString());
            }

            int size = result.size();

            if (MHH.isDebug()) {
                MHH.debug("試験結果取得 件数[" + size + "]");
            }


            if (size < 1) {
                // 試験結果取得 該当データなしの場合

                if (requestBO.getKidoTiming() == KIDOTIMING_TIMEOUT) {
                    // 要求電文・起動タイミングが "試験結果待ちタイムアウト"の場合

                    // 処理結果(完了)を設定
                    responseBO.setProcessResult(ProcessResultConstants.NORMAL);
                    // 試験状態ＣＤ(サーバ無応答)を設定
                    responseBO.setSknjisCd(ErrorCdConstants.SERVER_RES_NONE);
                    // 試験実施日時を設定
                    responseBO.setSikenMdt(requestBO.getSikenYokyuDt());

                } else {
                    // 要求電文・起動タイミングが "試験結果取得"の場合

                    // 処理結果(継続)を設定
                    responseBO.setProcessResult(RESULT_KIZOKU);
                }

                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                throw new EscapeBusinessComponentException();
            }

            SystemAlarmTestRsltSrchRsltBO bo =
                    (SystemAlarmTestRsltSrchRsltBO)result.toArray()[0];

            // サービスセンタ情報を設定
            responseBO.setServcntInfoBO(bo.getServcntInfoBO());

            // 情報転送装置情報を設定
            responseBO.setInfoTransEquipInfoBO(bo.getInfoTransEquipInfoBO());

            //CWK2-0260 SI4 追加開始
            String errorCd = bo.getErrorCd();
            if (errorCd != null && errorCd.equals(ErrorCdConstants.OTHER_TERM_ACT)) {
                // 他端末実施中の場合

                // 処理結果(競合)を設定
                responseBO.setProcessResult(RESULT_CONFLCT);
                // 試験結果Ｍ系ＣＤを設定
                responseBO.setSikenkmCd(bo.getSikenkmCd());
                // 試験結果Ｂ系ＣＤを設定
                responseBO.setSikenkbCd(bo.getSikenkbCd());
                // 試験状態ＣＤを設定
                responseBO.setSknjisCd(bo.getErrorCd());
                // 試験実施日時を設定
                responseBO.setSikenMdt(bo.getSikenYokyuDt());
                // 状態種別フラグを設定
                responseBO.setJyotaisbtFlg(bo.getJyotaisbtFlg());

                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                throw new EscapeBusinessComponentException();
            }
            //CWK2-0260 SI4 追加終了

            if (requestBO.getKidoTiming() == KIDOTIMING_TIMEOUT) {
                // 要求電文・起動タイミングが "試験結果待ちタイムアウト"の場合

                // 処理結果(完了)を設定
                responseBO.setProcessResult(ProcessResultConstants.NORMAL);
                // 試験結果Ｍ系ＣＤを設定
                responseBO.setSikenkmCd(getSikenkmCd(bo));
                // 試験実施日時を設定
                responseBO.setSikenMdt(bo.getSikenYokyuDt());
                // 状態種別フラグを設定
                responseBO.setJyotaisbtFlg(bo.getJyotaisbtFlg());

                if (bo.getJyotaisbtFlg() == JyotaiSbtFlgConstants.MID) {
                    // 状態種別フラグが"要求中"の場合

                    // 試験状態ＣＤ(サーバ無応答)を設定
                    responseBO.setSknjisCd(ErrorCdConstants.SERVER_RES_NONE);

                    if (requestBO.getNblineFlg() == NBLINE_FLAG_ON) {
                        // 要求電文・新Ｂ系接続有無が"有り"の場合

                        // 試験結果Ｂ系ＣＤを設定
                        responseBO.setSikenkbCd(bo.getSikenkbCd());
                    }

                    // CWK2-0131 SI4 追加開始
                    SystemAlarmTestServerNoReplyBO replyBo = new SystemAlarmTestServerNoReplyBO();
                    replyBo.setSytskId(requestBO.getSytskId());
                    replyBo.setRecUpdateId(requestBO.getUserId());

                    SystemAlarmTestServerNoReplyDAO replyDAO
                            = new SystemAlarmTestServerNoReplyDAO(requestBO.getUserId());
                    replyDAO.update(conn, replyBo, true);
                    // CWK2-0131 SI4 追加終了

                } else {
                    // 状態種別フラグが"完了"の場合

                    // 試験状態ＣＤを設定
                    responseBO.setSknjisCd(bo.getErrorCd());

                    if (requestBO.getNblineFlg() == NBLINE_FLAG_ON) {
                        // 要求電文・新Ｂ系接続有無が"有り"の場合

                        // 試験結果Ｂ系ＣＤを設定
                        responseBO.setSikenkbCd(bo.getSikenkbCd());
                    }
                }
            } else {
                // 要求電文・起動タイミングが "試験結果取得"の場合

                // 状態種別フラグを設定
                responseBO.setJyotaisbtFlg(bo.getJyotaisbtFlg());

                if (bo.getJyotaisbtFlg() == JyotaiSbtFlgConstants.MID) {
                    // 状態種別フラグが"要求中"の場合

                    // 処理結果(継続)を設定
                    responseBO.setProcessResult(RESULT_KIZOKU);

                    if (requestBO.getNblineFlg() == NBLINE_FLAG_ON
                            && (bo.getSikenkbCd() == SikenKBCdConstants.NOMAL
                                || bo.getSikenkbCd() == SikenKBCdConstants.ORDER)) {
                        // 要求電文・新Ｂ系接続有無が"有り"、
                        // かつ試験結果Ｂ系ＣＤが"正常"または"検出順序異常"の場合

                        // 試験結果Ｂ系ＣＤを設定
                        responseBO.setSikenkbCd(bo.getSikenkbCd());
                    }
                } else {
                    // 状態種別フラグが"完了"の場合

                    // 試験結果Ｍ系ＣＤを設定
                    responseBO.setSikenkmCd(getSikenkmCd(bo));
                    // 試験状態ＣＤを設定
                    responseBO.setSknjisCd(bo.getErrorCd());

                    if (requestBO.getNblineFlg() == NBLINE_FLAG_ON) {
                        // 要求電文・新Ｂ系接続有無が"有り"の場合

                        switch (bo.getSikenkbCd()) {
                        case SikenKBCdConstants.COMM_TROUBLE:
                            // 試験結果Ｂ系ＣＤが"通信異常"の場合

                            // 処理結果(完了)を設定
                            responseBO.setProcessResult(ProcessResultConstants.NORMAL);
                            // 試験実施日時を設定
                            responseBO.setSikenMdt(bo.getSikenYokyuDt());

                            break;
                        case SikenKBCdConstants.NOMAL:
                        case SikenKBCdConstants.ORDER:
                            // 試験結果Ｂ系ＣＤが"正常", "検出順序異常"の場合

                            // 処理結果(完了)を設定
                            responseBO.setProcessResult(ProcessResultConstants.NORMAL);
                            // 試験結果Ｂ系ＣＤを設定
                            responseBO.setSikenkbCd(bo.getSikenkbCd());
                            // 試験実施日時を設定
                            responseBO.setSikenMdt(bo.getSikenYokyuDt());

                            break;
                        case SikenKBCdConstants.MJ:
                        case SikenKBCdConstants.MN:
                        case SikenKBCdConstants.MJ_MN:
                            // 試験結果Ｂ系ＣＤが"ＭＪ試験異常", "ＭＮ試験異常", "ＭＪ／ＭＮ試験異常"の場合

                            // 処理結果(継続)を設定
                            responseBO.setProcessResult(RESULT_KIZOKU);
                            break;
                        default:
                            // 試験結果Ｂ系ＣＤが上記以外の場合

                            // 処理結果(継続)を設定
                            responseBO.setProcessResult(RESULT_KIZOKU);
                            break;
                        }

                    } else {
                        // 要求電文・新Ｂ系接続有無が"なし"の場合

                        // CWK2-0131 SI4 修正開始
//                      // 処理結果(継続)を設定
//                      responseBO.setProcessResult(RESULT_KIZOKU);
                        // 処理結果(完了)を設定
                        responseBO.setProcessResult(ProcessResultConstants.NORMAL);
                        // CWK2-0131 SI4 修正終了
                    }
                }
            }


            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }

        MHH.debug("システム警報試験結果取得処理ビジネスコンポネント終了");
    }


    /**
     * <p>[概 要] 試験結果Ｍ系ＣＤを返します。</p>
     * <p>[詳 細] 試験結果検索結果により、試験結果Ｍ系ＣＤを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 試験結果検索結果
     * @return 試験結果Ｍ系ＣＤ
     */
    private int getSikenkmCd(SystemAlarmTestRsltSrchRsltBO bo) {

        if (bo.getErrorCd() != null) {
            if (bo.getErrorCd().equals(ErrorCdConstants.NORMAL)) {
                // エラーＣＤが"異常なし"の場合

                return bo.getSikenkmCd();
            } else if (bo.getErrorCd().equals(ErrorCdConstants.RE_COMM_ERROR)
                    || bo.getErrorCd().equals(ErrorCdConstants.MURE_COMM_ERROR)) {
                // エラーＣＤが"該当ＲＥ通信異常"、または"ＭＵＲＥ通信異常"の場合

                return SIKENKCD_COMMTRBL;
            }
        }

        return NullValueConstants.INT_NULL;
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
 * $Log: SystemAlarmTestRsltGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */