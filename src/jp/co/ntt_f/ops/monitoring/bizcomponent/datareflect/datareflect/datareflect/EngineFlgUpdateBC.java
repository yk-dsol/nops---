package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EngineFlgTargetUtil;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] エンジン有無フラグ更新のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EngineFlgUpdateBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngineFlgUpdateBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EngineFlgUpdateBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "エンジン有無フラグ更新処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EngineFlgUpdateBC(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        DataSakuseiBO paramBo = null;
        paramBo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        DBConnection conn = null;
        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String userId = paramBo.getUserId();
            // ①ビル登録(履歴化)
            EngineFlgHistoryInsert1DAO engineFlg1InsertDAO = new EngineFlgHistoryInsert1DAO(userId);
            int count = engineFlg1InsertDAO.insert(conn, paramBo);

            EngineFlgHistoryInsert2DAO engineFlg2InsertDAO = new EngineFlgHistoryInsert2DAO(userId);
            count += engineFlg2InsertDAO.insert(conn, paramBo);

            EngineFlgHistoryInsert3DAO engineFlg3InsertDAO = new EngineFlgHistoryInsert3DAO(userId);
            count += engineFlg3InsertDAO.insert(conn, paramBo);

            EngineFlgHistoryInsert4DAO engineFlg4InsertDAO = new EngineFlgHistoryInsert4DAO(userId);
            count += engineFlg4InsertDAO.insert(conn, paramBo);

            EngineFlgHistoryInsert5DAO engineFlg5InsertDAO = new EngineFlgHistoryInsert5DAO(userId);
            count += engineFlg5InsertDAO.insert(conn, paramBo);

            EngineFlgHistoryInsert6DAO engineFlg6InsertDAO = new EngineFlgHistoryInsert6DAO(userId);
            count += engineFlg6InsertDAO.insert(conn, paramBo);

            EngineFlgHistoryInsert7DAO engineFlg7InsertDAO = new EngineFlgHistoryInsert7DAO(userId);
            count += engineFlg7InsertDAO.insert(conn, paramBo);

            EngineFlgHistoryInsert8DAO engineFlg8InsertDAO = new EngineFlgHistoryInsert8DAO(userId);
            count += engineFlg8InsertDAO.insert(conn, paramBo);

            EngineFlgHistoryInsert9DAO engineFlg9InsertDAO = new EngineFlgHistoryInsert9DAO(userId);
            count += engineFlg9InsertDAO.insert(conn, paramBo);

            // ②エンジン有無フラグの更新(一時)
            EngineFlgTmpUpdate1DAO engineFlgTmpUpdate1DAO = new EngineFlgTmpUpdate1DAO(userId);
            count = engineFlgTmpUpdate1DAO.update(conn, paramBo, true);

            EngineFlgTmpUpdate2DAO engineFlgTmpUpdate2DAO = new EngineFlgTmpUpdate2DAO(userId);
            count = engineFlgTmpUpdate2DAO.update(conn, paramBo, true);

            EngineFlgTmpUpdate3DAO engineFlgTmpUpdate3DAO = new EngineFlgTmpUpdate3DAO(userId);
            count = engineFlgTmpUpdate3DAO.update(conn, paramBo, true);

            EngineFlgTmpUpdate4DAO engineFlgTmpUpdate4DAO = new EngineFlgTmpUpdate4DAO(userId);
            count = engineFlgTmpUpdate4DAO.update(conn, paramBo, true);

            EngineFlgTmpUpdate5DAO engineFlgTmpUpdate5DAO = new EngineFlgTmpUpdate5DAO(userId);
            count = engineFlgTmpUpdate5DAO.update(conn, paramBo, true);

            EngineFlgTmpUpdate6DAO engineFlgTmpUpdate6DAO = new EngineFlgTmpUpdate6DAO(userId);
            count = engineFlgTmpUpdate6DAO.update(conn, paramBo, true);

            EngineFlgTmpUpdate7DAO engineFlgTmpUpdate7DAO = new EngineFlgTmpUpdate7DAO(userId);
            count = engineFlgTmpUpdate7DAO.update(conn, paramBo, true);

            EngineFlgTmpUpdate8DAO engineFlgTmpUpdate8DAO = new EngineFlgTmpUpdate8DAO(userId);
            count = engineFlgTmpUpdate8DAO.update(conn, paramBo, true);

            EngineFlgTmpUpdate9DAO engineFlgTmpUpdate9DAO = new EngineFlgTmpUpdate9DAO(userId);
            count = engineFlgTmpUpdate9DAO.update(conn, paramBo, true);

            // ③エンジン有無フラグの更新-2
            EngineFlg2UpdateDAO enginFlg2UpdateDao = new EngineFlg2UpdateDAO(userId);
            enginFlg2UpdateDao.update(conn, paramBo, true);

            // ④エンジン有無フラグの更新-1
            EngineFlg1UpdateDAO enginFlg1UpdateDao = new EngineFlg1UpdateDAO(userId);
            enginFlg1UpdateDao.update(conn, paramBo, true);

            // ⑤エンジン有無フラグの更新-3
            EngineFlg3UpdateDAO enginFlg3UpdateDao = new EngineFlg3UpdateDAO(userId);
            enginFlg3UpdateDao.update(conn, paramBo, true);

            // DELETE
            EngineFlgHistoryDeleteDAO engineFlgDeleteDao = new EngineFlgHistoryDeleteDAO(userId);
            EDataSakuseiBO dbo = new EDataSakuseiBO(paramBo);
            int [] paramList = new int[3];

            // エンジン有無フラグ削除 -2
            paramList[0] = -1 * EngineFlgConstants.EXIST_COMMON;
            paramList[1] = EngineFlgConstants.EXIST_COMMON;
            paramList[2] = GenyouFlgConstants.FLAG_ON;

            dbo.setParamList(paramList);
            count = engineFlgDeleteDao.delete(conn, dbo);

            // エンジン有無フラグ削除 -1
            paramList[0] = -1 * EngineFlgConstants.EXIST;
            paramList[1] = EngineFlgConstants.EXIST;
            paramList[2] = GenyouFlgConstants.FLAG_ON;

            dbo.setParamList(paramList);
            count = engineFlgDeleteDao.delete(conn, dbo);

            // エンジン有無フラグ削除 -3
            paramList[0] = -1 * EngineFlgConstants.NONE_COMMON;
            paramList[1] = EngineFlgConstants.NONE_COMMON;
            paramList[2] = GenyouFlgConstants.FLAG_ON;

            dbo.setParamList(paramList);
            count = engineFlgDeleteDao.delete(conn, dbo);

            // エンジン有無フラグ削除 -0
            paramList[0] = EngineFlgTargetUtil.DUMMY_ENGINE_FLG;
            paramList[1] = EngineFlgConstants.NONE;
            paramList[2] = GenyouFlgConstants.FLAG_ON;

            dbo.setParamList(paramList);
            count = engineFlgDeleteDao.delete(conn, dbo);

            // 履歴の現用フラグを0に更新
            EngineFlgHistoryUpdateDAO enginFlgHstUpdateDao = new EngineFlgHistoryUpdateDAO(userId);
            enginFlgHstUpdateDao.update(conn, paramBo, true);

            // ⑥エンジン有無フラグの更新0
            EngineFlg0UpdateDAO enginFlg0UpdateDao = new EngineFlg0UpdateDAO(userId);
            enginFlg0UpdateDao.update(conn, paramBo, true);

            // エンジン有無フラグの更新（負→正）
            EngineFlgUpdateDAO enginFlgUpdateDao = new EngineFlgUpdateDAO(userId);
            enginFlgUpdateDao.update(conn, paramBo, true);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
 * $Log: EngineFlgUpdateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
