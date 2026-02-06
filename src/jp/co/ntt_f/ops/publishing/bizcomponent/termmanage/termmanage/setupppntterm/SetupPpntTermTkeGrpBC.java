package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupppntterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm.SetupPpntTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ピンポイント端末設定画面端末グループ名称情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 */
public final class SetupPpntTermTkeGrpBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupPpntTermTkeGrpBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_PPNT_TERM_TKE_GRP_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupPpntTermTkeGrpBC.class);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment("SetupPpntTermTkeGrpBC");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupPpntTermTkeGrpBC(BusinessComponentContext context) {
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

        try {

            if (MHH.isDebug()) {
                MHH.debug("Start:" + FUNCTION_NAME);
            }

            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            //BOを作成
            SetupPpntTermBO resMessage = new SetupPpntTermBO();
            resMessage = (SetupPpntTermBO)req;

            //編集後ビル検索情報
            List newBillSrchList = new ArrayList();
            //ビル検索情報取得
            List billSrchInfo = resMessage.getFromBillSrchScrnInfo();

            for (int dataCnt = 0; dataCnt < billSrchInfo.size(); dataCnt++) {

                List billSearchDetail = (List)billSrchInfo.get(dataCnt);
                //グループ名称情報取得
                SelectSetupPpntTermGrpNmDAO grpNmDAO = new SelectSetupPpntTermGrpNmDAO(
                        req.getPersonalUserId(), dataCnt);
                Iterator billSrchItr = grpNmDAO.select(conn, resMessage).iterator();
                while (billSrchItr.hasNext()) {
                  List grpNmList = (List)billSrchItr.next();
                  grpNmList.addAll(billSearchDetail);
                  newBillSrchList.add(grpNmList);
                  // １件のみを格納
                  break;
                }
            }

            //取得した端末グループ名称(テーブルに表示するための情報)を応答電文に設定する
            resMessage.setFromBillSrchScrnInfo(newBillSrchList);

            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            if (MHH.isDebug()) {
                MHH.debug("ピンポイント端末設定表示画面端末グループ名称情報取得処理応答電文" + resMessage.toString());
                MHH.debug("End  :" + FUNCTION_NAME);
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
 * $Log: SetupPpntTermTkeGrpBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
