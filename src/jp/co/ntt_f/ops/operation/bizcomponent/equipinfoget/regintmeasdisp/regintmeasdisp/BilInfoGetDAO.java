package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BilInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "BilInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(BilInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT" + HINT + " A.A_SITEN_CD"
        + ", NVL(C.A_SITEN_NM, '？？？？？') A_SITEN_NM"
        + ", C.A_OPSSBT_CD"
        + ", A.A_EIGYO_CD"
        + ", NVL(D.A_EIGYO_NM, '？？？？？') A_EIGYO_NM"
        + ", A.A_SC_CD"
        + ", NVL(E.A_SC_NM, '？？？？？？？？？？') A_SC_NM"
        + ", A.A_BILL_ID"
        + ", A.A_BILL_NM"
        + ", A.A_BILL_KNM"
        + ", A.A_BLRANK_CD"
        + ", A.A_ENGINE_FLG"
        + ", NVL(G.A_ENGINE_NM, '？？？？？') A_ENGINE_NM"
        + ", A.A_SISNKAI_CD"
        + ", NVL(F.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BilInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // 実行パラメータ
        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;

        StringBuffer sb = new StringBuffer(SQL);
        sb.append(" FROM E_KIKIBILL A");
        if (paramBO.isCustomerUser()) {
            sb.append(", E_OK_KOAREA B");
        }
        sb.append(", E_SITEN C");
        sb.append(", E_EIGYO D");
        sb.append(", E_SC E");
        sb.append(", E_SISNKAI F");
        sb.append(", E_ENGINE G");
        // ビルＩＤ
        sb.append(" WHERE A.A_BILL_ID = ?");

        // ブロック支店ＣＤ
        int sitenCd = paramBO.getSitenCd();
        if (sitenCd != NullValueConstants.INT_NULL) {
            // 設定されているときは where 句に条件追加
            sb.append(" AND A.A_SITEN_CD = ?");
        }

        // 県域支店ＣＤ
        int eigyoCd = paramBO.getEigyoCd();
        if (eigyoCd != NullValueConstants.INT_NULL) {
            // 設定されているときは where 句に条件追加
            sb.append(" AND A.A_EIGYO_CD = ?");
        }

        // サービスセンタＣＤ
        int[] scCd = paramBO.getScCd();
        if (scCd != null) {
            // 設定されているときは where 句に条件追加
            sb.append(" AND A.A_SC_CD IN (");
            int length = scCd.length;
            for (int i = 0; i < length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("?");
            }
            sb.append(")");
        }

        // （ビル）現用フラグ（１：現用）を設定
        sb.append(" AND A.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);

        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合

            // お客様用個別区域

            // 端末管理ＩＤ
            sb.append(" AND B.A_TERM_ID = ?");

            // ビルＩＤ
            sb.append(" AND B.A_BILL_ID = ?");
        }

        // ブロック支店
        sb.append(" AND A.A_SITEN_CD = C.A_SITEN_CD(+)");
        sb.append(" AND C.A_GENYOU_FLG(+) = ");
        // 現用フラグ（１：現用）を設定
        sb.append(GenyouFlgConstants.FLAG_ON);

        // 県域支店
        sb.append(" AND A.A_EIGYO_CD = D.A_EIGYO_CD(+)");
        sb.append(" AND D.A_GENYOU_FLG(+) = ");
        // 現用フラグ（１：現用）を設定
        sb.append(GenyouFlgConstants.FLAG_ON);

        // サービスセンタ
        sb.append(" AND A.A_SC_CD = E.A_SC_CD(+)");
        sb.append(" AND E.A_GENYOU_FLG(+) = ");
        // 現用フラグ（１：現用）を設定
        sb.append(GenyouFlgConstants.FLAG_ON);

        // 資産管理会社
        sb.append(" AND A.A_SISNKAI_CD = F.A_SISNKAI_CD(+)");
        sb.append(" AND F.A_GENYOU_FLG(+) = ");
        // 現用フラグ（１：現用）を設定
        sb.append(GenyouFlgConstants.FLAG_ON);

        // エンジン有無
        sb.append(" AND G.A_ENGINE_FLG(+) = A.A_ENGINE_FLG");

        return sb.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        int index = 1;
        // ビルＩＤ
        ps.setString(index++, paramBO.getBillId());

        // ブロック支店ＣＤ
        if (paramBO.getSitenCd() != NullValueConstants.INT_NULL) {
            ps.setInt(index++, paramBO.getSitenCd());
        }

        // 県域支店ＣＤ
        if (paramBO.getEigyoCd() != NullValueConstants.INT_NULL) {
            ps.setInt(index++, paramBO.getEigyoCd());
        }

        // サービスセンタＣＤ
        if (paramBO.getScCd() != null) {
            for (int i = 0; i < paramBO.getScCd().length; i++) {
                wrap.setIntNull(index++, paramBO.getScCd()[i]);
            }
        }

        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            // 端末管理ＩＤ
            ps.setString(index++, paramBO.getTermId());

            // ビルＩＤ
            ps.setString(index++, paramBO.getBillId());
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

        ArrayList list = new ArrayList();

        if (rs != null) {

            ResultSetWrap rsw = new ResultSetWrap(rs);
            while (rs.next()) {

                // ビル情報取得結果を作成
                InstBilInfoBO instBilInfoBO = new InstBilInfoBO();

                // ブロック支店ＣＤ
                instBilInfoBO.setSitenCd(rsw.getIntNull("A_SITEN_CD"));
                // ブロック支店名称
                instBilInfoBO.setSitenNm(rsw.getString("A_SITEN_NM"));
                // 東西ＯＰＣ識別ＣＤ
                instBilInfoBO.setOpssbtCd(rsw.getIntNull("A_OPSSBT_CD"));
                // 県域支店ＣＤ
                instBilInfoBO.setEigyoCd(rsw.getIntNull("A_EIGYO_CD"));
                // 県域支店名称
                instBilInfoBO.setEigyoNm(rsw.getString("A_EIGYO_NM"));
                // サービスセンタＣＤ
                instBilInfoBO.setScCd(rsw.getIntNull("A_SC_CD"));
                // サービスセンタ名称
                instBilInfoBO.setScNm(rsw.getString("A_SC_NM"));
                // ビルＩＤ
                instBilInfoBO.setBillId(rsw.getString("A_BILL_ID"));
                // ビル名称
                instBilInfoBO.setBillNm(rsw.getString("A_BILL_NM"));
                // ビル読み仮名
                instBilInfoBO.setBillKnm(rsw.getString("A_BILL_KNM"));
                // ビルランクＣＤ
                instBilInfoBO.setBlrankCd(rsw.getIntNull("A_BLRANK_CD"));
                // エンジン有無
                instBilInfoBO.setEngineFlg(rsw.getIntNull("A_ENGINE_FLG"));
                // エンジン有無名称
                instBilInfoBO.setEngineNm(rsw.getString("A_ENGINE_NM"));
                // 資産管理会社ＣＤ
                instBilInfoBO.setSisnkaiCd(rsw.getIntNull("A_SISNKAI_CD"));
                // 資産管理会社名称
                instBilInfoBO.setSisnkaiNm(rsw.getString("A_SISNKAI_NM"));

                list.add(instBilInfoBO);
            }

        }
        return list;
    }
}

/*
 * $Log: BilInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */