package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] 新設中設備監視設定スナップショット取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0135MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/07 重井 真 初版
 */
public final class SetupNewEquipMonitorSnapGetBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorSnapGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このコンポーネントで取得した新設中設備監視設定テーブルの
     * スナップショットをコンテキストから取得するためのキーです。
     */
    public static final String SNAPSHOT_KEY = "SetupNewEquipMonitorSnapGetBC.SNAPSHOT";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_NEW_EQUIP_MONITOR_SNAP_GET_BC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupNewEquipMonitorSnapGetBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[詳 細] ピンポイント設定テーブルから現時点での登録内容を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        SetupNewEquipMonitorBO bo
            = (SetupNewEquipMonitorBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        ISelectDataAccessObject dao = null;
        int calledProcessId = bo.getCalledProcessId();
        String userId = bo.getPersonalUserId();

        if (calledProcessId == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {
            // 新設中設備監視設定画面の遷移元が監視状況表示画面の場合は
            // 新設中設備監視設定テーブルから現在の登録内容を取得する
            dao = new SelectSetupNewEquipMonitorSnapSttnDAO(userId);
        } else if (calledProcessId == SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM) {
            // 新設中設備監視設定画面の遷移元が監視区域表示画面の場合は
            // 対象設定用新設中設備監視設定テーブルから現在の登録内容を取得する
            if (PublishingUtil.isSvreOpretion()) {
                // 激甚運用中は名称取得時の対向センタ検索は不要 (DB-LINK は使用しない)
                dao = new SelectSetupNewEquipMonitorSnapMesrSvreDAO(userId);
            } else {
                // 通常運用中の場合は現在の登録内容より名称取得時の
                // 対向センタ検索が必要かどうかを判定する
                int pattern = getMasterSearchPattern(context);

                // 対向センタ検索が必要であれば DBLINK を使用することになるので
                // その旨をビジネスコンポーネントへ通知する
                if ((pattern & SelectSetupNewEquipMonitorSnapMesrNormalDAO.PATTERN_OTHER_SITE) != 0) {
                    dblinkFlg = Boolean.TRUE;
                }

                dao = new SelectSetupNewEquipMonitorSnapMesrNormalDAO(userId, pattern);
            }
        } else {
            throw new BusinessComponentException("Invalid process ID : " + calledProcessId);
        }

        try {
            List list = (List)dao.select(conn, bo);
            context.put(SNAPSHOT_KEY, list);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

    }

    /**
     * <p>[概 要] マスタテーブルの検索パターンを決定します。</p>
     * <p>[詳 細] 名称取得のためのマスタテーブル検索をどのように行うかを
     *            以下のいずれかから決定します。</p>
     * <ol type="1">
     * <li>自センタのみ</li>
     * <li>対向センタのみ</li>
     * <li>東西両センタ</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return SelectSetupNewEquipMonitorSnapMesrNormalDAO.PATTERN_* のいずれか
     * @throws BusinessComponentException データベースアクセスエラーが発生した場合
     */
    private int getMasterSearchPattern(BusinessComponentContext context)
        throws BusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        SetupNewEquipMonitorBO bo
            = (SetupNewEquipMonitorBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 対象設定用新設中設備監視設定テーブルに登録されているビルを
        // 管理しているセンタを取得する
        ISelectDataAccessObject dao
            = new SelectSetupNewEquipMonitorOpsCheckDAO(bo.getPersonalUserId());
        Iterator it = null;

        try {
            it = dao.select(conn, bo).iterator();
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        int opsRange = ((Integer)it.next()).intValue();
        int pattern = 0;

        if (opsRange != 0) {
            if (opsRange == bo.getOpcSbtCd()) {
                // ビルを管理しているセンタが自センタの場合は自センタのみを検索する
                pattern = SelectSetupNewEquipMonitorSnapMesrNormalDAO.PATTERN_SELF_SITE;
            } else if (opsRange == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {
                // ビルを管理しているセンタが東西両センタの場合は東西両センタを検索する
                pattern = SelectSetupNewEquipMonitorSnapMesrNormalDAO.PATTERN_BOTH_SITE;
            } else {
                // ビルを管理しているセンタが対向センタの場合は対向センタのみを検索する
                pattern = SelectSetupNewEquipMonitorSnapMesrNormalDAO.PATTERN_OTHER_SITE;
            }
        } else {
            // 初回登録時、または現在の登録内容が全表示の場合は自センタのみを検索する
            pattern = SelectSetupNewEquipMonitorSnapMesrNormalDAO.PATTERN_SELF_SITE;
        }

        return pattern;

    }

}

/*
 * $Log: SetupNewEquipMonitorSnapGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
