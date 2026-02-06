package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initinfogetreqrequest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 初期情報取得要求依頼電文生成要否取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/05 CWK2-0118 FC 対応により追加。
 *            2006/07/27 CWK2-0048 MA 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/05 鈴木 加奈 初版
 * @author 2006/07/27 野崎 啓史 CWK2-0048 MA 故障対応
 */
public class EDataSaEventSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EDataSaEventSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期情報所得要求依頼処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EDataSaEventSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EDataSaEventSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     * @see jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO
     *              #createSql(jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append    (HINT + " ");
        sb.append    ("COUNT(A_DATA_SAKUSEI_ID) CNT ");
        sb.append("FROM E_DATA_SA_EVENT ");
        sb.append("WHERE A_DATA_SAKUSEI_ID = ? ");
        // CWK2-0048MA 追加開始
        sb.append("AND A_DATA_SATBL_ID = ? ");
        // CWK2-0048MA 追加終了
        sb.append("AND (A_DATA_SAKBN_CD = ");
        sb.append       (DataSakbnCdConstants.DEL_CENTERCONNECTEQUIP).append(" ");
        sb.append    ("OR A_DATA_SAKBN_CD = ");
        sb.append           (DataSakbnCdConstants.ADD_CENTERCONNECTEQUIP).append(" ");
        sb.append    ("OR (A_DATA_SAKBN_CD = ");
        sb.append           (DataSakbnCdConstants.DEL_INFOTRANSEQUIP).append(" ");
        sb.append        ("AND NOT EXISTS (SELECT 1 ");
        sb.append                        ("FROM E_DATA_SA_EVENT ");
        sb.append                        ("WHERE A_DATA_SAKUSEI_ID = ? ");
        sb.append                        ("AND A_DATA_SAKBN_CD = ");
        sb.append                          (DataSakbnCdConstants.ADD_INFOTRANSEQUIP).append(")) ");
        sb.append    ("OR (A_DATA_SAKBN_CD = ");
        sb.append           (DataSakbnCdConstants.ADD_INFOTRANSEQUIP).append(" ");
        sb.append        ("AND NOT EXISTS (SELECT 1 ");
        sb.append                        ("FROM E_CENT_TUSIN ");
        sb.append                        ("WHERE A_CENTER_DIV_ID = (SELECT A_CENTER_DIV_ID ");
        sb.append                                                 ("FROM E_XFER ");
        sb.append                                                 ("WHERE A_XFER_ID = ? ");
        sb.append                                                 ("AND A_GENYOU_FLG = ");
        sb.append                                                   (GenyouFlgConstants.FLAG_ON).append(")))");
        sb.append(")");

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
     * @see jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO
     *              #setParameter(java.sql.PreparedStatement, jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        DataSakuseiBO paramBO = (DataSakuseiBO)bo;
        int i = 0;
        ps.setLong(++i, paramBO.getDataSakuseiId());    // データ作成要求管理ID
        // CWK2-0048MA 追加開始
        ps.setString(++i, paramBO.getDataSatblId());    // データ作成対象ID
        // CWK2-0048MA 追加終了
        ps.setLong(++i, paramBO.getDataSakuseiId());    // データ作成要求管理ID
        ps.setString(++i, paramBO.getDataSatblId());    // データ作成対象ID

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO
     *              #getResult(java.sql.ResultSet)
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        rsWrap.next();
        // 件数
        list.add(rsWrap.getIntegerClass("CNT"));
        return list;
    }
}

/*
 * $Log: EDataSaEventSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */