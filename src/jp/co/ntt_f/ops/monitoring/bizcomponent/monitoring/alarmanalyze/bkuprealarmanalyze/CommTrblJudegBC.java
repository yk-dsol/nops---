package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] Ｍ系通信異常判定処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 簡易ＲＥ警報分析機能により呼び出され実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class CommTrblJudegBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblJudegBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 簡易ＲＥ警報分析機能をコンテキストにマッピングする際のキーです。
     */
    public static final String COMM_TRBL_JUDGE = "COMM_TRBL_JUDGE";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "Ｍ系通信異常判定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CommTrblJudegBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public CommTrblJudegBC(BusinessComponentContext newContext) {
        super(newContext);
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

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext newContext)
    throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            //コネクション取得
            DBConnection conn = (DBConnection) newContext.get(DB_CONNECTION_KEY);

            //コンテキストから通信異常Ｍ系設備取得用ＢＯを取得
            CommTrblEquipSelectBO equipSelectBO =
                (CommTrblEquipSelectBO) newContext.get(CommTrblEquipSelectBO.COMM_TRBL_SELECT);

            //警報ＩＤ取得
            CommTrblEquipSelectDAO equipSelectDAO = new CommTrblEquipSelectDAO();
            List commTrblList = (List) equipSelectDAO.select(conn, equipSelectBO);
            equipSelectBO = (CommTrblEquipSelectBO) commTrblList.get(0);

            //警報ＩＤ数を設定したＢＯをコンテキストに設定
            newContext.put(CommTrblEquipSelectBO.COMM_TRBL_COUNT, equipSelectBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

}

/*
 * $Log: CommTrblJudegBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */