package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.YoukyuId;
import jp.co.ntt_f.ops.message.eis.mure.RegIntMeasStartReqBO;
import jp.co.ntt_f.ops.message.eis.mure.group.REUANoList;
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasCollectStartReqBO;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasCollectStartReqGroup;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasCollectStartReqGroupList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定間隔計測情報開始要求受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定間隔計測情報開始要求受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/29 CWK2-0385PT 対応。
 *            2006/09/13 CWK2-0103FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/03/29 藤本 薫 CWK2-0385PT バグ修正
 * @author 2006/09/13 山口 優 CWK2-0103FC2 ログ改善
 */
final class RegIntMeasInfoStartReqAcceptBC extends
                AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasInfoStartReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：定間隔計測情報開始要求受付処理
     */
    private static final String FUNCTION_NAME = "定間隔計測情報開始要求受付処理";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasInfoStartReqAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasInfoStartReqAcceptBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasInfoStartReqAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasInfoStartReqAcceptBC(BusinessComponentContext componentContext) {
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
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
     * <p>[概 要] 定間隔計測情報開始要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測情報開始要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測情報開始要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 定間隔計測収集開始要求電文取得
        RegIntMeasCollectStartReqBO recvBO = (RegIntMeasCollectStartReqBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測収集開始要求電文：" + recvBO.toString());
        }

        // 定間隔計測開始要求電文
        RegIntMeasStartReqBO sendBO = new RegIntMeasStartReqBO();

        try {

            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String personalUserId = recvBO.getPersonalUserId().getValue();  // 個人ユーザ ID を取得

            // 情報転送装置 ID を取得
            RegIntMeasCollectStartReqGroupList groupList = recvBO.getGroupList(); // 繰り返し部
            String xferId;
            List listGroup = new ArrayList();
            for (int i = 0; i < groupList.size(); i++) {
                xferId = ((RegIntMeasCollectStartReqGroup) groupList.get(i)).getXferId().getValue();

                // リストにセット
                listGroup.add(xferId);
            }

            // 定間隔計測要求中チェック
            RegIntMeasReqGetBO regGetBO = new RegIntMeasReqGetBO();
            regGetBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            regGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
            regGetBO.setXferId(listGroup);
            if (MHH.isDebug()) {
                MHH.debug("定間隔計要求中チェック条件：" + regGetBO.toString());
            }

            RegIntMeasReqGetDAO reqGetDAO = new RegIntMeasReqGetDAO(recvBO.getUserId());
            // 定間隔計測要求中チェック
            Iterator reqGetIt = reqGetDAO.select(conn, regGetBO).iterator();

            long youkyuId = NullValueConstants.LONG_NULL;

            // 全て要求中フラグ
            boolean allFlg = false;

            // 情報転送装置ID数
            int xferNum = 0;

            while (reqGetIt.hasNext()) {

                // 要求中ありの場合
                regGetBO = (RegIntMeasReqGetBO) reqGetIt.next();
                // 要求 ID 取得
                youkyuId = regGetBO.getYoukyuId();

                for (int i = 0; i < groupList.size(); i++) {
                    RegIntMeasCollectStartReqGroup group = (RegIntMeasCollectStartReqGroup)groupList.get(i);
                    if (regGetBO.getResultXferId().equals(group.getXferId().getValue())) {
                        // 情報転送装置IDが一致
                        if (regGetBO.getXferuaNo() == group.getXferuaNo().getValue()) {
                            // 情報転送装置UA番号が一致
                            // 情報転送装置数をカウント
                            xferNum++;
                        }
                        break;
                    }
                }

                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測要求中チェックあり：youkyuId = " + youkyuId);
                }
            }

            // 定間隔計測開始要求電文と取得した情報転送装置ID数が等しく、設備変更無の場合
            if (xferNum != 0 && xferNum == groupList.size() && recvBO.getChgNoticeFlag().isOff()) {

                if (MHH.isDebug()) {
                    MHH.debug("全て要求中");
                }
                allFlg = true; // 全て要求中フラグ
            }

            // 要求管理更新
            ReqIdUpdBO reqUpdBO = new ReqIdUpdBO();
            reqUpdBO.setXferId(listGroup);
            reqUpdBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
            reqUpdBO.setYoukyuId(youkyuId);
            reqUpdBO.setRecUpdateId(personalUserId);
            if (MHH.isDebug()) {
                MHH.debug("要求ID更新条件：" + reqUpdBO.toString());
            }

            ReqIdUpdDAO reqUpdDAO = new ReqIdUpdDAO(recvBO.getUserId());
            // CWK2-0385PT 修正開始
            // reqUpdDAO.update(conn, reqUpdBO);
            int updCnt = reqUpdDAO.update(conn, reqUpdBO);
            if (MHH.isDebug()) {
                MHH.debug("要求ID更新件数：" + updCnt);
            }
            if (updCnt == 0) {
                // 更新対象なし
                // 処理終了
                return;
            }
            // CWK2-0385PT 修正終了

            if (MHH.isDebug()) {
                MHH.debug("要求ID更新後：youkyuId = " + reqUpdBO.getYoukyuId());
            }

            // 全て要求中の場合は処理を終了する
            if (allFlg) {

                if (MHH.isDebug()) {
                    MHH.debug("全て要求中なので処理を終了します。");
                }
                return;
            }


            // 定間隔計測開始要求電文に要求IDを設定
            sendBO.setYoukyuId(new YoukyuId(reqUpdBO.getYoukyuId()));

            // 情報転送装置 UA を取得
            short xferuaNo;
            REUANoList reUaNoList = new REUANoList();
            for (int i = 0; i < groupList.size(); i++) {
                xferuaNo = ((RegIntMeasCollectStartReqGroup) groupList.get(i)).getXferuaNo().getValue();

                reUaNoList.add(new REUANo(xferuaNo));
            }

            // 定間隔計測開始要求電文に RE・UA 番号のリストを設定
            sendBO.setReUaNoList(reUaNoList);

            if (MHH.isDebug()) {
                MHH.debug("定間隔計測開始要求電文：" + sendBO.toString());
            }

            try {

                String centerDivId = recvBO.getCenterDivId().getValue(); // センタ接続装置 ID を取得

                // MURE/IMRE へ電文送信
                sendToMureIndirectly(centerDivId, sendBO);

            } catch (ComwareEisConnectionException connEx) {

                // CWK2-0103FC2 修正開始
//                writeFatalErrorLog(recvBO.getUserId(),
//                                ERR_COMMUNICATION,
//                                new String[] {"通信サーバ～ＭＵＲＥ"},
//                                connEx);
                writeWarningLog(recvBO.getUserId(),
                                ERR_COMMUNICATION,
                                new String[] {"通信サーバ～ＭＵＲＥ"},
                                connEx);
                // CWK2-0103FC2 修正終了

                // 通信状態が"異常"の場合
                RegIntMeasValTrblUpdBO regTrblUpdBO = new RegIntMeasValTrblUpdBO();
                regTrblUpdBO.setXferId(listGroup);
                regTrblUpdBO.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
                regTrblUpdBO.setRecUpdateId(personalUserId);
                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測値異常更新条件：" + regTrblUpdBO.toString());
                }

                // 定間隔計測値異常更新
                RegIntMeasValTrblUpdDAO regTrblUpdDAO =
                                new RegIntMeasValTrblUpdDAO(recvBO.getUserId());

                regTrblUpdDAO.update(conn, regTrblUpdBO, true);

                // 更新結果をコミットさせるため、EscapeBusinessComponentException
                // は、スローしません。処理を終了します。
            }

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "終了");
            }
        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME });
        infoLogHelper.writeLog();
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
}

/*
 * $Log: RegIntMeasInfoStartReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
