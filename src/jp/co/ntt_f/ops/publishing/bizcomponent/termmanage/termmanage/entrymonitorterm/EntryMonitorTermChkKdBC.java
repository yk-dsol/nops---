package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrymonitorterm;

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
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrymonitorterm.EntryMonitorTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視端末種別更新処理(監視区域設定チェック処理)ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 */
public final class EntryMonitorTermChkKdBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryMonitorTermChkKdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ENTRY_MONITOR_TERM_CHK_KD_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryMonitorTermChkKdBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public EntryMonitorTermChkKdBC(BusinessComponentContext newContext) {
        super(newContext);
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

            List termKindCdList = null;
            String termKindCd   = null;
            List termIdList     = null;

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            EntryMonitorTermBO monitorBo = new EntryMonitorTermBO();
            monitorBo = (EntryMonitorTermBO)req;

            // 監視端末種別情報取得
            SelectEntryMonitorTermKindDAO getMonitorTermKindDao =
                new SelectEntryMonitorTermKindDAO(req.getPersonalUserId());
            termKindCdList = new ArrayList();
            termKindCdList = (List)getMonitorTermKindDao.select(conn, monitorBo);
            termKindCd = (String)termKindCdList.get(0);
            // 監視端末種別がピンポイント端末の場合
            if (termKindCd.equals(Integer.toString(KTermSbtConstants.PINPOINT))) {
                // ピンポイント設定情報取得
                SelectEntryMonitorTermChkPpntDAO getMonitorTermChkPpntDao =
                    new SelectEntryMonitorTermChkPpntDAO(req.getPersonalUserId());
                // 端末管理ＩＤのセット
                termIdList = new ArrayList();
                termIdList = (List)getMonitorTermChkPpntDao.select(conn, monitorBo);
            // 監視端末種別が予備端末の場合
            } else if (termKindCd.equals(Integer.toString(KTermSbtConstants.SPARE))) {
                // 個別監視区域情報取得
                SelectEntryMonitorTermChkSpareDAO getMonitorTermChkSpareDao =
                    new SelectEntryMonitorTermChkSpareDAO(req.getPersonalUserId());
                // 端末管理ＩＤのセット
                termIdList = new ArrayList();
                termIdList = (List)getMonitorTermChkSpareDao.select(conn, monitorBo);
            }

            monitorBo.setAreaListCount(((Integer)termIdList.get(0)).intValue());

            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, monitorBo);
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
 * $Log: EntryMonitorTermChkKdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
