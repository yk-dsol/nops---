package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.RelayFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BillInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.IBarcdEquipInfoGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル情報取得（バーコード番号）データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BarcdBilInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcdBilInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報取得（バーコード番号）";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
        "BarcdBilInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(BarcdBilInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " A.A_BILL_ID"
        + ", A.A_BILL_NM"
        + ", A.A_BILL_KNM"
        + ", A.A_BLRANK_CD"
        + ", DECODE(F.A_CODE_PROP_NM ,'　' ,'' ,F.A_CODE_PROP_NM ) AS A_BLRANK_NM"
        + ", A.A_SITEN_CD"
        + ", B.A_SITEN_NM"
        + ", B.A_OPSSBT_CD"
        + ", A.A_EIGYO_CD"
        + ", C.A_EIGYO_NM"
        + ", A.A_SC_CD"
        + ", D.A_SC_NM"
        + ", A.A_SISNKAI_CD"
        + ", E.A_SISNKAI_NM"
        + " FROM E_KIKIBILL A, E_SITEN B, E_EIGYO C, E_SC D, E_SISNKAI E, E_MULTIPURP_CODE F, E_SOTI G";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BarcdBilInfoGetDAO(String newUserId) {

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

        IBarcdEquipInfoGetBO barcdEquipInfoGetBO = (IBarcdEquipInfoGetBO) bo;
        StringBuffer sb = new StringBuffer(SQL);

        sb.append(" WHERE A.A_BILL_ID = G.A_BILL_ID");

        sb.append(" AND A.A_GENYOU_FLG = ");
        // （ビル）現用フラグ（１：現用）を設定
        sb.append(GenyouFlgConstants.FLAG_ON);

        sb.append(" AND A.A_SITEN_CD = B.A_SITEN_CD(+)");
        sb.append(" AND B.A_GENYOU_FLG(+) = ");
        // （ブロック支店）現用フラグ（１：現用）を設定
        sb.append(GenyouFlgConstants.FLAG_ON);

        sb.append(" AND A.A_EIGYO_CD = C.A_EIGYO_CD(+)");
        sb.append(" AND C.A_GENYOU_FLG(+) = ");
        // （県域支店）現用フラグ（１：現用）を設定
        sb.append(GenyouFlgConstants.FLAG_ON);

        sb.append(" AND A.A_SC_CD = D.A_SC_CD(+) AND D.A_GENYOU_FLG(+) = ");
        // （サービスセンタ）現用フラグ（１：現用）を設定
        sb.append(GenyouFlgConstants.FLAG_ON);

        sb.append(" AND A.A_SISNKAI_CD = E.A_SISNKAI_CD(+)");
        sb.append(" AND E.A_GENYOU_FLG(+) = ");
        // （資産管理会社）現用フラグ（１：現用）を設定
        sb.append(GenyouFlgConstants.FLAG_ON);

        sb.append(" AND A.A_BLRANK_CD = F.A_CODE_PROP(+)");

        sb.append(" AND F.A_MULTCODE_ID(+) = '");
        sb.append(MultipurpCodeManager.BILL_RANK);
        sb.append("'");
        sb.append(" AND F.A_YUKO_FROM_DT(+) <= SYSDATE");

        sb.append(" AND F.A_YUKO_END_DT(+) >= SYSDATE");

        // （監視装置）現用フラグ（１：現用）を設定
        sb.append(" AND G.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        // （監視装置）リレー制御有無フラグ（１：リレー制御有り）を設定
        sb.append(" AND ( G.A_RELAY_FLG = ");
        sb.append(RelayFlgConstants.FLAG_ON);
        sb.append(" OR G.A_SEIGYOGRP_CD IS NOT NULL)");

        sb.append(" AND G.A_SOTI_ID IN (");
        String[] sotiId = barcdEquipInfoGetBO.getSotiId();
        int length = 0;
        if (sotiId != null) {
            length = sotiId.length;
        }
        for (int i = 0; i < length; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("?");
        }
        sb.append(")");

        return sb.toString();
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
            ResultSetWrap resultSetWrap = new ResultSetWrap(rs);

            while (resultSetWrap.next()) {

                BillInfoBO rec = new BillInfoBO(BillInfoBO.OPTION_DIV_BARCODE);
                // ビルＩＤを設定
                rec.setBillId(resultSetWrap.getString("A_BILL_ID"));

                // ビル名称を設定
                rec.setBillNm(resultSetWrap.getString("A_BILL_NM"));

                // ビル読み仮名称を設定
                rec.setBillKnm(resultSetWrap.getString("A_BILL_KNM"));

                // ビルランクＣＤを設定
                rec.setBlrankCd(resultSetWrap.getIntNull("A_BLRANK_CD"));

                // ビルランク名称を設定
                rec.setBlrankNm(resultSetWrap.getString("A_BLRANK_NM"));

                // ブロック支店ＣＤを設定
                rec.setSitenCd(resultSetWrap.getIntNull("A_SITEN_CD"));

                // ブロック支店名称を設定
                rec.setSitenNm(resultSetWrap.getString("A_SITEN_NM"));

                // 東西ＯＰＣ識別ＣＤを設定
                rec.setOpssbtCd(resultSetWrap.getIntNull("A_OPSSBT_CD"));

                // 県域支店ＣＤを設定
                rec.setEigyoCd(resultSetWrap.getIntNull("A_EIGYO_CD"));

                // 県域支店名称を設定
                rec.setEigyoNm(resultSetWrap.getString("A_EIGYO_NM"));

                // サービスセンタＣＤを設定
                rec.setScCd(resultSetWrap.getIntNull("A_SC_CD"));

                // サービスセンタ名称を設定
                rec.setScNm(resultSetWrap.getString("A_SC_NM"));

                // 資産管理会社ＣＤを設定
                rec.setSisnkaiCd(resultSetWrap.getIntNull("A_SISNKAI_CD"));

                // 資産管理会社名称を設定
                rec.setSisnkaiNm(resultSetWrap.getString("A_SISNKAI_NM"));

                list.add(rec);

            }
        }
        return list;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static フィールド SQL の "?" を bo から設定します。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
        IBusinessObject bo) throws SQLException {

        IBarcdEquipInfoGetBO barcdEquipInfoGetBO = (IBarcdEquipInfoGetBO) bo;

        int index = 0;

        // （監視装置）監視装置ＩＤを設定
        String[] sotiId = barcdEquipInfoGetBO.getSotiId();
        int length = 0;
        if (sotiId != null) {
            length = sotiId.length;
        }
        for (int i = 0; i < length; i++) {
            ps.setString(++index, sotiId[i]);
        }

        return ps;
    }
}

/*
 * $Log: BarcdBilInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */