package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateRequestDetailBO;
import jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視依頼要求状態検索ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/08/22 CWII-1532 SIバグ修正。
 *            2012/08/27 CWII-1552 SIバグ修正。</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2012/08/22 林 範そく CWII-1532 SIバグ修正
 * @author 2012/08/27 林 範そく CWII-1552 SIバグ修正
 */
public final class MonitorDataCreateCheckBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCreateCheckBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataCreateCheckBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視依頼要求状態検索機能";

    /**
     * コンテキストから要求電文を取得するためのキーです。
     */
    private static final String REQUEST_TABLE_DATA_KEY = "REQUEST_TABLE_DATA_KEY";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataCreateCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        MonitorDataCreateRequestBO reqBo =
            (MonitorDataCreateRequestBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        MonitorDataCreateResponseBO resBo =
            (MonitorDataCreateResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("◇監視依頼要求電文(SOAP)◇" + reqBo.toString());
        }

        try {
            // データ作成要求管理の更新
            doUpdate(context);

            if (resBo.getReturnCd().equals(MonitorDataCreateResponseBO.STATUS_0)) {
                // データ作成要求管理の検索
                doSelect(context);
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            // 1: DB異常
            resBo.setReturnCd(MonitorDataCreateResponseBO.STATUS_1);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] データ作成要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doUpdate(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        MonitorDataCreateRequestBO reqBo =
            (MonitorDataCreateRequestBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        MonitorDataCreateRequestDetailBO[] detailReq = reqBo.getDetailBO();
        MonitorDataCreateResponseBO resBo =
            (MonitorDataCreateResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        DataSakuseiBO paramBo = new DataSakuseiBO();
        if (reqBo != null) {
            paramBo.setUserId(reqBo.getUserId());
        }

        DataSakuseiUpdateDAO updDao = new DataSakuseiUpdateDAO(context, paramBo.getUserId());

        boolean updateFlag = false;

        long kansiIraiId = OracleSequenceGenerator.nextLongValue(conn, "A_KANSI_IRAI_ID_SEQ");
        paramBo.setKansiIraiId(kansiIraiId);                                 // 監視依頼ID
        // CWII-1532 SI 修正行
        //paramBo.setDataSaId(Integer.parseInt(reqBo.getRequestId()));        // データ作成要求ID
        paramBo.setDataSaId(Long.parseLong(reqBo.getRequestId()));        // データ作成要求ID

        for (int i = 0; i < Integer.parseInt(reqBo.getRepeatCount()); i++) {

            paramBo.setDataSasbtCd(Integer.parseInt(detailReq[i].getDataDistingCd()));  // データ作成識別CD
            paramBo.setDataSatblId(detailReq[i].getDataTargetId());                      // データ作成対象ID

            ArrayList list = updDao.select(conn, paramBo);
            int count = 0;

            if (!list.isEmpty()) {
                count = updDao.update(conn, paramBo);
            }
            if (count > 0) {
                updateFlag = true;
            }
        }

        if (updateFlag) {
            resBo.setReturnCd(MonitorDataCreateResponseBO.STATUS_0);
            resBo.setDataCreateId(String.valueOf(kansiIraiId));
            if (MHH.isDebug()) {
                MHH.debug("◇ステータス◇" + resBo.getReturnCd());
                MHH.debug("◇監視依頼ID◇" + resBo.getDataCreateId());
            }
        } else {
            resBo.setReturnCd(MonitorDataCreateResponseBO.STATUS_1);
        }
    }

    /**
     * <p>[概 要] データ作成要求管理テーブルを検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doSelect(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        MonitorDataCreateRequestBO req =
            (MonitorDataCreateRequestBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        MonitorDataCreateResponseBO res =
            (MonitorDataCreateResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        DataSakuseiBO paramBo = new DataSakuseiBO();
        if (req != null) {
            paramBo.setUserId(req.getUserId());
        }

        // CWII-1532 SI 修正行
        //paramBo.setDataSaId(Integer.parseInt(req.getRequestId()));          // データ作成要求ID
        paramBo.setDataSaId(Long.parseLong(req.getRequestId()));          // データ作成要求ID
        // CWII-1552 SI 修正行
        //paramBo.setKansiIraiId(Integer.parseInt(res.getDataCreateId()));    // 監視依頼ID
        paramBo.setKansiIraiId(Long.parseLong(res.getDataCreateId()));    // 監視依頼ID

        DataSakuseiSelectDAO selDao = new DataSakuseiSelectDAO(context, paramBo.getUserId());
        ArrayList list = (ArrayList)selDao.select(conn, paramBo);
        context.put(REQUEST_TABLE_DATA_KEY, list);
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
 * $Log: MonitorDataCreateCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

