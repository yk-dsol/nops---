package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対象ビルごとに次に設定するタイムアウト日時を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/27 CWK2-0301 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class NextTimeoutGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NextTimeoutGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "次回タイムアウト日時取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "NextTimeoutGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NextTimeoutGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public NextTimeoutGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // BOから処理対象となるビルIDの件数を取得します。
        int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();


        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " A_BILL_ID,");           // 1 ビルID
        selectSQL.append(      " MIN(DT) AS NEXT_DT");   // 2 次回タイムアウト日時
        selectSQL.append( " FROM (");

        // 1) 待ちタイマ中警報管理E.待ちタイムアウト日時
        selectSQL.append(       " SELECT /*+ INDEX(E_MATI_TIMER E_MATI_TIMER_N1) */");
        selectSQL.append(              " A_BILL_ID, A_MATI_TIMEOUT_DT AS DT");
        selectSQL.append(         " FROM E_MATI_TIMER");
        selectSQL.append(        " WHERE A_MATI_TIMEOUT_DT > ?");
        selectSQL.append(          " AND (");
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append(        "A_BILL_ID = ?");  // 1件目
            } else {
                selectSQL.append(    " OR A_BILL_ID = ?");  // 2件目以降
            }
        }
        selectSQL.append(               ")");

        // 2) ビル状態管理E.停電タイマ日時
        selectSQL.append(    " UNION ALL");
        selectSQL.append(       " SELECT A_BILL_ID, A_TIDENTM_DT AS DT");
        selectSQL.append(         " FROM E_BLPOS");
        selectSQL.append(        " WHERE A_TIDENTM_DT > ?");
        selectSQL.append(          " AND (");
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append(        "A_BILL_ID = ?");  // 1件目
            } else {
                selectSQL.append(    " OR A_BILL_ID = ?");  // 2件目以降
            }
        }
        selectSQL.append(               ")");

        // 3) ビル状態管理E.復電タイマ日時
        selectSQL.append(    " UNION ALL");
        selectSQL.append(       " SELECT A_BILL_ID, A_HUDENMSK_DT AS DT");
        selectSQL.append(         " FROM E_BLPOS");
        selectSQL.append(        " WHERE A_HUDENMSK_DT > ?");
        selectSQL.append(          " AND (");
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append(        "A_BILL_ID = ?");  // 1件目
            } else {
                selectSQL.append(    " OR A_BILL_ID = ?");  // 2件目以降
            }
        }
        selectSQL.append(               ")");

        // 4) 警報マスク管理E.設定/解除日時
        selectSQL.append(    " UNION ALL");
        selectSQL.append(       " SELECT /*+ USE_NL(E_SOTI,E_KEIHO_MASK_MNG)");
        selectSQL.append(                  " INDEX(E_KEIHO_MASK_MNG E_KEIHO_MASK_MNG_U1) */");
        selectSQL.append(              " E_SOTI.A_BILL_ID,");
        selectSQL.append(              " E_KEIHO_MASK_MNG.A_SET_KAI_DT AS DT");
        selectSQL.append(         " FROM E_KEIHO_MASK_MNG,");
        selectSQL.append(              " E_SOTI");
        selectSQL.append(        " WHERE E_KEIHO_MASK_MNG.A_SOTI_ID = E_SOTI.A_SOTI_ID");
        selectSQL.append(          " AND E_SOTI.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);
        selectSQL.append(          " AND E_KEIHO_MASK_MNG.A_SET_KAI_DT > ?");
        selectSQL.append(          " AND (");
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append(        "E_SOTI.A_BILL_ID = ?");  // 1件目
            } else {
                selectSQL.append(    " OR E_SOTI.A_BILL_ID = ?");  // 2件目以降
            }
        }
        selectSQL.append(               ")");
        selectSQL.append(        ")");
        selectSQL.append(" GROUP BY A_BILL_ID");


        return selectSQL.toString();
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // BOからタイムアウト処理実行判定情報のリストを取得します。
        ArrayList paramList = ((SrchKeyListBO)bo).getKeyList();

        Timestamp sysDt = ((TimeoutJudgeInfoBO)paramList.get(0)).getTimeoutSysDt();
        int paramIndex = 1;

        // 検索対象のテーブルは4つの場合です。
        for (int tblIndex = 0; tblIndex < 4; tblIndex++) {
            // 判定基準となるシステム日時をセットします。
            ps.setTimestamp(paramIndex, sysDt);
            paramIndex++;

            for (int bilIndex = 0; bilIndex < paramList.size(); bilIndex++) {
                // ビルIDを取り出してセットします。
                TimeoutJudgeInfoBO judgeInfo = (TimeoutJudgeInfoBO)paramList.get(bilIndex);
                ps.setString(paramIndex, judgeInfo.getBillId());
                paramIndex++;
            }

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

        List list = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rsWrap.next()) {
            NextTimeoutInfoBO row = new NextTimeoutInfoBO();

            row.setBillId(rsWrap.getString("A_BILL_ID"));      // 1 ビルID
            row.setTimeoutDt(rsWrap.getTimestamp("NEXT_DT"));  // 2 次回タイムアウト日時

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: NextTimeoutGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
