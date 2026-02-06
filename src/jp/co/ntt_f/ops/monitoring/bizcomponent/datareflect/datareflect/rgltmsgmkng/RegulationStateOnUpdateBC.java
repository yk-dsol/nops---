package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 業務規制状態更新ビジネスコンポーネントです。</p>
 * <p>[詳 細] 情報転送装置状態管理テーブル、データ作成要求管理テーブル
 *            の業務規制状態を「規制中」に更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public class RegulationStateOnUpdateBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegulationStateOnUpdateBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegulationStateOnUpdateBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制状態更新処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegulationStateOnUpdateBC(BusinessComponentContext context) {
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

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        DataSakuseiBO dbo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        try {

            // センタ接続装置・通信サーバ管理Ｅｎより、
            // 該当センタ接続装置のロックを取得します
            new CenterTusinLockDAO(dbo.getUserId()).select(conn, dbo);

            // 情報転送装置状態管理Ｅｎの通信状態を更新します
            // RE通信状態判定CDが4以外の場合、MURE通信状態=3:接続済 RE通信状態=4:業務規制中
            int posCnt = new XferPosRegulationUpdateDAO(dbo.getUserId()).update(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("  情報転送装置状態管理Ｅｎ更新件数:" + posCnt + "件");
            }

            // データ作成要求管理Ｅｎの業務規制状態を「規制中」に更新します
            int cnt =
                new RegulationStateOnUpdateDAO(dbo.getUserId()).update(conn, dbo, true);

            if (MHH.isDebug()) {
                MHH.debug("  データ作成要求管理Ｅｎ更新件数:" + cnt + "件");
                MHH.debug("￣▼" + FUNCTION_NAME + " 終了▼￣");
            }
        } catch (SQLException e) {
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
 * $Log: RegulationStateOnUpdateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */