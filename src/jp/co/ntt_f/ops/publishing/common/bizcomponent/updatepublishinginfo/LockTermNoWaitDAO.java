package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 端末管理をロックします。</p>
 * <p>[詳 細] 端末管理がレコードロック中の場合、ＮＯＷＡＩＴ指定により、エラーを返します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/03/09 故障管理ID:0000578 新規</p>
 * <p>[履 歴] 2017/06/22 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 2009/03/09 山田 直樹 初版
 * @author 2017/06/22 田頭 翼 III-V1-5-1 変更
 * @see AbstractDisableStatementCacheSelectDAO
 */
public final class LockTermNoWaitDAO extends AbstractDisableStatementCacheSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LockTermNoWaitDAO.java,v 1.6 2017/06/22 00:33:40 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末管理ロック(NoWait)処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "LockTermNoWaitDAO");

    /**
     * DBLINK名称です。
     */
    private final String dblinkName;

    /**
     * 検索結果取得フラグです。
     */
    private boolean resultFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public LockTermNoWaitDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // III-V1-5-1 修正行
        //dblinkName = dscProxy.getEastAndWestDbLinkName();
        dblinkName = dscProxy.getWestDbLinkName();
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        LockTermBO param = (LockTermBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append(" A.A_TERM_SBT_ID A_TERM_SBT_ID, ");
        sb.append(" A.A_TERM_ID A_TERM_ID, ");
        sb.append(" A.A_TERM_NM A_TERM_NM, ");
        sb.append(" A.A_USERKBN_CD A_USERKBN_CD, ");
        sb.append(" A.A_KTERM_SBT A_KTERM_SBT, ");
        sb.append(" A.A_IP_ADDRESS A_IP_ADDRESS, ");
        sb.append(" A.A_YOBI_TERM_ID A_YOBI_TERM_ID, ");
        sb.append(" A.A_YOBI_TERM_SW_CD A_YOBI_TERM_SW_CD, ");
        sb.append(" A.A_INIT_LOAD_KBN_CD A_INIT_LOAD_KBN_CD, ");
        sb.append(" A.A_KANSI_FLG A_KANSI_FLG, ");
        sb.append(" A.A_TERM_POS_CD A_TERM_POS_CD, ");
        sb.append(" A.A_USER_ID A_USER_ID, ");
        sb.append(" A.A_REC_TIMESTAMP A_REC_TIMESTAMP, ");
        sb.append(" A.A_REC_UPDATE_ID A_REC_UPDATE_ID ");
        if (param.getDbLinkUseFlg()) {
            sb.append(" FROM E_TERM@" + dblinkName + " A ");
        } else {
            sb.append(" FROM E_TERM A ");
        }
        boolean where = false;
        if (param.getTermId() != null) {
            sb.append(" WHERE A.A_TERM_ID = ? ");
            where = true;
        }
        if (param.getUserkbnCd() != null) {
            if (param.getUserkbnCd().length == 1) {
                if (where) {
                    sb.append(" AND A.A_USERKBN_CD = ? ");
                } else {
                    sb.append(" WHERE A.A_USERKBN_CD = ? ");
                }
            } else if (param.getUserkbnCd().length > 1) {
                if (where) {
                    sb.append(" AND A.A_USERKBN_CD IN(?");
                } else {
                    sb.append(" WHERE A.A_USERKBN_CD IN(?");
                }
                for (int i = 1; i < param.getUserkbnCd().length; i++) {
                    sb.append(", ?");
                }
                sb.append(") ");
            }
        }
        sb.append("FOR UPDATE NOWAIT ");
        sb.append("ORDER BY A.A_TERM_SBT_ID ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        LockTermBO param = (LockTermBO)ibo;
        int index = 1;
        if (param.getTermId() != null) {
            ps.setString(index++, param.getTermId());
        }
        if (param.getUserkbnCd() != null) {
            for (int i = 0; i < param.getUserkbnCd().length; i++) {
                ps.setInt(index++, param.getUserkbnCd()[i]);
            }
        }
        if (param.getResultFlg()) {
            resultFlg = param.getResultFlg();
        }
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List ret = null;
        if (resultFlg) {
            ret = new ArrayList();
            while (rs.next()) {
                TerminalBO termBO = new TerminalBO();
                termBO.setTermSbtId(rs.getLong("A_TERM_SBT_ID"));
                termBO.setTermId(rs.getString("A_TERM_ID"));
                termBO.setTermNm(rs.getString("A_TERM_NM"));
                termBO.setTermSbt(rs.getInt("A_USERKBN_CD"));
                termBO.setKtermSbt(rs.getInt("A_KTERM_SBT"));
                termBO.setIpAddress(rs.getString("A_IP_ADDRESS"));
                termBO.setYobiTermId(rs.getString("A_YOBI_TERM_ID"));
                termBO.setYobiTermSwId(rs.getInt("A_YOBI_TERM_SW_CD"));
                termBO.setInitLoadKbnCd(rs.getInt("A_INIT_LOAD_KBN_CD"));
                termBO.setKansiFlg(rs.getInt("A_KANSI_FLG"));
                termBO.setTermPosCd(rs.getInt("A_TERM_POS_CD"));
                termBO.setUserId(rs.getString("A_USER_ID"));
                termBO.setRecTimestamp(rs.getTimestamp("A_REC_TIMESTAMP"));
                termBO.setRecUpdateId(rs.getString("A_REC_UPDATE_ID"));
                ret.add(termBO);
            }
        }
        return ret;
    }
}

/*
 * $Log: LockTermNoWaitDAO.java,v $
 * Revision 1.6  2017/06/22 00:33:40  t.tagashira
 * コーディング完了
 * DBLink名取得を修正
 *
 */