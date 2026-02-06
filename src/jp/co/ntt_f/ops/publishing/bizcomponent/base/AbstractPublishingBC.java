package jp.co.ntt_f.ops.publishing.bizcomponent.base;

// CWK2-0048SP 追加開始
import java.sql.SQLException;
import java.util.List;
// CWK2-0048SP 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CWK2-0048SP 追加開始
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.YobiTermSwCdConstants;
import jp.co.ntt_f.ops.publishing.common.services.db.SelectTermNoLockDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//CWK2-0048SP 追加終了

/**
 * <p>[概 要] トランザクションを管理するコンポーネントの配信サーバ用ラッパクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/04/06 CWK2-0048 SP 対応。
 *            2006/12/13 CWK2-0025 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/04/06 西田 淳 CWK2-0048 SP 性能改善
 * @author 2006/12/13 野崎 啓史 CWK2-0025 S後 故障対応
 * @see AbstractBusinessComponent
 */
public abstract class AbstractPublishingBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractPublishingBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * DBLINK使用フラグです。
     */
    protected Boolean dblinkFlg = new Boolean(false);

    // CWK2-0025S後追加開始
    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(AbstractPublishingBC.class);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("AbstractPublishingBC");

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment("AbstractPublishingBC");
    // CWK2-0025S後追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractPublishingBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected AbstractPublishingBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] DBLINK使用フラグをfalseでコンテキストに設定します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        Boolean contextDblinkFlg = (Boolean)context.get(AbstractPublishingBT.DBLINK_FLG);
        if (contextDblinkFlg == null || !contextDblinkFlg.booleanValue()) {
            context.put(AbstractPublishingBT.DBLINK_FLG, dblinkFlg);
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] DBLINK使用フラグをコンテキストに設定します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        if (dblinkFlg.booleanValue()) {
            context.put(AbstractPublishingBT.DBLINK_FLG, dblinkFlg);
        }
    }

    /**
     * <p>[概 要] 端末情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0048SP対応により追加。
     * @param conn コネクション
     * @param termId 端末管理ＩＤ
     * @param userKbnCd ユーザ区分ＣＤ
     * @return 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected TerminalBO getTermInfo(DBConnection conn, String termId, int userKbnCd)
        throws BusinessComponentException {

        TerminalBO termBO = new TerminalBO();
        termBO.setTermId(termId);
        termBO.setTermSbt(userKbnCd);
        ISelectDataAccessObject dao = new SelectTermNoLockDAO(getFunctionName(), null);
        List result;
        try {
            result = (List)dao.select(conn, termBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (result.size() > 0) {
            return (TerminalBO)result.get(0);
        }
        throw new BusinessComponentException(null);
    }

    /**
     * <p>[概 要] 予備端末切替状況を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/13 CWK2-0025 S後 対応により追加。</p>
     * @param conn コネクション
     * @param termId 端末管理ID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void updateSpareTermCd(DBConnection conn, String termId) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("予備端末切替状況更新");
        }
        try {
            if (getKtermKoareaCount(conn, termId) > 0) {
                updateSpareTermError(conn, termId);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 個別区域件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/13 CWK2-0025 S後 対応により追加。</p>
     * @param conn コネクション
     * @param termId 端末管理ID
     * @return 個別区域件数
     * @throws SQLException DBアクセスエラー
     */
    private int getKtermKoareaCount(DBConnection conn, String termId) throws SQLException {

        int cnt;
        // 各Clauseの生成
        WhereClause where = new WhereClause();
        HintClause hintClause = new HintClause();
        // ヒント句設定
        hintClause.setComment(HINT_SEL);
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(termId);
        // 処理実行
        cnt = SimpleSQLExecuter.selectCount(conn, "E_KTERM_KOAREA", where, hintClause);

        if (MHH.isDebug()) {
            MHH.debug("個別区域件数 : " + cnt + "件");
        }
        return cnt;
    }

    /**
     * <p>[概 要] 予備端末切替状況ＣＤ＝３：切替異常の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/13 CWK2-0025 S後 対応により追加。</p>
     * @param conn コネクション
     * @param termId 端末管理ID
     * @return 更新件数
     * @throws SQLException DBアクセスエラー
     */
    private int updateSpareTermError(DBConnection conn, String termId) throws SQLException {

        // 各Clauseの生成
        WhereClause where = new WhereClause();
        HintClause hintClause = new HintClause();
        UpdateClause updateClause = new UpdateClause();
        // ヒント句設定
        hintClause.setComment(HINT_UPD);
        // 更新内容
        updateClause.intColumn("A_YOBI_TERM_SW_CD").setValue(YobiTermSwCdConstants.DURING_TROUBLE);
        // 検索条件
        int[] userkbnCd = new int[]{
                UserDivCdConstants.MONITORING_TERMINAL_USER,
                UserDivCdConstants.REGULATION_TERMINAL_USER};
        where.stringColumn("A_TERM_ID").equal(termId);
        where.intColumn("A_USERKBN_CD").in(userkbnCd);
        where.intColumn("A_TERM_POS_CD").equal(TermPosCdConstants.TROUBLE);
        int updCnt = SimpleSQLExecuter.update(conn, "E_TERM", updateClause, where, hintClause, false);
        if (MHH.isDebug()) {
            MHH.debug("更新件数 : " + updCnt + "件");
        }
        return updCnt;
    }
}

/*
 * $Log: AbstractPublishingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */