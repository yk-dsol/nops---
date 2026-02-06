package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EngStrgbatInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEngStrgbatInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEngStrgbatInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.StrgbatNmInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] エンジン・蓄電池情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/26 伊藤正顕 CWK2-0075SP対応。
 *            2006/06/19 伊藤正顕 CWK2-0136PT2対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/26 伊藤正顕 CWK2-0075SP 故障改修
 * @author 2006/06/19 伊藤正顕 CWK2-0136PT2 故障改修
 */
public class EngStrgbatInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngStrgbatInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(EngStrgbatInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "エンジン・蓄電池情報取得処理ビジネスコンポネント";

    /**
     * エンジン・蓄電池情報取得処理実行パラメータのバインドキーです。
     * <code>EngStrgbatInfoGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "EngStrgbatInfoGetBO";

    /**
     * エンジン・蓄電池情報取得処理結果のバインドキーです。
     * <code>EngStrgbatInfoGetBC</code> を実行する際は <code>BusinessComponentContext</code>
     * にこのバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "EngStrgbatInfoGetRsltBO";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public EngStrgbatInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] エンジン・蓄電池情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // エンジン・蓄電池情報取得実行パラメータを取得
            IEngStrgbatInfoGetBO requestBO = (IEngStrgbatInfoGetBO)context.get(REQUEST_BO_KEY);

            // エンジン・蓄電池情報取得処理結果を取得
            IEngStrgbatInfoGetRsltBO responseBO = (IEngStrgbatInfoGetRsltBO)context.get(RESPONSE_BO_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 運転時間情報取得
            OpeTimeInfoGetDAO opeTimeGetDAO = new OpeTimeInfoGetDAO(requestBO.getUserId());
            List opeTimeList = (List)opeTimeGetDAO.select(conn, requestBO);

            //CWK2-0075SP 修正開始
//          // 蓄電池名称情報取得
//          StrgbatNameInfoGetDAO strgbatNameGetDAO = new StrgbatNameInfoGetDAO(requestBO.getUserId());
//          List strgbatNameList = (List)strgbatNameGetDAO.select(conn, requestBO);

            // エンジン・蓄電池情報
            EngStrgbatInfoBO[] engStrgbatBO = createEngStrgbatInfoBO(opeTimeList);
            responseBO.setEngStrgbatInfoBO(engStrgbatBO);

            if (responseBO.isEquipChangeFlg()) {
                // 蓄電池名称情報取得
                StrgbatNameInfoGetDAO strgbatNameGetDAO = new StrgbatNameInfoGetDAO(requestBO.getUserId());
                List strgbatNameList = (List)strgbatNameGetDAO.select(conn, requestBO);

                // 蓄電池名称情報
                responseBO.setStrgbatNmInfoBO((StrgbatNmInfoBO[])strgbatNameList.toArray
                                                (new StrgbatNmInfoBO[strgbatNameList.size()]));
            }
            //CWK2-0075SP 修正終了

            // 処理結果
            ((AbstractCsMessage)responseBO).setProcessResult(ProcessResultConstants.NORMAL);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }

    }

    /**
     * <p>[概 要] エンジン・蓄電池情報を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 指定されたリストの要素は運転時間情報取得結果格納オブジェクトである必要があります。</p>
     * @param opeTimeList 運転時間情報取得結果
     * @return エンジン・蓄電池情報
     */
    private EngStrgbatInfoBO[] createEngStrgbatInfoBO(List opeTimeList) {

        EngStrgbatInfoBO[] engStrgbatBO = new EngStrgbatInfoBO[opeTimeList.size()];

        for (int i = 0; i < engStrgbatBO.length; i++) {

            // 運転時間情報取得結果
            OpeTimeInfoGetRsltBO result = (OpeTimeInfoGetRsltBO)opeTimeList.get(i);

            if (MHH.isDebug()) {
                MHH.debug("エンジン・蓄電池情報 : [ " + i + " ]件目");
            }
            engStrgbatBO[i] = new EngStrgbatInfoBO();
            // 監視装置ID
            engStrgbatBO[i].setSotiId(result.getSotiId());
            // エンジン･蓄電池CD(上1桁)
            engStrgbatBO[i].setEngbatsbtCd(result.getEngbatsbtCd());
            // 装置状態
            int souchiCond = result.getSouchiCond();
            engStrgbatBO[i].setSouchiCond(souchiCond);
            // 運転可能時間
            long untenTm = NullValueConstants.LONG_NULL;
            if (souchiCond == SouchiCondConstants.STOP || souchiCond == SouchiCondConstants.RUNNING_UNKNOWN) {
                // 装置状態が「停止中(エンジン)、放電なし(蓄電池)」または「運転中・放電中の発生時刻が不明 」の場合
                untenTm = result.getUntenImTm()  * (60 * 1000);
            } else if (souchiCond == SouchiCondConstants.RUNNING) {
                // 装置状態が「運転中(エンジン)、放電中(蓄電池)」の場合
                // 運転可能日時 - システム日時
                long minutes = (result.getUntenDt().getTime() - System.currentTimeMillis());
                if (MHH.isDebug()) {
                    MHH.debug("運転可能日時 : [ " + result.getUntenDt().getTime() + " ]");
                    MHH.debug("システム日時 : [ " + System.currentTimeMillis() + " ]");
                }
                untenTm = (minutes < 0) ? 0 : minutes;
            }
            engStrgbatBO[i].setUntenTm(untenTm);
            // 減算前時間
            engStrgbatBO[i].setBeforeSubtractTime(result.getUntenImTm());
            // 時間名称
            engStrgbatBO[i].setTimeNm(result.getTimeNm());
            // 算出不能名称
            engStrgbatBO[i].setNotComputableNm(result.getNotComputableNm());
            if (MHH.isDebug()) {
                MHH.debug("装置状態 : [ " + souchiCond + " ]");
                MHH.debug("検索結果 : [ " + result.toString() + " ]");
                MHH.debug("編集結果 : [ " + engStrgbatBO[i].toString() + " ]");
            }
            //CWK2-0136PT2 追加開始
            // 警報ID
            engStrgbatBO[i].setKeihoId(result.getKeihoId());
            //CWK2-0136PT2 追加終了
        }

        return engStrgbatBO;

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
 * $Log: EngStrgbatInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */