package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 警報確認設定(災対・情報表示・お客様監視)コンボボックス情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SetupAlarmConfirmMesrInfoCustTermTkeCmbBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupAlarmConfirmMesrInfoCustTermTkeCmbBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_ALARM_CONFIRM_MUSR_INFO_CUST_TERM_TKE_CMB_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupAlarmConfirmMesrInfoCustTermTkeCmbBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupAlarmConfirmMesrInfoCustTermTkeCmbBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException       SQLエラー
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 電文返信用BOの作成
        SetupAlarmConfirmMesrInfoCustTermBO resMessage = new SetupAlarmConfirmMesrInfoCustTermBO();
        resMessage = (SetupAlarmConfirmMesrInfoCustTermBO)req;

        try {
            if (MHH.isDebug()) {
                MHH.debug("コンボボックス情報取得：ＢＣ" + resMessage.toString());
            }

            if (req != null) {
                resMessage.setUserId(req.getUserId());
            }

            //県域コンボボックス情報取得処理
            if (resMessage.getCmbFlg() == SetteiCdConstants.REGION) {
                //県域支店コンボボックスを取得する
                SelectSetupAlarmConfirmMesrInfoCustTermEigyoDAO eigyoDao
                = new SelectSetupAlarmConfirmMesrInfoCustTermEigyoDAO(req.getPersonalUserId());
                //県域コンボボックス情報のセット
                resMessage.setEigyoComboboxDetail((List)eigyoDao.select(conn, resMessage));

            } else if (resMessage.getCmbFlg() == SetteiCdConstants.SC) {
                //サービスセンタコンボボックスを取得する
                SelectSetupAlarmConfirmMesrInfoCustTermScDAO scDao
                = new SelectSetupAlarmConfirmMesrInfoCustTermScDAO(req.getPersonalUserId());
                //サービスセンタコンボボックス情報のセット
                resMessage.setScComboboxDetail((List)scDao.select(conn, resMessage));
            }

            if (MHH.isDebug()) {
                MHH.debug("コンボボックス情報取得：応答電文" + resMessage.toString());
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
 * $Log: SetupAlarmConfirmMesrInfoCustTermTkeCmbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
