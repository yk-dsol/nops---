package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 新設中設備監視設定画面検索情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/02/01 v2_2-20 変更 </p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2007/02/01 小西仁志 v2_2-20変更
 */
public final class SetupNewEquipMonitorSrchBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_NEW_EQUIP_MONITOR_SRCH_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupNewEquipMonitorSrchBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupNewEquipMonitorSrchBC(BusinessComponentContext context) {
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

            //検索情報取得格納領域(List)
            List resultList = new ArrayList();
            //検索情報取得格納領域(Iterator)
            Iterator result = null;
            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            //BOを作成
            SetupNewEquipMonitorBO resMessage = new SetupNewEquipMonitorBO();
            resMessage = (SetupNewEquipMonitorBO)req;

            //検索情報取得
            //遷移元判定フラグを取得
            int calledProcessId = resMessage.getCalledProcessId();

            // 監視状況表示画面から遷移した場合
            if (calledProcessId == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {

                if (MHH.isDebug()) {
                    MHH.debug("From:監視状況表示画面 検索情報取得");
                }

                //検索情報取得
                SelectSetupNewEquipMonitorSrchInfoSttnDAO infoDao
                    = new SelectSetupNewEquipMonitorSrchInfoSttnDAO(resMessage.getPersonalUserId());

                result = infoDao.select(conn, resMessage).iterator();

            // 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合
            } else if (calledProcessId == SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM) {
                if (MHH.isDebug()) {
                    MHH.debug("From:監視区域表示 検索情報取得");
                }

                // 対象ビルの所属OPCを取得
                SelectSetupNewEquipMonitorOpcDAO opcDAO = new SelectSetupNewEquipMonitorOpcDAO(req.getPersonalUserId());
                int opcFlg = ((Integer)((ArrayList)opcDAO.select(conn, resMessage)).get(0)).intValue();

                if (opcFlg != resMessage.getOpcSbtCd()) {
                    // DBLINKフラグの更新
                    dblinkFlg = new Boolean(true);
                }
                if (!PublishingUtil.isSvreOpretion()) {
                    //検索情報取得(通常運用時)
                    SelectSetupNewEquipMonitorSrchInfoMesrNormalDAO infoDao
                        = new SelectSetupNewEquipMonitorSrchInfoMesrNormalDAO(resMessage.getPersonalUserId(), opcFlg);
                    result = infoDao.select(conn, resMessage).iterator();
                } else {
                    //検索情報取得(激甚時)
                    SelectSetupNewEquipMonitorSrchInfoMesrSvreDAO infoDao
                        = new SelectSetupNewEquipMonitorSrchInfoMesrSvreDAO(resMessage.getPersonalUserId());
                    result = infoDao.select(conn, resMessage).iterator();
                }

            }

            while (result.hasNext()) {
                resultList.add(result.next());
            }

            //v2_2-20追加開始
            if (resultList.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("検索ボタン押下時検索結果０件");
                }
            }
            //v2_2-20追加終了

            //検索情報設定
            resMessage.setSearchTableDetail(resultList);
            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            if (MHH.isDebug()) {
                MHH.debug("新設中設備監視設定表示画面検索情報取得処理応答電文" + resMessage.toString());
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
 * $Log: SetupNewEquipMonitorSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
