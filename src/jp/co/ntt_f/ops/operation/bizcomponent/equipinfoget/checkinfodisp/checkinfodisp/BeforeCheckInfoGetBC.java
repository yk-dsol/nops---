package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.checkinfodisp.checkinfodisp;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.BeforeAfterCheckInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoGetRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.SubordntCheckInfo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 前診断情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
 * <p>[履 歴] 2007/02/08 CW22-5002 SI 修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2007/01/22 野崎 啓史 v2_2-22 変更
 * @author 2007/02/08 野崎 啓史 CW22-5002 SI バグ修正
 */
public class BeforeCheckInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BeforeCheckInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BeforeCheckInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "前診断情報取得処理ビジネスコンポネント";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public BeforeCheckInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }

    /**
     * <p>[概 要] 前診断情報取得処理を実行します。</p>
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

            // 前診断情報取得要求電文取得
            BeforeAfterCheckInfoGetReqMsgBO requestBO = (BeforeAfterCheckInfoGetReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 前診断情報取得応答電文取得
            CheckInfoGetRsltMsgBO responseBO = (CheckInfoGetRsltMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // select データアクセスオブジェクト
            AbstractSelectDAO selectDAO = null;

            // select 結果のコレクション
            List result = null;

            if (MHH.isDebug()) {
                MHH.debug("ユーザ区分 : " + requestBO.getUserKbnCd());
                MHH.debug("診断情報単位 : " + requestBO.getCheckInfoUnit());
            }

            // データアクセスオブジェクトの作成
            selectDAO = new BeforeCheckInfoGetDAO(requestBO.getUserId());
            result = (List) selectDAO.select(conn, requestBO);

            if (result.isEmpty() || result.get(0) == null) {
                // 診断情報取得・該当データ無し
                CheckInfoDispUtil.setNoData(responseBO, CheckInfoGetRsltMsgBO.MESSAGE_ID_CZ00014);
                return;
            }

            requestBO.setShindanG((String)result.get(0));
            if (MHH.isDebug()) {
                MHH.debug("診断グループ識別に " + requestBO.getShindanG() + " を設定");
            }

            selectDAO = new SubordntCheckInfoGetDAO(requestBO.getUserId());
            result = (List)selectDAO.select(conn, requestBO);
            if (result.isEmpty()) {
                // 従属診断情報取得・該当データ無し
                CheckInfoDispUtil.setNoData(responseBO, CheckInfoGetRsltMsgBO.MESSAGE_ID_CZ00014);
                return;
            }

            int length = result.size();

            // 従属診断情報
            SubordntCheckInfo[] subordntCheckInfo = new SubordntCheckInfo[length];
            // エラーCD
            String errorCd = null;
            // メッセージ内容
            String message = null;
            // お客様端末の場合の該当データ有無フラグ
            boolean isNoData = true;
            //CW22-5002SI 追加開始
            // お客様端末の場合の表示対象従属診断情報
            ArrayList subordntCheckInfoList = new ArrayList();
            //CW22-5002SI 追加終了

            for (int i = 0; length > i; i++) {
                SubordntCheckInfoGetBO res = (SubordntCheckInfoGetBO)result.get(i);
                subordntCheckInfo[i] = res.getSubordntCheckInfo();

                if (res.getKizokuFlg() == KizokuFlgConstants.FLAG_OFF) {
                    // 継続無しのエラーCDとメッセージ内容を取得
                    errorCd = res.getErrorCd();
                    message = res.getMessageNyu();
                }
                if ((requestBO.getCheckInfoUnit() == null || requestBO.getCheckInfoUnit().equals(res.getKoSotiId()))
                        && res.getMonitorBillId() != null
                        && res.getMonitorSisnkaiCd() != NullValueConstants.INT_NULL) {
                    // 診断情報取得パラメータ・診断情報単位が未設定（すべて指定）
                    //   または診断情報取得パラメータ・診断情報単位＝従属診断情報取得結果・子監視装置ID
                    // かつ従属診断情報取得結果・監視対象ビルIDと監視対象資産管理会社CDが設定有り
                    isNoData = false;
                }
                //CW22-5002SI 追加開始
                if (res.getMonitorBillId() != null
                        && res.getMonitorSisnkaiCd() != NullValueConstants.INT_NULL) {
                    subordntCheckInfoList.add(subordntCheckInfo[i]);
                }
                //CW22-5002SI 追加終了
            }

            //CW22-5002SI 削除開始
            //if (requestBO.isCustomerUser() && isNoData) {
            //    // お客様端末で該当データが無い場合
            //    CheckInfoDispUtil.setNoData(responseBO, CheckInfoGetRsltMsgBO.MESSAGE_ID_CC06001);
            //    return;
            //}
            //CW22-5002SI 削除終了

            //CW22-5002SI 追加開始
            if (requestBO.isCustomerUser()) {
                // お客様端末の場合の表示対象従属診断情報
                subordntCheckInfo = (SubordntCheckInfo[])subordntCheckInfoList.toArray(new SubordntCheckInfo[]{});
                length = subordntCheckInfo.length;
            }
            //CW22-5002SI 追加終了

            responseBO.setProcessResult(ProcessResultConstants.NORMAL);
            responseBO.setSubordntCheckInfoNum(length);
            responseBO.setSubordntCheckInfo(subordntCheckInfo);
            responseBO.setErrorCd(errorCd);
            responseBO.setMessageNyu(message);

            //CW22-5002SI 追加開始
            if (requestBO.isCustomerUser() && isNoData) {
                // お客様端末で該当データが無い場合
                CheckInfoDispUtil.setNoData(responseBO, CheckInfoGetRsltMsgBO.MESSAGE_ID_CC06001);
                return;
            }
            //CW22-5002SI 追加終了

            if (MHH.isDebug()) {
                MHH.debug("[処理結果]正常");
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
 * $Log: BeforeCheckInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */