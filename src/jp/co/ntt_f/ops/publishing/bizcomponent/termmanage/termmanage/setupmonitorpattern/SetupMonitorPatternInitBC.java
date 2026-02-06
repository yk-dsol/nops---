package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorpattern;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipUnyoFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視パターン設定画面初期表示情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SetupMonitorPatternInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorPatternInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_PATTERN_INIT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorPatternInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorPatternInitBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            SetupMonitorPatternBO resMessage = new SetupMonitorPatternBO();
            resMessage = (SetupMonitorPatternBO)req;

            try {

            if (req != null) {
                resMessage.setUserId(req.getUserId());
            }
            //パターン一覧情報取得処理
            SelectSetupMonitorPatternPtDAO ptDao = new SelectSetupMonitorPatternPtDAO(req.getPersonalUserId());
            //パターン一覧情報のセット
            resMessage.setDetailPt((List)ptDao.select(conn, resMessage));

            //一覧が0件の場合、エラー
            if (resMessage.getDetailPt().isEmpty()) {
                //エラー電文
                resMessage.setDialogMessageId("CB09007");
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage("CB09007"));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

                throw new EscapeBusinessComponentException();
            }

            //パターン一覧を取得
            ArrayList ptList = (ArrayList)resMessage.getDetailPt();
            //ビジネスオブジェクトの作業領域
            SetupMonitorPatternBO ptBo;

            //運用中の監視パターンCDを検索
            for (int listLoop = 0; listLoop < ptList.size(); listLoop++) {
                ptBo = (SetupMonitorPatternBO)ptList.get(listLoop);

                if (ptBo.getKansipUnyoFlg() == KansipUnyoFlgConstants.FLAG_ON) {
                    //走査中のパターンが運用中の場合
                    resMessage.setKansipCd(ptBo.getKansipCd());
                    break;
                }
            }

            //パターン詳細情報取得処理
            SelectSetupMonitorPatternPdDAO pdDao = new SelectSetupMonitorPatternPdDAO(req.getPersonalUserId());
            //パターン詳細情報のセット
            resMessage.setDetailPd((List)pdDao.select(conn, resMessage));

            //詳細が0件の場合、エラー
            if (resMessage.getDetailPd().isEmpty()) {
                //エラー電文
                resMessage.setDialogMessageId("CB09007");
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage("CB09007"));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

                throw new EscapeBusinessComponentException();
            }

            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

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
 * $Log: SetupMonitorPatternInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
