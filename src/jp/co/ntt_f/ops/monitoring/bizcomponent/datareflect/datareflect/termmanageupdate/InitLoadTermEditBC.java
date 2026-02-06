package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadReqBO;
import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadTermBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期ロード電文再編集処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] データ反映のトランザクション外で初期ロード対象端末を特定し
 *            初期ロード依頼電文に設定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0102PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/9/11 西田 淳 初版
 * @see AbstractTermManageUpdateBC
 */
public final class InitLoadTermEditBC extends AbstractTermManageUpdateBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitLoadTermEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード電文再編集処理";

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * 初期ロード対象端末リストを取得するキーです。
     */
    public static final String INIT_LOAD_TERM_LIST = "INIT_LOAD_TERM_LIST";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InitLoadTermEditBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public InitLoadTermEditBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 端末管理更新機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "  開始");
        }

        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        InitLoadReqBO initLoadBO = (InitLoadReqBO)context.get(
                SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY);

        try {
            if (MHH.isDebug()) {
                MHH.debug("|" + getFunctionName() + "|[編集前]配信サーバ送信電文 >>>" + initLoadBO.toString());
            }
            // 初期ロード対象端末を取得
            List initLoadTermList = initLoadBO.getInitLoadTermList();
            initLoadTermList.addAll(getInitLoadTerm(initLoadBO));
            initLoadBO.setInitLoadTermList(deleteRepetitionInitLoadTerm(initLoadTermList));
            if (MHH.isDebug()) {
                MHH.debug("|" + getFunctionName() + "|[編集後]配信サーバ送信電文 >>>" + initLoadBO.toString());
            }
            context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, initLoadBO);
            // サーバ間通信機能（監視・対配信）・電文送信開始処理の実行します。
            IBusinessComponent bc = new MsgSendReqPublishingBC(context);
            bc.action();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "  終了");
        }
    }

    /**
     * <p>[概 要] 初期ロード対象端末リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadBO 初期ロード依頼電文
     * @return 初期ロード対象端末リスト
     * @throws SQLException SQL例外の場合
     */
    private List getInitLoadTerm(InitLoadReqBO initLoadBO) throws SQLException {

        List initLoadBillIdList = initLoadBO.getInitLoadBillIdList();
        if (MHH.isDebug()) {
            MHH.debug("initLoadBillIdList=" + initLoadBillIdList.size());
        }

        List resultInitLoadTermList = new ArrayList();

        SelectInitLoadTermBasicRegulationDAO selTermBasicRegulation = new SelectInitLoadTermBasicRegulationDAO(initLoadBO.getUserId());
// CWK2-0102PT2 修正行
//        resultInitLoadTermList.addAll(selTermBasicRegulation.select(conn, null));
        resultInitLoadTermList.addAll(selTermBasicRegulation.select(conn, initLoadBO));

        SelectInitLoadTermIndividualDAO selTermIndividual = new SelectInitLoadTermIndividualDAO(initLoadBO.getUserId());
        SelectInitLoadTermBasicDAO selTermBasic = new SelectInitLoadTermBasicDAO(initLoadBO.getUserId());
        InitLoadBillBO initLoadBill = new InitLoadBillBO();

        int initLoadBillIdSize = initLoadBillIdList.size();
        for (int i = 0; i < initLoadBillIdSize; i++) {
            initLoadBill.setInitLoadBillId((String)initLoadBillIdList.get(i));

            resultInitLoadTermList.addAll(selTermIndividual.select(conn, initLoadBill));
            resultInitLoadTermList.addAll(selTermBasic.select(conn, initLoadBill));
        }

        return resultInitLoadTermList;
    }

    /**
     * <p>[概 要] 初期ロード対象端末リストから、重複した端末データを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termList 初期ロード対象端末リスト
     * @return 初期ロード対象端末リスト
     */
    private List deleteRepetitionInitLoadTerm(List termList)  {

        List resultTermList = new ArrayList();

        int initLoadTermSize = termList.size();
        for (int idx = 0; idx < initLoadTermSize; idx++) {
            InitLoadTermBO initLoadTerm = (InitLoadTermBO)termList.get(idx);
            boolean repetitionFlg = false;
            int resultInitLoadTermSize = resultTermList.size();
            for (int resIdx = 0; resIdx < resultInitLoadTermSize; resIdx++) {
                InitLoadTermBO resultInitLoadTerm = (InitLoadTermBO)resultTermList.get(resIdx);
                if (initLoadTerm.getTermId().equals(resultInitLoadTerm.getTermId())
                        && initLoadTerm.getUserkbnCd() == resultInitLoadTerm.getUserkbnCd()) {
                    repetitionFlg = true;
                    break;
                }
            }

            if (!repetitionFlg) {
                resultTermList.add(initLoadTerm);
            }
        }

        return resultTermList;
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
 * $Log: InitLoadTermEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */